package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3881b3 extends C1F implements Serializable {
    public static byte[] A0B = null;
    public static String[] A0C = null;
    public static final long serialVersionUID = 3751287062553772011L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final String A08;
    public final ArrayList<Integer> A09;
    public final List<AbstractC3883b5> A0A;

    public static String A04(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0B, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A0C;
        if (r2[1].length() != r2[7].length()) goto L6;
        String[] r9 = A0C;
        r9[0] = "ksKrUe0otL7CQDvNz8iG7T5OcxZuVq1Y";
        r9[4] = "xaZ8PqWmutKQFInRkVw3BesrM2XhV7TN";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 107);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A05() {
        A0B = new byte[]{-17, -14, 1, -7, -2, -9, -1, 4, -11, 6, -9, 8, -9, 3, 9, 70, 75, 68, 76, 81, 72, 71, 66, 68, 71, 86, 66, 70, 82, 88, 81, 87, 76, 81, 74, 82, 87, 78, 77, 72, 74, 77, 92, 72, 86, 74, 97, 72, 77, 94, 91, 74, 93, 82, 88, 87, 74, 79, 72, 80, 85, 76, 75, 70, 72, 75, 90, 70, 93, 72, 89, 80, 76, 85, 91, -40, -35, -42, -34, -29, -34, -29, -36, -44, -37, -28, -25, -40, -38, -44, -21, -34, -38, -20, -44, -23, -34, -30, -38, -24, 61, 70, 60, 55, 59, 57, 74, 60, 55, 57, 77, 76, 71, 55, 59, 68, 71, 75, 61, 55, 76, 65, 69, 61, -26, -39, -28, -29, -26, -24, -45, -38, -35, -26, -25, -24, -45, -39, -41, -28, -31, -45, -29, -30, -32, -19, -27, -40, -29, -30, -27, -25, -46, -39, -36, -27, -26, -25, -46, -36, -32, -29, -27, -40, -26, -26, -36, -30, -31, -46, -30, -31, -33, -20, 11, 8, 4, 1, 12, -9, -2, 7, 10, -5, -3, -9, 14, 1, -3, 15, 59, 61};
    }

    static {
        A0C = new String[]{"Y1a5U13ty71QFnyeZB3YxisAAvg7l3fM", "vP", "roZ2Db2w31DgWTY1oGehTdyGNewX8eXS", "I2NTYMYLYsNyCs0logd6ULXXnbjyHCad", "3brQnbpmNBxYuH5lF741sBi9dGi0pOZr", "3fAMLw4w5Yud0wL2utfDbR4mKZlWQuB2", "wSrWvvXZ9ekOd4qM7VWdouqMZx6NVgDc", "r9"};
        A05();
    }

    public C3881b3(List<AbstractC3883b5> r4) {
        this.A09 = new ArrayList();
        this.A07 = false;
        this.A06 = false;
        this.A05 = false;
        this.A04 = A04(190, 2, 85);
        this.A0A = r4;
        this.A08 = UUID.randomUUID().toString();
    }

    public static C3881b3 A02(JSONObject r1, C3780Yn r2) throws JSONException {
        return A03(r1, r2, false);
    }

    public static C3881b3 A03(JSONObject r6, C3780Yn r7, boolean r8) throws JSONException {
        JSONArray r2 = r6.getJSONArray(A04(0, 3, 35));
        ArrayList r5 = new ArrayList(r2.length());
        int r1 = 0;
    L4:
        if (r1 >= r2.length()) goto L9;
        if (r8 == false) goto L8;
        r5.add(FU.A02(r2.getJSONObject(r1), r7));
    L7:
        r1 = r1 + 1;
        goto L4
    L8:
        r5.add(FS.A02(r2.getJSONObject(r1), r7));
        goto L7
    L9:
        C3881b3 r4 = new C3881b3(r5);
        JSONObject chainingParams = r6.getJSONObject(A04(3, 12, 43));
        r4.A04 = chainingParams.toString();
        int r9 = r5.size();
        r4.A01 = chainingParams.optInt(A04(15, 17, 120), r9);
        r4.A03 = chainingParams.optInt(A04(32, 24, 126), 0);
        r4.A02 = chainingParams.optInt(A04(100, 24, 109), 0);
        r4.A00 = chainingParams.optInt(A04(56, 19, 124), 2);
        r4.A0d(chainingParams);
        r4.A07 = chainingParams.optBoolean(A04(174, 16, 45), false);
        r4.A06 = chainingParams.optBoolean(A04(146, 28, 8), false);
        r4.A05 = chainingParams.optBoolean(A04(124, 22, 9), false);
        JSONArray r3 = chainingParams.optJSONArray(A04(75, 25, 10));
        if (r3 == null) goto L15;
        int r10 = 0;
    L13:
        if (r10 >= r3.length()) goto L15;
        r4.A09.add(Integer.valueOf(r3.optInt(r10, 0)));
        r10 = r10 + 1;
    L15:
        return r4;
    }

    @Override // com.facebook.ads.redexgen.X.C1F
    public final int A0F() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.C1F
    public final int A0G() {
        return this.A03 + this.A02;
    }

    public final int A0r() {
        return this.A00;
    }

    public final int A0s() {
        return this.A01;
    }

    public final int A0t() {
        return this.A02;
    }

    public final AbstractC3883b5 A0u() {
        if (this.A0A.isEmpty() == true) goto L10;
        AbstractC3883b5 r3 = this.A0A.get(0);
        if (A0C[3].charAt(30) != 'a') goto L7;
        String[] r2 = A0C;
        r2[0] = "kalcuJUd13OWB3p352R0B2fkOk5TQQvY";
        r2[4] = "xCP6b54EQCdUXuQWfLaOcoZzurPDdDGU";
        return r3;
    L7:
        throw new RuntimeException();
    L10:
        return null;
    }

    public final AbstractC3883b5 A0v(int r2) {
        return this.A0A.get(r2);
    }

    public final String A0w() {
        return this.A08;
    }

    public final String A0x() {
        return this.A04;
    }

    public final String A0y() {
        AbstractC3883b5 firstAdDataBundle = A0u();
        if (firstAdDataBundle != null) goto L5;
        return null;
    L5:
        return firstAdDataBundle.A12();
    }

    public final ArrayList<Integer> A0z() {
        return this.A09;
    }

    public final void A10(int r2) {
        this.A0A.remove(r2);
        this.A01--;
    }

    public final boolean A11() {
        if (this.A00 != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A12() {
        return this.A05;
    }

    public final boolean A13() {
        return this.A06;
    }

    public final boolean A14() {
        return this.A07;
    }
}
