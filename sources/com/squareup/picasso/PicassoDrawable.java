package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
final class PicassoDrawable extends BitmapDrawable {
    private static final Paint DEBUG_PAINT = null;
    int alpha;
    boolean animating;
    private final boolean debugging;
    private final float density;
    private final Picasso.LoadedFrom loadedFrom;
    Drawable placeholder;
    long startTimeMillis;

    static {
        DEBUG_PAINT = new Paint();
    }

    PicassoDrawable(Context r2, Bitmap r3, Drawable r4, Picasso.LoadedFrom r5, boolean r6, boolean r7) {
        super(r2.getResources(), r3);
        this.alpha = 255;
        this.debugging = r7;
        this.density = r2.getResources().getDisplayMetrics().density;
        this.loadedFrom = r5;
        if (r5 == Picasso.LoadedFrom.MEMORY) goto L6;
        if (r6 == true) goto L6;
        boolean r8 = true;
    L7:
        if (r8 == false) goto L10;
        this.placeholder = r4;
        this.animating = true;
        this.startTimeMillis = SystemClock.uptimeMillis();
        return;
    L10:
        return;
    L6:
        r8 = false;
        goto L7
    }

    private void drawDebugIndicator(Canvas r5) {
        Paint r0 = DEBUG_PAINT;
        r0.setColor(-1);
        r5.drawPath(getTrianglePath(0, 0, (int) (this.density * 16.0f)), r0);
        r0.setColor(this.loadedFrom.debugColor);
        r5.drawPath(getTrianglePath(0, 0, (int) (this.density * 15.0f)), r0);
    }

    private static Path getTrianglePath(int r3, int r4, int r5) {
        Path r0 = new Path();
        float r1 = r3;
        float r2 = r4;
        r0.moveTo(r1, r2);
        r0.lineTo(r3 + r5, r2);
        r0.lineTo(r1, r4 + r5);
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void setBitmap(ImageView r8, Context r9, Bitmap r10, Picasso.LoadedFrom r11, boolean r12, boolean r13) {
        Drawable r3 = r8.getDrawable();
        if ((r3 instanceof Animatable) == false) goto L5;
        ((Animatable) r3).stop();
    L5:
        r8.setImageDrawable(new PicassoDrawable(r9, r10, r3, r11, r12, r13));
    }

    static void setPlaceholder(ImageView r0, Drawable r1) {
        r0.setImageDrawable(r1);
        if ((r0.getDrawable() instanceof Animatable) == false) goto L6;
        ((Animatable) r0.getDrawable()).start();
        return;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        if (this.animating == true) goto L5;
    L4:
        super.draw(r5);
    L13:
        if (this.debugging == false) goto L16;
        drawDebugIndicator(r5);
        return;
    L16:
        return;
    L5:
        float r0 = (SystemClock.uptimeMillis() - this.startTimeMillis) / 200.0f;
        if (r0 < 1.0f) goto L8;
        this.animating = false;
        this.placeholder = null;
        goto L4
    L8:
        Drawable r1 = this.placeholder;
        if (r1 == null) goto L11;
        r1.draw(r5);
    L11:
        super.setAlpha((int) (this.alpha * r0));
        super.draw(r5);
        super.setAlpha(this.alpha);
        goto L13
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r2) {
        Drawable r0 = this.placeholder;
        if (r0 == null) goto L5;
        r0.setBounds(r2);
    L5:
        super.onBoundsChange(r2);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.alpha = r2;
        Drawable r0 = this.placeholder;
        if (r0 == null) goto L5;
        r0.setAlpha(r2);
    L5:
        super.setAlpha(r2);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        Drawable r0 = this.placeholder;
        if (r0 == null) goto L5;
        r0.setColorFilter(r2);
    L5:
        super.setColorFilter(r2);
    }
}
