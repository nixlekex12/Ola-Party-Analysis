package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SF implements QF {
    public static byte[] A0B;
    public boolean A00;
    public boolean A01;
    public final C3780Yn A02;
    public final J2 A03;
    public final SA A04;
    public final AbstractC3557Pu A05;
    public final AbstractC3548Pl A06;
    public final AbstractC3524On A07;
    public final SY A08;
    public final String A09;
    public final Map<String, String> A0A;

    static {
        A09();
    }

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0B, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 96);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A09() {
        A0B = new byte[]{125, 105, 122, 118, 126, 104};
    }

    public SF(C3780Yn r8, J2 r9, SA r10, String r11, QS r12, Map<String, String> r13) {
        AbstractC3548Pl r4 = new C9N(this);
        this.A06 = r4;
        AbstractC3524On r5 = new C9M(this);
        this.A07 = r5;
        AbstractC3557Pu r3 = new C9L(this);
        this.A05 = r3;
        this.A00 = false;
        this.A01 = false;
        this.A02 = r8;
        this.A03 = r9;
        this.A09 = r11;
        this.A0A = r13;
        this.A04 = r10;
        this.A08 = new SY(r11);
        if (C3369Ih.A1i(r8) == false) goto L6;
        r8.A0E().AFW();
        r12.A0h(this);
        r10.getEventBus().A05(r4);
        return;
    L6:
        r8.A0E().AFX();
        r10.getEventBus().A03(new AbstractC31428s[]{r4, r5, r3});
    }

    public static /* synthetic */ C3780Yn A00(SF r0) {
        return r0.A02;
    }

    public static /* synthetic */ SA A01(SF r0) {
        return r0.A04;
    }

    public static /* synthetic */ AbstractC3557Pu A02(SF r0) {
        return r0.A05;
    }

    public static /* synthetic */ AbstractC3548Pl A03(SF r0) {
        return r0.A06;
    }

    public static /* synthetic */ AbstractC3524On A04(SF r0) {
        return r0.A07;
    }

    public static /* synthetic */ SY A05(SF r0) {
        return r0.A08;
    }

    public static /* synthetic */ String A07(SF r0) {
        return r0.A09;
    }

    private Map<String, String> A08(String r5) {
        HashMap r3 = new HashMap();
        Map<String, String> r0 = this.A0A;
        if (r0 == null) goto L5;
        r3.putAll(r0);
    L5:
        r3.put(A06(0, 6, 123), r5);
        return r3;
    }

    public static /* synthetic */ boolean A0A(SF r0) {
        return r0.A01;
    }

    public static /* synthetic */ boolean A0B(SF r0, boolean r1) {
        r0.A01 = r1;
        return r1;
    }

    public final void A0C() {
        SG r1 = new SG(this);
        if (this.A04.A0l() == false) goto L6;
        ExecutorC3441Li.A00(r1);
        return;
    L6:
        this.A04.getStateHandler().post(r1);
    }

    public final synchronized void A0D() {
        monitor-enter(this);
        String r3 = SY.A04(this.A08.A0B());     // Catch: Throwable -> L12
        if (r3 == null) goto L7;
        this.A02.A0E().AFc();     // Catch: Throwable -> L12
        J2 r2 = this.A03;     // Catch: Throwable -> L12
        String encodedFrameData = this.A09;     // Catch: Throwable -> L12
        r2.AA1(encodedFrameData, A08(r3));     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L7:
        if (this.A00 == true) goto L9;
        this.A02.A0E().AFV();     // Catch: Throwable -> L12
        this.A03.AA1(this.A09, A08(A06(0, 0, 56)));     // Catch: Throwable -> L12
        this.A00 = true;     // Catch: Throwable -> L12
        goto L10
    L9:
        this.A02.A0E().AFe();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.QF
    public final void AC8() {
        this.A02.A0E().AFa();
        A0D();
    }
}
