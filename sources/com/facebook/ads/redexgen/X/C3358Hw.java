package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3358Hw implements InterfaceC3598Rj {
    public static byte[] A05;
    public static String[] A06;
    public JSONObject A00;
    public JSONObject A01;
    public boolean A02;
    public final EnumC3599Rk A03;
    public final List<InterfaceC3600Rl> A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 27);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        if (A06[7].length() != 12) goto L5;
        A06[3] = "GbTE4j9vTw";
        A05 = new byte[]{58, 13, 22, 28, 20, 29, 88, 93, 11, 88, 28, 25, 12, 25, 88, 13, 8, 28, 25, 12, 29, 66, 114, 82, 82, 88, 28, 25, 12, 25, 88, 82, 82, 114, 93, 11, 114, 82, 82, 88, 30, 17, 22, 31, 29, 10, 8, 10, 17, 22, 12, 88, 82, 82, 114, 93, 11, 89, 110, 117, 127, 119, 126, 59, 115, 122, 104, 59, 117, 116, 59, 125, 114, 117, 124, 126, 105, 107, 105, 114, 117, 111, 32, 23, 12, 6, 14, 7, 66, 11, 17, 66, 12, 13, 22, 66, 16, 7, 3, 6, 27, 43, 46, 59, 46, 111, 114, 114, 111, 33, 58, 35, 35, 107, 100, 99, 106, 104, 127, 125, 127, 100, 99, 121, 45, 44, 48, 45, 99, 120, 97, 97, 125, 114, 117, 124, 126, 105, 107, 105, 114, 117, 111, 59, 38, 38, 59, 117, 110, 119, 119, 77, 86, 79, 79};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"yJwczGSbba5UrkwzZOW60Je1LUoZxQIl", "oZp", "SLRT1bjVboXCxkvYGWPu27FVIHxKKecJ", "WHpvXVjPup", "", "gRWAa43vtpEz38T6Kt4HiTmitjJp6SmI", "", "QpBNbg2dQWhW"};
        A01();
    }

    public C3358Hw(EnumC3599Rk r2) {
        this.A03 = r2;
        this.A04 = new ArrayList();
        this.A02 = false;
    }

    private boolean A02(JSONObject r6, JSONObject r7) {
        if (r6 != null) goto L7;
        if (r7 != null) goto L7;
        return false;
    L7:
        if (r6 == null) goto L9;
        if (r7 == null) goto L9;
        boolean r3 = AbstractC3597Ri.A02(r6, r7);
        String[] r2 = A06;
        String r1 = r2[0];
        String r4 = r2[2];
        if (r1.charAt(8) != r4.charAt(8)) goto L13;
        String[] r5 = A06;
        r5[4] = "";
        r5[6] = "";
        return true ^ r3;
    L13:
        throw new RuntimeException();
    L9:
        return true;
    }

    public final synchronized boolean A03(JSONObject r9, JSONObject r10) {
        monitor-enter(this);
        if (r9 == null) goto L37;
        if (r10 == null) goto L6;
    L10:
        if (r10 == null) goto L14;
        if (this.A03.A04() == true) goto L14;
        throw new IllegalArgumentException(A00(113, 19, 22));     // Catch: Throwable -> L38
    L14:
        if (A02(this.A01, r10) == false) goto L16;
    L17:
        this.A00 = r9;     // Catch: Throwable -> L38
        this.A01 = r10;     // Catch: Throwable -> L38
        this.A02 = true;     // Catch: Throwable -> L38
        Iterator<InterfaceC3600Rl> r1 = this.A04.iterator();     // Catch: Throwable -> L38
    L19:
        if (r1.hasNext() == false) goto L42;
        r1.next().A45();     // Catch: Throwable -> L38
        goto L19
    L42:
        Locale r6 = Locale.US;     // Catch: JSONException -> L41 Throwable -> L38
        String r0 = A00(0, 57, 99);     // Catch: JSONException -> L41 Throwable -> L38
        Object[] r5 = new Object[3];     // Catch: JSONException -> L41 Throwable -> L38
        r5[0] = this.A03;     // Catch: JSONException -> L41 Throwable -> L38
        JSONObject r2 = this.A00;     // Catch: JSONException -> L41 Throwable -> L38
        if (r2 != null) goto L29;
        String r3 = A00(151, 4, 56);     // Catch: JSONException -> L41 Throwable -> L38
    L24:
        r5[1] = r3;     // Catch: JSONException -> L41 Throwable -> L38
        JSONObject r4 = this.A01;     // Catch: JSONException -> L41 Throwable -> L38
        if (r4 != null) goto L28;
        String r7 = A00(151, 4, 56);     // Catch: JSONException -> L41 Throwable -> L38
    L27:
        r5[2] = r7;     // Catch: JSONException -> L41 Throwable -> L38
        String.format(r6, r0, r5);     // Catch: JSONException -> L41 Throwable -> L38
        goto L30
    L28:
        r7 = r4.toString(2);     // Catch: JSONException -> L41 Throwable -> L38
        goto L27
    L29:
        r3 = r2.toString(2);     // Catch: JSONException -> L41 Throwable -> L38
    L30:
        monitor-exit(this);
        return true;
    L16:
        if (A02(this.A00, r9) == true) goto L17;
        monitor-exit(this);
        return false;
    L6:
        if (this.A03.A04() == false) goto L10;
        throw new IllegalArgumentException(A00(132, 19, 0));     // Catch: Throwable -> L38
    L37:
        throw new IllegalArgumentException(A00(101, 12, 84));     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3598Rj
    public final synchronized void A3R(InterfaceC3600Rl r2) {
        monitor-enter(this);
        this.A04.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3598Rj
    public final synchronized JSONObject A6h() {
        monitor-enter(this);
        JSONObject r0 = this.A00;     // Catch: Throwable -> L9
        if (r0 == null) goto L8;
        monitor-exit(this);
        return r0;
    L8:
        throw new IllegalStateException(A00(82, 19, 121));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3598Rj
    public final synchronized JSONObject A75() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A03.A04() == false) goto L12;
        JSONObject r0 = this.A01;     // Catch: Throwable -> L13
        if (r0 == null) goto L10;
        monitor-exit(this);
        return r0;
    L10:
        throw new IllegalStateException(A00(82, 19, 121));     // Catch: Throwable -> L13
    L12:
        throw new IllegalStateException(A00(57, 25, 0));     // Catch: Throwable -> L13
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3598Rj
    public final EnumC3599Rk A7A() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3598Rj
    public final synchronized boolean A9C() {
        monitor-enter(this);
        boolean r0 = this.A02;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
