package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.ads.internal.adreportingconfig.AdReportingReason;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2S {
    public static byte[] A01;
    public static String[] A02;
    public static final String[] A03 = null;
    public final C2Y A00;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 96);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A01 = new byte[]{-90, -45, -25, -8, -15, -90, -25, -22, -90, -25, -7, -90, -11, -20, -20, -21, -12, -7, -17, -4, -21, -90, -11, -8, -90, -17, -12, -25, -10, -10, -8, -11, -10, -8, -17, -25, -6, -21, -69, -34, -102, -30, -29, -34, -34, -33, -24, -88, -86, -51, -119, -37, -50, -39, -40, -37, -35, -50, -51, -105, 33, 62, 69, 73, -7, 78, 76, -7, 78, 71, 61, 62, 75, 76, 77, 58, 71, 61, -7, 80, 65, 58, 77, -7, 66, 76, -7, 65, 58, 73, 73, 62, 71, 66, 71, 64, 7, -7, 48, 65, 82, -7, 61, 72, 71, 0, 77, -7, 82, 72, 78, -7, 80, 58, 71, 77, -7, 77, 72, -7, 76, 62, 62, -7, 77, 65, 66, 76, 24, -54, -25, -18, -14, -94, -9, -11, -94, -9, -16, -26, -25, -12, -11, -10, -29, -16, -26, -94, -7, -22, -29, -10, -94, -21, -11, -94, -22, -29, -14, -14, -25, -16, -21, -16, -23, -80, -94, -39, -22, -5, -94, -21, -11, -94, -10, -22, -21, -11, -94, -21, -16, -29, -14, -14, -12, -15, -14, -12, -21, -29, -10, -25, -63, -61, -28, -33, -32, -101, -68, -33, 8, 28, 41, 28, 34, 32, -37, 28, 31, -37, 43, 45, 32, 33, 32, 45, 32, 41, 30, 32, 46, -72, -39, -118, -46, -45, -50, -49, -118, -53, -50, -118, -39, -38, -34, -45, -39, -40, -35, 19, 52, -27, 55, 42, 53, 52, 55, 57, -27, 38, 41, -27, 52, 53, 57, 46, 52, 51, 56, -37, -18, -7, -8, -5, -3, -87, -54, -19, -18, 0, 0, -69, 1, 0, 18, 0, 13, -69, -4, -1, 14, -69, 7, 4, 6, 0, -69, 15, 3, 4, 14, -56, -39, -22, -111, -46, -34, -111, -70, -111, -28, -42, -42, -38, -33, -40, -111, -27, -39, -38, -28, -80, 0, 22, 28, 25, -57, 26, 28, 9, 20, 16, 26, 26, 16, 22, 21, -57, 16, 26, -57, 21, 22, 30, -57, 9, 12, 16, 21, 14, -57, 25, 12, 29, 16, 12, 30, 12, 11, -43, -4, -2, -17, -14, -19, -15, -10, -3, -9, -15, -13, 1, -19, 3, 0, -9, -44, -39, -38, -35, -43, -29, -42, -33, -48, -39, -42, -46, -43, -38, -33, -40, 39, 44, 45, 48, 40, 54, 41, 50, 35, 51, 52, 56, 45, 51, 50, 55, 20, 23, 28, 23, 33, 22, 19, 18, 13, 18, 19, 33, 17, 32, 23, 30, 34, 23, 29, 28, 25, 28, 33, 28, 38, 27, 24, 23, 18, 27, 28, 23, 24, 18, 20, 23, 33, 36, 41, 36, 46, 35, 32, 31, 26, 45, 32, 43, 42, 45, 47, 26, 28, 31, -36, -35, -40, -39, -45, -43, -40, 49, 50, 45, 46, 40, 42, 45, 40, 45, 46, 60, 44, 59, 50, 57, 61, 50, 56, 55, 40, 41, 36, 37, 31, 33, 36, 31, 38, 47, 44, 44, 47, 55, 31, 53, 48, 31, 40, 37, 33, 36, 41, 46, 39, -26, -25, -30, -29, -35, -33, -30, -35, -19, -18, -14, -25, -19, -20, -15, 68, 57, 75, 76, 55, 77, 72, 60, 57, 76, 61, 60, 55, 76, 65, 69, 61, 75, 76, 57, 69, 72, -28, -40, -27, -40, -34, -36, -42, -40, -37, -42, -25, -23, -36, -35, -36, -23, -36, -27, -38, -36, -22, 61, 49, 62, 49, 55, 53, 47, 49, 52, 47, 64, 66, 53, 54, 53, 66, 53, 62, 51, 53, 67, 47, 69, 66, 57, -11, -4, -13, -13, -16, -15, -11, -22, -16, -17, -32, -11, -26, -7, -11, 74, 75, 79, 68, 74, 73, 58, 81, 60, 71, 80, 64, 53, 40, 51, 50, 53, 55, 34, 36, 39, -38, -51, -40, -41, -38, -36, -57, -55, -52, -57, -52, -51, -37, -53, -38, -47, -40, -36, -47, -41, -42, 22, 9, 20, 19, 22, 24, 3, 5, 8, 3, 10, 19, 16, 16, 19, 27, 3, 25, 20, 3, 12, 9, 5, 8, 13, 18, 11, 7, -6, 5, 4, 7, 9, -12, -10, -7, -12, 4, 5, 9, -2, 4, 3, 8, -41, -54, -43, -44, -41, -39, -50, -45, -52, 75, 60, 77, 51, 53, 65, 51, 61, 51, 71, 57, 57, 61, 66, 59, 51, 72, 60, 61, 71};
    }

    static {
        A02 = new String[]{"9okEwBsJnxm4XP2uMdCs1TTs0ipxbCrx", "KwR5WWC5sufK43WzM862skA54ooPALBv", "gy93sI55ZIYYvh5J8OUT9qm2p9", "dxYBmhUa98SUIpbIHX6MiqZ5bWUPty4B", "67xZp2aOxtSOd7RgrTL8HL2Ne7", "07dtCbgrw0W8dRsWClXlOnRD4KzojNVd", "fNc2y58JlCy0XZUWB5ryiRvO0DobwJiD", "gLrzPSgUGRY8V9c6gRfYWq9AMfEa3UYZ"};
        A06();
        A03 = new String[]{A02(452, 7, 20), A02(459, 19, LocationRequest.PRIORITY_NO_POWER), A02(478, 25, 96), A02(503, 15, 30), A02(613, 9, 99), A02(622, 21, 8), A02(643, 27, 68), A02(670, 17, 53), A02(540, 21, 23), A02(418, 16, 83), A02(434, 18, 91), A02(398, 20, 78), A02(696, 20, 116), A02(352, 14, 46), A02(561, 25, 112)};
    }

    public C2S(C2Y r1) {
        this.A00 = r1;
    }

    private String A00() {
        return A03(A02(478, 25, 96), A02(60, 69, 121));
    }

    private String A01() {
        return A03(A02(643, 27, 68), A02(129, 64, 34));
    }

    private String A03(String r5, String r6) {
        String r3 = this.A00.A85(r5, r6);
        if (r3 == null) goto L6;
        String value = A02(586, 4, 39);
        if (r3.equals(value) == false) goto L9;
        return r6;
    L9:
        return r3;
    L6:
        return r6;
    }

    public static List<C2W> A04(String r9) throws JSONException {
        if (TextUtils.isEmpty(r9) == true) goto L7;
        if (r9.equalsIgnoreCase(A02(586, 4, 39)) == true) goto L7;
        JSONArray r4 = new JSONArray(r9);
        List<AdReportingReason> children = new ArrayList();
        int r3 = 0;
    L10:
        if (r3 >= r4.length()) goto L20;
        JSONObject r8 = (JSONObject) r4.get(r3);
        C2W r6 = new C2W(r8.getInt(A02(601, 12, 123)), r8.getString(A02(590, 11, 33)), r8.optString(A02(366, 16, 17)));
        Iterator<C2W> r1 = A04(r8.optString(A02(382, 16, 100))).iterator();
    L13:
        if (r1.hasNext() == false) goto L15;
        r6.A06(r1.next());
        goto L13
    L15:
        children.add(r6);
        if (A02[0].charAt(8) == 'D') goto L19;
        A02[1] = "UoOnH9Hv65m0hYQCpY1Dh";
        r3 = r3 + 1;
        goto L10
    L19:
        throw new RuntimeException();
    L20:
        return children;
    L7:
        return new ArrayList();
    }

    public static Map<String, String> A05(String r8) {
        if (r8 != null) goto L5;
    L8:
        return null;
    L5:
        if (r8.isEmpty() == true) goto L8;
        if (r8.equals(A02(350, 2, 65)) == true) goto L8;
        HashMap r3 = new HashMap();
        JSONObject r4 = new JSONObject(r8);     // Catch: JSONException -> L25
        String[] r6 = A03;     // Catch: JSONException -> L25
        int r5 = r6.length;     // Catch: JSONException -> L25
        int r2 = 0;
    L11:
        if (r2 >= r5) goto L17;
        String r1 = r6[r2];     // Catch: JSONException -> L25
        if (r4.has(r1) == false) goto L15;
        r3.put(r1, r4.getString(r1));     // Catch: JSONException -> L25
        r2 = r2 + 1;     // Catch: JSONException -> L25
        goto L11
    L15:
        return null;
    L17:
        if (A04(r4.getString(A02(670, 17, 53))).size() != 0) goto L21;
        A08(C8A.A28, new C8B(A02(239, 20, 101)));     // Catch: JSONException -> L25
        return null;
    L21:
        if (A04(r4.getString(A02(503, 15, 30))).size() != 0) goto L24;
        A08(C8A.A25, new C8B(A02(221, 18, 10)));     // Catch: JSONException -> L25
        return null;
    L24:
        return r3;
    L25:
        e = move-exception;
        A08(C8A.A27, new C8B(e));
        return null;
    }

    private final void A07() {
        C3829aD r3 = this.A00.A5S();
        r3.A00(A02(518, 22, 120), 0);
        r3.A02();
    }

    public static void A08(int r4, C8B r5) {
        C3779Ym sdkContext = AbstractC31077e.A00();
        if (sdkContext == null) goto L6;
        sdkContext.A07().A9a(A02(687, 9, 5), r4, r5);
        return;
    }

    public final long A09() {
        return this.A00.A7K(A02(518, 22, 120), 0);
    }

    public final C2W A0A() {
        C2W r4 = new C2W(A00());
        Iterator<C2W> r1 = A04(A03(A02(503, 15, 30), A02(0, 0, 94))).iterator();     // Catch: JSONException -> L7
    L5:
        if (r1.hasNext() == false) goto L9;
        C2W hideAdParent = r1.next();     // Catch: JSONException -> L7
        r4.A06(hideAdParent);     // Catch: JSONException -> L7
    L9:
        return r4;
    L7:
        e = move-exception;
        A07();
        A08(C8A.A26, new C8B(e));
        goto L9
    }

    public final C2W A0B() {
        C2W r4 = new C2W(A01());
        Iterator<C2W> r1 = A04(A03(A02(670, 17, 53), A02(0, 0, 94))).iterator();     // Catch: JSONException -> L7
    L5:
        if (r1.hasNext() == false) goto L9;
        C2W reportAdParent = r1.next();     // Catch: JSONException -> L7
        r4.A06(reportAdParent);     // Catch: JSONException -> L7
    L9:
        return r4;
    L7:
        e = move-exception;
        A07();
        A08(C8A.A29, new C8B(e));
        goto L9
    }

    public final String A0C() {
        return A03(A02(352, 14, 46), A02(0, 0, 94));
    }

    public final String A0D() {
        return A03(A02(398, 20, 78), A02(312, 38, 71));
    }

    public final String A0E() {
        return A03(A02(418, 16, 83), A02(38, 10, 26));
    }

    public final String A0F() {
        return A03(A02(434, 18, 91), A02(48, 12, 9));
    }

    public final String A0G() {
        return A03(A02(459, 19, LocationRequest.PRIORITY_NO_POWER), A02(268, 23, 59));
    }

    public final String A0H() {
        return A03(A02(452, 7, 20), A02(193, 7, 27));
    }

    public final String A0I() {
        return A03(A02(561, 25, 112), A02(0, 0, 94));
    }

    public final String A0J() {
        return A03(A02(540, 21, 23), A02(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 21, 91));
    }

    public final String A0K() {
        return A03(A02(622, 21, 8), A02(0, 38, 38));
    }

    public final String A0L() {
        return A03(A02(613, 9, 99), A02(259, 9, 41));
    }

    public final String A0M() {
        return A03(A02(696, 20, 116), A02(291, 21, 17));
    }

    public final void A0N(String r8) {
        Map<String, String> r6 = A05(r8);
        if (r6 == null) goto L6;
        int r1 = r6.size();
        String[] r5 = A03;
        if (r1 != r5.length) goto L13;
        C3829aD r4 = this.A00.A5S();
        int r3 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r3) goto L10;
        String r7 = r5[r2];
        r4.A01(r7, r6.get(r7));
        r2 = r2 + 1;
        goto L8
    L10:
        r4.A00(A02(518, 22, 120), System.currentTimeMillis());
        r4.A02();
        return;
    L13:
        return;
    }

    public final boolean A0O(Context r8, boolean r9) {
        if (r9 == false) goto L5;
    L6:
        boolean r5 = true;
    L8:
        if (A09() <= 0) goto L14;
        boolean r0 = true;
    L10:
        if (r5 == false) goto L16;
        if (r0 == false) goto L17;
        return true;
    L17:
        return false;
    L16:
        return false;
    L14:
        r0 = false;
        goto L10
    L5:
        if (C3369Ih.A29(r8) == true) goto L6;
        r5 = false;
        goto L8
    }
}
