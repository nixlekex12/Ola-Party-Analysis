package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3778Yl extends AbstractC31177s {
    public static byte[] A00;
    public static String[] A01;
    public static final C31137m A02 = null;
    public static final C31137m A03 = null;
    public static final C31137m A04 = null;
    public static final C31137m A05 = null;
    public static final C31137m A06 = null;
    public static final C31137m A07 = null;
    public static final C31137m A08 = null;
    public static final C31137m A09 = null;
    public static final C31137m A0A = null;
    public static final C31137m[] A0B = null;
    public static final String A0C = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 42);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{-102, -73, -102, -71, -92, -87, -81, -96, -94, -96, -83, -22, -35, -39, -28, -93, -107, -100, -107, -109, -92, 112, 122, 112, -106, -94, -97, -99, 112, -75, -58, -75, -66, -60, -61, 112, -89, -104, -107, -94, -107, 112, -11, -25, -18, -25, -27, -10, -62, 5, 17, 23, 16, 22, -54, -52, -53, -62, -24, -12, -15, -17, -62, 7, 24, 7, 16, 22, 21, -49, -64, -45, -49, -95, -110, -91, -95, 109, -99, -97, -106, -102, -114, -97, -90, 109, -104, -110, -90, -19, -34, -15, -19, -71, -21, -34, -33, -34, -21, -34, -25, -36, -34, -20, -71, 13, 8, 4, -2, 7, 12, -71, -24, -25, -71, -18, -23, -35, -38, -19, -34, -71, -36, -38, -20, -36, -38, -35, -34, -71, -24, -25, -71, -35, -34, -27, -34, -19, -34, -71, -21, -34, -20, -19, -21, -30, -36, -19, -17, 2, 2, -13, -5, -2, 2, -85, -88, -69, -88, -82, -65, -82, -73, -67, -88, -78, -83, -4, 13, -4, 5, 11, 10, -77, -75, -84, -78, -75, -84, -73, -68, -80, -94, -80, -80, -90, -84, -85, -100, -90, -95, -90, -104, -90, -90, -100, -94, -95, -110, -89, -100, -96, -104, -43, -54, -50, -58, -96, -101, -105, -111, -102, -117, -107, -112, -32, -27, -36, -47};
    }

    static {
        A01 = new String[]{"jrDlnlrK", "iy84zN2ZyMyHjuWhjHotEPEqpiKyPe89", "dhX4OOJDnXlCZP9pL8vYTq2cDSC1Ep0f", "V5wGJKV", "mjidYuf4", "f2fONlBHJxOBrlG7qLTpq6ivaaiBfV2e", "tNB7OhzIAdgb5rZvvS5ZVqcHEeMF5GsI", "2zYeFugNugInNaPrLN78SJaAZY8hyaCl"};
        A04();
        C31137m r14 = new C31137m(0, A00(159, 8, 31), A00(73, 16, 35));
        A04 = r14;
        C31137m r12 = new C31137m(1, A00(207, 8, 2), A00(89, 59, 111));
        A09 = r12;
        String r4 = A00(173, 8, 25);
        String r3 = A00(4, 7, 49);
        C31137m r10 = new C31137m(2, r4, r3);
        A05 = r10;
        String r5 = A00(215, 4, 66);
        String r2 = A00(69, 4, 81);
        C31137m r8 = new C31137m(3, r5, r2);
        A0A = r8;
        String r6 = A00(203, 4, 55);
        String r7 = A00(11, 4, 110);
        C31137m r9 = new C31137m(4, r6, r7);
        A08 = r9;
        C31137m r11 = new C31137m(5, A00(191, 12, 9), r7);
        A07 = r11;
        C31137m r13 = new C31137m(6, A00(181, 10, 19), r2);
        A06 = r13;
        C31137m r15 = new C31137m(7, A00(155, 4, 29), r2);
        A03 = r15;
        C31137m r1 = new C31137m(8, A00(148, 7, 100), r3);
        A02 = r1;
        C31137m[] r16 = {r14, r12, r10, r8, r9, r11, r13, r15, r1};
        A0B = r16;
        A0C = AbstractC31177s.A02(A00(167, 6, 109), r16);
    }

    public C3778Yl(C31147o r1) {
        super(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31177s
    public final String A06() {
        return A00(167, 6, 109);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31177s
    public final C31137m[] A0A() {
        return A0B;
    }

    public final Cursor A0B() {
        return A05().rawQuery(A00(42, 27, 120), null);
    }

    public final Cursor A0C() {
        return A05().rawQuery(A0C, null);
    }

    public final Cursor A0D(String r6) {
        return A05().rawQuery(A00(15, 27, 38) + A04.A01 + A00(0, 4, 80), new String[]{r6});
    }

    public final String A0E(String r8, int r9, String r10, double r11, double r13, String r15, Map<String, String> r16) throws SQLiteException {
        String r5 = UUID.randomUUID().toString();
        ContentValues r4 = new ContentValues(9);
        String eventId = A04.A01;
        r4.put(eventId, r5);
        String eventId2 = A09.A01;
        r4.put(eventId2, r8);
        r4.put(A05.A01, Integer.valueOf(r9));
        String eventId3 = A0A.A01;
        r4.put(eventId3, r10);
        r4.put(A08.A01, Double.valueOf(r11));
        r4.put(A07.A01, Double.valueOf(r13));
        String eventId4 = A06.A01;
        r4.put(eventId4, r15);
        String r1 = A03.A01;
        if (r16 == null) goto L9;
        String eventId5 = new JSONObject(r16).toString();
    L5:
        r4.put(r1, eventId5);
        if (A01[2].charAt(6) == '9') goto L11;
        String[] r2 = A01;
        r2[6] = "s3YvQaCKhotLBtEqHITMzm2bHxiojI5j";
        r2[5] = "6LuOsEhvTekWWK5Zi4EuC4VUkJbxKkeL";
        r4.put(A02.A01, 0);
        SQLiteDatabase r3 = A05();
        String eventId6 = A00(167, 6, 109);
        r3.insertOrThrow(eventId6, null, r4);
        return r5;
    L11:
        throw new RuntimeException();
    L9:
        eventId5 = null;
        goto L5
    }

    public final boolean A0F(String r8) {
        if (A05().delete(A00(167, 6, 109), A04.A01 + A00(0, 4, 80), new String[]{r8}) <= 0) goto L5;
        return true;
    L5:
        return false;
    }
}
