package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.AnonymousClass56;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC30344c<VH extends AnonymousClass56> {
    public static byte[] A02;
    public static String[] A03;
    public boolean A00;
    public final C30354d A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A03[2].charAt(21) != '7') goto L6;
        String[] r2 = A03;
        r2[1] = "WHsKZN6zyncpMK6d";
        r2[4] = "wlW4";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 32);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A02 = new byte[]{-48, -44, -98, -63, -16, -29, -33, -14, -29, -44, -25, -29, -11, -54, -50, -104, -57, -26, -70, -31, -26, -36, -50, -31, -35, -17};
    }

    public abstract VH A0C(ViewGroup r1, int r2);

    public abstract void A0D(VH r1, int r2);

    public abstract int A0E();

    static {
        A03 = new String[]{"W324oDAhe3QD27ZyNAxx1dE4409WhTwA", "Ikg10MzvREcGgl38", "tAS262iMJzRr57vvpxPoG7SYxewns3xN", "rCt", "3uu7", "cbDGC8uMMSmc1mSYy17nilWnTwttZfvA", "2T", "U5f6pdP97"};
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public AbstractC30344c() {
        this.A01 = new C30354d();
        this.A00 = false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    private final void A02(VH holder, int r2, List<Object> payloads) {
        A0D(holder, r2);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final int A03(int r2) {
        return 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final long A04(int r3) {
        return -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final VH A05(ViewGroup r4, int r5) {
        AbstractC29972q.A01(A00(0, 13, 94));
        VH r0 = (VH) A0C(r4, r5);
        r0.A00 = r5;
        AbstractC29972q.A00();
        return r0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final void A06() {
        this.A01.A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final void A07(AbstractC30364e r2) {
        this.A01.registerObserver(r2);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final void A08(AbstractC30364e r2) {
        this.A01.unregisterObserver(r2);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final void A09(VH r6, int r7) {
        r6.A03 = r7;
        if (A0A() == false) goto L7;
        long r2 = A04(r7);
        String[] r4 = A03;
        String r1 = r4[7];
        String r0 = r4[6];
        if (r1.length() == r0.length()) goto L13;
        String[] r5 = A03;
        r5[7] = "OgtetI94x";
        r5[6] = "QU";
        r6.A05 = r2;
    L13:
        throw new RuntimeException();
    L7:
        r6.A0U(1, 519);
        AbstractC29972q.A01(A00(13, 13, 88));
        A02(r6, r7, r6.A0L());
        r6.A0N();
        ViewGroup.LayoutParams r3 = r6.A0H.getLayoutParams();
        if ((r3 instanceof C30474p) == false) goto L10;
        ((C30474p) r3).A01 = true;
    L10:
        AbstractC29972q.A00();
        String[] r8 = A03;
        String r9 = r8[5];
        String r10 = r8[0];
        if (r9.charAt(31) != r10.charAt(31)) goto L13;
        String[] r11 = A03;
        r11[7] = "GQKIQ0ZEK";
        r11[6] = "Zf";
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final boolean A0A() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4c != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.56> */
    public final boolean A0B(VH holder) {
        return false;
    }
}
