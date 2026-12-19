package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.ads.internal.util.common.Stateful<android.os.Bundle>] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3831aF {
    public static byte[] A03;
    public final C2R A00;
    public final QK A01;
    public final List<C3830aE> A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 49);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{126, 121, 108, 121, 100, 126, 121, 100, 110, 126, 106, 123, 109, 106, 109};
    }

    public C3831aF(List<C2P> r7, Bundle r8, QK r9) {
        this.A02 = new ArrayList(r7.size());
        this.A01 = r9;
        ArrayList r5 = r8.getParcelableArrayList(A00(10, 5, 15));
        int r4 = 0;
    L4:
        if (r4 >= r7.size()) goto L6;
        this.A02.add(new C3830aE(r7.get(r4), (Bundle) r5.get(r4)));
        r4 = r4 + 1;
        goto L4
    L6:
        this.A00 = (C2R) LR.A00(r8.getByteArray(A00(0, 10, 28)));
    }

    public C3831aF(List<C2P> r5, QK r6) {
        this.A02 = new ArrayList(r5.size());
        this.A01 = r6;
        Iterator<C2P> r3 = r5.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        C2P r2 = r3.next();
        this.A02.add(new C3830aE(r2));
        goto L4
    L6:
        this.A00 = new C2R();
    }

    public final Bundle A02() {
        Bundle r4 = new Bundle();
        byte[] r3 = LR.A01(this.A00);
        r4.putByteArray(A00(0, 10, 28), r3);
        ArrayList<? extends Parcelable> r5 = new ArrayList(this.A02.size());
        Iterator<C3830aE> r1 = this.A02.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Bundle bundle = r1.next().A05();
        r5.add(bundle);
        goto L4
    L6:
        r4.putParcelableArrayList(A00(10, 5, 15), r5);
        return r4;
    }

    public final C2R A03() {
        return this.A00;
    }

    public final void A04() {
        this.A00.A03();
        Iterator<C3830aE> r1 = this.A02.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().A06();
        goto L4
    }

    public final void A05() {
        this.A00.A02();
    }

    public final void A06(double r5, double r7) {
        if (r7 < 0.0d) goto L5;
        this.A00.A05(r5, r7);
    L5:
        double r1 = this.A01.A8K();
        this.A00.A04(r5, r1);
        Iterator<C3830aE> r3 = this.A02.iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        r3.next().A07(r5, r1);
        goto L7
    }
}
