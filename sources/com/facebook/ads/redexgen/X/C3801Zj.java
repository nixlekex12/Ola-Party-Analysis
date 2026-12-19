package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3801Zj implements C4B {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3263Eb A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 37);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-39, -9, 2, 2, -5, -6, -74, -9, 10, 10, -9, -7, -2, -74, 5, 4, -74, -9, -74, -7, -2, -1, 2, -6, -74, 13, -2, -1, -7, -2, -74, -1, 9, -74, 4, 5, 10, -74, -6, -5, 10, -9, -7, -2, -5, -6, -48, -74, -75, -77, -66, -66, -73, -74, 114, -74, -73, -58, -77, -75, -70, 114, -63, -64, 114, -77, -64, 114, -77, -66, -60, -73, -77, -74, -53, 114, -74, -73, -58, -77, -75, -70, -73, -74, 114, -75, -70, -69, -66, -74, 114};
    }

    static {
        A02 = new String[]{"m0v39bkLL0n2S0xNgN89hz2dGOcTpwho", "Je1TSnUfgjz87J45b10M9zAxXIUpZahJ", "5NPz60Ycb2xlrnlJbjQuqitLPDDjbzHA", "GN4TkK3T6zCNiBjoupvxTPY", "uEyRXI1LEgEguUOEBvXDLSZ", "uM6injuc1j2LJ4wHPsuMaMxVec9yzmkB", "WB5Y9xOLXhFok7BjZ8qu5ygjzkxXvdjS", "QTx8NC78KyDJtqbkFzNokRxLjqTFyIiz"};
        A01();
    }

    public C3801Zj(C3263Eb r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final void A3e(View r6, int r7, ViewGroup.LayoutParams r8) {
        AnonymousClass56 r4 = C3263Eb.A0F(r6);
        if (r4 != null) goto L5;
    L9:
        C3263Eb.A0w(this.A00, r6, r7, r8);
        return;
    L5:
        if (r4.A0c() == false) goto L7;
    L8:
        r4.A0P();
        goto L9
    L7:
        if (r4.A0f() == true) goto L8;
        throw new IllegalArgumentException(A00(0, 48, 113) + r4 + this.A00.A1H());
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final void A57(int r6) {
        View view = A6M(r6);
        if (view == null) goto L11;
        AnonymousClass56 r4 = C3263Eb.A0F(view);
        if (r4 == null) goto L11;
        if (r4.A0c() == true) goto L9;
    L10:
        r4.A0T(256);
        goto L11
    L9:
        if (r4.A0f() == true) goto L10;
        throw new IllegalArgumentException(A00(48, 43, 45) + r4 + this.A00.A1H());
    L11:
        C3263Eb.A0u(this.A00, r6);
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final View A6M(int r2) {
        return this.A00.getChildAt(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final int A6N() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final AnonymousClass56 A6Q(View r2) {
        return C3263Eb.A0F(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final int A8n(View r2) {
        return this.A00.indexOfChild(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final void ABQ(View r3) {
        AnonymousClass56 r1 = C3263Eb.A0F(r3);
        if (r1 == null) goto L6;
        AnonymousClass56.A05(r1, this.A00);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final void ABx(View r3) {
        AnonymousClass56 r1 = C3263Eb.A0F(r3);
        if (r1 == null) goto L6;
        AnonymousClass56.A06(r1, this.A00);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final void AF6() {
        int r3 = A6N();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L5;
        View r1 = A6M(r2);
        this.A00.A1e(r1);
        r1.clearAnimation();
        r2 = r2 + 1;
        goto L3
    L5:
        this.A00.removeAllViews();
        String[] r4 = A02;
        String r5 = r4[3];
        String r0 = r4[4];
        int r6 = r5.length();
        int count = r0.length();
        if (r6 != count) goto L8;
        A02[2] = "YVtNrV2twtC96zFGqk3M5li58NeZhLji";
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final void AFA(int r5) {
        View r1 = this.A00.getChildAt(r5);
        if (r1 == null) goto L5;
        this.A00.A1e(r1);
        r1.clearAnimation();
    L5:
        C3263Eb r3 = this.A00;
        if (A02[2].charAt(25) == 'R') goto L10;
        A02[2] = "BurwQQkBxJzMJJK1acCycPqXpvrCcXzS";
        r3.removeViewAt(r5);
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C4B
    public final void addView(View r2, int r3) {
        this.A00.addView(r2, r3);
        this.A00.A1d(r2);
    }
}
