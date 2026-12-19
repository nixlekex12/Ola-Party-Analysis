package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class PQ extends RelativeLayout {
    public boolean A00;
    public final int A01;
    public final RD A02;
    public final boolean A03;
    public final boolean A04;
    public final AbstractC3883b5 A05;
    public final C3780Yn A06;
    public final J2 A07;
    public final C3439Lg A08;
    public final MC A09;
    public final InterfaceC3468Mj A0A;
    public final RE A0B;

    public abstract void A0z();

    public abstract void A10();

    public abstract void A11();

    public abstract void A12(boolean r1);

    public abstract void A13(boolean r1);

    public abstract boolean A14();

    public abstract boolean A15();

    public abstract C3539Pc getFullScreenAdStyle();

    public PQ(C3780Yn r4, InterfaceC3468Mj r5, J2 r6, AbstractC3883b5 r7, int r8, boolean r9, boolean r10, MC r11) {
        super(r4);
        this.A08 = new C3439Lg();
        this.A00 = false;
        TB r0 = new TB(this);
        this.A02 = r0;
        this.A01 = r8;
        this.A06 = r4;
        this.A04 = r9;
        this.A03 = r10;
        this.A09 = r11;
        this.A0A = r5;
        this.A05 = r7;
        this.A07 = r6;
        RE r1 = new RE(this, 1, new WeakReference(r0), r4);
        this.A0B = r1;
        r1.A0W(r7.A0C());
        r1.A0X(r7.A0D());
    }

    public static /* synthetic */ int A00(PQ r0) {
        return r0.A01;
    }

    public static /* synthetic */ boolean A01(PQ r0) {
        return r0.A03;
    }

    public static /* synthetic */ boolean A02(PQ r0) {
        return r0.A04;
    }

    public final void A03() {
        if (this.A00 == true) goto L6;
        this.A0B.A0U();
        this.A00 = true;
        return;
    }

    public AbstractC3883b5 getAdDataBundle() {
        return this.A05;
    }

    public RE getAdViewabilityChecker() {
        return this.A0B;
    }

    public C3439Lg getTouchDataRecorder() {
        return this.A08;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
    }
}
