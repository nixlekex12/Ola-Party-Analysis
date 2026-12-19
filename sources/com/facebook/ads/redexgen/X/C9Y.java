package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9Y extends AbstractC3633Ss {
    public OL A00;
    public final ImageView A01;
    public final C5T A02;
    public final AtomicBoolean A03;
    public final AtomicBoolean A04;
    public final AtomicBoolean A05;

    public C9Y(C3780Yn r4, InterfaceC3468Mj r5, J2 r6, AbstractC3883b5 r7, C30856c r8, MC r9) {
        super(r4, r5, r6, r7, r8, r9);
        this.A02 = new C3628Sn(this);
        this.A04 = new AtomicBoolean(false);
        this.A03 = new AtomicBoolean(false);
        this.A05 = new AtomicBoolean(false);
        ImageView r1 = new ImageView(getContext());
        this.A01 = r1;
        r1.setScaleType(ImageView.ScaleType.CENTER);
        r1.setAdjustViewBounds(true);
        new AsyncTaskC3657Tq(r1, this.A03).A05(this.A01.A0x().A0D().A00(), this.A01.A0x().A0D().A01()).A06(new C3627Sm(this)).A07(this.A01.A0x().A0D().A07());
    }

    public static /* synthetic */ int A00(C9Y r0) {
        return r0.getCloseButtonStyle();
    }

    private OL A01(int r10) {
        if (this.A01.getParent() == null) goto L6;
        AbstractC3447Lo.A0J(this.A01);
    L6:
        return OM.A00(new OO(this.A03, this.A04, this.A08, this.A01, this.A01, this.A0A, this.A06).A0E(this.A07.getToolbarHeight()).A0H(this.A07).A0D(r10).A0K(), null, true);
    }

    public static /* synthetic */ OL A02(C9Y r0) {
        return r0.A00;
    }

    public static /* synthetic */ AtomicBoolean A03(C9Y r0) {
        return r0.A05;
    }

    public static /* synthetic */ AtomicBoolean A04(C9Y r0) {
        return r0.A04;
    }

    private void A05() {
        if (this.A04.get() == true) goto L5;
        return;
    L5:
        if (this.A03.get() == false) goto L9;
        A0P();
        return;
    }

    private void A06(int r6) {
        AbstractC3447Lo.A0J(this.A00);
        OL r0 = A01(r6);
        this.A00 = r0;
        C1P r4 = r0.getColors();
        OL r1 = this.A00;
        boolean r2 = true;
        if (r1 != null) goto L5;
    L16:
        boolean r3 = false;
    L9:
        AbstractC3447Lo.A0M(this, r4.A07(r3));
        this.A07.setFullscreen(this.A00.A11());
        this.A07.A06(r4, ViewOnClickListenerC3652Tl.A08(this.A01));
        addView(this.A00, 0, AbstractC3633Ss.A0E);
        OL r5 = this.A00;
        if (r5 != null) goto L12;
    L15:
        r2 = false;
    L13:
        setUpFullscreenMode(r2);
        return;
    L12:
        if (r5.A11() == false) goto L15;
    L5:
        if (r1.A11() == false) goto L7;
    L8:
        r3 = true;
        goto L9
    L7:
        if ((this.A00 instanceof AbstractC3647Tg) == false) goto L16;
        goto L8
    }

    public static /* synthetic */ void A07(C9Y r0) {
        r0.A05();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss
    public final void A0Q() {
        AbstractC3447Lo.A0L(this.A00);
        AbstractC3447Lo.A0L(this.A07);
        this.A03.set(true);
        A05();
        int r1 = this.A01.A0x().A0D().A03();
        if (r1 <= 0) goto L9;
        OL r0 = this.A00;
        if (r0 == null) goto L7;
        r0.A0z();
    L7:
        A0R(r1, new C3626Sl(this));
        return;
    L9:
        this.A05.set(true);
        MB r2 = this.A07;
        int unskippableSeconds = getCloseButtonStyle();
        r2.setToolbarActionMode(unskippableSeconds);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss
    public final void A0S(C5V r5) {
        r5.A0N(this.A02);
        int orientation = r5.A0J().getResources().getConfiguration().orientation;
        A06(orientation);
        addView(this.A07, new FrameLayout.LayoutParams(-1, this.A07.getToolbarHeight()));
        AbstractC3447Lo.A0H(this.A00);
        AbstractC3447Lo.A0H(this.A07);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss
    public final boolean A0T() {
        OL r0 = this.A00;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.A12(false) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r1) {
    }

    private int getCloseButtonStyle() {
        OL r0 = this.A00;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss, android.view.View
    public final void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        if (this.A01.A0x().A0N() == true) goto L6;
        A06(r2.orientation);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss, com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        if (C3369Ih.A1W(this.A03) == false) goto L5;
        this.A03.A0A().AGk(this.A01);
    L5:
        OL r0 = this.A00;
        if (r0 == null) goto L8;
        r0.A0v();
    L8:
        super.onDestroy();
    }
}
