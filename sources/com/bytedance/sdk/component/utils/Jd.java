package com.bytedance.sdk.component.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    public static Bitmap pvs(Bitmap r8, int r9, int r10) {
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r9 <= 0) goto L17;
        if (r10 <= 0) goto L17;
        int r4 = r8.getWidth();     // Catch: Throwable -> L14
        int r5 = r8.getHeight();     // Catch: Throwable -> L14
        if (r9 >= r4) goto L20;
        if (r10 >= r5) goto L21;
        Matrix r6 = new Matrix();     // Catch: Throwable -> L14
        r6.postScale(r9 / r4, r10 / r5);     // Catch: Throwable -> L14
        return Bitmap.createBitmap(r8, 0, 0, r4, r5, r6, true);
    L21:
        return r8;
    L20:
        return r8;
    L14:
        th = move-exception;
        th.getMessage();
        return null;
    L17:
        return r8;
    }

    public static Bitmap pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return null;
    L9:
        byte[] r4 = Base64.decode(r3, 0);     // Catch: Throwable -> L8
        return BitmapFactory.decodeByteArray(r4, 0, r4.length);
    L11:
        return null;
    }

    public static byte[] pvs(Bitmap r3) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(r3.getByteCount());
        r3.compress(Bitmap.CompressFormat.PNG, 100, r0);
        return r0.toByteArray();
    }
}
