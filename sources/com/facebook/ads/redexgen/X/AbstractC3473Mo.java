package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3473Mo extends FrameLayout {
    public int A00;
    public C2U A01;
    public C2V A02;
    public C2W A03;
    public final C2S A04;
    public final C3780Yn A05;
    public final J2 A06;
    public final MC A07;
    public final MD A08;
    public final String A09;
    public final C29551a A0A;
    public final InterfaceC3475Mq A0B;

    public abstract void A0L();

    public abstract void A0M();

    public abstract void A0N(C2W r1, C2U r2);

    public abstract void A0O(C2W r1, C2U r2);

    public abstract boolean A0P();

    public AbstractC3473Mo(C3780Yn r8, J2 r9, String r10) {
        this(r8, r9, r10, null, null, null);
    }

    public AbstractC3473Mo(C3780Yn r2, J2 r3, String r4, C29551a r5, MD r6, MC r7) {
        super(r2);
        this.A00 = 0;
        this.A01 = C2U.A04;
        this.A03 = null;
        this.A0B = new U7(this);
        this.A05 = r2;
        this.A06 = r3;
        this.A08 = r6;
        this.A07 = r7;
        this.A09 = r4;
        this.A0A = r5;
        this.A04 = C2T.A00(r2.A01());
    }

    public static /* synthetic */ int A00(AbstractC3473Mo r2) {
        int r1 = r2.A00;
        r2.A00 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ int A01(AbstractC3473Mo r2) {
        int r1 = r2.A00;
        r2.A00 = r1 - 1;
        return r1;
    }

    public static /* synthetic */ C2S A02(AbstractC3473Mo r0) {
        return r0.A04;
    }

    public static /* synthetic */ C2U A03(AbstractC3473Mo r0) {
        return r0.A01;
    }

    public static /* synthetic */ C2U A04(AbstractC3473Mo r0, C2U r1) {
        r0.A01 = r1;
        return r1;
    }

    public static /* synthetic */ C2V A05(AbstractC3473Mo r0) {
        return r0.A02;
    }

    public static /* synthetic */ C2W A06(AbstractC3473Mo r0) {
        return r0.A03;
    }

    public static /* synthetic */ C3780Yn A07(AbstractC3473Mo r0) {
        return r0.A05;
    }

    public static /* synthetic */ MC A08(AbstractC3473Mo r0) {
        return r0.A07;
    }

    public static /* synthetic */ MD A09(AbstractC3473Mo r0) {
        return r0.A08;
    }

    public static /* synthetic */ String A0A(AbstractC3473Mo r0) {
        return r0.A09;
    }

    private void A0B() {
        if (this.A02.A0A() == false) goto L6;
        this.A06.A9T(this.A09, this.A02.A02());
        this.A02.A03();
        return;
    }

    private void A0C() {
        this.A03 = null;
        this.A02.A05();
        A0L();
    }

    private void A0D(C2W r3) {
        this.A02.A08(this.A01);
        A0N(r3, this.A01);
        C29510w.A01(this.A05).A0L();
        if (A0P() == false) goto L6;
        A0B();
        return;
    }

    private void A0E(C2W r4) {
        this.A03 = r4;
        this.A02.A09(this.A01, this.A00);
        A0O(r4, this.A01);
    }

    public static /* synthetic */ void A0F(AbstractC3473Mo r0) {
        r0.A0B();
    }

    public static /* synthetic */ void A0G(AbstractC3473Mo r0) {
        r0.A0C();
    }

    public static /* synthetic */ void A0H(AbstractC3473Mo r0, C2W r1) {
        r0.A0E(r1);
    }

    public static /* synthetic */ void A0I(AbstractC3473Mo r0, C2W r1) {
        r0.A0D(r1);
    }

    public final void A0J() {
        A0B();
    }

    public final void A0K() {
        this.A02 = new C2V(new JA(this.A09, this.A06));
        MD r1 = this.A08;
        if (r1 == null) goto L5;
        r1.ACW(true);
    L5:
        A0C();
    }
}
