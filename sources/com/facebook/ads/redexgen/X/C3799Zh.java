package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3799Zh implements InterfaceC30404i {
    public static String[] A01;
    public final /* synthetic */ C3263Eb A00;

    static {
        A01 = new String[]{"IP6gXu3Aic9rrZpr", "DSm6OHbiM4aoMyjFh2wy7Spd3inn5axc", "lJd94ygIcpnkIi9oYNWqXg3HQV8t0X4Q", "337I3pVrWHOBtYrFGcdtPHZp8Kpz9VIJ", "vd5lczoeg9gY82TvyWngHoQKFpNC9gt0", "CefcuhKyPhUbDvzsvxPUhaoMgi2Xy5FO", "Qia1n7qQgpdEP2KZeQvga8Xzcvoo51Ij", "UfDKqgBAky8ekVpIbdpaQQPTuf6RISL4"};
    }

    public C3799Zh(C3263Eb r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC30404i
    public final void AAj(AnonymousClass56 r5) {
        r5.A0X(true);
        if (r5.A06 != null) goto L5;
    L7:
        r5.A07 = null;
        if (AnonymousClass56.A0D(r5) == false) goto L10;
        return;
    L10:
        if (this.A00.A1v(r5.A0H) == false) goto L12;
        return;
    L12:
        if (r5.A0c() == false) goto L21;
        C3263Eb r3 = this.A00;
        if (A01[6].charAt(16) != 'e') goto L16;
        A01[0] = "BbBTSQcWyeSpGVnm";
        r3.removeDetachedView(r5.A0H, false);
        return;
    L16:
        throw new RuntimeException();
    L21:
        return;
    L5:
        if (r5.A07 != null) goto L7;
        r5.A06 = null;
        goto L7
    }
}
