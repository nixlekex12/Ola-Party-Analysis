package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.RewardData;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class O1 extends FrameLayout {
    public static String[] A07;
    public MB A00;
    public final AbstractC3883b5 A01;
    public final C3780Yn A02;
    public final MC A03;
    public final O0 A04;
    public final SA A05;
    public final View[] A06;

    static {
        A07 = new String[]{"Lu0oG19N", "JNY", "Ev6F9eDhg42RHlCeRuJfEtiFO07AluFn", "qSbaO4FE34QcNqD1YWxCxyT8wr5s9kWw", "hZddA1hSD7Y", "v9TnLSaOxYneacolptRVdRHaZQ0ab06L", "iyW9tyIIQvF7WQz3LOxNHXxa074IcWbN", "vzh"};
    }

    public O1(OP r8, AbstractC3883b5 r9, SA r10, KP r11, AbstractC3499No r12, MC r13, O0 r14) {
        this(r8, r9, r10, r13, r14, new View[]{r11, r12});
    }

    public O1(OP r9, AbstractC3883b5 r10, SA r11, MC r12, O0 r13, View... r14) {
        this(r9.A05(), r9.A08(), r10, r11, r12, r13, r14);
    }

    public O1(C3780Yn r1, MB r2, AbstractC3883b5 r3, SA r4, MC r5, O0 r6, View... r7) {
        super(r1);
        this.A02 = r1;
        this.A00 = r2;
        this.A01 = r3;
        this.A06 = r7;
        this.A03 = r5;
        this.A05 = r4;
        this.A04 = r6;
        A03();
    }

    public static /* synthetic */ MB A00(O1 r0) {
        return r0.A00;
    }

    public static /* synthetic */ O0 A01(O1 r0) {
        return r0.A04;
    }

    public static /* synthetic */ SA A02(O1 r0) {
        return r0.A05;
    }

    private void A03() {
        RewardData r3 = this.A01.A0J();
        if (r3 != null) goto L7;
        String title = this.A01.A0z().A05();
    L5:
        MQ r2 = new MQ(this.A02, -1, -16777216, title, null, this.A01.A0z().A04(), this.A01.A0z().A03(), AbstractC3456Lx.A01(EnumC3455Lw.A0S));
        r2.A02.setOnClickListener(new ViewOnClickListenerC3509Ny(this));
        r2.A01.setOnClickListener(new ViewOnClickListenerC3510Nz(this));
        addView(r2, new RelativeLayout.LayoutParams(-1, -1));
        return;
    L7:
        title = this.A01.A0z().A06(r3.getCurrency(), r3.getQuantity());
        goto L5
    }

    private void A04() {
        SA r1 = this.A05;
        if (r1 == null) goto L5;
        r1.A0a(QH.A07);
    L5:
        this.A04.AAh();
        if (this.A01.A0x().A0O() == true) goto L9;
        this.A01.A15(this.A03);
        return;
    }

    public static /* synthetic */ void A05(O1 r0) {
        r0.A04();
    }

    public static /* synthetic */ View[] A06(O1 r0) {
        return r0.A06;
    }

    public final void A07(ViewGroup r7) {
        SA r0 = this.A05;
        int r3 = 0;
        if (r0 != null) goto L5;
    L7:
        MB r5 = this.A00;
        String[] r2 = A07;
        String r1 = r2[7];
        String r4 = r2[1];
        if (r1.length() != r4.length()) goto L10;
        A07[0] = "vGH3jzSu";
        if (r5 == null) goto L14;
        AbstractC3447Lo.A0H(r5);
    L14:
        View[] r6 = this.A06;
        int r8 = r6.length;
    L15:
        if (r3 >= r8) goto L17;
        View r9 = r6[r3];
        r9.clearAnimation();
        AbstractC3447Lo.A0N(r9, 4);
        r3 = r3 + 1;
        goto L15
    L17:
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        r7.addView(this, layoutParams);
        this.A04.ACC();
        return;
    L10:
        throw new RuntimeException();
    L5:
        if (r0.A0j() == true) goto L7;
        this.A05.A0f(false, false, 11);
        AbstractC3447Lo.A0N(this.A05, 4);
        goto L7
    }
}
