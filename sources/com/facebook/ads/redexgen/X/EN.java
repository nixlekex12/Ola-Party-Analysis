package com.facebook.ads.redexgen.X;

import android.database.Cursor;
import android.util.Log;
import android.util.Pair;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EN implements YH {
    public static byte[] A03;
    public static String[] A04;
    public boolean A00;
    public final C3779Ym A01;
    public final C31147o A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 85);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        String[] r2 = A04;
        String r1 = r2[7];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L7;
        String[] r3 = A04;
        r3[0] = "GUa5RhIL61d4FW3HWW0RBx9i";
        r3[1] = "4nKtohmUbY7tHai9z2t8ojCMJbrZv";
        A03 = new byte[]{62, 28, 19, 90, 9, 93, 25, 24, 17, 24, 9, 24, 93, 28, 9, 9, 24, 16, 13, 9, 14, 93, 24, 5, 30, 24, 24, 25, 24, 25, 93, 24, 11, 24, 19, 9, 14, 83, 16, 21, 7, 24, 21, 46, 59, 59, 42, 34, Utf8.REPLACEMENT_BYTE, 59, 127, 122, 111, 122, 16, 29, 50, 36, 50, 50, 40, 46, 47, 30, 40, 37, 32, 54, 32, 32, 58, 60, 61, 12, 39, 58, 62, 54, 76, 81, 85, 93, 20, 15, 11, 5, 14, Utf8.REPLACEMENT_BYTE, 9, 4, 127, 114, 123, 110};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"zSqnO64p11LQVC3SPrHTwk7q", "RQQcRArwNRw7pCFobI7zm4AECBhyO", "uX7W3VjoXSZ8mIic8tH9fb17VHeYN2EI", "VdQ4q", "h", "roUcO9bhLUMzgbi0", "6tdL5l5B64y16QievzXwm2hdxMIwTdT2", "M1EyYsdVjnJYnVOvo"};
        A04();
    }

    public EN(C3779Ym r2) {
        this.A00 = true;
        this.A01 = r2;
        this.A02 = new C31147o(r2);
    }

    private JSONArray A01(Cursor r7) throws JSONException {
        JSONArray r5 = new JSONArray();
        r7.moveToPosition(-1);
    L4:
        if (r7.moveToNext() == false) goto L10;
        JSONObject r4 = new JSONObject();
        String r3 = r7.getString(C3778Yl.A04.A00);
        r4.put(A00(54, 2, 44), r3);
        String r6 = r7.getString(C3778Yl.A09.A00);
        r4.put(A00(82, 8, 53), r6);
        String r8 = r7.getString(C3778Yl.A0A.A00);
        r4.put(A00(90, 4, 94), r8);
        String r9 = C3438Lf.A02(r7.getDouble(C3778Yl.A08.A00));
        r4.put(A00(78, 4, 109), r9);
        String r10 = C3438Lf.A02(r7.getDouble(C3778Yl.A07.A00));
        r4.put(A00(66, 12, 6), r10);
        String r11 = r7.getString(C3778Yl.A06.A00);
        r4.put(A00(56, 10, 20), r11);
        String r0 = r7.getString(C3778Yl.A03.A00);
        if (r0 == null) goto L9;
        JSONObject r12 = new JSONObject(r0);
    L8:
        r4.put(A00(50, 4, 78), r12);
        String r13 = r7.getString(C3778Yl.A02.A00);
        r4.put(A00(43, 7, 26), r13);
        String r14 = this.A01.A03().A7H();
        r4.put(A00(38, 5, 36), r14);
        r5.put(r4);
        goto L4
    L9:
        r12 = new JSONObject();
        goto L8
    L10:
        return r5;
    }

    private JSONArray A02(Cursor r7) throws JSONException {
        JSONArray r5 = new JSONArray();
        r7.moveToPosition(-1);
    L4:
        if (r7.moveToNext() == false) goto L10;
        JSONObject r4 = new JSONObject();
        String r3 = r7.getString(2);
        r4.put(A00(54, 2, 44), r3);
        String r6 = r7.getString(0);
        r4.put(A00(82, 8, 53), r6);
        String r8 = r7.getString(4);
        r4.put(A00(90, 4, 94), r8);
        String r9 = C3438Lf.A02(r7.getDouble(5));
        r4.put(A00(78, 4, 109), r9);
        String r10 = C3438Lf.A02(r7.getDouble(6));
        r4.put(A00(66, 12, 6), r10);
        String r11 = r7.getString(7);
        r4.put(A00(56, 10, 20), r11);
        String r0 = r7.getString(8);
        if (r0 == null) goto L9;
        JSONObject r12 = new JSONObject(r0);
    L8:
        r4.put(A00(50, 4, 78), r12);
        String r13 = r7.getString(9);
        r4.put(A00(43, 7, 26), r13);
        String r14 = this.A01.A03().A7H();
        r4.put(A00(38, 5, 36), r14);
        r5.put(r4);
        goto L4
    L9:
        r12 = new JSONObject();
        goto L8
    L10:
        return r5;
    }

    public static JSONObject A03(Cursor r6) throws JSONException {
        JSONObject r5 = new JSONObject();
    L4:
        if (r6.moveToNext() == false) goto L10;
        String r4 = r6.getString(C3777Yk.A02.A00);
        String r3 = r6.getString(C3777Yk.A01.A00);
        String[] r2 = A04;
        String r1 = r2[6];
        String r7 = r2[2];
        if (r1.charAt(14) != r7.charAt(14)) goto L8;
        String[] r8 = A04;
        r8[7] = "IfQdYzKY6vCyBSxPg";
        r8[5] = "fxZpsWnZoPKbT5Dt";
        r5.put(r4, r3);
        goto L4
    L8:
        throw new RuntimeException();
    L10:
        return r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31458v
    public final int A4I(int r7) {
        int r5 = 0;
        if (r7 > (-1)) goto L13;
    L9:
        this.A02.A0I();
        if (this.A00 == false) goto L12;
        this.A02.A0J();
    L12:
        return r5;
    L13:
        r5 = this.A02.A08(r7);     // Catch: Exception -> L5
    L5:
        e = move-exception;
        if (this.A01.A04().A8z() == false) goto L9;
        Log.e(YH.A00, A00(0, 38, 40), e);
        goto L9
    }

    @Override // com.facebook.ads.redexgen.X.C8w
    public final void A4J() {
        this.A02.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31458v
    public final boolean A53(String r2) {
        return this.A02.A0K(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31458v
    public final JSONArray A5y() {
        Cursor r2 = null;
        r2 = this.A02.A0A();     // Catch: Throwable -> L9 JSONException -> L13
        JSONArray r0 = null;
        if (r2.getCount() <= 0) goto L6;
        r0 = A01(r2);     // Catch: Throwable -> L9 JSONException -> L13
    L6:
        if (r2 == null) goto L8;
        r2.close();
    L8:
        return r0;
    L13:
        if (r2 == null) goto L19;
        r2.close();
        return null;
    L19:
        return null;
    L9:
        th = move-exception;
        if (r2 == null) goto L12;
        r2.close();
    L12:
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31458v
    public final JSONObject A5z() {
        Cursor r2 = null;
        r2 = this.A02.A0B();     // Catch: Throwable -> L9 JSONException -> L13
        JSONObject r0 = null;
        if (r2.getCount() <= 0) goto L6;
        r0 = A03(r2);     // Catch: Throwable -> L9 JSONException -> L13
    L6:
        if (r2 == null) goto L8;
        r2.close();
    L8:
        return r0;
    L13:
        if (r2 == null) goto L19;
        r2.close();
        return null;
    L19:
        return null;
    L9:
        th = move-exception;
        if (r2 == null) goto L12;
        r2.close();
    L12:
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31458v
    public final int A6z() {
        Cursor r2 = null;
        r2 = this.A02.A09();     // Catch: Throwable -> L9
        int r0 = 0;
        if (r2.moveToFirst() == false) goto L6;
        r0 = r2.getInt(0);     // Catch: Throwable -> L9
    L6:
        if (r2 == null) goto L8;
        r2.close();
    L8:
        return r0;
    L9:
        th = move-exception;
        if (r2 == null) goto L12;
        r2.close();
    L12:
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31458v
    public final String A72(String r6) {
        String r1 = null;
        Cursor r3 = this.A02.A0D(r6);
        if (r3 != null) goto L5;
    L12:
        return r1;
    L5:
        if (r3.moveToNext() == true) goto L7;
    L11:
        r3.close();
        goto L12
    L7:
        if (r3.getCount() <= 0) goto L11;
        C31137m r4 = C3778Yl.A0A;
        String[] r2 = A04;
        String r5 = r2[7];
        String eventType = r2[5];
        if (r5.length() == eventType.length()) goto L14;
        String[] r7 = A04;
        r7[3] = "VgiME";
        r7[4] = "4";
        String eventType2 = r4.A01;
        r1 = r3.getString(r3.getColumnIndex(eventType2));
        goto L11
    L14:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31458v
    public final Pair<JSONObject, JSONArray> A89(int r5) {
        Cursor r3 = null;
        r3 = this.A02.A0C(r5);     // Catch: JSONException -> L10 Throwable -> L14
        JSONArray events = null;
        JSONObject tokens = null;
        if (r3.getCount() <= 0) goto L6;
        tokens = A03(r3);     // Catch: JSONException -> L10 Throwable -> L14
        events = A02(r3);     // Catch: JSONException -> L10 Throwable -> L14
    L6:
        Pair<JSONObject, JSONArray> r0 = new Pair(tokens, events);     // Catch: JSONException -> L10 Throwable -> L14
        if (r3 == null) goto L9;
        r3.close();
    L9:
        return r0;
    L10:
        Pair<JSONObject, JSONArray> r1 = new Pair(null, null);     // Catch: Throwable -> L14
        if (r3 == null) goto L13;
        r3.close();
    L13:
        return r1;
    L14:
        th = move-exception;
        if (r3 == null) goto L17;
        r3.close();
    L17:
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31458v
    public final boolean A8m(String r2) {
        return this.A02.A0L(r2);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8t != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.C8w
    public final void AHE(C3385Iz r13, AbstractC31438t<String> r14) {
        this.A02.A0G(r13.A08(), r13.A05().A00, r13.A06().toString(), r13.A04(), r13.A03(), r13.A07(), r13.A09(), r14);
    }
}
