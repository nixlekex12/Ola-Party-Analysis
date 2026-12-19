package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6W, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6W extends EM implements Handler.Callback {
    public static String[] A0B;
    public int A00;
    public int A01;
    public DW A02;
    public boolean A03;
    public final Handler A04;
    public final C31639p A05;
    public final DY A06;
    public final E3 A07;
    public final DZ A08;
    public final long[] A09;
    public final Metadata[] A0A;

    static {
        A0B = new String[]{"0qSWVCRp", "8n", "TBzABSyg8R7UC4ujRNxCq", "jQt0eIY", "v3jD5iBy36", "AYhXU50alurSLkI0yvRIZkZn8z1ow4xX", "qUGfoy2tLuPBRFk8hkXJpZQuwVi5LQ1p", "rA70SaLYISjIKcft86AFQfJkzoYA33nr"};
    }

    public C6W(DZ r2, Looper r3) {
        this(r2, r3, DY.A00);
    }

    public C6W(DZ r3, Looper r4, DY r5) {
        super(4);
        this.A08 = (DZ) AbstractC3336Ha.A01(r3);
        if (r4 != null) goto L7;
        Handler r0 = null;
    L5:
        this.A04 = r0;
        this.A06 = (DY) AbstractC3336Ha.A01(r5);
        this.A05 = new C31639p();
        this.A07 = new E3();
        this.A0A = new Metadata[5];
        this.A09 = new long[5];
        return;
    L7:
        r0 = new Handler(r4, this);
        goto L5
    }

    private void A00() {
        Arrays.fill(this.A0A, null);
        this.A01 = 0;
        this.A00 = 0;
    }

    private void A01(Metadata r5) {
        Handler r1 = this.A04;
        if (r1 == null) goto L8;
        Message r3 = r1.obtainMessage(0, r5);
        String[] r2 = A0B;
        String r4 = r2[3];
        String r0 = r2[2];
        if (r4.length() == r0.length()) goto L10;
        String[] r6 = A0B;
        r6[5] = "HjLXVjnhMu7EB58lvrXa8leW0c4xSFXO";
        r6[6] = "qIzVCSliCuvFWhZzcfJ3ccTrGvRVj8IV";
        r3.sendToTarget();
        return;
    L10:
        throw new RuntimeException();
    L8:
        A02(r5);
    }

    private void A02(Metadata r2) {
        this.A08.ACK(r2);
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public final void A15() {
        A00();
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public final void A16(long r2, boolean r4) {
        A00();
        this.A03 = false;
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public final void A18(Format[] r3, long r4) throws C31519c {
        this.A02 = this.A06.A4Y(r3[0]);
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final boolean A91() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final boolean A9C() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void AFB(long r7, long r9) throws C31519c {
        if (this.A03 == false) goto L5;
    L11:
        int r5 = this.A00;
        if (A0B[1].length() == 1) goto L27;
        A0B[1] = "3VtXKAcUijLRyWZ1CGRxfS";
        if (r5 <= 0) goto L35;
        long[] r0 = this.A09;
        int r6 = this.A01;
        if (r0[r6] > r7) goto L36;
        A01(this.A0A[r6]);
        Metadata[] r2 = this.A0A;
        int r1 = this.A01;
        r2[r1] = null;
        this.A01 = (r1 + 1) % 5;
        this.A00--;
        return;
    L36:
        return;
    L35:
        return;
    L27:
        throw new RuntimeException();
    L5:
        if (this.A00 >= 5) goto L11;
        this.A07.A07();
        if (A11(this.A05, this.A07, false) != (-4)) goto L11;
        if (this.A07.A04() == false) goto L19;
        this.A03 = true;
        goto L11
    L19:
        boolean r8 = this.A07.A03();
        String[] r3 = A0B;
        if (r3[3].length() == r3[2].length()) goto L32;
        A0B[7] = "LGLHrgLhu9uRK5PVWOv1cuvTksuxgVhV";
        if (r8 == true) goto L11;
        this.A07.A00 = this.A05.A00.A0G;
        this.A07.A08();
        int r10 = (this.A01 + this.A00) % 5;     // Catch: DX -> L28
        this.A0A[r10] = this.A02.A51(this.A07);     // Catch: DX -> L28
        this.A09[r10] = this.A07.A00;     // Catch: DX -> L28
        this.A00++;     // Catch: DX -> L28
    L28:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    L32:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AA
    public final int AGe(Format r3) {
        if (this.A06.AGf(r3) == true) goto L5;
        return 0;
    L5:
        if (EM.A0y(null, r3.A0H) == false) goto L8;
        return 4;
    L8:
        return 2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r2) {
        switch(r2.what) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        A02((Metadata) r2.obj);
        return true;
    L5:
        throw new IllegalStateException();
    }
}
