package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements com.bumptech.glide.load.i<Bitmap> {
    public e() {
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public final com.bumptech.glide.load.engine.t<Bitmap> a(@NonNull Context r3, @NonNull com.bumptech.glide.load.engine.t<Bitmap> r4, int r5, int r6) {
        if (com.bumptech.glide.util.m.y(r5, r6) == false) goto L15;
        com.bumptech.glide.load.engine.bitmap_recycle.d r7 = com.bumptech.glide.c.d(r3).g();
        Bitmap r0 = r4.get();
        if (r5 != Integer.MIN_VALUE) goto L7;
        r5 = r0.getWidth();
    L7:
        if (r6 != Integer.MIN_VALUE) goto L9;
        r6 = r0.getHeight();
    L9:
        Bitmap r8 = c(r7, r0, r5, r6);
        if (r0.equals(r8) == false) goto L13;
        return r4;
    L13:
        return d.d(r8, r7);
    L15:
        throw new IllegalArgumentException("Cannot apply transformation on width: " + r5 + " or height: " + r6 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    protected abstract Bitmap c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r1, @NonNull Bitmap r2, int r3, int r4);
}
