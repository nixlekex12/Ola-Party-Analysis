package com.ycloud.toolbox.image;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.ycloud.toolbox.log.c;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static final String a = "a";

    static {
    }

    public static Bitmap a(Bitmap r7, float r8) {
        if (r7 != null) goto L5;
        return null;
    L5:
        int r3 = r7.getWidth();
        int r4 = r7.getHeight();
        Matrix r5 = new Matrix();
        r5.setRotate(r8);
        Bitmap r9 = Bitmap.createBitmap(r7, 0, 0, r3, r4, r5, false);
        if (r9.equals(r7) == false) goto L8;
        return r9;
    L8:
        r7.recycle();
        return r9;
    }

    public static Bitmap b(Bitmap r8, int r9, int r10) {
        Bitmap r0 = null;
        if (r8 == null) goto L15;
        if (r9 == 0) goto L15;
        if (r10 == 0) goto L15;
        int r5 = r8.getHeight();
        int r4 = r8.getWidth();
        Matrix r6 = new Matrix();
        r6.postScale(r9 / r4, r10 / r5);
        r0 = Bitmap.createBitmap(r8, 0, 0, r4, r5, r6, false);     // Catch: IllegalArgumentException -> L10
    L13:
        if (r8.isRecycled() == true) goto L15;
        r8.recycle();
    L10:
        e = move-exception;
        c.e(a, "Exception: " + e.getMessage());
    L15:
        return r0;
    }
}
