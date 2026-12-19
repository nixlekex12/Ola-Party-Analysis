package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3771Ye extends KT {
    public static byte[] A05;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C31087f A01;
    public final /* synthetic */ AnonymousClass83 A02;
    public final /* synthetic */ C8B A03;
    public final /* synthetic */ String A04;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 120);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A05 = new byte[]{-37, -3, 30, 27, 46, 32, -39, 28, 43, 26, 44, 33, -39, 27, 30, 28, 26, 46, 44, 30, -39, 44, -2, 39, 47, 34, 43, 40, 39, 38, 30, 39, 45, -3, 26, 45, 26, 9, 43, 40, 47, 34, 29, 30, 43, -39, 39, 40, 45, -39, 34, 39, 35, 30, 28, 45, 30, 29, -46, -24, -19, -22, -97, -24, -14, -97, -19, -12, -21, -21, -96, 30, 33, 33, 38, 49, 38, 44, 43, 30, 41, 28, 38, 43, 35, 44, 45, 66, 45, 53, 56, 45, 46, 56, 49, 43, 48, 53, Utf8.REPLACEMENT_BYTE, 55, 43, Utf8.REPLACEMENT_BYTE, 60, 45, 47, 49, 62, 60, 62, 67, 64, 104, 91, 89, 101, 104, 90, 85, 90, 87, 106, 87, 88, 87, 105, 91, -18, -31, -19, -15, -31, -17, -16, -37, -27, -32, 44, 46, 27, 45, 50, 41, 30, 49, 51, 32, 50, 55, 46, 35, 29, 33, 45, 34, 35};
    }

    public C3771Ye(C31087f r1, String r2, int r3, C8B r4, AnonymousClass83 r5) {
        this.A01 = r1;
        this.A04 = r2;
        this.A00 = r3;
        this.A03 = r4;
        this.A02 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
    L41:
        t = move-exception;
        AnonymousClass84.A0G(t);
        return;
    L3:
        if (AnonymousClass84.A0K(this.A01, this.A04, this.A00, this.A03) == false) goto L5;
        return;
    L5:
        JD.A08(this.A01, J5.A0A.toString() + A00(0, 1, 41) + this.A04);     // Catch: Throwable -> L41
        Throwable r1 = this.A03.getCause();     // Catch: Throwable -> L41
        if (r1 == null) goto L37;
        String r3 = LW.A03(this.A01, r1);     // Catch: Throwable -> L41
    L9:
        if (Ij.A0V(this.A01) == false) goto L29;
        Map<String, String> r2 = this.A01.A03().A4n();     // Catch: Throwable -> L41
    L11:
        r2.put(A00(136, 7, 65), this.A04);     // Catch: Throwable -> L41
        r2.put(A00(143, 12, 70), String.valueOf(this.A00));     // Catch: Throwable -> L41
        JSONObject r5 = this.A03.A03();     // Catch: Throwable -> L41
        if (r5 == null) goto L15;
        r2.put(A00(71, 15, 69), r5.toString());     // Catch: Throwable -> L41
    L15:
        if (A00(106, 5, 99).equals(this.A04) == false) goto L17;
    L18:
        String r6 = this.A01.A03().A7F();     // Catch: Throwable -> L41
        if (r6 == null) goto L21;
        r2.put(A00(86, 20, 84), r6);     // Catch: Throwable -> L41
    L21:
        String r7 = this.A01.A0B();     // Catch: Throwable -> L41
        if (r7 != null) goto L24;
    L26:
        AnonymousClass82 r4 = (AnonymousClass82) AnonymousClass84.A03().get();     // Catch: Throwable -> L41
        if (r4 == null) goto L40;
        r4.AHD(r3, r2, this.A01);     // Catch: Throwable -> L41
        return;
    L40:
        AnonymousClass84.A0G(new RuntimeException(A00(58, 13, 7)));     // Catch: Throwable -> L41
        return;
    L24:
        if (TextUtils.isEmpty(r7) == true) goto L26;
        r2.put(A00(126, 10, 4), r7);     // Catch: Throwable -> L41
        goto L26
    L17:
        if (A00(111, 15, 126).equals(this.A04) == false) goto L21;
    L29:
        AnonymousClass83 r0 = this.A02;     // Catch: Throwable -> L41
        if (r0 == null) goto L33;
        r2 = r0.A6x();     // Catch: Throwable -> L41
        goto L11
    L33:
        if (AnonymousClass84.A02 == false) goto L35;
        AnonymousClass84.A0G(new RuntimeException(A00(1, 57, 65), this.A03));     // Catch: Throwable -> L41
        r2 = new HashMap();     // Catch: Throwable -> L41
        goto L11
    L35:
        r2 = this.A01.A03().A4n();     // Catch: Throwable -> L41
        goto L11
    L37:
        if (Ij.A0R(this.A01) == false) goto L39;
        C31087f r8 = this.A01;     // Catch: Throwable -> L41
        Throwable deLogExceptionCause = this.A03;     // Catch: Throwable -> L41
        r3 = LW.A03(r8, deLogExceptionCause);     // Catch: Throwable -> L41
        goto L9
    L39:
        r3 = A00(0, 0, 106) + this.A03.getMessage();     // Catch: Throwable -> L41
        goto L9
    }
}
