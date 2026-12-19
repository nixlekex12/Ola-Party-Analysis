package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class K5 {
    public static K5 A00;
    public static byte[] A01;
    public static String[] A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C3682Up A01(C3780Yn r12, JSONObject r13, long r14) throws JSONException {
        JSONObject r4 = r13.getJSONArray(A04(151, 10, 78)).getJSONObject(0);
        C8T r7 = C8T.A00(r4.getJSONObject(A04(115, 10, 70)));
        String r6 = r4.optString(A04(130, 14, 18));
        String r5 = r4.optString(A04(0, 19, 98));
        String r1 = A04(100, 15, 87);
        if (r4.has(r1) == false) goto L19;
        String r0 = r4.optString(r1);
    L5:
        C8S r3 = new C8S(r7, r6, r5, r0);
        String r2 = A04(26, 3, 57);
        if (r4.has(r2) == false) goto L20;
        JSONArray r8 = r4.getJSONArray(r2);
        int r9 = 0;
    L8:
        int r10 = r8.length();
        String[] r11 = A02;
        String r15 = r11[5];
        String r16 = r11[0];
        if (r15.charAt(22) != r16.charAt(22)) goto L11;
        String[] r17 = A02;
        r17[5] = "EVHdYwJmDBIkQbvU6cH0jf8LCXZeDjo6";
        r17[0] = "LqKeHeP2dtVwdsKCNOcbJj8gANtIspsD";
        if (r9 >= r10) goto L20;
        JSONObject r18 = r8.getJSONObject(r9);
        JC.A06(r12, r18, r14, null);
        String r19 = r18.optString(A04(19, 7, 39));
        String r20 = r18.optString(A04(85, 15, 63));
        JSONObject r21 = r18.optJSONObject(A04(63, 4, 116));
        JSONArray r22 = r18.optJSONArray(A04(161, 8, 90));
        if (r21 == null) goto L18;
        r3.A0A(new C8Q(r19, r20, r21, r22));
    L17:
        r9 = r9 + 1;
        goto L8
    L18:
        r12.A0E().A4t(AdErrorType.UNKNOWN_ERROR.getErrorCode(), A04(67, 18, 82));
        goto L17
    L11:
        throw new RuntimeException();
    L20:
        String r23 = A04(47, 12, 116);
        if (r4.has(r23) == false) goto L24;
        r3.A0B(r4.getJSONObject(r23));
    L24:
        return new C3682Up(r3, r13.optString(A04(29, 18, 1)));
    L19:
        r0 = null;
        goto L5
    }

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 119);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A01 = new byte[]{116, 113, 74, 103, 112, 101, 122, 103, 97, 124, 123, 114, 74, 118, 122, 123, 115, 124, 114, 49, 52, 49, 32, 36, 53, 34, 47, 42, 61, 23, 24, 41, 0, 23, 26, 31, 18, 23, 2, 31, 25, 24, 41, 3, 3, 31, 18, 96, 107, 98, 106, 109, 92, 115, 98, 113, 98, 110, 112, 23, 27, 16, 17, 103, 98, 119, 98, 65, 68, 81, 68, 106, 71, 79, 64, 70, 81, 5, 76, 86, 5, 75, 80, 73, 73, 44, 41, 60, 41, 23, 37, 39, 44, 45, 36, 23, 60, 49, 56, 45, 68, 67, 76, 127, 84, 69, 83, 84, 127, 67, 79, 78, 70, 73, 71, 85, 84, 87, 88, 95, 88, 69, 88, 94, 95, 74, 93, 93, 64, 93, 3, 0, 4, 17, 16, 23, 0, 58, 6, 10, 11, 3, 12, 2, 15, 7, 17, 17, 3, 5, 7, 73, 85, 88, 90, 92, 84, 92, 87, 77, 74, 89, 95, 76, 78, 70, 72, 95, 94, 69, 72, 65, 84};
    }

    static {
        A02 = new String[]{"Nd0aIJaSSdT6golxDxmvfQ8KGIhkioAs", "ixyRHf3ginhO64aTdthArc1g6ok2H3", "GbO21nRDfLqDtubwMBv4WZcS7UdykcI0", "mXXayHEFxYYogLv80iNIAWV0V8DSaho2", "P31SQSGtrqVfDfZK9ecLZSYzpsOr4NmF", "LoLWC0hqSx9uRqEUKclND68NLRAhrZnk", "BjBhbLG4paZ7rOUqjAFqxmQoWglNay8W", "K86adGKhBwKF7i3Zzr1zFaSNRf7F"};
        A05();
        A00 = new K5();
    }

    public K5() {
    }

    public static synchronized K5 A00() {
        monitor-enter(K5.class);
        K5 r0 = A00;     // Catch: Throwable -> L7
        monitor-exit(K5.class);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    private C3681Uo A02(JSONObject r5) {
        return new C3681Uo(r5.optString(A04(144, 7, 21), A04(0, 0, 87)), r5.optInt(A04(59, 4, 3), 0), null);
    }

    private C3681Uo A03(JSONObject r9) {
        JSONArray placements = r9.getJSONArray(A04(151, 10, 78));     // Catch: JSONException -> L4
        JSONObject definition = placements.getJSONObject(0);     // Catch: JSONException -> L4
        C8T r5 = C8T.A00(definition.getJSONObject(A04(115, 10, 70)));     // Catch: JSONException -> L4
        String adReportingConfig = definition.optString(A04(130, 14, 18));     // Catch: JSONException -> L4
        String r4 = definition.optString(A04(0, 19, 98));     // Catch: JSONException -> L4
        return new C3681Uo(r9.optString(A04(144, 7, 21), A04(0, 0, 87)), r9.optInt(A04(59, 4, 3), 0), new C8S(r5, adReportingConfig, r4, null));
    L5:
        return A02(r9);
    }

    public final K7 A06(C3780Yn r8, String r9, long r10) throws JSONException {
        if (TextUtils.isEmpty(r9) == true) goto L23;
        JSONObject r4 = new JSONObject(r9);
        String r6 = r4.optString(A04(169, 4, 70));
        int r5 = r6.hashCode();
        String r3 = A04(125, 5, 88);
        switch(r5) {
            case 96432: goto L16;
            case 96784904: goto L13;
            default: goto L6;
        };
    L6:
        byte r0 = -1;
    L7:
        switch(r0) {
            case 0: goto L21;
            case 1: goto L19;
            default: goto L8;
        };
    L8:
        JSONObject jsonResponse = r4.optJSONObject(r3);
        if (jsonResponse == null) goto L23;
        return A02(jsonResponse);
    L19:
        return A03(r4);
    L21:
        return A01(r8, r4, r10);
    L13:
        if (r6.equals(r3) == false) goto L6;
        r0 = 1;
        goto L7
    L16:
        if (r6.equals(A04(26, 3, 57)) == false) goto L6;
        r0 = 0;
    L23:
        return new K7(K6.A04);
    }
}
