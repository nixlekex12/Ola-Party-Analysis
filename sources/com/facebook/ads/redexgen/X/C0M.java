package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C0M {
    public static byte[] A00;

    static {
        A06();
    }

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 61);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A00 = new byte[]{46, 33, 36, 45, 114, 103, 103};
    }

    public static int A00(BitmapFactory.Options r3, int halfWidth, int r5) {
        int width = r3.outHeight;
        int height = r3.outWidth;
        int halfHeight = 1;
        if (width > r5) goto L5;
        if (height > halfWidth) goto L5;
    L11:
        return halfHeight;
    L5:
        int inSampleSize = width / 2;
        int width2 = height / 2;
    L7:
        if ((inSampleSize / halfHeight) < r5) goto L11;
        if ((width2 / halfHeight) < halfWidth) goto L11;
        halfHeight = halfHeight * 2;
        goto L7
    }

    public static Bitmap A01(InputStream r4, int r5, int r6) throws IOException {
        if (Build.VERSION.SDK_INT < 19) goto L5;
        C0N r3 = new C0N(r4);
        r3.mark(Segment.SIZE);
        BitmapFactory.Options r2 = new BitmapFactory.Options();
        r2.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(r3, null, r2);
        r3.reset();
        if (r3.A00() == true) goto L11;
        r2.inSampleSize = A00(r2, r5, r6);
        r2.inJustDecodeBounds = false;
        return BitmapFactory.decodeStream(r3, null, r2);
    L11:
        return BitmapFactory.decodeStream(r3);
    L5:
        return BitmapFactory.decodeStream(r4);
    }

    public static Bitmap A02(String r2, int r3, int r4) {
        BitmapFactory.Options r1 = new BitmapFactory.Options();
        r1.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(r2, r1);
        r1.inSampleSize = A00(r1, r3, r4);
        r1.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(r2, r1);
    }

    public static Bitmap A03(String r3, int r4, int r5, boolean r6) throws IOException {
        FileInputStream r0 = new FileInputStream(new File(r3));     // Catch: Throwable -> L16
        if (r4 <= 0) goto L13;
        if (r5 <= 0) goto L13;
        if (r6 == false) goto L10;
        Bitmap r1 = A01(r0, r4, r5);     // Catch: Throwable -> L16
        A07(r0);
        return r1;
    L10:
        Bitmap r2 = A02(r3, r4, r5);     // Catch: Throwable -> L16
        A07(r0);
        return r2;
    L13:
        Bitmap r7 = BitmapFactory.decodeStream(r0);     // Catch: Throwable -> L16
        A07(r0);
        return r7;
    L16:
        th = move-exception;
        A07(null);
        throw th;
    }

    public static String A05(File r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        return A04(0, 7, 117) + r4.getPath();
    }

    public static void A07(Closeable r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        r0.close();     // Catch: IOException -> L6
        return;
    }
}
