package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NW extends RelativeLayout {
    public static MC A05;
    public static byte[] A06;
    public static String[] A07;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public ZY A00;
    public C3780Yn A01;
    public AnonymousClass38 A02;
    public C3666Tz A03;
    public O2 A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A07[6].length() == 9) goto L11;
        String[] r2 = A07;
        r2[2] = "hwjeWCnyrgrPOyFOaJyYR4Ki88uO9bQs";
        r2[0] = "4m7NTkn57B9pIqsgccGzW0RoTzQfESBy";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 119);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A06 = new byte[]{-25, 5, 22, 19, 25, 23, 9, 16, -60, -14, 5, 24, 13, 26, 9, -60, 26, 13, 9, 27, -60, 5, 8, 9, 20, 24, 9, 22, -60, 13, 23, 18, -53, 24, -60, 7, 22, 9, 5, 24, 9, 8, -60, 20, 22, 19, 20, 9, 22, 16, 29, -5, -7, 2, -7, 6, -3, -9};
    }

    static {
        A07 = new String[]{"CT308ms2RTF49ixw7iITcI5DvAIGWMXZ", "UVauKq3DlAHpB1vMyeeSD4Us6AaVXCYd", "G3Ivv2DNtSsvdOlvNnw6jHI40eb4uyYL", "qur6nZLrhU9XJET37yOODnXWYcrj37IJ", "OCLfHPrXkMpm02uq88EYR3Uw1JpI2kE3", "KopKmjllEHptdGx3", "mL4xXMXopKoNgp", "1VwEGJcTQNgN7iTbFc9O"};
        A02();
        int r0 = (int) (LD.A02 * 8.0f);
        A09 = r0;
        A08 = r0 * 10;
        A0A = (int) (LD.A02 * 15.0f);
        A05 = new C3665Ty();
    }

    public NW(C3780Yn r3) {
        super(r3);
        this.A01 = r3;
        AnonymousClass38 r0 = new AnonymousClass38(r3);
        this.A02 = r0;
        AbstractC3447Lo.A0K(r0);
        C3264Ec r1 = new C3264Ec();
        this.A00 = r1;
        r1.A0G(this.A02);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        r2.addRule(13);
        addView(this.A02, r2);
    }

    private ArrayList<C3552Pp> A01(AbstractC3883b5 r7) {
        if (r7 == null) goto L4;
        List<C1G> r5 = r7.A14();
        ArrayList<C3552Pp> r4 = new ArrayList(r5.size());
        int r3 = 0;
    L7:
        if (r3 >= r5.size()) goto L9;
        C1G r2 = r5.get(r3);
        r4.add(new C3552Pp(r3, r5.size(), r2));
        r3 = r3 + 1;
        goto L7
    L9:
        return r4;
    L4:
        return new ArrayList();
    }

    public static /* synthetic */ void A03(NW r0, int r1) {
        r0.setUpLayoutForCardAtIndex(r1);
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(V2 r12, int r13) {
        ArrayList<C3552Pp> r3 = A01(r12.A0z());
        this.A02.setCardsInfo(r3);
        C3666Tz r1 = new C3666Tz(this.A01, r3, r12.A0z(), this.A01.A01().A09(), r12, A05, r12.A0z().A12(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A03 = r1;
        this.A02.setAdapter(r1);
        int r14 = r13 - A08;
        this.A03.A0F(r14, 16, 0);
        this.A03.A06();
        setupDotsLayout(r12, r3);
    }

    public final void A06(RE r7) {
        C3666Tz r0 = this.A03;
        if (r0 == null) goto L7;
        r0.A0G(r7);
    L5:
        this.A02.A1y(r7);
        return;
    L7:
        AnonymousClass89 r5 = this.A01.A07();
        int r4 = C8A.A1v;
        C8B r3 = new C8B(A00(0, 51, 45));
        r5.A9a(A00(51, 7, 29), r4, r3);
        goto L5
    }

    public static MC getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        if (r5 == false) goto L6;
        C3666Tz r3 = this.A03;
        if (r3 == null) goto L6;
        r3.A0F((r8 - r6) - A08, 16, 0);
    L6:
        super.onLayout(r5, r6, r7, r8, r9);
    }

    private void setUpLayoutForCardAtIndex(int r2) {
        O2 r0 = this.A04;
        if (r0 == null) goto L6;
        r0.A00(r2);
        return;
    }

    private void setupDotsLayout(V2 r5, ArrayList<C3552Pp> r6) {
        this.A02.getCarouselCardBehaviorHelper().A0Y(new C3664Tx(this));
        O2 r0 = new O2(this.A01, r5.A0z().A0w().A01(), r6.size());
        this.A04 = r0;
        AbstractC3447Lo.A0K(r0);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(3, this.A02.getId());
        r2.setMargins(0, A0A, 0, 0);
        addView(this.A04, r2);
    }
}
