package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3693Vb implements InterfaceC3600Rl {
    public static byte[] A02;
    public final /* synthetic */ C3779Ym A00;
    public final /* synthetic */ InterfaceC3598Rj A01;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 32);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{-120, -121, -125, -106, -105, -108, -121, -127, -123, -111, -112, -120, -117, -119};
    }

    public C3693Vb(InterfaceC3598Rj r1, C3779Ym r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3600Rl
    public final void A45() {
        JSONObject r1 = this.A01.A6h().optJSONObject(A00(0, 14, 2));     // Catch: JSONException -> L3
        C3369Ih.A0R(this.A00).A2Y(r1);     // Catch: JSONException -> L3
        return;
    L3:
        e = move-exception;
        this.A00.A07().A3c(e);
    }
}
