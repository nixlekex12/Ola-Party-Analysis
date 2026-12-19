package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class PO {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static PN A00(C3780Yn r10, JSONObject r11, C30856c r12, JA r13, C3535Oy r14, boolean r15) {
        boolean r16 = r15;
        String r1 = A01(101, 3, 106);
        ArrayList r7 = new ArrayList();
        ArrayList r8 = new ArrayList();
        ArrayList r9 = new ArrayList();
        String r0 = r11.optString(A01(51, 26, 80));
        r9.add(r0);
        if (r16 == false) goto L9;
        String r6 = r12.A0R(r0);
        if (r0.equals(r6) == false) goto L8;
        r16 = false;
        boolean r2 = false;
    L7:
        r13.A04(J9.A0P, null);
        JSONObject r3 = r11.optJSONObject(A01(92, 4, 1));     // Catch: JSONException -> L33
        if (r3 != null) goto L13;
    L17:
        JSONArray r4 = r11.optJSONArray(A01(77, 15, 126));     // Catch: JSONException -> L33
        if (r4 == null) goto L26;
        int r5 = 0;
    L21:
        if (r5 >= r4.length()) goto L26;
        String r17 = r4.optString(r5);     // Catch: JSONException -> L33
        r7.add(r17);     // Catch: JSONException -> L33
        if (r2 == false) goto L25;
        r4.put(r5, r12.A0Q(r17));     // Catch: JSONException -> L33
    L25:
        r5 = r5 + 1;     // Catch: JSONException -> L33
    L26:
        JSONArray r18 = r11.optJSONArray(A01(43, 8, 26));     // Catch: JSONException -> L33
        if (r18 == null) goto L32;
        int r19 = 0;
    L30:
        if (r19 >= r18.length()) goto L35;
        A03(r7, r8, r18.optJSONObject(r19), r12, r2);     // Catch: JSONException -> L33
        r19 = r19 + 1;     // Catch: JSONException -> L33
    L35:
        return new PN(r11, r6, r7, r8, r9, r16);
    L32:
        A03(r7, r8, r11, r12, r2);     // Catch: JSONException -> L33
        goto L35
    L13:
        if (r3.optString(r1) == null) goto L17;
        r7.add(r3.optString(r1));     // Catch: JSONException -> L33
        if (r2 == false) goto L17;
        r3.put(r1, r12.A0Q(r3.optString(r1)));     // Catch: JSONException -> L33
    L33:
        r14.A04(C8A.A15, A01(0, 43, 79));
        goto L35
    L8:
        r2 = r16;
        goto L7
    L9:
        r2 = r16;
        r6 = r0;
        goto L7
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 79);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{69, 114, 114, 111, 114, 32, 116, 114, 97, 110, 115, 102, 111, 114, 109, 105, 110, 103, 32, 74, 83, 79, 78, 32, 105, 110, 32, 117, 112, 100, 97, 116, 101, 67, 97, 99, 104, 101, 100, 85, 114, 108, 115, 54, 52, 39, 58, 32, 38, 48, 57, 123, 102, 113, 126, 114, 118, 124, 64, 108, 123, 116, 64, 115, 126, 102, 122, 109, 64, 119, 107, 114, 115, 64, 106, 109, 115, 84, 95, 85, 110, 82, 80, 67, 85, 110, 88, 92, 80, 86, 84, 66, 39, 45, 33, 32, 2, 6, 10, 12, 14, 80, 87, 73, 107, 116, 121, 120, 114, 66, 104, 111, 113};
    }

    static {
        A01 = new String[]{"xPMOoUfbkmQ5kvnU3jbgLL47OcFEjU7z", "1dodMLotzUEJucQn2MWgY64F", "Ei0kY7ZOP", "czo3jP2JN", "", "hHdeWCinA2EaAz86iaUgwk6OrkZVXmHI", "CkfkaUvdCRi5J5AIUl6JSr62iIVQ3RiE", "AT3hLPm3hPYjZ73rxoY4ER"};
        A02();
    }

    public static void A03(ArrayList<String> videoUrls, ArrayList<String> r6, JSONObject r7, C30856c r8, boolean r9) throws JSONException {
        JSONObject r4 = r7.optJSONObject(A01(96, 5, 36));
        if (r4 == null) goto L11;
        String r3 = A01(101, 3, 106);
        if (A01[1].length() == 1) goto L18;
        A01[7] = "G1neCcMuoIIVUH8A2yIEObncf";
        if (r4.optString(r3) == null) goto L11;
        String r0 = r4.optString(r3);
        videoUrls.add(r0);
        if (r9 == false) goto L11;
        r4.put(r3, r8.A0Q(r0));
        goto L11
    L18:
        throw new RuntimeException();
    L11:
        String r1 = A01(LocationRequest.PRIORITY_LOW_POWER, 9, 82);
        if (TextUtils.isEmpty(r7.optString(r1)) == true) goto L19;
        String r2 = r7.optString(r1);
        r6.add(r2);
        if (r9 == false) goto L20;
        r7.put(r1, r8.A0R(r2));
        return;
    L20:
        return;
    }
}
