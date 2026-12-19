package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class U6 extends AbstractC3473Mo {
    public static final int A03 = 0;
    public final RelativeLayout A00;
    public final C2S A01;
    public final C3780Yn A02;

    static {
        A03 = (int) (LD.A02 * 8.0f);
    }

    public U6(C3780Yn r4, J2 r5, String r6, C29551a r7, MD r8, MC r9) {
        super(r4, r5, r6, r7, r8, r9);
        this.A02 = r4;
        this.A01 = C2T.A00(r4.A01());
        RelativeLayout r2 = new RelativeLayout(getContext());
        this.A00 = r2;
        addView(r2, new RelativeLayout.LayoutParams(-1, -1));
        AbstractC3447Lo.A0M(r2, -1728053248);
        r2.setOnClickListener(new ViewOnClickListenerC3478Mt(this));
    }

    public static RelativeLayout.LayoutParams A0B(boolean r3) {
        if (r3 == false) goto L7;
        int r0 = -1;
    L5:
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, r0);
        r1.addRule(12);
        return r1;
    L7:
        r0 = -2;
        goto L5
    }

    private void A0C() {
        if (Build.VERSION.SDK_INT < 21) goto L6;
        TransitionSet r2 = new TransitionSet();
        r2.setOrdering(0);
        r2.addTransition(new ChangeBounds()).addTransition(new Explode());
        AbstractC3447Lo.A0V(this, r2);
        return;
    L6:
        AbstractC3447Lo.A0T(this);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0L() {
        C2W r10 = this.A01.A0A();
        N3 r8 = new N3(this.A02);
        r8.setInfo(EnumC3455Lw.A0L, this.A01.A0H(), this.A01.A0G());
        r8.setOnClickListener(new ViewOnClickListenerC3479Mu(this));
        C2W r9 = this.A01.A0B();
        N3 r7 = new N3(this.A02);
        r7.setInfo(EnumC3455Lw.A0R, this.A01.A0L(), this.A01.A0K());
        r7.setOnClickListener(new ViewOnClickListenerC3480Mv(this));
        N3 r6 = new N3(this.A02);
        r6.setInfo(EnumC3455Lw.A07, this.A01.A0M(), "");
        r6.setOnClickListener(new ViewOnClickListenerC3481Mw(this));
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout r3 = new LinearLayout(getContext());
        r3.setClickable(true);
        r3.setOrientation(1);
        int r2 = A03;
        r3.setPadding(r2 * 2, r2, r2 * 2, r2);
        AbstractC3447Lo.A0M(r3, -1);
        if (r10.A05().isEmpty() == true) goto L6;
        r3.addView(r8, r4);
    L6:
        if (r9.A05().isEmpty() == true) goto L8;
        r3.addView(r7, r4);
    L8:
        r3.addView(r6, r4);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(r3, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0M() {
        AbstractC3447Lo.A0I(this);
        this.A00.removeAllViews();
        AbstractC3447Lo.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0N(C2W r6, C2U r7) {
        if (r7 != C2U.A04) goto L6;
        return;
    L6:
        if (r7 != C2U.A05) goto L26;
        boolean r3 = true;
    L8:
        C3471Mm r1 = new C3471Mm(this.A02, this.A0B);
        if (r3 == false) goto L25;
        String r0 = this.A01.A0F();
    L11:
        C3471Mm r2 = r1.A0I(r0).A0H(this.A01.A0D()).A0F(r6.A04());
        if (r3 == false) goto L24;
        EnumC3455Lw r4 = EnumC3455Lw.A0R;
    L14:
        C3471Mm r5 = r2.A0E(r4);
        if (r3 == false) goto L23;
        int r8 = -552389;
    L17:
        C3471Mm r9 = r5.A0D(r8);
        if (this.A0A == null) goto L22;
        String r10 = this.A0A.A01();
    L20:
        C3472Mn adHiddenView = r9.A0G(r10).A0M();
        AbstractC3447Lo.A0M(adHiddenView, -1);
        AbstractC3447Lo.A0T(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A0B(true));
        return;
    L22:
        r10 = "";
        goto L20
    L23:
        r8 = -13272859;
        goto L17
    L24:
        r4 = EnumC3455Lw.A0L;
        goto L14
    L25:
        r0 = this.A01.A0E();
        goto L11
    L26:
        r3 = false;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0O(C2W r11, C2U r12) {
        if (r12 != C2U.A05) goto L14;
        boolean r1 = true;
    L5:
        C3780Yn r5 = this.A02;
        InterfaceC3475Mq r7 = this.A0B;
        if (r1 == false) goto L13;
        String r8 = this.A01.A0L();
    L8:
        if (r1 == false) goto L12;
        EnumC3455Lw r9 = EnumC3455Lw.A0R;
    L10:
        N6 r4 = new N6(r5, r11, r7, r8, r9);
        r4.setClickable(true);
        AbstractC3447Lo.A0M(r4, -1);
        int r2 = A03;
        r4.setPadding(r2 * 2, r2, r2 * 2, r2);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(r4, A0B(false));
        return;
    L12:
        r9 = EnumC3455Lw.A0L;
        goto L10
    L13:
        r8 = this.A01.A0H();
        goto L8
    L14:
        r1 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final boolean A0P() {
        return false;
    }
}
