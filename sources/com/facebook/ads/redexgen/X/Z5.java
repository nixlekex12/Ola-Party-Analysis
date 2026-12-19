package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z5 extends KT {
    public static byte[] A01;
    public final /* synthetic */ AnonymousClass62 A00;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 18);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{62, 44, 44, 58, 43, 44};
    }

    public Z5(AnonymousClass62 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        JSONArray r4 = AnonymousClass62.A06(this.A00).getJSONArray(A00(0, 6, 77));     // Catch: JSONException -> L7
        int r3 = 0;
    L4:
        if (r3 >= r4.length()) goto L6;
        AnonymousClass60 assetData = AnonymousClass60.A00(r4.getJSONObject(r3));     // Catch: JSONException -> L7
        AnonymousClass62.A08(this.A00, assetData.A04, assetData);     // Catch: JSONException -> L7
        r3 = r3 + 1;     // Catch: JSONException -> L7
        goto L4
    L6:
        AnonymousClass62.A02(this.A00).A0W(new Z7(this), new C6V(AnonymousClass62.A04(this.A00), AnonymousClass62.A05(this.A00)));     // Catch: JSONException -> L7
        return;
    L7:
        AnonymousClass62.A00(this.A00).post(new Z6(this));
    }
}
