package com.facebook.ads.redexgen.X;

import android.view.View;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VY implements JE {
    public static byte[] A04;
    public static String[] A05;
    public static final String A06 = null;
    public VZ A00;
    public C3964ca<C3374Io, C3379It> A01;
    public final C3779Ym A02;
    public final C3959cU A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A05[1].charAt(19) != 'V') goto L6;
        A05[1] = "obfng8wQuS9GtxnUf86VO2yIawxGqzEf";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) - 105);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A04 = new byte[]{-29, -9, -12, -81, -4, -12, -13, -8, -16, -81, -14, 1, -12, -16, 3, -8, 5, -12, -81, 5, -8, -12, 6, -81, -8, 2, -81, -3, 4, -5, -5, -67, -57, -32, -28, -41, -39, -37, -27, -26, -41, -28, -37, -32, -39, -110, -45, -110, -32, -25, -34, -34, -110, -43, -28, -41, -45, -26, -37, -24, -41, -110, -24, -37, -41, -23, -109, 6, 25, 21, 39, 32, 31, 25, 30, 36, -12, 17, 36, 17, -48, 25, 35, -48, 30, 37, 28, 28, -47, 4, -10, -12, 0, -1, -11, -16, -12, -7, -14, -1, -1, -10, -3};
    }

    static {
        A05 = new String[]{"Y66c6k3Hy3UvBBfpHck", "fJ4NdAtGEgbYsoLarolV0m2U2ouke5wB", "RcyYmVgVLeSkKDa12w3", "KskJyNeVQ7IEAjxWCckPmucmu9amULkO", "1ed8Y", "R", "mHN6PRZU6o6WB3AjYfdaJfhjKiNadrGW", "OPv53LJXnFYa9uQB3GUlIx9f3blXJ2fU"};
        A02();
        A06 = VY.class.getSimpleName();
    }

    public VY(C3779Ym r2) {
        this.A03 = C3959cU.A01();
        this.A02 = r2;
    }

    private void A01() {
        AnonymousClass89 r4 = this.A02.A07();
        C8B r3 = new C8B(A00(67, 22, 71));
        r4.A9a(A00(89, 14, 40), BuildConfig.VERSION_CODE, r3);
    }

    @Override // com.facebook.ads.redexgen.X.JE
    public final void ABG() {
        C3964ca<C3374Io, C3379It> r0 = this.A01;
        if (r0 == null) goto L6;
        r0.A03.A00();
        return;
    L6:
        A01();
    }

    @Override // com.facebook.ads.redexgen.X.JE
    public final void ADg() {
        C3964ca<C3374Io, C3379It> r0 = this.A01;
        if (r0 == null) goto L6;
        r0.A03.A03();
        return;
    L6:
        A01();
    }

    @Override // com.facebook.ads.redexgen.X.JE
    public final void AGk(View r6) {
        if (this.A01 != null) goto L6;
        AnonymousClass89 r4 = this.A02.A07();
        C8B r3 = new C8B(A00(32, 35, 9));
        r4.A9a(A00(89, 14, 40), BuildConfig.VERSION_CODE, r3);
        return;
    L6:
        this.A03.A06(r6);
    }

    @Override // com.facebook.ads.redexgen.X.JE
    public final void AGv(View r2, String r3, boolean r4) {
        AGw(r2, r3, r4, false);
    }

    @Override // com.facebook.ads.redexgen.X.JE
    public final void AGw(View r7, String r8, boolean r9, boolean r10) {
        AGx(r7, r8, r9, r10, false);
    }

    @Override // com.facebook.ads.redexgen.X.JE
    public final void AGx(View r9, String r10, boolean r11, boolean r12, boolean r13) {
        if (r9 != null) goto L6;
        AnonymousClass89 r4 = this.A02.A07();
        C8B r3 = new C8B(A00(0, 32, 38));
        r4.A9a(A00(89, 14, 40), BuildConfig.VERSION_CODE, r3);
        return;
    L6:
        VZ r1 = new VZ(r9);
        this.A00 = r1;
        this.A03.A08(r1, r9);
        if (r12 == false) goto L13;
        VZ r5 = this.A00;
        String[] r2 = A05;
        String r6 = r2[0];
        String r0 = r2[2];
        if (r6.length() != r0.length()) goto L11;
        String[] r7 = A05;
        r7[0] = "hwPcHACCkDldKsuu7a1";
        r7[2] = "KVS16a9OP0E0NreE4Vx";
        r5.A03();
        goto L13
    L11:
        throw new RuntimeException();
    L13:
        C3964ca<C3374Io, C3379It> r8 = C3964ca.A00(new C3374Io(this.A02, r9, r10, r11, r13), new C3379It(), A06).A05(new C3692Va(new VX())).A06();
        this.A01 = r8;
        this.A03.A07(r9, r8);
    }
}
