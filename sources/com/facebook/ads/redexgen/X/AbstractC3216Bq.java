package com.facebook.ads.redexgen.X;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3216Bq implements WL {
    public static String[] A06;
    public long A00;
    public long A01;
    public C30484q A02;
    public final ArrayDeque<C30484q> A03;
    public final ArrayDeque<AbstractC3217Br> A04;
    public final PriorityQueue<C30484q> A05;

    public abstract WI A0N();

    public abstract void A0P(C5 r1);

    public abstract boolean A0R();

    static {
        A06 = new String[]{"KcRMvDVLZNgc0ooVkhN4ahdKcengok4t", "7pRgSHJJ", "GNHbGuKbKosn0JAz4xkib8iBcGb5WNz5", "hJNyShuwv1tZ2cTKHVoLW9isLSOVhBhj", "H7WHQ", "6cZmXLfi2DPGYj7ZmxIdQ5A", "b2Hmg2LD", "cSsJl4a3bVOvbO76ENMD9MAL1lcw3B"};
    }

    public AbstractC3216Bq() {
        this.A03 = new ArrayDeque();
        int r2 = 0;
    L4:
        if (r2 >= 10) goto L6;
        this.A03.add(new C30484q(null));
        r2 = r2 + 1;
        goto L4
    L6:
        this.A04 = new ArrayDeque();
        int r3 = 0;
    L8:
        if (r3 >= 2) goto L10;
        this.A04.add(new C30454n(this, null));
        r3 = r3 + 1;
        goto L8
    L10:
        this.A05 = new PriorityQueue();
    }

    private void A0K(C30484q r2) {
        r2.A07();
        this.A03.add(r2);
    }

    public C5 A0L() throws C3301Fp {
        if (this.A02 != null) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        boolean r3 = this.A03.isEmpty();
        if (A06[4].length() != 5) goto L8;
        A06[4] = "MSCQz";
        if (r3 == false) goto L14;
        return null;
    L14:
        C30484q r1 = this.A03.pollFirst();
        this.A02 = r1;
        return r1;
    L8:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    public AbstractC3217Br A0M() throws C3301Fp {
        if (this.A04.isEmpty() == false) goto L6;
        return null;
    L6:
        if (this.A05.isEmpty() == true) goto L24;
        if (this.A05.peek().A00 > this.A00) goto L24;
        C30484q r1 = this.A05.poll();
        if (r1.A04() == true) goto L11;
        A0P(r1);
        if (A0R() == false) goto L21;
        WI r6 = A0N();
        if (r1.A03() == true) goto L21;
        AbstractC3217Br r3 = this.A04.pollFirst();
        r3.A09(r1.A00, r6, Long.MAX_VALUE);
        A0K(r1);
        return r3;
    L21:
        A0K(r1);
        goto L6
    L11:
        AbstractC3217Br r4 = this.A04.pollFirst();
        r4.A00(4);
        A0K(r1);
        String[] r2 = A06;
        String r5 = r2[1];
        String r0 = r2[6];
        if (r5.length() != r0.length()) goto L14;
        String[] r7 = A06;
        r7[2] = "Z7l20gfPvvtRCAhrDUNIN8ivECfXDju3";
        r7[3] = "MHWMj6Fd4O5yELPFkyyjrniha9DdnabU";
        return r4;
    L14:
        throw new RuntimeException();
    L24:
        return null;
    }

    public void A0O(C5 r6) throws C3301Fp {
        if (r6 != this.A02) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (A06[0].charAt(9) != 'N') goto L8;
        String[] r2 = A06;
        r2[7] = "h6rCbn8hi0Qg5CvGAi8vHFDPjl0uqV";
        r2[5] = "6Me2Lvii1P8K0tFjrCRJacm";
        if (r6.A03() == false) goto L15;
        A0K(this.A02);
    L13:
        this.A02 = null;
        return;
    L15:
        C30484q r4 = this.A02;
        long r3 = this.A01;
        this.A01 = 1 + r3;
        C30484q.A01(r4, r3);
        this.A05.add(this.A02);
        goto L13
    L8:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    public final void A0Q(AbstractC3217Br r2) {
        r2.A07();
        this.A04.add(r2);
    }

    @Override // com.facebook.ads.redexgen.X.BB
    public final /* bridge */ /* synthetic */ C5 A54() throws Exception {
        return A0L();
    }

    @Override // com.facebook.ads.redexgen.X.BB
    public final /* bridge */ /* synthetic */ AbstractC3217Br A55() throws Exception {
        return A0M();
    }

    @Override // com.facebook.ads.redexgen.X.BB
    public final /* bridge */ /* synthetic */ void AEG(C5 r1) throws Exception {
        A0O(r1);
    }

    @Override // com.facebook.ads.redexgen.X.BB
    public void AEV() {
    }

    @Override // com.facebook.ads.redexgen.X.WL
    public void AGB(long r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.BB
    public void flush() {
        this.A01 = 0;
        this.A00 = 0;
    L4:
        if (this.A05.isEmpty() == true) goto L6;
        A0K(this.A05.poll());
        goto L4
    L6:
        C30484q r0 = this.A02;
        if (r0 == null) goto L11;
        A0K(r0);
        this.A02 = null;
        return;
    }
}
