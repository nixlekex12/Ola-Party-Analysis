package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.94, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass94 {
    public static byte[] A01;
    public final File A00;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{-90, -60, -47, -47, -46, -41, -125, -56, -47, -42, -40, -43, -56, -125, -118, -120, -42, -118, -125, -52, -42, -125, -60, -125, -57, -52, -43, -56, -58, -41, -46, -43, -36, -118, -91, -83, -80, -87, -88, 100, -72, -77, 100, -89, -74, -87, -91, -72, -87, 100, -88, -83, -74, -87, -89, -72, -77, -74, -67, 100, 107, 105, -73, 107, -58, -62, -45, -60, -53, -65, -52, -49, -57};
    }

    public AnonymousClass94(File r1) {
        this.A00 = r1;
    }

    public static AnonymousClass94 A00(String r4, Context r5) throws IOException {
        File filesDir = new File(r5.getFilesDir(), A01(64, 9, 55));
        A03(filesDir);
        File fbsdklogDir = new File(filesDir, r4);
        A03(fbsdklogDir);
        return new AnonymousClass94(fbsdklogDir);
    }

    public static void A03(File r5) throws IOException {
        if (r5.exists() == true) goto L7;
        if (r5.mkdir() == true) goto L7;
        final String r1 = String.format(Locale.US, A01(33, 31, 27), new Object[]{r5.getCanonicalPath()});
        throw new AnonymousClass95(r1);
    L7:
        if (r5.isDirectory() == false) goto L9;
        return;
    L9:
        final String r2 = String.format(Locale.US, A01(0, 33, 58), new Object[]{r5.getCanonicalPath()});
        throw new AnonymousClass95(r2);
    }

    public final AnonymousClass94 A04(String r3) throws IOException {
        File r1 = new File(this.A00, r3);
        A03(r1);
        return new AnonymousClass94(r1);
    }

    public final File A05() {
        return this.A00;
    }
}
