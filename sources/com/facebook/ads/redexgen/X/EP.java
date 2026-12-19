package com.facebook.ads.redexgen.X;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EP extends AbstractC3776Yj<String> {
    public static byte[] A08;
    public static String[] A09;
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C31147o A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ Map A07;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A08, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 32);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A08 = new byte[]{-112, -115, -96, -115, -114, -115, -97, -111};
    }

    static {
        A09 = new String[]{"l", "T0JdG9ZEnLfTeCeftC9G7d8cUsVG3XZb", "aLcPLzyPnyiGnlL0eBnocVG2Im", "W3EwFUE7CvVeZV", "t2q4fu0Y0bIBimY2SigNyotMmunbmEsF", "TUpEXXUjgi8xLksArOVlucAVZCM", "AqOn5F5Mae0spU5kh0gbanyLcs", "chqW8UrgIl8Ef4OOKimE4h"};
        A02();
    }

    public EP(C31147o r1, String r2, String r3, int r4, double r5, double r7, String r9, Map r10) {
        this.A03 = r1;
        this.A06 = r2;
        this.A05 = r3;
        this.A02 = r4;
        this.A01 = r5;
        this.A00 = r7;
        this.A04 = r9;
        this.A07 = r10;
    }

    private final String A00() {
        String eventId = A01(0, 8, 12);
        C31147o.A02(this.A03).A07().A8l(this.A06);
        if (TextUtils.isEmpty(this.A05) == false) goto L5;
        return null;
    L5:
        C31147o.A06().lock();
        String[] r2 = A09;
        String r1 = r2[6];
        String r0 = r2[2];
        if (r1.length() != r0.length()) goto L8;
        String[] r3 = A09;
        r3[1] = "mqnyRlomjFPPGlBu5iJ3A4HRnrnsorAH";
        r3[4] = "vLAqNnzkqKgbXCY8NZfbbPBhHyGRm9s6";
        SQLiteDatabase r7 = null;
        r7 = this.A03.A0E();     // Catch: Exception -> L21 Throwable -> L33
        r7.beginTransaction();     // Catch: Exception -> L21 Throwable -> L33
        String r6 = C31147o.A03(this.A03).A0E(C31147o.A04(this.A03).A0C(this.A05), this.A02, this.A06, this.A01, this.A00, this.A04, this.A07);     // Catch: Exception -> L21 Throwable -> L33
        r7.setTransactionSuccessful();     // Catch: Exception -> L21 Throwable -> L33
        if (r7 != null) goto L13;
    L19:
        C31147o.A06().unlock();
        return r6;
    L13:
        if (r7.isOpen() == false) goto L19;
    L17:
        e = move-exception;
        C31147o.A02(this.A03).A07().A9a(eventId, C8A.A0z, new C8B(e));
        goto L19
    L15:
        if (r7.inTransaction() == false) goto L19;
        r7.endTransaction();     // Catch: Exception -> L17
        goto L19
    L33:
        th = move-exception;
        if (r7 != null) goto L36;
    L42:
        C31147o.A06().unlock();
        throw th;
    L36:
        if (r7.isOpen() == false) goto L42;
    L40:
        e = move-exception;
        C31147o.A02(this.A03).A07().A9a(eventId, C8A.A0z, new C8B(e));
        goto L42
    L38:
        if (r7.inTransaction() == false) goto L42;
        r7.endTransaction();     // Catch: Exception -> L40
    L21:
        e = move-exception;
        A01(C7q.A06);     // Catch: Throwable -> L33
        C31147o.A02(this.A03).A07().A9a(eventId, C8A.A0y, new C8B(e));     // Catch: Throwable -> L33
        if (r7 != null) goto L25;
    L31:
        C31147o.A06().unlock();
        return null;
    L25:
        if (r7.isOpen() == false) goto L31;
    L29:
        e = move-exception;
        C31147o.A02(this.A03).A07().A9a(eventId, C8A.A0z, new C8B(e));
        goto L31
    L27:
        if (r7.inTransaction() == false) goto L31;
        r7.endTransaction();     // Catch: Exception -> L29
        goto L31
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31167r
    public final /* bridge */ /* synthetic */ Object A03() {
        return A00();
    }
}
