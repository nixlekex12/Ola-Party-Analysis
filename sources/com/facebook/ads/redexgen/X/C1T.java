package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1T {
    public static int A06;
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public String A04;
    public LinkedList<Integer> A05;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 106);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A07 = new byte[]{70, 27, 12, 109, 60, 8, 31, 11, 15, 31, 20, 25, 3, 90, 57, 27, 10, 10, 19, 20, 29, 90, 62, 27, 14, 27, 64, 90, 20, 21, 20, 31, 90, 51, 20, 14, 31, 29, 31, 8, 90, 21, 25, 25, 15, 8, 8, 31, 20, 25, 31, 1, 11, 9, 24, 53, 62, 51, 34, 41, 32, 36, 53, 52, 15, 57, 52, 53, 57, 32, 7, 59, 57, 40, 40, 61, 60, 7, 57, 42, 42, 57, 33, 7, 52, 61, 54, Utf8.REPLACEMENT_BYTE, 44, 48, 104, 100, 100, 114, 117, 117, 98, 105, 100, 98, 116, 49, 36, 51, 40, 46, 37, 102, 113, 107, 106, 65, 113, 125, 125, 107, 108, 108, 123, 112, 125, 123, 65, 109, 123, 125, 109, 33, 54, 44, 45, 6, 41, 60, 43, 48, 54, 61, 29, 5};
    }

    static {
        A08 = new String[]{"Du56ltgKKs1OVAX5", "GkTmjkH3MPiTFcKSZdtZeP", "KEGdoxZZnAdDUnYCV96i9ePmYlw0nVcs", "eeVVi2jaa6aVR", "fQADRcl3z4I9sbyUvoxt9O6e4jXdGtkI", "3SSpimwT8orOGywmbz8JxKLw4xXAqR", "PizR3LI8tsUKIk44MqfkEczppTSirtIQ", "PpMlGdJ0WRh5qmood9xHloOk"};
        A03();
        A06 = 50;
    }

    public C1T(String r2) {
        this.A02 = 0;
        this.A05 = new LinkedList();
        this.A04 = r2;
    }

    public static int A00() {
        return A06;
    }

    private void A02() {
        long r5 = System.currentTimeMillis() / 1000;
    L4:
        if (this.A05.isEmpty() == true) goto L10;
        if (this.A05.peekFirst() == null) goto L14;
        long currentTime = this.A05.peekFirst().intValue();
        if ((r5 - currentTime) < this.A00) goto L15;
        this.A05.removeFirst();
        goto L4
    L15:
        return;
    L14:
        return;
    }

    public final void A04(int r1) {
        this.A02 = r1;
    }

    public final void A05(int r1, int r2, long r3, int r5) {
        this.A00 = r1;
        this.A01 = r2;
        this.A03 = r3;
        A06 = r5;
    }

    public final void A06(JSONArray r4) throws JSONException {
        int r2 = 0;
    L3:
        int idx = r4.length();
        if (r2 >= idx) goto L10;
        if ((r4.get(r2) instanceof Integer) == false) goto L9;
        this.A05.addLast((Integer) r4.get(r2));
        r2 = r2 + 1;
        goto L3
    L9:
        throw new JSONException(A01(4, 47, 16));
    }

    public final void A07(boolean r6) {
        if (r6 == false) goto L4;
        this.A05.addLast(Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
    L4:
        A02();
    }

    public final boolean A08() {
        if (this.A05.size() < this.A03) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A09() {
        if (((System.currentTimeMillis() / 1000) - ((long) this.A02)) > this.A01) goto L6;
        return true;
    L6:
        return false;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(A01(138, 1, 12));
        r3.append(A01(55, 12, 58));
        String r4 = A01(1, 1, 75);
        r3.append(r4);
        r3.append(this.A04);
        String r6 = A01(0, 1, 0);
        r3.append(r6);
        r3.append(A01(101, 6, 43));
        r3.append(r4);
        r3.append(this.A00);
        r3.append(r6);
        r3.append(A01(127, 11, 51));
        r3.append(r4);
        r3.append(this.A01);
        r3.append(r6);
        r3.append(A01(52, 3, 2));
        r3.append(r4);
        r3.append(this.A03);
        r3.append(r6);
        r3.append(A01(107, 20, 116));
        r3.append(r4);
        r3.append(this.A02);
        r3.append(r6);
        r3.append(A01(67, 23, 50));
        r3.append(r4);
        r3.append(A06);
        r3.append(r6);
        r3.append(A01(90, 11, 109));
        r3.append(A01(2, 2, 92));
        Iterator<Integer> r5 = this.A05.iterator();
    L3:
        boolean r7 = r5.hasNext();
        if (A08[1].length() != 22) goto L6;
        A08[7] = "ktnl640oaPGPfDqOI7";
        if (r7 == false) goto L12;
        r3.append(r5.next());
        if (r5.hasNext() == false) goto L3;
        r3.append(r6);
        goto L3
    L12:
        r3.append(A01(51, 1, 54));
        r3.append(A01(139, 1, 18));
        return r3.toString();
    L6:
        throw new RuntimeException();
    }
}
