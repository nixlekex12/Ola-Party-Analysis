package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okio.Utf8;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2V {
    public static byte[] A03;
    public static String[] A04;
    public JA A00;
    public final List<String> A01;
    public final List<String> A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 71);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{106, 120, 66, 73, 67, 29, 17, 30, 17, 23, 21, 47, 17, 20, 47, 0, 2, 21, 22, 21, 2, 21, 30, 19, 21, 3, 60, 35, 39, 58, 60, 61, 32, 12, 32, 54, Utf8.REPLACEMENT_BYTE, 54, 48, 39, 54, 55, 52, 51, 38, 53, 51, 100, 98, 116, 99, 78, 123, 126, 100, 99, 127, 116, 104, 70, 89, 72, 110, 80, 92, 110, 88, 110, 66, 84, 84, 88, 95, 86, 110, 69, 89, 88, 66};
    }

    static {
        A04 = new String[]{"WaajtisyqSdmr5n0MmqvTq", "fdIaRasDBQ3mzQVC7YD5nGkHzZAmQvnJ", "WAxtNKI8ST0O8UsrAPtnvhIOfFZAxPRo", "iXpFblfpqQgQYwoemHyqPvk55iTf4XTw", "RtKJcmIp3WHhRmLDIsvrFFxbXoefOAJz", "sGysMZG", "ia7vWYD1O3n4XjJSJMs69oivtzC", "7HN0WjvVbr0DvNKb02v1a"};
        A01();
    }

    public C2V() {
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
    }

    public C2V(JA r2) {
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
        this.A00 = r2;
    }

    public final Map<String, String> A02() {
        HashMap r4 = new HashMap();
        String r3 = new JSONArray(this.A02).toString();
        r4.put(A00(47, 12, 86), r3);
        String r5 = new JSONArray(this.A01).toString();
        r4.put(A00(26, 16, 20), r5);
        return r4;
    }

    public final void A03() {
        this.A02.clear();
        this.A01.clear();
    }

    public final void A04() {
        this.A02.add(A00(5, 21, 55));
        JA r2 = this.A00;
        if (r2 == null) goto L6;
        r2.A04(J9.A0B, null);
        return;
    }

    public final void A05() {
        this.A02.add(A00(42, 5, 0));
    }

    public final void A06() {
        this.A02.add(A00(59, 20, 118));
        JA r2 = this.A00;
        if (r2 == null) goto L6;
        r2.A04(J9.A0C, null);
        return;
    }

    public final void A07(int r3) {
        this.A01.add(String.valueOf(r3));
    }

    public final void A08(C2U r6) {
        this.A02.add(r6.A02() + A00(1, 4, 96));
        JA r2 = this.A00;
        if (r2 == null) goto L6;
        r2.A04(J9.A09, null);
        return;
    }

    public final void A09(C2U r6, int r7) {
        this.A02.add(r6.A02() + A00(0, 1, 114) + r7);
    }

    public final boolean A0A() {
        if (this.A02.isEmpty() == false) goto L10;
        List<String> r3 = this.A01;
        if (A04[0].length() != 22) goto L7;
        String[] r2 = A04;
        r2[3] = "1yk3ZSNQ1BStxV76R0ws43k7I6sqjrng";
        r2[1] = "j3RusJXAZ4GZuuXU7mrgX9kSNDex5H9F";
        if (r3.isEmpty() == false) goto L10;
        return false;
    L7:
        throw new RuntimeException();
    L10:
        return true;
    }
}
