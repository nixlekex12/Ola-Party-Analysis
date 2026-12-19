package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ax, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3875ax implements AnonymousClass61 {
    public static String[] A05;
    public final /* synthetic */ AbstractC3883b5 A00;
    public final /* synthetic */ InterfaceC29621h A01;
    public final /* synthetic */ C29631i A02;
    public final /* synthetic */ C3780Yn A03;
    public final /* synthetic */ boolean A04;

    static {
        A05 = new String[]{"SGxBKOT0PnlxeQ2jGccieZy3bFeI", "1PQaT", "uVEahNbfwTxCxKVGO7p", "rVPhbhRBlKfAg8fviAhE", "2ov", "KrP87Bn8e271VzBAE5Wi", "4No2VIB7eIWgh7ub8hExBeYUcY", "mEjh"};
    }

    public C3875ax(C29631i r1, C3780Yn r2, boolean r3, AbstractC3883b5 r4, InterfaceC29621h r5) {
        this.A02 = r1;
        this.A03 = r2;
        this.A04 = r3;
        this.A00 = r4;
        this.A01 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass61
    public final void AAl() {
        if (C3369Ih.A1O(this.A03) == true) goto L5;
    L8:
        InterfaceC29621h r3 = this.A01;
        if (A05[2].length() != 19) goto L11;
        String[] r2 = A05;
        r2[5] = "X6BBoGIR5wPjpoFUlFYz";
        r2[3] = "SlUPa0nBeexeGnx3tyWk";
        r3.AAf();
        return;
    L11:
        throw new RuntimeException();
    L5:
        if (this.A04 == false) goto L8;
        C29631i.A05(this.A02).add(PC.A01(this.A03, this.A00, 1, new C3876ay(this)));
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass61
    public final void AAm() {
        this.A01.AAe(AdError.CACHE_ERROR);
    }
}
