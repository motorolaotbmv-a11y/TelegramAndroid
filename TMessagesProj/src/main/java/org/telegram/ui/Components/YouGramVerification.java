package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ImageSpan;

import org.telegram.messenger.AndroidUtilities;

public final class YouGramVerification {
    private static final int PURPLE = Color.rgb(145, 63, 245);
    private YouGramVerification() {}

    public static CharSequence decorate(CharSequence source, long seed) {
        if (source == null || source.length() == 0) return source;
        int tier = (int) Math.floorMod(seed * 31L + 17L, 9L);
        String[] symbols = {"✓", "♛", "◆", "G", "ϟ", "★", "♕", "✦", "Y"};
        SpannableStringBuilder result = new SpannableStringBuilder(source);
        result.append(" ");
        int start = result.length();
        result.append(" ");
        result.setSpan(new ImageSpan(new BadgeDrawable(symbols[tier]), ImageSpan.ALIGN_CENTER),
                start, result.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return result;
    }

    private static final class BadgeDrawable extends Drawable {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final String symbol;
        private final int size = AndroidUtilities.dp(17);
        BadgeDrawable(String symbol) { this.symbol = symbol; }
        @Override public void draw(Canvas canvas) {
            Rect b = getBounds();
            float cx = b.exactCenterX(), cy = b.exactCenterY(), r = size * .47f;
            paint.setColor(PURPLE);
            Path p = new Path();
            for (int i = 0; i < 24; i++) {
                double a = Math.PI * 2 * i / 24.0 - Math.PI / 2;
                float rr = (i % 3 == 0) ? r : r * .82f;
                float x = cx + (float)Math.cos(a) * rr;
                float y = cy + (float)Math.sin(a) * rr;
                if (i == 0) p.moveTo(x, y); else p.lineTo(x, y);
            }
            p.close();
            canvas.drawPath(p, paint);
            paint.setColor(Color.WHITE);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD));
            paint.setTextSize(size * .62f);
            canvas.drawText(symbol, cx, cy - (paint.ascent() + paint.descent()) / 2, paint);
        }
        @Override public void setAlpha(int alpha) {}
        @Override public void setColorFilter(android.graphics.ColorFilter colorFilter) {}
        @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }
        @Override public int getIntrinsicWidth() { return size; }
        @Override public int getIntrinsicHeight() { return size; }
    }
}