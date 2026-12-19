package com.yy.base.memoryrecycle;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.ColorInt;
import java.io.FileDescriptor;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    static a a;

    public interface a {
        void a(Bitmap r1, String r2);
    }

    static {
    }

    public static Bitmap a(int r0, int r1, Bitmap.Config r2) {
        Bitmap r3 = Bitmap.createBitmap(r0, r1, r2);     // Catch: Exception -> L6
        a r4 = a;     // Catch: Exception -> L6
        if (r4 == null) goto L5;
        r4.a(r3, "createBitmap");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap b(Bitmap r2) {
        Bitmap r3 = Bitmap.createBitmap(r2);     // Catch: Exception -> L6
        a r0 = a;     // Catch: Exception -> L6
        if (r0 == null) goto L5;
        r0.a(r3, "createBitmap");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap c(Bitmap r0, int r1, int r2, int r3, int r4) {
        Bitmap r5 = Bitmap.createBitmap(r0, r1, r2, r3, r4);     // Catch: Exception -> L6
        a r6 = a;     // Catch: Exception -> L6
        if (r6 == null) goto L5;
        r6.a(r5, "createBitmap");     // Catch: Exception -> L6
    L5:
        return r5;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap d(Bitmap r0, int r1, int r2, int r3, int r4, Matrix r5, boolean r6) {
        Bitmap r7 = Bitmap.createBitmap(r0, r1, r2, r3, r4, r5, r6);     // Catch: Exception -> L6
        a r8 = a;     // Catch: Exception -> L6
        if (r8 == null) goto L5;
        r8.a(r7, "createBitmap");     // Catch: Exception -> L6
    L5:
        return r7;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap e(@ColorInt int[] r0, int r1, int r2, Bitmap.Config r3) {
        Bitmap r4 = Bitmap.createBitmap(r0, r1, r2, r3);     // Catch: Exception -> L6
        a r5 = a;     // Catch: Exception -> L6
        if (r5 == null) goto L5;
        r5.a(r4, "createBitmap");     // Catch: Exception -> L6
    L5:
        return r4;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap f(Bitmap r0, int r1, int r2, boolean r3) {
        Bitmap r4 = Bitmap.createScaledBitmap(r0, r1, r2, r3);     // Catch: Exception -> L6
        a r5 = a;     // Catch: Exception -> L6
        if (r5 == null) goto L5;
        r5.a(r4, "createScaledBitmap");     // Catch: Exception -> L6
    L5:
        return r4;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap g(byte[] r0, int r1, int r2) {
        Bitmap r3 = BitmapFactory.decodeByteArray(r0, r1, r2);     // Catch: Exception -> L6
        a r4 = a;     // Catch: Exception -> L6
        if (r4 == null) goto L5;
        r4.a(r3, "decodeByteArray");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap h(byte[] r0, int r1, int r2, BitmapFactory.Options r3) {
        Bitmap r4 = BitmapFactory.decodeByteArray(r0, r1, r2, r3);     // Catch: Exception -> L6
        a r5 = a;     // Catch: Exception -> L6
        if (r5 == null) goto L5;
        r5.a(r4, "decodeByteArray");     // Catch: Exception -> L6
    L5:
        return r4;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap i(String r2) {
        Bitmap r3 = BitmapFactory.decodeFile(r2);     // Catch: Exception -> L6
        a r0 = a;     // Catch: Exception -> L6
        if (r0 == null) goto L5;
        r0.a(r3, "decodeFile");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap j(String r1, BitmapFactory.Options r2) {
        Bitmap r3 = BitmapFactory.decodeFile(r1, r2);     // Catch: Exception -> L6
        a r4 = a;     // Catch: Exception -> L6
        if (r4 == null) goto L5;
        r4.a(r3, "decodeFile");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap k(FileDescriptor r0, Rect r1, BitmapFactory.Options r2) {
        Bitmap r3 = BitmapFactory.decodeFileDescriptor(r0, r1, r2);     // Catch: Exception -> L6
        a r4 = a;     // Catch: Exception -> L6
        if (r4 == null) goto L5;
        r4.a(r3, "decodeFileDescriptor");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap l(Resources r1, int r2) {
        Bitmap r3 = BitmapFactory.decodeResource(r1, r2);     // Catch: Exception -> L6
        a r4 = a;     // Catch: Exception -> L6
        if (r4 == null) goto L5;
        r4.a(r3, "decodeResource");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap m(Resources r0, int r1, BitmapFactory.Options r2) {
        Bitmap r3 = BitmapFactory.decodeResource(r0, r1, r2);     // Catch: Exception -> L6
        a r4 = a;     // Catch: Exception -> L6
        if (r4 == null) goto L5;
        r4.a(r3, "decodeResource");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap n(InputStream r2) {
        Bitmap r3 = BitmapFactory.decodeStream(r2);     // Catch: Exception -> L6
        a r0 = a;     // Catch: Exception -> L6
        if (r0 == null) goto L5;
        r0.a(r3, "decodeStream");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static Bitmap o(InputStream r0, Rect r1, BitmapFactory.Options r2) {
        Bitmap r3 = BitmapFactory.decodeStream(r0, r1, r2);     // Catch: Exception -> L6
        a r4 = a;     // Catch: Exception -> L6
        if (r4 == null) goto L5;
        r4.a(r3, "decodeStream");     // Catch: Exception -> L6
    L5:
        return r3;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L12;
        com.yy.base.a.d("YYBitmapFactory", e);
        return null;
    L12:
        throw new RuntimeException(e);
    }

    public static void p(a r0) {
        a = r0;
    }
}
