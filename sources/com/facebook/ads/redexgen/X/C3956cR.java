package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3956cR {
    public static String[] A0C;
    public InterfaceC3960cV A00;
    public boolean A01;
    public final Rect A02;
    public final Rect A03;
    public final Handler A04;
    public final SU A05;
    public final InterfaceC3966cc A06;
    public final C3958cT A07;
    public final HB A08;
    public final Runnable A09;
    public final List<Rect> A0A;
    public final List<InterfaceC3945cG> A0B;

    static {
        A0C = new String[]{"YcCIPLCDTe1wGTKdO7xqYhpFwQzvmXtt", "FfIdHaSVTal814YVh5tJNVr21T0wsSAo", "HLDls6wic6LzndIKtUvgWnGJ4QMP07cO", "ccYpD8PuArRKO9YkPTuVfhIh5pDN1br2", "LFFD576NBTVByEN649EglQB81U0zBBuc", "sO5gz1O188I9hNkbLLxzl8j4JWiDgVKK", "Hord6YvHX1lmSPmhXyMRW660HCYjcXOm", "5HbQDpK1pfSpB47EOovGOWVGJlrw1BSl"};
    }

    public C3956cR(InterfaceC3966cc r8, SU r9, HB r10, C3958cT r11, Handler r12) {
        this(r8, r9, r10, r11, r12, 100);
    }

    public C3956cR(InterfaceC3966cc r3, SU r4, HB r5, C3958cT r6, Handler r7, int r8) {
        this.A03 = new Rect();
        this.A02 = new Rect();
        this.A0B = new ArrayList();
        this.A0A = new ArrayList();
        this.A01 = false;
        this.A06 = r3;
        this.A05 = r4;
        this.A08 = r5;
        this.A07 = r6;
        this.A04 = r7;
        this.A09 = new RunnableC3957cS(this, r8, new Exception());
    }

    public static /* synthetic */ Handler A00(C3956cR r0) {
        return r0.A04;
    }

    public static /* synthetic */ SU A01(C3956cR r0) {
        return r0.A05;
    }

    public static /* synthetic */ Runnable A02(C3956cR r0) {
        return r0.A09;
    }

    private void A03(long r3) {
        if (this.A0B.isEmpty() == false) goto L7;
        this.A06.A8O(this.A0A);
        this.A08.A41(r3, this.A0A);
        this.A08.A5Z();
        return;
    L7:
        throw new IllegalStateException();
    }

    private void A04(long r11) {
        this.A06.A8O(this.A0A);
        this.A08.A41(r11, this.A0A);
        if (this.A0B.isEmpty() == false) goto L27;
        this.A07.A03(this.A0B);
        Iterator<InterfaceC3945cG> r9 = this.A0B.iterator();
    L6:
        if (r9.hasNext() == false) goto L19;
        InterfaceC3945cG r7 = r9.next();
        C3964ca r6 = this.A07.A00(r7);
        Iterator<Rect> r8 = this.A0A.iterator();
    L9:
        if (r8.hasNext() == false) goto L6;
        Rect r2 = r8.next();
        if (r7.A8N(this.A03, this.A02, r2) == false) goto L9;
        if (r6 == C3964ca.A08) goto L9;
        HB r5 = this.A08;
        Rect containerRect = this.A03;
        Rect r3 = this.A02;
        if (A0C[0].charAt(21) != 'h') goto L17;
        A0C[6] = "BhrT0c14O8Thrmtg3HRzOfRcpCyh5HNl";
        r5.A3V(r6, containerRect, r3);
    L17:
        throw new RuntimeException();
    L19:
        this.A08.A5Z();
        InterfaceC3960cV r0 = this.A00;
        if (r0 == null) goto L22;
        r0.AD2();
    L22:
        this.A0B.clear();
        String[] r4 = A0C;
        String r1 = r4[1];
        String r10 = r4[3];
        if (r1.charAt(9) == r10.charAt(9)) goto L17;
        String[] r12 = A0C;
        r12[1] = "lmQ3TWUKEycrXTOUs6diKoA3HcDn9Pdd";
        r12[3] = "T2sieqBmgvCwHjMtYcExspPM2F3LyLlD";
        return;
    L27:
        throw new IllegalStateException();
    }

    public static /* synthetic */ void A05(C3956cR r0, long r1) {
        r0.A04(r1);
    }

    public static /* synthetic */ boolean A06(C3956cR r0) {
        return r0.A01;
    }

    public final void A07() {
        InterfaceC3960cV r0 = this.A00;
        if (r0 == null) goto L6;
        r0.AD2();
    L6:
        if (this.A01 == false) goto L8;
        this.A04.removeCallbacks(this.A09);
        A03(this.A05.AAY());
    L8:
        this.A01 = false;
        if (A0C[0].charAt(21) != 'h') goto L11;
        A0C[0] = "Da2exFZBguRvp8OTbNDxEhbqIKaEOHIs";
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A08() {
        if (this.A01 == true) goto L6;
        this.A01 = true;
        this.A04.post(this.A09);
        return;
    }

    public final void A09(cX r2) {
        this.A08.AGH(r2);
    }

    public final void A0A(InterfaceC3960cV r1) {
        this.A00 = r1;
    }
}
