package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.facebook.ads.AdError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LX implements QN {
    public static String[] A0C;
    public int A00;
    public SA A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final Handler A05;
    public final AbstractC3557Pu A06;
    public final AbstractC3524On A07;
    public final O7 A08;
    public final NQ A09;
    public final MX A0A;
    public final List<InterfaceC3572Qj> A0B;

    static {
        A0C = new String[]{"ua4Z1F3Vn1tdURaP0tTj5Z", "VlqKJtfjGqtNso0qX2A6lmnvOZsZ2xTE", "1pb0xsuTqC4ySw1JjiCpjHk6a0KK", "HW9a8amQa56v9usqS4J3KzzxMBRp7oUY", "lzg290ZQq0ECc78zj7A2Pt", "9JBQniCNh78hbF6UnJo6", "DIRAqcjzgSQz4x9q8OrEXdtc6Zce0V5V", "FPN1H6gS7aT4O5CCkRk249I"};
    }

    public LX(boolean r2) {
        this.A07 = new C31398p(this);
        this.A06 = new C8R(this);
        this.A08 = new C8P(this);
        this.A09 = new C8O(this);
        this.A0A = new C8N(this);
        this.A05 = new Handler();
        this.A0B = new ArrayList();
        this.A00 = AdError.SERVER_ERROR_CODE;
        this.A02 = r2;
    }

    public static /* synthetic */ int A00(LX r0) {
        return r0.A00;
    }

    public static /* synthetic */ Handler A01(LX r0) {
        return r0.A05;
    }

    public static /* synthetic */ SA A02(LX r0) {
        return r0.A01;
    }

    private void A03() {
        this.A05.removeCallbacksAndMessages(null);
        Iterator<InterfaceC3572Qj> r4 = this.A0B.iterator();
    L3:
        boolean r3 = r4.hasNext();
        if (A0C[2].length() != 28) goto L6;
        A0C[1] = "SzC94btdcN1119JNHgRanzsWdfoutew0";
        if (r3 == false) goto L10;
        r4.next().cancel();
        goto L3
    L10:
        return;
    L6:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A04(LX r0) {
        r0.A03();
    }

    public static /* synthetic */ void A05(LX r0, boolean r1, boolean r2) {
        r0.A06(r1, r2);
    }

    private void A06(boolean r6, boolean r7) {
        Iterator<InterfaceC3572Qj> r4 = this.A0B.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        InterfaceC3572Qj r3 = r4.next();
        if (A0C[2].length() != 28) goto L8;
        A0C[1] = "qWrr7wKcnD6M25Nm7U3j0NNRElcnIA4d";
        r3.A3Y(r6, r7);
        goto L4
    L8:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A07(LX r0) {
        return r0.A03;
    }

    public static /* synthetic */ boolean A08(LX r0) {
        return r0.A02;
    }

    public static /* synthetic */ boolean A09(LX r0) {
        return r0.A04;
    }

    public static /* synthetic */ boolean A0A(LX r0, EnumC3571Qi r1) {
        return r0.A0D(r1);
    }

    public static /* synthetic */ boolean A0B(LX r0, boolean r1) {
        r0.A03 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0C(LX r0, boolean r1) {
        r0.A04 = r1;
        return r1;
    }

    private boolean A0D(EnumC3571Qi r3) {
        Iterator<InterfaceC3572Qj> r1 = this.A0B.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        if (r1.next().A82() == r3) goto L4;
        return false;
    L9:
        return true;
    }

    public final void A0E() {
        this.A0B.clear();
    }

    public final void A0F() {
        if (this.A02 == false) goto L6;
        this.A05.removeCallbacksAndMessages(null);
        this.A02 = false;
        return;
    }

    public final void A0G() {
        this.A04 = true;
        this.A03 = true;
        A06(false, false);
    }

    public final void A0H(int r1) {
        this.A00 = r1;
    }

    public final void A0I(InterfaceC3572Qj r2) {
        this.A0B.add(r2);
    }

    public final boolean A0J() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void A9R(SA r5) {
        this.A01 = r5;
        r5.getEventBus().A03(new AbstractC31428s[]{this.A07, this.A0A, this.A08, this.A09, this.A06});
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void AGl(SA r5) {
        A03();
        r5.getEventBus().A04(new AbstractC31428s[]{this.A06, this.A0A, this.A08, this.A09, this.A07});
        this.A01 = null;
    }
}
