package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class JC {
    public static byte[] A00;
    public static final Map<String, String> A01 = null;
    public static final Map<String, List<String>> A02 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 27);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{-68, -51, -49, -52, -33, -52, -42, -27, -34, -34, -43, -36, -3, 0, -14, -11, -16, 5, -6, -2, -10, -16, -2, 4, -68, -81, -69, -65, -81, -67, -66, -87, -66, -77, -73, -81, -87, -73, -67, -111, -108, 123, -126, -111, -118, -118, -127, -120, 123, -120, -117, -125, -125, -123, -118, -125};
    }

    static {
        A03();
        A02 = new HashMap();
        A01 = new HashMap();
    }

    public static String A01(String r1) {
        return A01.get(r1);
    }

    public static List<String> A02(C3780Yn r7, JSONArray r8) {
        ArrayList r6 = new ArrayList();
        int eventIndex = 0;
    L9:
    L6:
        e = move-exception;
        AnonymousClass89 r5 = r7.A07();
        int r4 = C8A.A1C;
        C8B r3 = new C8B(e);
        r5.A9a(A00(39, 17, 1), r4, r3);
    L8:
        return r6;
    L4:
        if (eventIndex >= r8.length()) goto L8;
        r6.add(r8.getString(eventIndex));     // Catch: JSONException -> L6
        eventIndex = eventIndex + 1;     // Catch: JSONException -> L6
        goto L9
    }

    public static void A04(View r1, JA r2, J9 r3) {
        r1.addOnAttachStateChangeListener(new JB(r2, r3));
    }

    public static void A05(C3780Yn r4, String r5, long r6) {
        J2 adEventManager = r4.A09();
        JA r7 = new JA(r5, adEventManager);
        HashMap r3 = new HashMap();
        r3.put(A00(24, 15, 47), C3438Lf.A06(r6));
        r3.put(A00(12, 12, 118), C3438Lf.A04(r6));
        r7.A04(J9.A0D, r3);
    }

    public static void A06(C3780Yn r6, JSONObject r7, long r8, String r10) {
        JSONObject r3 = r7.optJSONObject(A00(2, 4, 80));
        if (r3 != null) goto L5;
        return;
    L5:
        JSONArray r1 = r7.optJSONArray(A00(6, 6, 85));
        if (TextUtils.isEmpty(r10) == false) goto L11;
        if (r1 == null) goto L11;
        A07(r6, r3, A02(r6, r1), r8, null);
        return;
    L11:
        if (TextUtils.isEmpty(r10) == true) goto L15;
        Map<String, List<String>> r2 = A02;
        if (r2.containsKey(r10) == false) goto L16;
        A07(r6, r3, r2.get(r10), r8, r10);
        return;
    L16:
        return;
    }

    public static void A07(C3780Yn r3, JSONObject r4, List<String> r5, long r6, String r8) {
        String r1 = A00(0, 2, 62);
        if (r4.has(r1) == false) goto L6;
        String clientToken = r4.optString(r1);
        A08(clientToken, r8);
        A09(clientToken, r5);
        A05(r3, clientToken, r6);
        return;
    }

    public static void A08(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        A01.put(r1, r2);
        return;
    }

    public static void A09(String r1, List<String> events) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        if (events.isEmpty() == true) goto L9;
        A02.put(r1, events);
        return;
    }

    public static boolean A0A(String r1, J9 r2) {
        return A0B(r1, r2.A02());
    }

    public static boolean A0B(String r2, String r3) {
        Map<String, List<String>> r1 = A02;
        if (r1.containsKey(r2) == true) goto L5;
    L8:
        return false;
    L5:
        if (r1.get(r2).contains(r3) == false) goto L8;
        return true;
    }
}
