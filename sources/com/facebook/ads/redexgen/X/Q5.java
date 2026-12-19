package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Q5 {
    public static String[] A07;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public ViewOnClickListenerC3652Tl A00;
    public final C1C A01;
    public final C1N A02;
    public final C1R A03;
    public final C29551a A04;
    public final C3780Yn A05;
    public final JA A06;

    static {
        A07 = new String[]{"67PC1vS7qkP", "IjFo3BG6VwtzNtFBLMxB3hm7uxcMitzp", "CicRHWg02u8tYTVNboa", "Lc1HqPOOGgkkm0o4iF185HVfJQb2Oy4J", "rfUiy7qGv2cTTJD", "veTQu7RBhk0w6DuY7Y8JViB1PkIKs", "nFnk8VxBkehLa6QhTm5QccOE2IAl", "l0nPd7gOfqjUiTZVoVDHfvPfOU4VPF8e"};
        A0A = (int) (LD.A02 * 4.0f);
        A08 = (int) (LD.A02 * 72.0f);
        A09 = (int) (LD.A02 * 8.0f);
    }

    public Q5(C3780Yn r3, J2 r4, AbstractC3883b5 r5) {
        this.A05 = r3;
        this.A06 = new JA(r5.A12(), r4);
        this.A01 = r5.A0w();
        this.A02 = r5.A0x().A0E();
        this.A04 = r5.A10();
        this.A03 = r5.A0x().A0G();
    }

    private View A00(ViewOnClickListenerC3652Tl r13) {
        O9 r6 = new O9(this.A05, this.A01.A01(), true, false, false);
        r6.A03(this.A02.A06(), this.A02.A01(), null, false, true);
        r6.setAlignment(17);
        O3 r4 = new O3(this.A05);
        AbstractC3447Lo.A0M(r4, 0);
        r4.setRadius(50);
        new AsyncTaskC3657Tq(r4, this.A05).A04().A07(this.A04.A01());
        LinearLayout r2 = new LinearLayout(this.A05);
        r2.setOrientation(1);
        r2.setGravity(17);
        int r1 = A08;
        r2.addView(r4, new LinearLayout.LayoutParams(r1, r1));
        LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(-2, -2);
        int r0 = A09;
        imageParams.setMargins(0, r0, 0, r0);
        r2.addView(r6, imageParams);
        if (r13 == null) goto L7;
        AbstractC3447Lo.A0J(r13);
        r2.addView(r13, imageParams);
        if (TextUtils.isEmpty(r13.getText()) == false) goto L7;
        AbstractC3447Lo.A0H(r13);
    L7:
        return r2;
    }

    private C3263Eb A01() {
        C3263Eb r5 = new C3263Eb(this.A05);
        r5.setLayoutManager(new C3806Zo(this.A05, 0, false));
        r5.setAdapter(new SM(this.A05, this.A03.A01(), A0A, this.A00));
        return r5;
    }

    private final Q4 A02() {
        if (this.A03.A01().isEmpty() == false) goto L5;
        Q4 r3 = Q4.A03;
        String[] r2 = A07;
        String r1 = r2[3];
        String r4 = r2[7];
        if (r1.charAt(8) == r4.charAt(8)) goto L11;
        A07[4] = "qwlEjiYhEcV8j1J";
        return r3;
    L11:
        throw new RuntimeException();
    L5:
        return Q4.A04;
    }

    public final Pair<Q4, View> A03(ViewOnClickListenerC3652Tl r6) {
        this.A00 = r6;
        Q4 r3 = A02();
        switch(Q3.A00[r3.ordinal()]) {
            case 1: goto L8;
            default: goto L4;
        };
    L4:
        ViewOnClickListenerC3652Tl r4 = this.A00;
        if (A07[4].length() != 15) goto L7;
        String[] r2 = A07;
        r2[3] = "Oe6IO8Uak3tx5GvHWoKp5mKUb4E2rtDt";
        r2[7] = "t7tx5cDm578ghKblxCWBuUm65hKnqcQl";
        View r0 = A00(r4);
    L10:
        JC.A04(r0, this.A06, J9.A0S);
        return new Pair(r3, r0);
    L7:
        throw new RuntimeException();
    L8:
        r0 = A01();
        goto L10
    }
}
