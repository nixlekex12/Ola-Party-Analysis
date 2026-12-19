package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1O, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C1O {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 74);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{43, 41, 58, 55, 61, 59, 45, 52, -39, -54, -37, -36, -46, -41, -48, 46, 33, 28, 29, 39, 23, 45, 42, 36};
    }

    public static List<C1G> A01(JSONArray r8, JSONObject r9, C3780Yn r10, C1S r11) {
        ArrayList r7 = new ArrayList();
        int r6 = 0;
    L4:
        if (r6 >= r8.length()) goto L12;
        JSONObject r1 = r8.getJSONObject(r6);     // Catch: JSONException -> L9
        if (r6 != 0) goto L8;
        A03(r1, r9);     // Catch: JSONException -> L9
    L8:
        C1G r0 = C1G.A00(r1);     // Catch: JSONException -> L9
        r11.A3N(r0, r1);     // Catch: JSONException -> L9
        r7.add(r0);     // Catch: JSONException -> L9
    L11:
        r6 = r6 + 1;
    L9:
        e = move-exception;
        AnonymousClass89 r5 = r10.A07();
        int r4 = C8A.A2B;
        C8B r3 = new C8B(e);
        r5.A9a(A00(8, 7, 31), r4, r3);
        goto L11
    L12:
        return r7;
    }

    public static void A03(JSONObject r5, JSONObject r6) throws JSONException {
        Iterator<String> r4 = r6.keys();
    L4:
        if (r4.hasNext() == false) goto L13;
        String r3 = r4.next();
        if (r3.equals(A00(15, 9, 110)) == true) goto L4;
        if (r3.equals(A00(0, 8, 126)) == true) goto L4;
        if (r5.has(r3) == true) goto L4;
        r5.put(r3, r6.opt(r3));
        goto L4
    }
}
