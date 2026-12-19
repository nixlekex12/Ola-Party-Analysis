package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3554Pr extends FrameLayout {
    public static final int A08 = 0;
    public BZ A00;
    public SF A01;
    public C9I A02;
    public C3429Kw A03;
    public C7R A04;
    public C7C A05;
    public final C3780Yn A06;
    public final JA A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A04(J2 r8, String r9, Map<String, String> r10) {
        A02();
        this.A02 = new C9I(this.A06, r8, this.A00, r9, r10);
        if (C3369Ih.A1X(this.A06) == false) goto L6;
        this.A01 = new SF(this.A06, r8, this.A00, r9, this.A02, r10);
        return;
    L6:
        this.A01 = null;
    }

    static {
        A08 = (int) (LD.A02 * 16.0f);
    }

    public C3554Pr(C3780Yn r1, JA r2) {
        super(r1);
        this.A07 = r2;
        this.A06 = r1;
        setUpView(r1);
    }

    public static /* synthetic */ C7C A00(C3554Pr r0) {
        return r0.A05;
    }

    public final void A01() {
        this.A00.A0e(true, 10);
    }

    public final void A02() {
        SF r0 = this.A01;
        if (r0 == null) goto L5;
        r0.A0C();
        this.A01 = null;
    L5:
        C9I r1 = this.A02;
        if (r1 == null) goto L9;
        r1.A0i();
        this.A02 = null;
        return;
    }

    public final void A03(AbstractC31428s r2) {
        this.A00.getEventBus().A05(r2);
    }

    public final void A05(QM r3) {
        this.A00.A0b(r3, 13);
    }

    public final boolean A06() {
        return this.A00.A0k();
    }

    public SA getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return this.A00.getVolume();
    }

    public void setPlaceholderUrl(String r2) {
        this.A04.setImage(r2);
    }

    private void setUpPlugins(C3780Yn r6) {
        this.A00.A0X();
        C7R r1 = new C7R(r6);
        this.A04 = r1;
        this.A00.A0c(r1);
        this.A03 = new C3429Kw(r6, this.A07);
        this.A00.A0c(new AnonymousClass86(r6));
        this.A00.A0c(this.A03);
        C7C r2 = new C7C(r6, true, this.A07);
        this.A05 = r2;
        this.A00.A0c(r2);
        this.A00.A0c(new L7(this.A05, QZ.A03, true, true));
        if (this.A00.A0g() == true) goto L5;
        return;
    L5:
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(10);
        r3.addRule(11);
        int r0 = A08;
        r3.setMargins(r0, r0, r0, r0);
        this.A03.setLayoutParams(r3);
        this.A00.addView(this.A03);
    }

    private void setUpVideo(C3780Yn r5) {
        BZ r3 = new BZ(r5);
        this.A00 = r3;
        r3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        AbstractC3447Lo.A0K(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC3553Pq(this));
    }

    private void setUpView(C3780Yn r1) {
        setUpVideo(r1);
        setUpPlugins(r1);
    }

    public void setVideoURI(String r2) {
        this.A00.setVideoURI(r2);
    }

    public void setVolume(float r2) {
        this.A00.setVolume(r2);
        this.A03.A09();
    }
}
