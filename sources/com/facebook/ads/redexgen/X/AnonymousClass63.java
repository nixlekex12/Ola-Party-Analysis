package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.63, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass63 extends EM implements Handler.Callback {
    public static String[] A0D;
    public int A00;
    public int A01;
    public Format A02;
    public WL A03;
    public C5 A04;
    public AbstractC3217Br A05;
    public AbstractC3217Br A06;
    public boolean A07;
    public boolean A08;
    public final Handler A09;
    public final C31639p A0A;
    public final InterfaceC3302Fq A0B;
    public final InterfaceC3303Fr A0C;

    static {
        A0D = new String[]{"gjDhtLri4FaGEAWjRmzGOIMLbPPteIUr", "gp3Mr1PqMY6rayIsxO9yJntmkSBHR7UD", "5ZPDaEp5A16UYvNfALSoSfbuhC4Pwik1", "wt", "uAQVQjgSUgDp2O8dWeXQS6qYbl", "Gm3ZCOzsQkh90YHushfajnERb16f", "RaSLUB1F0sju8CZYqMhotlzh76Y2FLCY", "Ujo7akDRrtwDl4IVTi3qcCtKoi2"};
    }

    public AnonymousClass63(InterfaceC3303Fr r2, Looper r3) {
        this(r2, r3, InterfaceC3302Fq.A00);
    }

    public AnonymousClass63(InterfaceC3303Fr r2, Looper r3, InterfaceC3302Fq r4) {
        super(3);
        this.A0C = (InterfaceC3303Fr) AbstractC3336Ha.A01(r2);
        if (r3 != null) goto L7;
        Handler r0 = null;
    L5:
        this.A09 = r0;
        this.A0B = r4;
        this.A0A = new C31639p();
        return;
    L7:
        r0 = new Handler(r3, this);
        goto L5
    }

    private long A00() {
        int r1 = this.A01;
        if (r1 != (-1)) goto L5;
    L6:
        return Long.MAX_VALUE;
    L5:
        if (r1 >= this.A06.A71()) goto L6;
        return this.A06.A70(this.A01);
    }

    private void A01() {
        A06(Collections.emptyList());
    }

    private void A02() {
        this.A04 = null;
        this.A01 = -1;
        AbstractC3217Br r0 = this.A06;
        if (r0 == null) goto L5;
        r0.A08();
        this.A06 = null;
    L5:
        AbstractC3217Br r1 = this.A05;
        if (r1 == null) goto L9;
        r1.A08();
        this.A05 = null;
        return;
    }

    private void A03() {
        A02();
        this.A03.AEV();
        this.A03 = null;
        this.A00 = 0;
    }

    private void A04() {
        A03();
        this.A03 = this.A0B.A4Z(this.A02);
    }

    private void A05(List<C3299Fn> r2) {
        this.A0C.ABF(r2);
    }

    private void A06(List<C3299Fn> r3) {
        Handler r1 = this.A09;
        if (r1 == null) goto L6;
        r1.obtainMessage(0, r3).sendToTarget();
        return;
    L6:
        A05(r3);
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public final void A15() {
        this.A02 = null;
        A01();
        A03();
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public final void A16(long r2, boolean r4) {
        A01();
        this.A07 = false;
        this.A08 = false;
        if (this.A00 == 0) goto L6;
        A04();
        return;
    L6:
        A02();
        this.A03.flush();
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public final void A18(Format[] r3, long r4) throws C31519c {
        Format r1 = r3[0];
        this.A02 = r1;
        if (this.A03 == null) goto L6;
        this.A00 = 1;
        return;
    L6:
        this.A03 = this.A0B.A4Z(r1);
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final boolean A91() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final boolean A9C() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void AFB(long r11, long r13) throws C31519c {
        if (this.A08 == false) goto L6;
        return;
    L6:
        if (this.A05 != null) goto L13;
        this.A03.AGB(r11);
        this.A05 = this.A03.A55();     // Catch: C3301Fp -> L9
    L9:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    L13:
        if (A81() == 2) goto L15;
        return;
    L15:
        boolean r9 = false;
        if (this.A06 == null) goto L21;
        long r1 = A00();
    L19:
        if (r1 > r11) goto L21;
        this.A01++;
        r1 = A00();
        r9 = true;
    L21:
        AbstractC3217Br r6 = this.A05;
        if (A0D[5].length() == 31) goto L82;
        A0D[3] = "KD";
        if (r6 == null) goto L35;
        boolean textRendererNeedsUpdate = r6.A04();
        if (textRendererNeedsUpdate == false) goto L45;
        if (r9 == true) goto L35;
        long r7 = A00();
        String[] r2 = A0D;
        if (r2[2].charAt(19) == r2[6].charAt(19)) goto L41;
        String[] r3 = A0D;
        r3[2] = "xJP4O1R5iBehlF3gjm9oxj2d0if1stmE";
        r3[6] = "mrFlrw4gjycn3JZxSawox6A5ZMqGzaMP";
        if (r7 != Long.MAX_VALUE) goto L35;
    L33:
        if (this.A00 != 2) goto L40;
        A04();
        goto L35
    L40:
        A02();
        this.A08 = true;
        goto L35
    L41:
        String[] r4 = A0D;
        r4[1] = "j9HNvuqeLVtstiy16y9LH7E8URqfplUR";
        r4[0] = "4Jhirnf8T6FRv4glusNGUbVI8l7wWqUm";
        if (r7 != Long.MAX_VALUE) goto L35;
    L45:
        if (this.A05.A01 > r11) goto L35;
        AbstractC3217Br r0 = this.A06;
        if (r0 == null) goto L49;
        r0.A08();
    L49:
        AbstractC3217Br r5 = this.A05;
        this.A06 = r5;
        this.A05 = null;
        this.A01 = r5.A7T(r11);
        r9 = true;
    L35:
        if (r9 == false) goto L38;
        A06(this.A06.A6Z(r11));
    L38:
        if (this.A00 != 2) goto L85;
        return;
    L85:
        boolean textRendererNeedsUpdate2 = this.A07;     // Catch: C3301Fp -> L78
        if (textRendererNeedsUpdate2 == true) goto L77;
        if (this.A04 != null) goto L58;
        C5 r8 = this.A03.A54();     // Catch: C3301Fp -> L78
        this.A04 = r8;     // Catch: C3301Fp -> L78
        if (r8 != null) goto L58;
        return;
    L58:
        if (this.A00 == 1) goto L59;
        int r10 = A11(this.A0A, this.A04, false);     // Catch: C3301Fp -> L78
        if (A0D[3].length() != 2) goto L76;
        A0D[5] = "w0qgeVmaHT9zi92RU59iiGmHeY";
        if (r10 == (-4)) goto L66;
        if (r10 != (-3)) goto L85;
        return;
    L66:
        boolean textRendererNeedsUpdate3 = this.A04.A04();     // Catch: C3301Fp -> L78
        if (textRendererNeedsUpdate3 == false) goto L70;
        this.A07 = true;     // Catch: C3301Fp -> L78
    L69:
        this.A03.AEG(this.A04);     // Catch: C3301Fp -> L78
        this.A04 = null;     // Catch: C3301Fp -> L78
        goto L85
    L70:
        this.A04.A00 = this.A0A.A00.A0G;     // Catch: C3301Fp -> L78
        this.A04.A08();     // Catch: C3301Fp -> L78
        goto L69
    L76:
        throw new RuntimeException();
    L59:
        this.A04.A02(4);     // Catch: C3301Fp -> L78
        this.A03.AEG(this.A04);     // Catch: C3301Fp -> L78
        this.A04 = null;     // Catch: C3301Fp -> L78
        this.A00 = 2;     // Catch: C3301Fp -> L78
        return;
    L77:
        return;
    L78:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    L82:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AA
    public final int AGe(Format r3) {
        if (this.A0B.AGf(r3) == false) goto L10;
        if (EM.A0y(null, r3.A0H) == false) goto L8;
        return 4;
    L8:
        return 2;
    L10:
        if (AbstractC3354Hs.A0A(r3.A0O) == false) goto L13;
        return 1;
    L13:
        return 0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r2) {
        switch(r2.what) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        A05((List) r2.obj);
        return true;
    L5:
        throw new IllegalStateException();
    }
}
