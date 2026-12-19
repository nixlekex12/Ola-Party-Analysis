package com.yy.base.image.compress;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
class d {
    private f a;
    private File b;
    private int c;
    private int d;
    private boolean e;
    private int f;

    d(f r1, File r2, boolean r3, int r4) throws IOException {
        this.b = r2;
        this.a = r1;
        this.e = r3;
        this.f = r4;
        BitmapFactory.Options r5 = new BitmapFactory.Options();
        r5.inJustDecodeBounds = true;
        r5.inSampleSize = 1;
        InputStream r6 = r1.f0();
        com.yy.base.memoryrecycle.b.o(r6, null, r5);
        this.c = r5.outWidth;
        this.d = r5.outHeight;
        r6.close();
    }

    private int b() {
        int r0 = this.c;
        if ((r0 % 2) != 1) goto L5;
        r0 = r0 + 1;
    L5:
        this.c = r0;
        int r1 = this.d;
        if ((r1 % 2) != 1) goto L8;
        r1 = r1 + 1;
    L8:
        this.d = r1;
        int r2 = Math.max(r0, r1);
        float r3 = Math.min(this.c, this.d) / r2;
        if (r3 <= 1.0f) goto L11;
    L29:
        double r6 = r3;
        if (r6 > 0.5625d) goto L39;
        if (r6 <= 0.5d) goto L39;
        int r4 = r2 / 1280;
        if (r4 != 0) goto L37;
        return 1;
    L37:
        return r4;
    L39:
        return (int) Math.ceil(((double) r2) / (1280.0d / r6));
    L11:
        if (r3 <= 0.5625d) goto L29;
        if (r2 >= 1664) goto L16;
        return 1;
    L16:
        if (r2 >= 4990) goto L19;
        return 2;
    L19:
        if (r2 > 4990) goto L21;
    L24:
        int r5 = r2 / 1280;
        if (r5 != 0) goto L28;
        return 1;
    L28:
        return r5;
    L21:
        if (r2 >= 10240) goto L24;
        return 4;
    }

    private Bitmap c(Bitmap r5, String r6) {
        if (r5 != null) goto L5;
        return null;
    L5:
        int r0 = 4096;
        if (Math.max(r5.getWidth(), r5.getHeight()) > 4096) goto L8;
        return r5;
    L8:
        float r7 = r5.getWidth() / r5.getHeight();
        if (r5.getWidth() <= r5.getHeight()) goto L11;
        int r8 = (int) (4096.0f / r7);
    L12:
        Bitmap r9 = com.yy.base.memoryrecycle.b.f(r5, r0, r8, false);
        if (r5 == r9) goto L15;
        r5.recycle();
    L15:
        return r9;
    L11:
        r0 = (int) (r7 * 4096.0f);
        r8 = 4096;
        goto L12
    }

    private Bitmap d(Bitmap r8, int r9) {
        Matrix r5 = new Matrix();
        r5.postRotate(r9);
        return Bitmap.createBitmap(r8, 0, 0, r8.getWidth(), r8.getHeight(), r5, true);
    }

    File a() throws IOException {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inSampleSize = b();
        InputStream r1 = this.a.f0();
        Bitmap r2 = c(com.yy.base.memoryrecycle.b.o(r1, null, r0), this.a.D());
        if (r2 == null) goto L5;
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        Bitmap r4 = d(r2, Checker.SINGLE.getOrientation(this.a.D()));
        if (this.e == false) goto L9;
        Bitmap.CompressFormat r5 = Bitmap.CompressFormat.PNG;
    L10:
        r4.compress(r5, this.f, r3);
        r4.recycle();
        FileOutputStream r6 = new FileOutputStream(this.b);
        r6.write(r3.toByteArray());
        r6.flush();
        r6.close();
        r3.close();
        r1.close();
        return this.b;
    L9:
        r5 = Bitmap.CompressFormat.JPEG;
        goto L10
    L5:
        return new File("");
    }
}
