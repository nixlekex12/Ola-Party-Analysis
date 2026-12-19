package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3883b5 extends C1F implements Serializable {
    public static JSONObject A0F = null;
    public static byte[] A0G = null;
    public static String[] A0H = null;
    public static final LinkedHashMap<String, String> A0I = null;
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C1C A05;
    public C1U A06;
    public C1X A07;
    public C29551a A08;
    public C29611g A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public final List<C1G> A0D;
    public final Map<String, String> A0E;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0G, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 60);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A09() {
        String[] r2 = A0H;
        String r1 = r2[2];
        String r3 = r2[1];
        if (r1.charAt(14) == r3.charAt(14)) goto L7;
        A0H[5] = "bfB1pGz3pHLReaUGKuLSmGsyYLYBAtW";
        A0G = new byte[]{40, 45, 22, 42, 33, 38, 32, 42, 44, 58, 22, 37, 32, 39, 34, 22, 60, 59, 37, 118, 121, 72, 123, 120, 112, 120, 72, 99, 110, 103, 114, 81, 69, 68, 95, 83, 92, 89, 83, 91, 111, 83, 95, 69, 94, 68, 84, 95, 71, 94, 111, 68, 89, 93, 85, 89, 77, 76, 87, 91, 84, 81, 91, 83, 103, 91, 76, 89, 103, 76, 81, 85, 93, 37, 49, 48, 43, 39, 40, 45, 39, 47, 27, 34, 40, 37, 50, 43, 54, 0, 2, 0, 11, 6, 60, 2, 16, 16, 6, 23, 16, 34, 32, 51, 46, 52, 50, 36, 45, 9, 2, 11, 3, 4, 53, 11, 14, 25, 53, 12, 24, 15, 27, 31, 15, 4, 9, 19, 102, 106, 104, 43, 99, 100, 102, 96, 103, 106, 106, 110, 43, 100, 97, 118, 43, 108, 107, 113, 96, 119, 118, 113, 108, 113, 108, 100, 105, 43, 99, 108, 107, 108, 118, 109, 90, 100, 102, 113, 108, 115, 108, 113, 124, 81, 70, 35, 52, 43, 24, 38, 55, 55, 24, 37, 40, 50, 41, 35, 24, 50, 53, 43, 52, 82, 86, 0, 85, 107, 83, 68, 107, 91, 66, 81, 70, 88, 85, 77, 107, 71, 81, 87, 65, 70, 81, 107, 64, 91, 95, 81, 90, 10, 0, 12, 13, 45, 42, 55, 48, 37, 40, 40, 27, 54, 33, 34, 33, 54, 54, 33, 54, 91, 92, 70, 87, 64, 65, 70, 91, 70, 91, 83, 94, 78, 67, 76, 70, 81, 65, 67, 82, 71, 73, 68, 92, 74, 80, 81, 108, 115, 110, 104, 110, 125, 117, 104, 50, 37, 55, 33, 50, 36, 37, 36, 31, 54, 41, 36, 37, 47, 59, 32, 39, 61, 36, 44, 23, 36, 39, 47, 23, 41, 38, 49, 23, 33, 41, 42, 23, 43, 36, 33, 43, 35, 23, 39, 38, 43, 45, 112, 109, 112, 104, 97, 25, 30, 0};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0H = new String[]{"1gqRR9im7tmNjhPy8NnQpjCX4rd8Ielc", "ZkOx7RNEMabKvQ7fgN15WIbWDw11JZFu", "ifeh8sROmLFDdOYqa0sy0eFfj5RHH1gU", "fnDzwAhU6GMUs0cCq2fTQuWEzv5lBJki", "OVtNfYqIZ80xqW4zrHdkYxbTKYgYXHc", "chIpxbYwiAOd1RIHlv8aEwW7ihQHRwI", "GnSiEcQE", "uApEYGhuY9oy1RN675k2bDQ9FUD4oA7y"};
        A09();
        A0I = new LinkedHashMap(10, 0.75f, false);
    }

    public AbstractC3883b5(List<C1G> r2) {
        this.A0B = false;
        this.A0C = false;
        this.A0E = new HashMap();
        this.A0D = r2;
    }

    public static String A06(String r1) {
        return A0I.get(r1);
    }

    private HashMap<String, String> A07(JSONObject r6) {
        JSONObject r4 = r6.optJSONObject(A05(175, 18, 123));
        HashMap<String, String> r3 = new HashMap();
        if (r4 != null) goto L5;
        return r3;
    L5:
        Iterator<String> nameItr = r4.keys();
    L7:
        if (nameItr.hasNext() == false) goto L9;
        String r1 = nameItr.next();     // Catch: JSONException -> L10
        r3.put(r1, r4.getString(r1));     // Catch: JSONException -> L10
        goto L7
    L9:
        return r3;
    }

    public static List<C1G> A08(JSONObject r3, C3780Yn r4, C1S r5) {
        JSONArray r1 = r3.optJSONArray(A05(101, 8, 125));
        if (r1 != null) goto L5;
    L8:
        List<AdInfo> adInfoList = new ArrayList();
        C1G r0 = C1G.A00(r3);
        r5.A3N(r0, r3);
        adInfoList.add(r0);
        return adInfoList;
    L5:
        if (r1.length() <= 0) goto L8;
        return C1O.A01(r1, r3, r4, r5);
    }

    private void A0A(int r1) {
        this.A00 = r1;
    }

    private final void A0B(int r1) {
        this.A04 = r1;
    }

    private void A0C(C1C r1) {
        this.A05 = r1;
    }

    private final void A0D(C1U r1) {
        this.A06 = r1;
    }

    private void A0E(C1X r1) {
        this.A07 = r1;
    }

    private final void A0F(C29551a r1) {
        this.A08 = r1;
    }

    private void A0G(C29611g r1) {
        this.A09 = r1;
    }

    private void A0H(String r1) {
        this.A0A = r1;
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

    public final int A0u() {
        return this.A03;
    }

    public final int A0v() {
        return this.A04;
    }

    public final C1C A0w() {
        return this.A05;
    }

    public final C1G A0x() {
        return this.A0D.get(0);
    }

    public final C1U A0y() {
        return this.A06;
    }

    public final C1X A0z() {
        return this.A07;
    }

    public final C29551a A10() {
        return this.A08;
    }

    public final C29611g A11() {
        return this.A09;
    }

    public final String A12() {
        return this.A0A;
    }

    public final String A13(String r2) {
        return this.A0E.get(r2);
    }

    public final List<C1G> A14() {
        return Collections.unmodifiableList(this.A0D);
    }

    public final void A15(MC r8) {
        String r5 = A0P();
        switch(r5.hashCode()) {
            case -1364000502: goto L12;
            case 604727084: goto L10;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L7;
            case 1: goto L8;
            default: goto L6;
        };
    L6:
        return;
    L7:
        r8.A43(A05(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 45, 57));
    L8:
        r8.A43(QP.A08.A02());
        return;
    L12:
        String[] r2 = A0H;
        String r1 = r2[2];
        String r3 = r2[1];
        if (r1.charAt(14) == r3.charAt(14)) goto L18;
        String[] r4 = A0H;
        r4[3] = "ynfghRupyY8lJ5WDqUPqAC0JO3E4ojqs";
        r4[0] = "OEwRxUcpVPGJQFz3LRrAkRkf0LWdVsmf";
        if (r5.equals(A05(276, 14, 124)) == false) goto L4;
        r0 = 1;
        goto L5
    L18:
        throw new RuntimeException();
    L10:
        if (r5.equals(A05(241, 12, 14)) == false) goto L4;
        r0 = 0;
        goto L5
    }

    public final void A16(JSONObject r7) {
        A0D(C1U.A00(r7.optJSONObject(A05(225, 16, 120))));
        A0F = r7.optJSONObject(A05(89, 12, 95));
        C1Z r4 = new C1Z().A06(r7.optString(A05(319, 5, 56)));
        String r1 = A05(221, 4, 95);
        if (r7.optJSONObject(r1) == null) goto L11;
        String r0 = r7.optJSONObject(r1).optString(A05(324, 3, 80));
    L5:
        A0F(r4.A05(r0).A04(r7.optString(A05(0, 19, 117))).A07(AbstractC29561b.A03(r7)).A08());
        JSONObject r5 = r7.optJSONObject(A05(262, 6, 25));
        JSONObject r6 = null;
        if (r5 == null) goto L12;
        String r3 = A05(268, 8, 32);
        if (A0H[5].length() != 31) goto L10;
        String[] r2 = A0H;
        r2[2] = "L9OC0yGJthGch16tOTqUcqcE9MnsMaz6";
        r2[1] = "n6CgIEssquLp46jPM2UWfBhL1rINMjIc";
        JSONObject layoutObject = r5.optJSONObject(r3);
    L14:
        C1P r8 = C1P.A01(layoutObject);
        if (r5 == null) goto L17;
        r6 = r5.optJSONObject(A05(253, 9, 30));
    L17:
        A0C(new C1C(r8, C1P.A01(r6)));
        A0G(AbstractC29561b.A01(r7));
        A0E(AbstractC29561b.A00(r7));
        A0A(r7.optInt(A05(19, 12, 43), 0));
        A0B(r7.optInt(A05(109, 19, 86), -1));
        this.A0E.putAll(A07(r7));
        this.A03 = r7.optInt(A05(55, 18, 4), 0);
        this.A01 = r7.optInt(A05(73, 16, 120), 1);
        this.A0C = r7.optBoolean(A05(290, 29, 116), false);
        this.A02 = r7.optInt(A05(31, 24, 12), this.A03);
        String r9 = r7.optString(A05(173, 2, 14));
        A0H(r9);
        A0I.put(r9, r7.optString(A05(193, 28, 8)));
        A0d(r7);
        return;
    L10:
        throw new RuntimeException();
    L12:
        layoutObject = null;
        goto L14
    L11:
        r0 = A05(0, 0, 70);
        goto L5
    }

    public final void A17(boolean r1) {
        this.A0B = r1;
    }

    public final boolean A18() {
        return this.A0B;
    }

    public final boolean A19() {
        return this.A0C;
    }
}
