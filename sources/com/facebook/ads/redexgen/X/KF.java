package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KF implements InterfaceC3572Qj {
    public static String[] A05;
    public ViewPropertyAnimator A00;
    public EnumC3571Qi A01;
    public final int A02;
    public final View A03;
    public final boolean A04;

    static {
        A05 = new String[]{"hBpWhHnhmL5X5T638nUqTTajkmWXq0Jo", "NpDFSQumXtRd9HWL09JYgYkJkV27cWXf", "AxBlHN1IgfTmgBmsQuewVQ8cZkGbRxm7", "auJ8KOWij5XUc2OVh7MwLzJgAA213fGo", "l76sAXRLIUx67IYksgmFi2YoLkAbbgnJ", "1g5g87wiu8KgxwL4MK6lukjj0pQl5xRt", "P6OmLQzTnVk1JPGEjhdY9fnbkCpMcnWe", "QfRSCgXdOTNJYzcBVbNAL0t7GjPIPusf"};
    }

    public KF(View r2, int r3, boolean r4) {
        this.A01 = EnumC3571Qi.A05;
        this.A02 = r3;
        this.A03 = r2;
        this.A04 = r4;
    }

    public static /* synthetic */ View A00(KF r0) {
        return r0.A03;
    }

    public static /* synthetic */ ViewPropertyAnimator A01(KF r0) {
        return r0.A00;
    }

    public static /* synthetic */ ViewPropertyAnimator A02(KF r0, ViewPropertyAnimator r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ EnumC3571Qi A03(KF r0, EnumC3571Qi r1) {
        r0.A01 = r1;
        return r1;
    }

    private void A04(boolean r5) {
        this.A01 = EnumC3571Qi.A04;
        if (this.A04 == false) goto L5;
        AbstractC3447Lo.A0L(this.A03);
    L5:
        String[] r2 = A05;
        if (r2[4].charAt(27) != r2[2].charAt(27)) goto L8;
        A05[0] = "iTCONHrR5nymrEIlx0VHUpGctJrwflIU";
        if (r5 == false) goto L13;
        this.A00 = this.A03.animate().alpha(1.0f).setDuration(this.A02).setListener(new C3576Qn(this));
        return;
    L13:
        this.A03.setAlpha(1.0f);
        this.A01 = EnumC3571Qi.A03;
        return;
    L8:
        throw new RuntimeException();
    }

    private void A05(boolean r6) {
        this.A01 = EnumC3571Qi.A06;
        if (r6 == false) goto L6;
        this.A00 = this.A03.animate().alpha(0.0f).setDuration(this.A02).setListener(new C3577Qo(this));
        return;
    L6:
        View r3 = this.A03;
        if (A05[3].charAt(11) != 'U') goto L9;
        A05[1] = "Va1KnH22vapH99C3A8HUoUYkLtllReKa";
        r3.setAlpha(0.0f);
        this.A01 = EnumC3571Qi.A05;
        return;
    L9:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A06(KF r0) {
        return r0.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void A3Y(boolean r1, boolean r2) {
        if (r2 == false) goto L5;
        A05(r1);
        return;
    L5:
        A04(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final EnumC3571Qi A82() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void cancel() {
        this.A03.clearAnimation();
        ViewPropertyAnimator r0 = this.A00;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }
}
