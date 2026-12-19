package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YC implements J0 {
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public C3779Ym A00;
    public YD A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 72);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{86, 16, 25, 4, 86, 19, 0, 19, 24, 2, Utf8.REPLACEMENT_BYTE, 18, 86, 115, 32, 38, 48, 48, 54, 32, 32, 53, 38, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 42, 125, 32, 34, 3, 10, 3, 18, 3, 2, 70, 3, 16, 3, 8, 18, 21, 70, 3, 30, 5, 3, 3, 2, 3, 2, 70, 20, 3, 18, 20, 31, 70, 10, 15, 11, 15, 18, 72, 70, 37, 9, 19, 8, 18, 92, 70, 65, 102, 110, 107, 98, 99, 39, 115, 104, 39, 119, 102, 117, 116, 98, 39, 102, 105, 39, 98, 113, 98, 105, 115, 39, 110, 105, 39, 98, 113, 98, 105, 115, 116, 39, 102, 117, 117, 102, 126, 39, 97, 104, 117, 39, 99, 110, 116, 119, 102, 115, 100, 111, 39, 97, 102, 110, 107, 114, 117, 98, 41, 112, 87, 95, 90, 83, 82, 22, 66, 89, 22, 70, 87, 68, 69, 83, 22, 87, 88, 22, 83, 64, 83, 88, 66, 22, 95, 88, 22, 83, 64, 83, 88, 66, 69, 22, 90, 95, 69, 66, 22, 65, 94, 83, 88, 22, 70, 68, 83, 70, 87, 68, 95, 88, 81, 22, 82, 95, 69, 70, 87, 66, 85, 94, 22, 70, 87, 79, 90, 89, 87, 82, 24, 7, 49, 38, 34, 49, 38, 116, 36, 38, 59, 55, 49, 39, 39, 49, 48, 116, 49, 34, 49, 58, 32, 29, 48, 116, 17, 39, 48, 52, 39, 48, 98, 48, 39, 54, 55, 48, 44, 39, 38, 98, 44, 45, 44, 111, 48, 39, 54, 48, 59, 35, 32, 46, 39, 98, 39, 48, 48, 45, 48, 98, 33, 45, 38, 39, 98, 88, 110, 121, 125, 110, 121, 43, 121, 110, 127, 126, 121, 101, 110, 111, 43, 121, 110, 127, 121, 114, 106, 105, 103, 110, 43, 110, 121, 121, 100, 121, 43, 104, 100, 111, 110, 43, 68, 127, 112, 115, 125, 116, 49, 101, 126, 49, 97, 112, 99, 98, 116, 49, 98, 116, 99, 103, 116, 99, 49, 99, 116, 98, 97, 126, 127, 98, 116, 49, 112, 101, 49, 97, 126, 98, 120, 101, 120, 126, 127, 49, 117, 121, 114, 115, 13, 30, 13, 6, 28, 27, 56, 59, Utf8.REPLACEMENT_BYTE, 42, 43, 44, 59, 115, 61, 49, 48, 56, 55, 57, 115, 59, 40, 59, 48, 42, 115, 51, Utf8.REPLACEMENT_BYTE, 57, 55, 61, 95, 92, 88, 77, 76, 75, 92, 102, 90, 86, 87, 95, 80, 94, 116, 121, 117, 98, 100, 104, 117, 99, 88, 99, 102, 115, 102, 101, 102, 116, 98, 60, 39, 35, 45, 38, 58, 33, 37, 43, 32, 17, 39, 42, 32, 59, Utf8.REPLACEMENT_BYTE, 49, 58, 39};
    }

    static {
        A03 = new String[]{"T62Ry0cHQcXSDxKL7NhTV4RGJa1EK", "DJGQMadZkB17LVbr", "iOkG4K13Hjl0NUqXuJlVUejicjlk1nzW", "33srKXABt3KwFUuhEJwkq3ZAZBzDwUgt", "PLu8UfSRSTd2rcgSm6FUEhoaf9WcktnC", "1tfjOobuNxYUsDgE6aIuCnswgchDbiIE", "3cN0JgpVgSdwOhRQcWnO1AlK5DQJr2L6", "ilEunU5aQdATmqkKFrVV7R1hAU4VbdID"};
        A01();
        A04 = YC.class.getSimpleName();
    }

    public YC(C3779Ym r1, YD r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    private void A02(Set<String> eventsToRetry, Set<String> eventsToDelete) {
        int r6 = this.A01.A0B(Ij.A0G(this.A00), eventsToRetry, eventsToDelete);
        if (r6 <= 0) goto L6;
        this.A00.A07().A9a(A00(405, 15, 79), C8A.A10, new C8B(A00(28, 44, 46) + r6));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final JSONObject A4a() {
        int r5 = Ij.A0F(this.A00);
        List<JSONObject> r6 = this.A01.A0C(r5);
        JSONObject r3 = new JSONObject();
        Iterator<JSONObject> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L14;
        JSONObject r7 = r8.next();
        String r1 = r7.optString(A00(420, 5, 0));     // Catch: JSONException -> L7
        String r4 = UUID.randomUUID().toString();     // Catch: JSONException -> L7
        r3.put(r4, r1);     // Catch: JSONException -> L7
        r7.put(A00(425, 8, 6), r4);     // Catch: JSONException -> L7
    L7:
        e = move-exception;
        C7k r9 = this.A00.A04();
        if (A03[2].charAt(22) != 'j') goto L19;
        A03[7] = "eMFgGe3BwzjIEwfr0eq56CqWHHfmSWyD";
        if (r9.A8z() == false) goto L4;
        Log.e(A04, A00(134, 72, 126), e);
    L19:
        throw new RuntimeException();
    L14:
        JSONArray r10 = new JSONArray(r6);
        if (Ij.A0P(this.A00) == false) goto L25;
        int r11 = Ij.A08(this.A00);
        JSONArray r12 = C8C.A04(this.A00, r11);
        if (A03[7].charAt(31) != 'D') goto L19;
        String[] r2 = A03;
        r2[3] = "31pn7rS79XEbH8v4aDva0zyRbLn9ex8z";
        r2[6] = "3BqVDGT4msLu1Rtl2iVh8DraLvTqVCKW";
        if (r12 == null) goto L25;
        int eventLimit = r12.length();
        if (eventLimit <= 0) goto L25;
        r10 = VP.A02(this.A00, r12, r10, r5 + r11);
    L25:
        JSONObject r13 = null;
        int eventLimit2 = r10.length();     // Catch: JSONException -> L33
        if (eventLimit2 <= 0) goto L32;
        r13 = new JSONObject();     // Catch: JSONException -> L33
        int eventLimit3 = r3.length();     // Catch: JSONException -> L33
        if (eventLimit3 <= 0) goto L31;
        r13.put(A00(433, 6, 28), r3);     // Catch: JSONException -> L33
    L31:
        r13.put(A00(357, 6, 32), r10);     // Catch: JSONException -> L33
    L32:
        return r13;
    L33:
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final boolean A9A() {
        if (this.A01.A0A() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final void AAi() {
        C8C.A0F(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final void ABI(JSONArray r9) {
        int r7 = r9.length();
        HashSet r6 = new HashSet(r7);
        int r5 = 0;
    L3:
        if (r5 >= r7) goto L13;
        JSONObject eventJson = r9.getJSONObject(r5);     // Catch: JSONException -> L8
        String r1 = eventJson.getString(A00(403, 2, 85));     // Catch: JSONException -> L8
        if (C8C.A0I(r1) == false) goto L7;
        C8C.A0B(this.A00, r1);     // Catch: JSONException -> L8
    L12:
        r5 = r5 + 1;
        goto L3
    L7:
        r6.add(r1);     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        if (this.A00.A04().A8z() == false) goto L12;
        Log.e(A04, A00(72, 62, 79), e);
        goto L12
    L13:
        A02(r6, new HashSet());
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final boolean ABJ(JSONArray r15) {
        String r4 = A00(27, 1, 70);
        boolean r13 = true;
        boolean r12 = Ij.A0P(this.A00);
        Set<String> eventsToDelete = new HashSet();
        HashSet r2 = new HashSet();
        int r1 = 0;
    L4:
        if (r1 >= r15.length()) goto L42;
        JSONObject r8 = r15.getJSONObject(r1);     // Catch: JSONException -> L36
        String r5 = r8.getString(A00(403, 2, 85));     // Catch: JSONException -> L36
        if (A00(363, 26, 22).equals(r5) == false) goto L8;
        C3369Ih.A0R(this.A00).A2X(r8.getString(A00(389, 14, 113)));     // Catch: JSONException -> L36
        this.A00.A03().AAL();     // Catch: JSONException -> L36
    L41:
        r1 = r1 + 1;
        goto L4
    L8:
        int r10 = r8.getInt(A00(353, 4, 94));     // Catch: JSONException -> L36
        if (r10 == 1) goto L11;
        String r9 = A00(0, 13, 62);
        if (r10 < 1000) goto L27;
        if (r10 >= 2000) goto L27;
        if (this.A00.A04().A8z() == false) goto L23;
        Log.e(A04, A00(272, 37, 67) + r10 + r9 + r5 + r4);     // Catch: JSONException -> L36
    L23:
        if (C8C.A0I(r5) == false) goto L25;
        C8C.A0B(this.A00, r5);     // Catch: JSONException -> L36
    L26:
        r13 = false;
        goto L41
    L25:
        r2.add(r5);     // Catch: JSONException -> L36
    L27:
        if (r10 < 2000) goto L41;
        if (r10 >= 3000) goto L41;
        if (this.A00.A04().A8z() == false) goto L33;
        Log.e(A04, A00(231, 41, 10) + r10 + r9 + r5 + r4);     // Catch: JSONException -> L36
    L33:
        eventsToDelete.add(r5);     // Catch: JSONException -> L36
        if (r12 == false) goto L41;
        C8C.A0D(r5);     // Catch: JSONException -> L36
        goto L41
    L11:
        if (this.A00.A04().A8z() == false) goto L13;
        String r0 = A00(206, 25, 28) + r5 + A00(13, 14, 27);     // Catch: JSONException -> L36
    L13:
        if (r12 == false) goto L15;
        C8C.A0D(r5);     // Catch: JSONException -> L36
    L15:
        eventsToDelete.add(r5);     // Catch: JSONException -> L36
    L36:
        e = move-exception;
        if (this.A00.A04().A8z() == false) goto L40;
        String eventId = A04;
        Log.e(eventId, A00(309, 44, 89) + r1 + r4, e);
    L40:
        r13 = false;
        goto L41
    L42:
        A02(r2, eventsToDelete);
        return r13;
    }

    @Override // com.facebook.ads.redexgen.X.J0
    public final void ACo() {
        this.A01.A4J();
        C8C.A07(this.A00);
    }
}
