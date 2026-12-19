package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TY implements NS {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ TT A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 10);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{76, 74, 92, 75, 102, 87, 88, 79, 80, 94, 88, 77, 80, 86, 87, 102, 80, 88, 91};
    }

    static {
        A02 = new String[]{"BdhBL09M4Kf5pZVFq3hu", "RvApnOP5TrfSVKNiPYUqrJes", "fe7XFV8kXqba2R6pM5eLN8KkTFIqEiwl", "blbqgiQJp6cs", "NwOGI73VJjSa3U5NpZL78Ksqq7LFe", "B8ngslNEnR5wDlhREJljtiUu", "QAhn6ShnFRB2OsCPxSM", "0DHDykPyyqwhMMlodysb3VmSPsGurPgY"};
        A01();
    }

    public TY(TT r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACT(String r3) {
        TT.A0p(this.A00, false);
        TT.A0D(this.A00).setProgress(100);
        AbstractC3447Lo.A0N(TT.A0D(this.A00), 8);
        if (TT.A0A(this.A00).A0n() == true) goto L5;
        return;
    L5:
        if (TT.A0E(this.A00) == null) goto L11;
        String r1 = TT.A0A(this.A00).A0R();
        if (TextUtils.isEmpty(r1) == true) goto L12;
        TT.A0E(this.A00).loadUrl(r1);
        return;
    L12:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACV(String r5) {
        TT.A0p(this.A00, true);
        AbstractC3447Lo.A0N(TT.A0D(this.A00), 0);
        TT.A0C(this.A00).setUrl(r5);
        if (TT.A0l(this.A00) == false) goto L5;
    L7:
        TT.A03(this.A00);
        return;
    L5:
        if (TT.A02(this.A00) <= 1) goto L7;
        TT.A0q(this.A00, true);
        TT.A0a(this.A00, A00(0, 19, 51));
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACn(int r5) {
        if (TT.A0k(this.A00) == false) goto L10;
        NK r3 = TT.A0D(this.A00);
        String[] r2 = A02;
        String r1 = r2[6];
        String r0 = r2[3];
        if (r1.length() == r0.length()) goto L9;
        String[] r4 = A02;
        r4[2] = "QY4HeEjZ5INYif1SeRyocKWTC9N0iQjQ";
        r4[7] = "IhWprrJJT2Yl4c8tLv2o4taD3peu2qkx";
        r3.setProgress(r5);
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACq(String r2) {
        TT.A0C(this.A00).setTitle(r2);
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACs() {
        TT.A0F(this.A00).A09().AB0(14);
    }
}
