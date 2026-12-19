package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4v, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4v {
    public static String[] A02;
    public SparseArray<C30524u> A00;
    public int A01;

    static {
        A02 = new String[]{"hO0SXlIn7n5HXEBLx", "jESNVpuYnHPlnh4DZ", "CDLwN7DwmtArlNd144q1QIOvLDqs4yZF", "JntNhgZ58kYFXbwiJ6hzeVdvPNGn00kF", "yTsWpbzmHeCmcQEDkb0QkT5J3TV6CkfD", "Lh9pded4Clz2", "gnDNjs3GBImfOnnM5uEQWokXBd1c", "C4tnEN178k9sL9bIxtVolUttiI5dEdE5"};
    }

    public C4v() {
        this.A00 = new SparseArray();
        this.A01 = 0;
    }

    private final long A00(long r8, long r10) {
        if (r8 != 0) goto L5;
        return r10;
    L5:
        long r9 = r8 / 4;
        String[] r2 = A02;
        String r1 = r2[3];
        String r3 = r2[7];
        if (r1.charAt(9) != r3.charAt(9)) goto L8;
        A02[4] = "GTVZcsVJP0WVKaHbsMtSVk9gu6Gyk4Ss";
        return (r9 * 3) + (r10 / 4);
    L8:
        throw new RuntimeException();
    }

    private C30524u A01(int r3) {
        C30524u r1 = this.A00.get(r3);
        if (r1 != null) goto L6;
        C30524u r2 = new C30524u();
        this.A00.put(r3, r2);
        return r2;
    L6:
        return r1;
    }

    private final void A02() {
        int r1 = 0;
    L3:
        int i = this.A00.size();
        if (r1 >= i) goto L6;
        this.A00.valueAt(r1).A03.clear();
        r1 = r1 + 1;
        goto L3
    }

    public final AnonymousClass56 A03(int r5) {
        C30524u r1 = this.A00.get(r5);
        if (r1 != null) goto L5;
        return null;
    L5:
        if (r1.A03.isEmpty() == true) goto L14;
        ArrayList<AnonymousClass56> r3 = r1.A03;
        if (A02[4].charAt(1) != 'T') goto L9;
        A02[6] = "6zOEmNGiTAHU1v9SGa3";
        return r3.remove(r3.size() - 1);
    L9:
        throw new RuntimeException();
    L14:
        return null;
    }

    public final void A04() {
        this.A01--;
    }

    public final void A05(int r4, long r5) {
        C30524u r2 = A01(r4);
        r2.A01 = A00(r2.A01, r5);
    }

    public final void A06(int r4, long r5) {
        C30524u r2 = A01(r4);
        r2.A02 = A00(r2.A02, r5);
    }

    public final void A07(AbstractC30344c r2) {
        this.A01++;
    }

    public final void A08(AbstractC30344c r2, AbstractC30344c r3, boolean r4) {
        if (r2 == null) goto L4;
        A04();
    L4:
        if (r4 == false) goto L6;
    L8:
        if (r3 == null) goto L11;
        A07(r3);
        return;
    L11:
        return;
    L6:
        if (this.A01 != 0) goto L8;
        A02();
        goto L8
    }

    public final void A09(AnonymousClass56 r5) {
        int r1 = r5.A0H();
        ArrayList<AnonymousClass56> r3 = A01(r1).A03;
        int r2 = this.A00.get(r1).A00;
        int viewType = r3.size();
        if (r2 > viewType) goto L5;
        return;
    L5:
        r5.A0Q();
        String[] r4 = A02;
        String r6 = r4[3];
        String r7 = r4[7];
        int r8 = r6.charAt(9);
        int viewType2 = r7.charAt(9);
        if (r8 != viewType2) goto L8;
        String[] r9 = A02;
        r9[1] = "TnDeXYrDbfmyODeGX";
        r9[5] = "ziritv0xfrad";
        r3.add(r5);
        return;
    L8:
        throw new RuntimeException();
    }

    public final boolean A0A(int r6, long r7, long r9) {
        long r3 = A01(r6).A01;
        if (r3 != 0) goto L5;
    L6:
        return true;
    L5:
        if ((r7 + r3) < r9) goto L6;
        return false;
    }

    public final boolean A0B(int r6, long r7, long r9) {
        long r3 = A01(r6).A02;
        if (r3 != 0) goto L5;
    L6:
        return true;
    L5:
        if ((r7 + r3) < r9) goto L6;
        return false;
    }
}
