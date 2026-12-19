package com.facebook.ads.redexgen.X;

import android.net.TrafficStats;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C6Z implements Callable<Boolean> {
    public static byte[] A02;
    public static String[] A03;
    public final C6Y A00;
    public final /* synthetic */ C30856c A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 32);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{114, 126, 109, 116, 106, 111, 43, 52, 57, 56, 50};
        if (A03[1].length() != 15) goto L5;
        String[] r2 = A03;
        r2[7] = "XFV0lH04tD";
        r2[5] = "8rdCtS3Igw";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A03 = new String[]{"4L70rbdc", "PBHhMXx0npnpwTY", "91GJPzFmEyeOW3DYeKz29HPCrWXW0gNC", "umTRidE45okZulrVlJrHIV8", "kRbho3HgdeG0CdJ8rA209tRImftPXEnI", "60YY30c8MY", "ZuHjaYDngPTOcLYvMZdLe8TI8ruUn8GD", "lL0vcWHD5F"};
        A02();
    }

    public C6Z(C30856c r1, C6Y r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    private final Boolean A00() {
        if (KL.A02(this) == false) goto L23;
        return null;
    L23:
        TrafficStats.setThreadStatsTag(61453);     // Catch: Throwable -> L20
        if (this.A00.A04 == false) goto L15;
        String r9 = A01(0, 6, 63);     // Catch: Throwable -> L20
    L9:
        String r6 = this.A00.A08;     // Catch: Throwable -> L20
        String creativeType = this.A00.A07;     // Catch: Throwable -> L20
        AnonymousClass06 r5 = new AnonymousClass06(r6, creativeType, this.A00.A06, r9, this.A00.A02, this.A00.A05);     // Catch: Throwable -> L20
        r5.A04 = this.A00.A03;     // Catch: Throwable -> L20
        r5.A02 = this.A00.A01;     // Catch: Throwable -> L20
        r5.A05 = this.A00.A04;     // Catch: Throwable -> L20
        if (C30886f.A06(C30856c.A07(this.A01)) == false) goto L13;
        C30856c.A0B().put(this.A00.A08, r5);     // Catch: Throwable -> L20
    L13:
        if (C30856c.A02(C30856c.A07(this.A01).A01()).AFJ(r5) != null) goto L16;
        boolean r0 = false;
    L18:
        return Boolean.valueOf(r0);
    L16:
        r0 = true;
        goto L18
    L15:
        r9 = A01(6, 5, 125);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        if (KL.A02(this) == false) goto L11;
        return null;
    L11:
        return A00();
    L8:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }
}
