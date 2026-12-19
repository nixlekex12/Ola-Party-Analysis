package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g<T> {
    public g() {
    }

    @Nullable
    public final Bitmap a(T r5, int r6, int r7) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        if (r6 <= 0) goto L6;
        if (r7 <= 0) goto L6;
        boolean r2 = true;
    L7:
        r0.inJustDecodeBounds = r2;
        r0.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap r3 = b(r5, r0);
        if (r0.inJustDecodeBounds == true) goto L10;
        return r3;
    L10:
        r0.inSampleSize = b.a.a(r0, r6, r7);
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L13;
        com.opensource.svgaplayer.utils.log.d.e("SVGABitmapDecoder", "inSampleSize: " + r0.inSampleSize);
    L13:
        r0.inJustDecodeBounds = false;
        return b(r5, r0);
    L6:
        r2 = false;
        goto L7
    }

    @Nullable
    public abstract Bitmap b(T r1, @NotNull BitmapFactory.Options r2);
}
