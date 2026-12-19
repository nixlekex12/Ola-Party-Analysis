package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import com.facebook.ads.RewardData;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.Serializable;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C1F implements Serializable {
    public static String A0S = null;
    public static byte[] A0T = null;
    public static String[] A0U = null;
    public static final long serialVersionUID = -8352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public RewardData A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public final int A0R;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0T, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 56);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0T = new byte[]{111, 109, 97, 124, 109, 101, 107, 98, 101, 104, 49, 123, 105, 110, 83, 109, 121, 120, 99, 83, 126, 105, 104, 101, 126, 105, 111, 120, 44, 109, 111, 120, 101, 99, 98, 49, 109, 98, 104, 126, 99, 101, 104, 34, 101, 98, 120, 105, 98, 120, 34, 109, 111, 120, 101, 99, 98, 34, 90, 69, 73, 91, 44, 124, 109, 111, 103, 109, 107, 105, 49, 111, 99, 97, 34, 109, 98, 104, 126, 99, 101, 104, 34, 122, 105, 98, 104, 101, 98, 107, 44, 101, 98, 120, 105, 98, 120, 54, 35, 35, 124, 96, 109, 117, 34, 107, 99, 99, 107, 96, 105, 34, 111, 99, 97, 35, 127, 120, 99, 126, 105, 42, 40, 59, 38, 60, 58, 44, 37, 43, 32, 41, 33, 38, 23, 56, 41, 58, 41, 37, 59, 101, 106, 111, 101, 109, 89, 98, 99, 106, 103, 127, 89, 106, 105, 97, 97, 111, 104, 97, 89, 107, 117, 5, 10, 15, 5, 13, 57, 15, 7, 4, 57, 0, 15, 10, 18, 3, 20, 15, 8, 1, 57, 3, 8, 7, 4, 10, 3, 2, 80, 92, 94, 29, 85, 82, 80, 86, 81, 92, 92, 88, 29, 82, 87, 64, 29, 90, 93, 71, 86, 65, 64, 71, 90, 71, 90, 82, 95, 29, 80, 95, 90, 80, 88, 86, 87, 118, 103, 112, 116, 97, 124, 99, 112, 74, 116, 102, 74, 118, 97, 116, 74, 112, 123, 116, 119, 121, 112, 113, 86, 65, 94, 109, 90, 91, 86, 87, 109, 92, 83, 68, 91, 85, 83, 70, 91, 93, 92, 109, 87, 92, 83, 80, 94, 87, 86, 83, 68, 91, 104, 95, 68, 104, 82, 89, 86, 85, 91, 82, 83, 5, 18, 13, 62, 9, 24, 3, 19, 8, 5, 62, 4, 15, 0, 3, 13, 4, 5, 119, 106, 125, 114, 126, 122, 112, 76, 96, 119, 120, 76, 127, 114, 106, 118, 97, 76, 123, 103, 126, 127, 76, 102, 97, 127, 39, 44, 33, 48, 59, 50, 54, 39, 38, 29, 33, 50, 47, 64, 72, 72, 64, 75, 66, 120, 87, 75, 70, 94, 120, 79, 72, 84, 83, 120, 84, 83, 85, 78, 73, 64, Utf8.REPLACEMENT_BYTE, 56, 34, 51, 36, 53, 51, 38, 34, 9, 33, 51, 52, 9, Utf8.REPLACEMENT_BYTE, 56, 37, 34, 55, 58, 58, 9, 52, 35, 34, 34, 57, 56, 10, 13, 23, 6, 17, 16, 23, 10, 23, 10, 2, 15, 25, 0, 44, 4, 22, 17, 44, 26, 29, 0, 7, 18, 31, 31, 44, 17, 6, 7, 7, 28, 29, 94, 81, 68, 89, 70, 85, 84, 72, 69, 93, 10, 67, 75, 75, 67, 72, 65, 10, 71, 75, 73, 34, 53, 33, 37, 53, 35, 36, 15, 57, 52, 23, 0, 18, 4, 23, 1, 0, 1, 58, 19, 12, 1, 0, 10, 13, 10, 12, 23, 16, 25, 33, 10, 17, 33, 29, 22, 27, 29, 21, 33, 25, 17, 17, 25, 18, 27, 33, 14, 18, 31, 7, 33, 31, 11, 10, 17, 33, 12, 27, 26, 23, 12, 27, 29, 10, 121, 102, 106, 120, 110, 109, 102, 99, 102, 123, 118, 80, 108, 103, 106, 108, 100, 80, 102, 97, 102, 123, 102, 110, 99, 80, 107, 106, 99, 110, 118, 9, 22, 26, 8, 30, 29, 22, 19, 22, 11, 6, 32, 28, 23, 26, 28, 20, 32, 22, 17, 11, 26, 13, 9, 30, 19, 89, 79, 90, 77, 70, 113, 79, 64, 74, 113, 71, 64, 93, 90, 79, 66, 66, 113, 77, 90, 79, 113, 76, 91, 90, 90, 65, 64, 113, 75, 64, 79, 76, 66, 75, 74, 45, 59, 46, 57, 50, 5, 59, 52, 62, 5, 51, 52, 41, 46, 59, 54, 54, 5, Utf8.REPLACEMENT_BYTE, 52, 59, 56, 54, Utf8.REPLACEMENT_BYTE, 62, 38, 48, 37, 50, 57, 14, 48, Utf8.REPLACEMENT_BYTE, 53, 14, 56, Utf8.REPLACEMENT_BYTE, 34, 37, 48, 61, 61, 14, 55, 35, 62, 60, 14, 34, 37, 48, 35, 37, 14, 53, 52, 61, 48, 40, 49, 39, 50, 37, 46, 25, 39, 40, 34, 25, 47, 40, 53, 50, 39, 42, 42, 25, 41, 40, 25, 47, 40, 53, 50, 39, 40, 50, 25, 33, 39, 43, 35, 53, 25, 35, 40, 39, 36, 42, 35, 34};
    }

    public abstract int A0F();

    public abstract int A0G();

    static {
        A0U = new String[]{"nQEL7ltu", "3I3h", "XGwMyflu2SSmsRt1RfrJRUY9I72rnsF", "QYAlpzJzU24310l7paj9Ae15", "2mdfEFQBKkTooSy2QZ4PIVa2Ztt82faR", "LWmzkzhltJuYyEaTC5aoGJqcPz9GQgBs", "qY0", "qq9iBauleUUoVYq0iZ43n7I7uVpCZZUg"};
        A02();
    }

    public C1F() {
        String r3 = A01(0, 0, 100);
        this.A0C = r3;
        this.A01 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.A0B = r3;
        this.A0A = A01(438, 15, 28);
        this.A0F = r3;
    }

    public static C1F A00(JSONObject r5, C3780Yn r6) {
        boolean r4 = r5.has(A01(129, 12, 112));
        boolean r3 = false;
        JSONArray r0 = r5.optJSONArray(A01(121, 8, 113));
        if (r0 != null) goto L5;
    L7:
        C1F r1 = null;
        if (r4 == true) goto L16;
    L12:
        if (r1 != null) goto L14;
        r4 = false;
        r1 = FS.A02(r5, r6);
    L14:
        r1.A0e(r4);
        r1.A0B(r3);
        return r1;
    L16:
        r1 = C3881b3.A02(r5, r6);     // Catch: JSONException -> L10
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L12
    L5:
        if (r0.length() <= 0) goto L7;
        r3 = true;
        goto L7
    }

    private void A03(int r1) {
        this.A02 = r1;
    }

    private final void A04(long r1) {
        this.A03 = r1;
    }

    private void A05(String r1) {
        this.A06 = r1;
    }

    private void A06(String r1) {
        this.A07 = r1;
    }

    private void A07(String r1) {
        this.A0D = r1;
    }

    private void A08(JSONObject r2) {
        this.A0C = r2.toString();
    }

    private final void A09(boolean r1) {
        this.A0L = r1;
    }

    private final void A0A(boolean r1) {
        this.A0M = r1;
    }

    private final void A0B(boolean r1) {
        this.A0J = r1;
    }

    public final int A0C() {
        return this.A02;
    }

    public final int A0D() {
        return this.A0R;
    }

    public final int A0E() {
        return this.A00;
    }

    public final long A0H() {
        return this.A03;
    }

    public final long A0I() {
        return this.A04;
    }

    public final RewardData A0J() {
        return this.A05;
    }

    public final String A0K() {
        return A0S;
    }

    public final String A0L() {
        String r3 = this.A09;
        switch(r3.hashCode()) {
            case -1364000502: goto L22;
            case -1052618729: goto L13;
            case 604727084: goto L11;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L31;
            case 1: goto L29;
            case 2: goto L27;
            default: goto L6;
        };
    L6:
        String r4 = A01(0, 0, 100);
        if (A0U[1].length() != 4) goto L9;
        String[] r2 = A0U;
        r2[4] = "JJjM6PLcBsngjIhBbE4reT0wE3or2kJL";
        r2[7] = "FVmcFNC2hDJvIDmuBd4oyOix3HqDBQPX";
        return r4;
    L9:
        throw new RuntimeException();
    L27:
        return QO.A03.A02();
    L29:
        return QP.A04.A02();
    L31:
        return A01(190, 37, 11);
    L13:
        String[] r5 = A0U;
        String r1 = r5[2];
        String r6 = r5[0];
        if (r1.length() == r6.length()) goto L19;
        String[] r7 = A0U;
        r7[4] = "HVd6lECbTZwpNvPLKB49AFB2LODoRB5A";
        r7[7] = "XOoEMM0Y31wmGZ0mC74NUBXm297DQIjG";
        if (r3.equals(A01(432, 6, 8)) == false) goto L4;
    L17:
        r0 = 2;
        goto L5
    L19:
        if (r3.equals(A01(432, 6, 8)) == false) goto L4;
    L11:
        if (r3.equals(A01(399, 12, 91)) == false) goto L4;
        r0 = 0;
        goto L5
    L22:
        if (r3.equals(A01(463, 14, 93)) == false) goto L4;
        r0 = 1;
        goto L5
    }

    public final String A0M() {
        return this.A06;
    }

    public final String A0N() {
        return this.A07;
    }

    public final String A0O() {
        return this.A08;
    }

    public final String A0P() {
        return this.A09;
    }

    public final String A0Q() {
        return this.A0A;
    }

    public final String A0R() {
        return this.A0B;
    }

    public final String A0S() {
        return this.A0D;
    }

    public final String A0T() {
        return this.A0E;
    }

    public final String A0U() {
        return this.A0F;
    }

    public final JSONObject A0V() {
        return new JSONObject(this.A0C);
    L5:
        return new JSONObject();
    }

    public final void A0W(int r1) {
        this.A01 = r1;
    }

    public final void A0X(long r1) {
        this.A04 = r1;
    }

    public final void A0Y(RewardData r1) {
        this.A05 = r1;
    }

    public final void A0Z(String r1) {
        A0S = r1;
    }

    public final void A0a(String r1) {
        this.A08 = r1;
    }

    public final void A0b(String r1) {
        this.A09 = r1;
    }

    public final void A0c(String r1) {
        this.A0E = r1;
    }

    public final void A0d(JSONObject r6) {
        String r4 = A01(453, 10, LocationRequest.PRIORITY_LOW_POWER);
        String r3 = A01(0, 0, 100);
        A07(r6.optString(r4, r3));
        A06(r6.optString(A01(335, 13, 122)));
        A08(r6);
        A03(r6.optInt(A01(518, 31, 55), 0));
        A0W(r6.optInt(A01(549, 26, 71), 1000));
        A05(r6.optString(A01(309, 26, 43), r3));
        A0A(r6.optBoolean(A01(227, 23, 45), false));
        A09(r6.optBoolean(A01(163, 27, 94), false));
        this.A0H = r6.optBoolean(A01(277, 14, 15));
        this.A0I = r6.optBoolean(A01(291, 18, 89));
        this.A0G = r6.optBoolean(A01(250, 27, 10), true);
        this.A0P = r6.optBoolean(A01(611, 25, 98), false);
        this.A00 = r6.optInt(A01(636, 34, LocationRequest.PRIORITY_NO_POWER), -1);
        this.A0Q = r6.optBoolean(A01(670, 42, 126), false);
        this.A0O = r6.optBoolean(A01(575, 36, 22), false);
        this.A0N = r6.optBoolean(A01(371, 28, 110), false);
        this.A0B = r6.optString(A01(411, 21, 75), r3);
        A04(r6.optLong(A01(141, 22, 62), -1));
        if (TextUtils.isEmpty(this.A0B) == false) goto L7;
        String r5 = OC.A00();
        String[] r2 = A0U;
        String r1 = r2[3];
        String r0 = r2[6];
        if (r1.length() == r0.length()) goto L14;
        String[] r7 = A0U;
        r7[3] = "hnEXWAdLhVWcnFIzj2c95pGY";
        r7[6] = "Kkp";
        this.A0B = r5;
        goto L7
    L14:
        throw new RuntimeException();
    L7:
        String r8 = A01(477, 41, 70);
        String r9 = A01(0, 121, 52);
        if (A0U[1].length() == 4) goto L11;
        String[] r10 = A0U;
        r10[2] = "XaU6hHXQfaQDz3kzbxck6kRJ4tk6bqn";
        r10[0] = "oDjnwfDm";
        this.A0F = r6.optString(r8, r9);
        this.A0A = r6.optString(A01(161, 2, 0), A01(298, 10, 16));
        return;
    L11:
        String[] r11 = A0U;
        r11[2] = "C8MEdHxcpnYOOnUyVXAsRASaX6441HE";
        r11[0] = "AwkQQbt5";
        this.A0F = r6.optString(r8, r9);
        this.A0A = r6.optString(A01(348, 23, 31), A01(438, 15, 28));
    }

    public final void A0e(boolean r1) {
        this.A0K = r1;
    }

    public final boolean A0f() {
        return this.A0H;
    }

    public final boolean A0g() {
        return this.A0I;
    }

    public final boolean A0h() {
        return this.A0G;
    }

    public final boolean A0i() {
        return this.A0J;
    }

    public final boolean A0j() {
        return this.A0K;
    }

    public final boolean A0k() {
        return this.A0L;
    }

    public final boolean A0l() {
        return this.A0M;
    }

    public final boolean A0m() {
        if (Build.VERSION.SDK_INT >= 21) goto L5;
    L8:
        return false;
    L5:
        if (TextUtils.isEmpty(A0M()) == true) goto L8;
        return true;
    }

    public final boolean A0n() {
        return this.A0N;
    }

    public final boolean A0o() {
        return this.A0O;
    }

    public final boolean A0p() {
        return this.A0P;
    }

    public final boolean A0q() {
        return this.A0Q;
    }
}
