package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
final class m {
    private static final com.bumptech.glide.load.engine.bitmap_recycle.d a = null;

    class a extends com.bumptech.glide.load.engine.bitmap_recycle.e {
        a() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.e, com.bumptech.glide.load.engine.bitmap_recycle.d
        public void b(Bitmap r1) {
        }
    }

    static {
        a = new a();
    }

    @Nullable
    static com.bumptech.glide.load.engine.t<Bitmap> a(com.bumptech.glide.load.engine.bitmap_recycle.d r2, Drawable r3, int r4, int r5) {
        Drawable r6 = r3.getCurrent();
        boolean r1 = false;
        if ((r6 instanceof BitmapDrawable) == false) goto L6;
        Bitmap r7 = ((BitmapDrawable) r6).getBitmap();
    L9:
        if (r1 == true) goto L13;
        r2 = a;
    L13:
        return d.d(r7, r2);
    L6:
        if ((r6 instanceof Animatable) == true) goto L8;
        r7 = b(r2, r6, r4, r5);
        r1 = true;
        goto L9
    L8:
        r7 = null;
        goto L9
    }

    @Nullable
    private static Bitmap b(com.bumptech.glide.load.engine.bitmap_recycle.d r6, Drawable r7, int r8, int r9) {
        if (r8 == Integer.MIN_VALUE) goto L5;
    L10:
        if (r9 != Integer.MIN_VALUE) goto L18;
        if (r7.getIntrinsicHeight() > 0) goto L18;
        if (com.bumptech.glide.util.m.u("DrawableToBitmap", 5) == false) goto L16;
        Log.w("DrawableToBitmap", "Unable to draw " + r7 + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
    L16:
        return null;
    L18:
        if (r7.getIntrinsicWidth() <= 0) goto L21;
        r8 = r7.getIntrinsicWidth();
    L21:
        if (r7.getIntrinsicHeight() <= 0) goto L23;
        r9 = r7.getIntrinsicHeight();
    L23:
        Lock r0 = y.h();
        r0.lock();
        Bitmap r10 = r6.d(r8, r9, Bitmap.Config.ARGB_8888);
        Canvas r1 = new Canvas(r10);     // Catch: Throwable -> L27
        r7.setBounds(0, 0, r8, r9);     // Catch: Throwable -> L27
        r7.draw(r1);     // Catch: Throwable -> L27
        r1.setBitmap(null);     // Catch: Throwable -> L27
        r0.unlock();
        return r10;
    L27:
        th = move-exception;
        r0.unlock();
        throw th;
    L5:
        if (r7.getIntrinsicWidth() > 0) goto L10;
        if (com.bumptech.glide.util.m.u("DrawableToBitmap", 5) == false) goto L9;
        Log.w("DrawableToBitmap", "Unable to draw " + r7 + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
    L9:
        return null;
    }
}
