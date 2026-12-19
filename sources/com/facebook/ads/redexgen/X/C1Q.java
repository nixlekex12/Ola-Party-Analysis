package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1Q, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1Q implements Serializable {
    public static byte[] A04 = null;
    public static final long serialVersionUID = -4041915335826065133L;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;

    static {
        A03();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 66);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A04 = new byte[]{91, 64, 89, 89, 82, 85, 75};
    }

    public C1Q(String r2, String r3, JSONObject r4, String r5) {
        this.A03 = A01(r2);
        this.A02 = A01(r3);
        this.A00 = A01(r5);
        this.A01 = A02(r4);
    }

    public static String A01(String r3) {
        if (A00(0, 4, 119).equalsIgnoreCase(r3) == true) goto L5;
        return r3;
    L5:
        return A00(0, 0, 68);
    }

    private String A02(JSONObject r5) {
        String r3 = A00(0, 0, 68);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A00(4, 3, 101), r3);
    }

    public final String A04() {
        return this.A02;
    }

    public final String A05() {
        return this.A03;
    }

    public final boolean A06() {
        return !TextUtils.isEmpty(this.A01);
    }
}
