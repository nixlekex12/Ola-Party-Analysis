package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3535Oy {
    public static byte[] A03;
    public static String[] A04;
    public final int A00;
    public final String A01;
    public final String A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 93);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A03 = new byte[]{37, 50, 45, 45, 14, 6, 6, 4, 19, 65, 122, 117, 118, 120, 113, 52, 96, 123, 52, 119, 102, 113, 117, 96, 113, 52, 117, 112, 112, 125, 96, 125, 123, 122, 117, 120, 93, 122, 114, 123, 89, 92, 103, 91, 74, 93, 89, 76, 81, 78, 93, 103, 76, 65, 72, 93, 12, 9, 50, 11, 2, 31, 0, 12, 25, 50, 25, 20, 29, 8, 108, 105, 82, 127, 104, 124, 120, 104, 126, 121, 82, 100, 105, 116, 99, 124, 111, 107, 103, 97, 99, 21, 10, 7, 6, 12};
    }

    static {
        A04 = new String[]{"fp2CaqTj", "LAEvMYTNrmfm1C97qtviMkf2yRu1DYDl", "t6JdD3of0IxrOsKa9BA81q59Uli9AsT8", "gJC7p3UN", "wkhfqpsDh9pZ7alJINp4k3fYjwmP5ybd", "PXJ05dfTFyjTm8LhPchB38r6NC9RTsQv", "bBNwT5q5CTYqEWiLjNbWq9cYv9", "kUvPfRU87m3C3sqCb"};
        A03();
    }

    public C3535Oy(String r4, String r5, int r6) {
        this.A02 = r4;
        this.A00 = r6;
        if (TextUtils.isEmpty(r5) == true) goto L7;
        String r0 = A01(91, 5, 62);
    L5:
        this.A01 = r0;
        return;
    L7:
        r0 = A01(86, 5, 91);
        goto L5
    }

    private C8B A00(String r3) {
        C8B r1 = new C8B(r3);
        r1.A07(A02());
        r1.A05(1);
        return r1;
    }

    private JSONObject A02() {
        JSONObject r5 = new JSONObject();
        r5.put(A01(56, 14, 48), this.A00);     // Catch: JSONException -> L4
        r5.put(A01(70, 13, 80), this.A02);     // Catch: JSONException -> L4
        r5.put(A01(40, 16, 101), this.A01);     // Catch: JSONException -> L4
    L6:
        return r5;
    L4:
        e = move-exception;
        Log.w(A01(0, 9, 60), A01(9, 31, 73), e);
        goto L6
    }

    public final void A04(int r5, String r6) {
        C3779Ym sdkContext = AbstractC31077e.A00();
        if (sdkContext == null) goto L10;
        AnonymousClass89 r3 = sdkContext.A07();
        String[] r2 = A04;
        String r1 = r2[2];
        String r4 = r2[4];
        if (r1.charAt(28) == r4.charAt(28)) goto L9;
        A04[1] = "oo4WYpYrHyZLXSXdo0EivsHVHotPm1t3";
        r3.A9a(A01(83, 3, 77), r5, A00(r6));
        return;
    L9:
        throw new RuntimeException();
    }
}
