package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC30906h {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 86);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{92, 88, 84, 82, 80};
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
        r2.inSampleSize = A00(r2, r6, r5);
        r2.inJustDecodeBounds = false;
        return BitmapFactory.decodeStream(r3, null, r2);
    L11:
        return BitmapFactory.decodeStream(r3);
    L5:
        return BitmapFactory.decodeStream(r4);
    }

    public static Bitmap A02(String r2, int r3, int r4, C31087f r5) {
        BitmapFactory.Options r1 = new BitmapFactory.Options();     // Catch: Throwable -> L4
        r1.inJustDecodeBounds = true;     // Catch: Throwable -> L4
        BitmapFactory.decodeFile(r2, r1);     // Catch: Throwable -> L4
        r1.inSampleSize = A00(r1, r4, r3);     // Catch: Throwable -> L4
        r1.inJustDecodeBounds = false;     // Catch: Throwable -> L4
        return BitmapFactory.decodeFile(r2, r1);
    L4:
        t = move-exception;
        AnonymousClass89 r6 = r5.A07();
        int r7 = C8A.A1h;
        C8B r8 = new C8B(t);
        r6.A9a(A03(0, 5, 99), r7, r8);
        return null;
    }
}
