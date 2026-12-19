package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4C {
    public static byte[] A03;
    public static String[] A04;
    public final C4A A00;
    public final C4B A01;
    public final List<View> A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 78);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        if (A04[5].charAt(2) != 'B') goto L5;
        A04[1] = "YzFnrN17WwgSKMGcQI3u7PJ5Pdf81qGi";
        A03 = new byte[]{-81, -93, -21, -20, -25, -25, -24, -15, -93, -17, -20, -10, -9, -67, -23, -25, -18, -34, -29, -36, -107, -23, -28, -107, -22, -29, -35, -34, -39, -38, -107, -42, -107, -21, -34, -38, -20, -107, -23, -35, -42, -23, -107, -20, -42, -24, -107, -29, -28, -23, -107, -35, -34, -39, -39, -38, -29, -35, -48, -52, -34, -121, -48, -38, -121, -43, -42, -37, -121, -56, -121, -54, -49, -48, -45, -53, -109, -121, -54, -56, -43, -43, -42, -37, -121, -49, -48, -53, -52, -121};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"QoGKHhEqLDc7cPbroRD", "LQzzwNJ4o6QHlfYkxXGOUA5ejYw8qpDj", "6ipC3ASGLl4rMOedI", "OPBJh0aCf", "l4bQelOwEyQeTpTSi", "DWBJmVB67PV4ItRyT2e9caL16z1NK91I", "0G1mJvoVA", "nRnK55wdJbrp31Rh0MWe0TNMbF4aeg8Y"};
        A02();
    }

    public C4C(C4B r2) {
        this.A01 = r2;
        this.A00 = new C4A();
        this.A02 = new ArrayList();
    }

    private int A00(int r5) {
        if (r5 >= 0) goto L5;
        return -1;
    L5:
        int offset = this.A01.A6N();
        int limit = r5;
    L6:
        if (limit >= offset) goto L14;
        int r0 = r5 - (limit - this.A00.A03(limit));
        if (r0 == 0) goto L10;
        limit = limit + r0;
    L10:
        if (this.A00.A08(limit) == false) goto L13;
        limit = limit + 1;
        goto L10
    L13:
        return limit;
    L14:
        return -1;
    }

    private void A03(View r2) {
        this.A02.add(r2);
        this.A01.ABQ(r2);
    }

    private boolean A04(View r2) {
        if (this.A02.remove(r2) == false) goto L6;
        this.A01.ABx(r2);
        return true;
    L6:
        return false;
    }

    public final int A05() {
        return this.A01.A6N() - this.A02.size();
    }

    public final int A06() {
        return this.A01.A6N();
    }

    public final int A07(View r4) {
        int r2 = this.A01.A8n(r4);
        if (r2 != (-1)) goto L6;
        return -1;
    L6:
        if (this.A00.A08(r2) == false) goto L8;
        return -1;
    L8:
        int index = this.A00.A03(r2);
        return r2 - index;
    }

    public final View A08(int r6) {
        int r4 = this.A02.size();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L12;
        View view = this.A02.get(r3);
        AnonymousClass56 r1 = this.A01.A6Q(view);
        int count = r1.A0I();
        if (count != r6) goto L11;
        if (r1.A0Z() == true) goto L11;
        if (r1.A0a() == true) goto L11;
        return view;
    L11:
        r3 = r3 + 1;
        goto L3
    L12:
        return null;
    }

    public final View A09(int r3) {
        int r1 = A00(r3);
        return this.A01.A6M(r1);
    }

    public final View A0A(int r2) {
        return this.A01.A6M(r2);
    }

    public final void A0B() {
        this.A00.A04();
        int r2 = this.A02.size() - 1;
    L3:
        if (r2 < 0) goto L5;
        this.A01.ABx(this.A02.get(r2));
        this.A02.remove(r2);
        r2 = r2 - 1;
        goto L3
    L5:
        this.A01.AF6();
    }

    public final void A0C(int r3) {
        int r1 = A00(r3);
        this.A00.A09(r1);
        this.A01.A57(r1);
    }

    public final void A0D(int r4) {
        int r2 = A00(r4);
        View view = this.A01.A6M(r2);
        if (view != null) goto L6;
        return;
    L6:
        if (this.A00.A09(r2) == false) goto L8;
        A04(view);
    L8:
        this.A01.AFA(r2);
        if (A04[4].length() == 16) goto L13;
        A04[7] = "KJlsfCUfVwwQNNRDjM0AzdkkAy1m1QjD";
        return;
    L13:
        throw new RuntimeException();
    }

    public final void A0E(View r5) {
        int r1 = this.A01.A8n(r5);
        if (r1 < 0) goto L7;
        this.A00.A06(r1);
        A03(r5);
        return;
    L7:
        throw new IllegalArgumentException(A01(57, 33, 25) + r5);
    }

    public final void A0F(View r3) {
        int r1 = this.A01.A8n(r3);
        if (r1 >= 0) goto L6;
        return;
    L6:
        if (this.A00.A09(r1) == false) goto L8;
        A04(r3);
    L8:
        this.A01.AFA(r1);
    }

    public final void A0G(View r5) {
        int r1 = this.A01.A8n(r5);
        if (r1 < 0) goto L11;
        if (this.A00.A08(r1) == false) goto L9;
        this.A00.A05(r1);
        A04(r5);
        return;
    L9:
        throw new RuntimeException(A01(14, 43, 39) + r5);
    L11:
        throw new IllegalArgumentException(A01(57, 33, 25) + r5);
    }

    public final void A0H(View r6, int r7, ViewGroup.LayoutParams r8, boolean r9) {
        if (r7 >= 0) goto L8;
        int r4 = this.A01.A6N();
    L4:
        C4A r3 = this.A00;
        if (A04[5].charAt(2) != 'B') goto L7;
        A04[1] = "KHr0McsaN13zWmBdzhmfm62h5mt8zSB0";
        r3.A07(r4, r9);
        if (r9 == false) goto L12;
        A03(r6);
    L12:
        this.A01.A3e(r6, r4, r8);
        return;
    L7:
        throw new RuntimeException();
    L8:
        r4 = A00(r7);
        goto L4
    }

    public final void A0I(View r3, int r4, boolean r5) {
        if (r4 >= 0) goto L9;
        int r1 = this.A01.A6N();
    L4:
        this.A00.A07(r1, r5);
        if (r5 == false) goto L7;
        A03(r3);
    L7:
        this.A01.addView(r3, r1);
        return;
    L9:
        r1 = A00(r4);
        goto L4
    }

    public final void A0J(View r2, boolean r3) {
        A0I(r2, -1, r3);
    }

    public final boolean A0K(View r2) {
        return this.A02.contains(r2);
    }

    public final boolean A0L(View r5) {
        int r1 = this.A01.A8n(r5);
        if (r1 != (-1)) goto L11;
        A04(r5);
        if (A04[5].charAt(2) != 'B') goto L7;
        A04[0] = "HipCYWSrBpzIS13Odtj";
        return true;
    L7:
        throw new RuntimeException();
    L11:
        if (this.A00.A08(r1) == false) goto L14;
        this.A00.A09(r1);
        A04(r5);
        this.A01.AFA(r1);
        return true;
    L14:
        return false;
    }

    public final String toString() {
        return this.A00.toString() + A01(0, 14, 53) + this.A02.size();
    }
}
