package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VP implements J0 {
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public C3779Ym A00;
    public YH A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A03;
        String r1 = r2[0];
        String r0 = r2[4];
        if (r1.length() != r0.length()) goto L6;
        String[] r9 = A03;
        r9[5] = "6iaNxoAqzoeupDn53l2Cm";
        r9[6] = "N7vye13Dqewush4C3JTfsv4";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ LocationRequest.PRIORITY_LOW_POWER);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A05() {
        A02 = new byte[]{21, 83, 90, 71, 21, 80, 67, 80, 91, 65, 124, 81, 21, 60, 111, 105, 127, 127, 121, 111, 111, 122, 105, 112, 112, 101, 50, 110, 101, 68, 77, 68, 85, 68, 69, 1, 68, 87, 68, 79, 85, 82, 1, 68, 89, 66, 68, 68, 69, 68, 69, 1, 83, 68, 85, 83, 88, 1, 77, 72, 76, 72, 85, 15, 1, 98, 78, 84, 79, 85, 27, 1, 72, 123, 104, 99, 121, 45, 121, 116, 125, 104, 45, 125, 127, 98, 110, 104, 126, 126, 104, 105, 45, 111, 116, 45, 121, 101, 104, 45, 126, 104, 127, 123, 104, 127, 55, 45, 84, 115, 123, 126, 119, 118, 50, 102, 125, 50, 98, 115, 96, 97, 119, 50, 115, 124, 50, 119, 100, 119, 124, 102, 50, 123, 124, 50, 119, 100, 119, 124, 102, 97, 50, 115, 96, 96, 115, 107, 50, 116, 125, 96, 50, 118, 123, 97, 98, 115, 102, 113, 122, 50, 116, 115, 123, 126, 103, 96, 119, 60, 65, 119, 96, 100, 119, 96, 50, 98, 96, 125, 113, 119, 97, 97, 119, 118, 50, 119, 100, 119, 124, 102, 91, 118, 50, 50, 4, 19, 23, 4, 19, 65, 19, 4, 21, 20, 19, 15, 4, 5, 65, 15, 14, 15, 76, 19, 4, 21, 19, 24, 0, 3, 13, 4, 65, 4, 19, 19, 14, 19, 65, 2, 14, 5, 4, 65, 42, 28, 11, 15, 28, 11, 89, 11, 28, 13, 12, 11, 23, 28, 29, 89, 11, 28, 13, 11, 0, 24, 27, 21, 28, 89, 28, 11, 11, 22, 11, 89, 26, 22, 29, 28, 89, 86, 109, 98, 97, 111, 102, 35, 119, 108, 35, 115, 98, 113, 112, 102, 35, 103, 102, 97, 118, 100, 79, 108, 100, 70, 117, 102, 109, 119, 35, 98, 119, 35, 6, 61, 50, 49, Utf8.REPLACEMENT_BYTE, 54, 115, 39, 60, 115, 35, 50, 33, 32, 54, 115, 54, 37, 54, 61, 39, 115, 50, 39, 115, 111, 84, 91, 88, 86, 95, 26, 78, 85, 26, 74, 91, 72, 73, 95, 26, 73, 95, 72, 76, 95, 72, 26, 72, 95, 73, 74, 85, 84, 73, 95, 26, 91, 78, 26, 74, 85, 73, 83, 78, 83, 85, 84, 26, 80, 92, 87, 86, 104, 109, 120, 109, 110, 109, 127, 105, 17, 2, 17, 26, 0, 7, 6, 5, 1, 20, 21, 18, 5, 77, 3, 15, 14, 6, 9, 7, 77, 5, 22, 5, 14, 20, 77, 13, 1, 7, 9, 3, 33, 34, 38, 51, 50, 53, 34, 24, 36, 40, 41, 33, 46, 32, 44, 33, 71, 90, 94, 86, 60, 39, 35, 45, 38, 59};
    }

    static {
        A03 = new String[]{"4VJF", "NMiFc9mQHDdEdTYDts8ebbMyjIljV2c0", "gJxI4lQggzgG7l1t48TOLBAVsZm4smpW", "RC", "7emK", "VnvWTQ3PSRLSSOUq71E5D", "jZ42e8scbVg896gjqaujwC7", "gj"};
        A05();
        A04 = VP.class.getSimpleName();
    }

    public VP(C3779Ym r1, YH r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    public static JSONArray A01(C3779Ym r2, JSONArray r3, JSONArray r4) {
        int r1 = 0;
        if (r3 == null) goto L5;
        int limit = r3.length();
        r1 = 0 + limit;
    L5:
        if (r4 == null) goto L8;
        int limit2 = r4.length();
        r1 = r1 + limit2;
    L8:
        return A02(r2, r3, r4, r1);
    }

    public static JSONArray A02(C3779Ym r19, JSONArray r20, JSONArray r21, int r22) {
        if (r20 != null) goto L5;
        return r21;
    L5:
        if (r21 != null) goto L7;
        return r20;
    L7:
        int r10 = r20.length();
        int r9 = r21.length();
        JSONArray r8 = new JSONArray();
        int debugIdx = 0;
        int limit = 0;
        JSONObject r5 = null;
        JSONObject r4 = null;
        double r17 = Double.MAX_VALUE;
        double r15 = Double.MAX_VALUE;
    L8:
        if (debugIdx < r10) goto L10;
        if (limit < r9) goto L10;
    L42:
        if (r22 <= 0) goto L45;
        if (r5 == null) goto L46;
        r8.put(r5);
        goto L45
    L46:
        if (r4 == null) goto L45;
        r8.put(r4);
    L45:
        return r8;
    L10:
        if (r22 <= 0) goto L42;
        String[] r14 = A03;
        if (r14[0].length() != r14[4].length()) goto L14;
        String[] r16 = A03;
        r16[7] = "aN";
        r16[3] = "P5";
        String r0 = A00(435, 4, 91);
        if (debugIdx >= r10) goto L25;
        if (r5 != null) goto L25;
        r5 = r20.getJSONObject(debugIdx);     // Catch: JSONException -> L19
        r17 = r5.getDouble(r0);     // Catch: JSONException -> L19
    L24:
        debugIdx = debugIdx + 1;
    L19:
        e = move-exception;
        if (r19.A04().A8z() == false) goto L23;
        Log.e(A04, A00(273, 33, 107) + debugIdx, e);
    L23:
        r5 = null;
        r17 = Double.MAX_VALUE;
    L25:
        if (limit >= r9) goto L34;
        if (r4 != null) goto L34;
        r4 = r21.getJSONObject(limit);     // Catch: JSONException -> L28
        r15 = r4.getDouble(r0);     // Catch: JSONException -> L28
    L33:
        limit = limit + 1;
    L28:
        e = move-exception;
        if (r19.A04().A8z() == false) goto L32;
        Log.e(A04, A00(306, 25, 59) + limit, e);
    L32:
        r4 = null;
        r15 = Double.MAX_VALUE;
    L34:
        if (r5 != null) goto L36;
        if (r4 == null) goto L8;
    L36:
        if (r5 != null) goto L38;
    L39:
        r8.put(r4);
        r4 = null;
        r15 = Double.MAX_VALUE;
    L40:
        r22 = r22 - 1;
        goto L8
    L38:
        if (r15 < r17) goto L39;
        r8.put(r5);
        r5 = null;
        r17 = Double.MAX_VALUE;
        goto L40
    L14:
        throw new RuntimeException();
    }

    private JSONObject A03() {
        JSONObject r5 = this.A01.A5z();
        JSONArray r4 = this.A01.A5y();
        if (Ij.A0P(this.A00) == false) goto L13;
        JSONArray r6 = C8C.A03(this.A00);
        if (r6 == null) goto L13;
        if (r6.length() <= 0) goto L13;
        C3779Ym r3 = this.A00;
        String[] r2 = A03;
        String r1 = r2[7];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L11;
        String[] r7 = A03;
        r7[1] = "DqeH9SIpXFi3b8zfs8mhzwqF8zVFhPmm";
        r7[2] = "TV1z9woSYeZeWz7dxNs9KlrMFeTbS55S";
        r4 = A01(r3, r6, r4);
        goto L13
    L11:
        throw new RuntimeException();
    L13:
        JSONObject r8 = null;
        if (r4 != null) goto L22;
    L21:
        return r8;
    L22:
        r8 = new JSONObject();     // Catch: JSONException -> L19
        if (r5 == null) goto L18;
        r8.put(A00(439, 6, 32), r5);     // Catch: JSONException -> L19
    L18:
        r8.put(A00(387, 6, 28), r4);     // Catch: JSONException -> L19
    L19:
        return null;
    }

    private JSONObject A04(int r7) {
        Pair<JSONObject, JSONArray> tokensAndEvents = this.A01.A89(r7);
        JSONObject r5 = (JSONObject) tokensAndEvents.first;
        JSONArray debugLogEvents = (JSONArray) tokensAndEvents.second;
        if (Ij.A0P(this.A00) == false) goto L9;
        int r2 = Ij.A08(this.A00);
        JSONArray r1 = C8C.A04(this.A00, r2);
        if (r1 == null) goto L9;
        if (r1.length() <= 0) goto L9;
        debugLogEvents = A02(this.A00, r1, debugLogEvents, r7 + r2);
    L9:
        JSONObject payload = null;
        if (debugLogEvents != null) goto L18;
    L17:
        return payload;
    L18:
        payload = new JSONObject();     // Catch: JSONException -> L15
        if (r5 == null) goto L14;
        payload.put(A00(439, 6, 32), r5);     // Catch: JSONException -> L15
    L14:
        payload.put(A00(387, 6, 28), debugLogEvents);     // Catch: JSONException -> L15
    L15:
        return null;
    }

    private void A06(String r2) {
        if (C8C.A0I(r2) == false) goto L6;
        C8C.A0B(this.A00, r2);
        return;
    L6:
        this.A01.A8m(r2);
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final JSONObject A4a() {
        int eventLimit = Ij.A0F(this.A00);
        if (eventLimit <= 0) goto L7;
        return A04(eventLimit);
    L7:
        return A03();
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final boolean A9A() {
        int eventCount = Ij.A0F(this.A00);
        if (eventCount >= 1) goto L5;
        return false;
    L5:
        int r1 = this.A01.A6z();
        int eventLimit = C8C.A00(this.A00);
        if ((r1 + eventLimit) <= eventCount) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final void AAi() {
        int r6 = this.A01.A4I(Ij.A0G(this.A00));
        if (r6 <= 0) goto L5;
        this.A00.A07().A9a(A00(379, 8, 100), C8A.A10, new C8B(A00(28, 44, 73) + r6));
    L5:
        C3779Ym r3 = this.A00;
        String[] r2 = A03;
        String r1 = r2[5];
        String r0 = r2[6];
        int attemptsExceededEventsCount = r1.length();
        int retryLimit = r0.length();
        if (attemptsExceededEventsCount == retryLimit) goto L10;
        String[] r4 = A03;
        r4[5] = "bzDkK7DGlCk2AgYUikBmx";
        r4[6] = "oAHu9PBino36rPxONmBwiLk";
        C8C.A0F(r3);
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final void ABI(JSONArray r11) {
        int r7 = r11.length();
        int r6 = 0;
    L3:
        if (r6 >= r7) goto L14;
        A06(r11.getJSONObject(r6).getString(A00(433, 2, 45)));     // Catch: JSONException -> L5
    L11:
        r6 = r6 + 1;
    L5:
        e = move-exception;
        if (this.A00.A04().A8z() == false) goto L11;
        String r5 = A04;
        String[] r2 = A03;
        String r1 = r2[5];
        String r0 = r2[6];
        int i = r1.length();
        int length = r0.length();
        if (i == length) goto L13;
        String[] r3 = A03;
        r3[1] = "UiT9WvgcUGvh4UJIWCcVV8uUv9KhPAuj";
        r3[2] = "iCLGRVxWINjUDSHIa5c9b6YKh720uR79";
        Log.e(r5, A00(108, 62, 122), e);
        goto L11
    L13:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final boolean ABJ(JSONArray r13) {
        String r2 = A00(27, 1, 40);
        boolean r11 = true;
        boolean r10 = Ij.A0P(this.A00);
        int r1 = 0;
    L4:
        if (r1 >= r13.length()) goto L42;
        JSONObject r6 = r13.getJSONObject(r1);     // Catch: JSONException -> L36
        String r3 = r6.getString(A00(433, 2, 45));     // Catch: JSONException -> L36
        if (A00(393, 26, 8).equals(r3) == false) goto L8;
        C3369Ih.A0R(this.A00).A2X(r6.getString(A00(419, 14, 47)));     // Catch: JSONException -> L36
        this.A00.A03().AAL();     // Catch: JSONException -> L36
    L41:
        r1 = r1 + 1;
        goto L4
    L8:
        int r9 = r6.getInt(A00(375, 4, 91));     // Catch: JSONException -> L36
        if (r9 == 1) goto L11;
        String r8 = A00(0, 13, 93);
        if (r9 < 1000) goto L26;
        if (r9 >= 2000) goto L26;
        if (this.A00.A04().A8z() == false) goto L25;
        Log.e(A04, A00(236, 37, 17) + r9 + r8 + r3 + r2);     // Catch: JSONException -> L36
    L25:
        A06(r3);     // Catch: JSONException -> L36
        r11 = false;
    L26:
        if (r9 < 2000) goto L41;
        if (r9 >= 3000) goto L41;
        if (this.A00.A04().A8z() == false) goto L33;
        Log.e(A04, A00(195, 41, 9) + r9 + r8 + r3 + r2);     // Catch: JSONException -> L36
    L33:
        if (this.A01.A53(r3) == true) goto L41;
        if (r10 == false) goto L41;
        C8C.A0D(r3);     // Catch: JSONException -> L36
        goto L41
    L11:
        if (this.A00.A04().A8z() == false) goto L16;
        String r0 = A00(170, 25, 122) + r3 + A00(13, 14, 116);     // Catch: JSONException -> L36
        String r7 = this.A01.A72(r3);     // Catch: JSONException -> L36
        if (r7 == null) goto L16;
        String r4 = A00(72, 36, 101) + r7;     // Catch: JSONException -> L36
    L16:
        if (this.A01.A53(r3) == true) goto L41;
        if (r10 == false) goto L41;
        C8C.A0D(r3);     // Catch: JSONException -> L36
    L36:
        e = move-exception;
        if (this.A00.A04().A8z() == false) goto L40;
        Log.e(A04, A00(331, 44, 82) + r1 + r2, e);
    L40:
        r11 = false;
        goto L41
    L42:
        return r11;
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final void ACo() {
        this.A01.A4J();
        C8C.A07(this.A00);
    }
}
