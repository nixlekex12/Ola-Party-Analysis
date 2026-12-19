package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6T {
    public static byte[] A03;
    public static String[] A04;
    public static final AtomicBoolean A05 = null;
    public C3779Ym A00;
    public String A01;
    public final LP A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 91);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A03 = new byte[]{114, 125, 114, 127, 124, 116, 42, 33, 48, 51, 43, 54, 47, 59, 48, 61, 52, 33, 75, 93, 75, 75, 81, 87, 86, 71, 76, 81, 85, 93};
    }

    static {
        A04 = new String[]{"fwnF9NqGlDDvd3tmLjHzlBLQ0vKEWHbi", "JyVh64c57ZQhNNoyVwIaBwBMCWCp47TX", "NiVjB9zhlvCIBmozr5iuMf4XPmRpTykj", "aMEAUKQnrJbxe7", "r8tEg4U8ig5A4Tipsx9WF382DZkzVk0N", "", "NXFd2c7X4J9ga52f6GNSRbndM6EeYerJ", "Iv2mUp4tdjLGTNz"};
        A04();
        A05 = new AtomicBoolean(false);
    }

    public C6T() {
        this.A02 = new LP(300000000000L, new C3787Yu(this));
    }

    public static InterfaceC31328i A00(C3779Ym r4) {
        if (C3369Ih.A10(r4) == true) goto L5;
        YK r3 = C31338j.A00();
        String[] r2 = A04;
        if (r2[2].charAt(0) != r2[6].charAt(0)) goto L9;
        A04[0] = "UkANKLN4N59lG96lj5R5seL3Uvk1PYyc";
        return r3;
    L9:
        throw new RuntimeException();
    L5:
        return C31338j.A01(new String[]{A01(0, 6, LocationRequest.PRIORITY_LOW_POWER), A01(18, 12, 67), A01(6, 12, 63)});
    }

    private void A02() {
        monitor-enter(this);
        C3779Ym r2 = this.A00;     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r2 != null) goto L7;
        return;
    L7:
        String r0 = C31358l.A00().A01(r2, true).A04(A00(r2));
        monitor-enter(this);
        this.A01 = r0;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L15:
        th = move-exception;
        throw th;
    }

    public static void A03() {
        A05.set(true);
    }

    public static /* synthetic */ void A05(C6T r0) {
        r0.A02();
    }

    public final synchronized String A06(C3779Ym r3) {
        monitor-enter(this);
        this.A00 = r3;     // Catch: Throwable -> L15
        r3.A07().AAL();     // Catch: Throwable -> L15
        if (this.A00.A06().AGJ() == false) goto L6;
    L11:
        A02();     // Catch: Throwable -> L15
        this.A02.A04().A03();     // Catch: Throwable -> L15
        A05.set(false);     // Catch: Throwable -> L15
    L12:
        this.A02.A06();     // Catch: Throwable -> L15
        String r0 = this.A01;     // Catch: Throwable -> L15
        monitor-exit(this);
        return r0;
    L6:
        if (A05.get() == false) goto L10;
        if (C3369Ih.A1Y(this.A00) == true) goto L11;
    L10:
        if (this.A01 != null) goto L12;
    L15:
        th = move-exception;
        throw th;
    }

    public final void A07() {
        this.A02.A05();
    }
}
