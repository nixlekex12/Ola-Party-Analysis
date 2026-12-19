package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class OG {
    public static byte[] A05;
    public boolean A00;
    public final Handler A01;
    public final AbstractC3883b5 A02;
    public final C3780Yn A03;
    public final OE A04;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 56);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A05 = new byte[]{84, 91, 94, 84, 92, 104, 68, 88, 66, 69, 84, 82};
    }

    public OG(C3780Yn r3, AbstractC3883b5 r4, OE r5) {
        this.A00 = false;
        this.A03 = r3;
        this.A04 = r5;
        this.A02 = r4;
        this.A01 = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ C3780Yn A00(OG r0) {
        return r0.A03;
    }

    public static OG A01(C3780Yn r1, AbstractC3883b5 r2, OE r3) {
        Object creativeAsCtaLoggingHelper = r1.A0H();
        if (creativeAsCtaLoggingHelper != null) goto L6;
        creativeAsCtaLoggingHelper = new OG(r1, r2, r3);
        r1.A0N(creativeAsCtaLoggingHelper);
    L6:
        return (OG) creativeAsCtaLoggingHelper;
    }

    public static /* synthetic */ void A04(OG r0, String r1, C1U r2, String r3) {
        r0.A05(r1, r2, r3);
    }

    private void A05(String r5, C1U r6, String r7) {
        Map<String, String> r3 = new C3493Ni().A03(null).A02(null).A05();
        r3.put(A02(0, 12, 15), r5);
        this.A03.A09().A9j(r7, r3);
        if (r6 == null) goto L6;
        C1U.A06(r6, this.A03);
    L6:
        if (C3369Ih.A20(this.A03) == false) goto L8;
        HashMap r2 = new HashMap();
        r2.put(AbstractC3913bZ.A03, Boolean.TRUE.toString());
        r2.put(AbstractC3913bZ.A04, Boolean.TRUE.toString());
        r2.put(AbstractC3913bZ.A05, Boolean.TRUE.toString());
        this.A03.A09().A9s(r7, r2);
    L8:
        this.A04.AC9();
    }

    public static boolean A06(C3780Yn r1) {
        if (C3369Ih.A1F(r1) == true) goto L5;
    L8:
        return false;
    L5:
        if (C3428Kv.A0H(r1) == false) goto L8;
        return true;
    }

    public static /* synthetic */ boolean A07(OG r0) {
        return r0.A00;
    }

    public static /* synthetic */ boolean A08(OG r0, boolean r1) {
        r0.A00 = r1;
        return r1;
    }

    public final OF A09(AbstractC3883b5 r4) {
        boolean r2 = true;
        if (C3369Ih.A1K(this.A03) == true) goto L5;
        boolean r1 = r4.A0l();
        if (r1 == false) goto L17;
        boolean shouldCreativeBeClickable = A06(this.A03);
        if (shouldCreativeBeClickable == false) goto L17;
    L16:
        return new OF(r1, r2);
    L17:
        r2 = false;
        goto L16
    L5:
        if (r4.A0l() == true) goto L7;
    L10:
        r2 = false;
    L9:
        return new OF(r2, r2);
    L7:
        if (A06(this.A03) == false) goto L10;
        goto L10
    }

    public final void A0A() {
        this.A00 = false;
        this.A01.removeCallbacksAndMessages(null);
    }

    public final void A0B(String r5, C1U r6, String r7) {
        A0A();
        this.A00 = true;
        this.A01.postDelayed(new OD(this, r5, r6, r7), this.A02.A0H());
    }
}
