package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3338Hc {
    public static byte[] A02;
    public final File A00;
    public final File A01;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 96);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{-63, 21, 16, -63, 3, 2, 4, 12, 22, 17, -63, 7, 10, 13, 6, -63, -72, -20, -21, -11, -31, 20, 15, 13, 9, 3, -26, 9, 12, 5, -20, 24, 30, 21, 13, 23, -48, 29, -55, 12, 27, 14, 10, 29, 14, -55, -79, -35, -29, -38, -46, -36, -107, -30, -114, -47, -32, -45, -49, -30, -45, -114, -46, -41, -32, -45, -47, -30, -35, -32, -25, -114, -1, 43, 49, 40, 32, 42, -29, 48, -36, 46, 33, 42, 29, 41, 33, -36, 34, 37, 40, 33, -36};
    }

    public C3338Hc(File r5) {
        this.A01 = r5;
        this.A00 = new File(r5.getPath() + A00(16, 4, 42));
    }

    private void A01() {
        if (this.A00.exists() == false) goto L6;
        this.A01.delete();
        this.A00.renameTo(this.A01);
        return;
    }

    public final C3337Hb A03() throws IOException {
        if (this.A01.exists() == true) goto L5;
    L21:
        return new C3337Hb(this.A01);
    L11:
        e = move-exception;
        if (this.A01.getParentFile().mkdirs() == false) goto L20;
        File parent = this.A01;     // Catch: FileNotFoundException -> L16
        return new C3337Hb(parent);
    L16:
        e = move-exception;
        throw new IOException(A00(30, 16, 73) + this.A01, e);
    L20:
        throw new IOException(A00(46, 26, 14) + this.A01, e);
    L5:
        if (this.A00.exists() == false) goto L7;
        this.A01.delete();
        goto L21
    L7:
        if (this.A01.renameTo(this.A00) == true) goto L21;
        Log.w(A00(20, 10, 64), A00(72, 21, 92) + this.A01 + A00(0, 16, 65) + this.A00);
        goto L21
    }

    public final InputStream A04() throws FileNotFoundException {
        A01();
        return new FileInputStream(this.A01);
    }

    public final void A05() {
        this.A01.delete();
        this.A00.delete();
    }

    public final void A06(OutputStream r2) throws IOException {
        r2.close();
        this.A00.delete();
    }
}
