package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3773Yg implements InterfaceC31207w {
    public static byte[] A04;
    public static String[] A05;
    public Context A00;
    public C31187t A01;
    public final C7v A02;
    public final AtomicBoolean A03;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 126);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A04 = new byte[]{107, 127, 96, 112, 124, 106, 123, 123, 102, 97, 104, 124, 112, 100, 106, 118};
    }

    static {
        A05 = new String[]{"D3PJ2GNcgNGI4MtKfCaHjqEOfdHoPcVQ", "EJL0aGmI3i0Imoz4UWgpTxwTxGm9WRxT", "tfWCUNw0WGkvc5ldnWfg2BDK3aY0ceq2", "VYnzwe", "FWw4Dif8pFGferaZg4Cc6MDYh6zRU5", "BYQArfMrHiqwTG3fAjpcYjBOCFZN2nO4", "ZJiZak5asVL", "k4pPkd4ODWsyAa7ylPFb6IMORyuDH4"};
        A03();
    }

    public C3773Yg(Context r3, C7v r4) {
        this.A03 = new AtomicBoolean(false);
        this.A00 = r3;
        this.A02 = r4;
        this.A01 = A00();
    }

    private C31187t A00() {
        return C31187t.A00(KE.A00(this.A00).getString(A01(0, 16, 81), null));
    }

    private void A02() {
        this.A02.AAQ(new C3774Yh(this));
    }

    public final void A04(String[] r6, Integer r7, Integer r8) {
        C31187t r1 = new C31187t(r6, r7, r8);
        C31187t newSettings = this.A01;
        if (r1.equals(newSettings) == false) goto L5;
        return;
    L5:
        this.A01 = r1;
        this.A03.set(true);
        SharedPreferences r3 = KE.A00(this.A00);
        if (A05[2].charAt(16) != 'n') goto L8;
        String[] r2 = A05;
        r2[7] = "txsFPtaRD11LyA3dzoyK5U0Vbdrctz";
        r2[4] = "NLpqiEYsaOJ6LGl2A1qehjxsg53G43";
        SharedPreferences.Editor r4 = r3.edit();
        C31187t newSettings2 = this.A01;
        String r5 = newSettings2.A07();
        r4.putString(A01(0, 16, 81), r5).apply();
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31207w
    public final C31187t A6i() {
        A02();
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31207w
    public final boolean A9F() {
        A02();
        if (this.A01 != null) goto L5;
        return false;
    L5:
        Set<String> r1 = C3369Ih.A0W(this.A00);
        String identifier = this.A01.A07();
        Iterator<String> r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L12;
        if (identifier.contains(r2.next()) == false) goto L7;
        return true;
    L12:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31207w
    public final boolean AGJ() {
        A02();
        return this.A03.getAndSet(false);
    }
}
