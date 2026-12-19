package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.RelativeLayout;
import java.util.HashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class OL extends RelativeLayout {
    public static final int A07 = 0;
    public static final int A08 = 0;
    public C1P A00;
    public boolean A01;
    public final C3780Yn A02;
    public final J2 A03;
    public final ViewOnClickListenerC3652Tl A04;
    public final O9 A05;
    public final OP A06;

    public abstract boolean A11();

    static {
        A07 = (int) (LD.A02 * 16.0f);
        A08 = (int) (LD.A02 * 28.0f);
    }

    public OL(OP r15, boolean r16) {
        super(r15.A05());
        this.A06 = r15;
        C3780Yn r9 = r15.A05();
        this.A02 = r9;
        this.A03 = r15.A06();
        if (r15.A00() != 1) goto L7;
        C1P r0 = r15.A04().A0w().A01();
    L5:
        this.A00 = r0;
        this.A01 = r16;
        ViewOnClickListenerC3652Tl r1 = new ViewOnClickListenerC3652Tl(r15.A05(), r15.A04(), this.A00, r15.A06(), r15.A09(), r15.A0B(), r15.A07());
        this.A04 = r1;
        r1.setRoundedCornersEnabled(A00());
        r1.setViewShowsOverMedia(A0D());
        AbstractC3447Lo.A0G(1001, r1);
        O9 r8 = new O9(r9, this.A00, this.A01, A01(), A02());
        this.A05 = r8;
        AbstractC3447Lo.A0K(r8);
        return;
    L7:
        r0 = r15.A04().A0w().A00();
        goto L5
    }

    public boolean A00() {
        return true;
    }

    public boolean A01() {
        return true;
    }

    public boolean A02() {
        return true;
    }

    public void A0B(C9H r1) {
    }

    public void A0C(AnonymousClass93 r1) {
    }

    public boolean A0D() {
        return true;
    }

    public void A0v() {
    }

    public void A0w() {
    }

    public void A0x() {
    }

    public void A0y() {
    }

    public void A0z() {
    }

    public void A10(C1G r10, String r11, double r12, Bundle r14) {
        O9 r3 = this.A05;
        String r4 = r10.A0E().A05();
        String r5 = r10.A0E().A01();
        if (A11() == false) goto L5;
    L11:
        boolean r8 = false;
    L9:
        r3.A03(r4, r5, null, false, r8);
        this.A04.setCta(r10.A0F(), r11, new HashMap());
        return;
    L5:
        if (r12 <= 0.0d) goto L11;
        if (r12 >= 1.0d) goto L11;
        r8 = true;
        goto L9
    }

    public boolean A12(boolean r2) {
        return false;
    }

    public C3780Yn getAdContextWrapper() {
        return this.A02;
    }

    public J2 getAdEventManager() {
        return this.A03;
    }

    public int getCloseButtonStyle() {
        return 0;
    }

    public C1P getColors() {
        return this.A00;
    }

    public ViewOnClickListenerC3652Tl getCtaButton() {
        return this.A04;
    }

    public O9 getTitleDescContainer() {
        return this.A05;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration r4) {
        super.onConfigurationChanged(r4);
        if (r4.orientation != 1) goto L7;
        C1P r0 = this.A06.A04().A0w().A01();
    L5:
        this.A00 = r0;
        this.A04.setViewShowsOverMedia(A0D());
        this.A04.setUpButtonColors(this.A00);
        this.A05.A02(this.A00, this.A01);
        return;
    L7:
        r0 = this.A06.A04().A0w().A00();
        goto L5
    }
}
