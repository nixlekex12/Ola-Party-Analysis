package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.UUID;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3777Yk extends AbstractC31177s {
    public static byte[] A00;
    public static final C31137m A01 = null;
    public static final C31137m A02 = null;
    public static final C31137m[] A03 = null;
    public static final String A04 = null;
    public static final String A05 = null;
    public static final String A06 = null;
    public static final String A07 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 36);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{19, 14, 19, 91, Utf8.REPLACEMENT_BYTE, 44, 45, 36, 45, 60, 45, 72, 46, 58, 39, 37, 72, 28, 7, 3, 13, 6, 27, 72, Utf8.REPLACEMENT_BYTE, 32, 45, 58, 45, 72, 38, 39, 60, 72, 45, 48, 33, 59, 60, 59, 72, 64, 59, 45, 36, 45, 43, 60, 72, 89, 72, 46, 58, 39, 37, 72, 13, 30, 13, 6, 28, 27, 72, Utf8.REPLACEMENT_BYTE, 32, 45, 58, 45, 72, 28, 7, 3, 13, 6, 27, 70, 8, 53, 46, 40, 61, 57, 36, 34, 35, 109, 58, 37, 40, 35, 109, 57, Utf8.REPLACEMENT_BYTE, 52, 36, 35, 42, 109, 57, 34, 109, 41, 40, 33, 40, 57, 40, 109, 46, 37, 36, 33, 41, 33, 40, 62, 62, 109, 57, 34, 38, 40, 35, 62, 99, 22, 49, 41, 62, 51, 54, 59, 127, 43, 48, 52, 58, 49, 113, 92, 77, 80, 92, 74, 91, 70, 74, 62, 78, 76, 87, 83, 95, 76, 71, 62, 85, 91, 71, 36, 55, 36, 47, 53, 50, 2, 25, 29, 19, 24, 25, 2, 6, 8, 3, 50, 4, 9, 80, 75, 79, 65, 74, 87};
    }

    static {
        A04();
        C31137m r4 = new C31137m(0, A00(170, 8, 73), A00(143, 16, 58));
        A02 = r4;
        C31137m r5 = new C31137m(1, A00(165, 5, 82), A00(139, 4, 44));
        A01 = r5;
        C31137m[] r3 = {r4, r5};
        A03 = r3;
        A07 = C3777Yk.class.getSimpleName();
        String r1 = A00(178, 6, 0);
        A05 = AbstractC31177s.A02(r1, r3);
        A06 = AbstractC31177s.A03(r1, r3, r5);
        A04 = A00(5, 71, 76) + r4.A01 + A00(0, 3, 23) + A00(159, 6, 101) + A00(4, 1, 53) + C3778Yl.A09.A01 + A00(3, 1, 86);
    }

    public C3777Yk(C31147o r1) {
        super(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31177s
    public final String A06() {
        return A00(178, 6, 0);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31177s
    public final C31137m[] A0A() {
        return A03;
    }

    public final Cursor A0B() {
        return A05().rawQuery(A05, null);
    }

    public final String A0C(String r9) throws IllegalArgumentException, SQLiteException {
        if (TextUtils.isEmpty(r9) == true) goto L23;
        Cursor r6 = null;
        r6 = A05().rawQuery(A06, new String[]{r9});     // Catch: Throwable -> L18
        if (r6.moveToNext() == false) goto L9;
        String r1 = r6.getString(A02.A00);     // Catch: Throwable -> L18
    L10:
        if (TextUtils.isEmpty(r1) == true) goto L14;
        if (r6 == null) goto L13;
        r6.close();
    L13:
        return r1;
    L14:
        String r5 = UUID.randomUUID().toString();     // Catch: Throwable -> L18
        ContentValues r2 = new ContentValues(2);     // Catch: Throwable -> L18
        r2.put(A02.A01, r5);     // Catch: Throwable -> L18
        r2.put(A01.A01, r9);     // Catch: Throwable -> L18
        A05().insertOrThrow(A00(178, 6, 0), null, r2);     // Catch: Throwable -> L18
        if (r6 == null) goto L17;
        r6.close();
    L17:
        return r5;
    L9:
        r1 = null;
    L18:
        th = move-exception;
        if (r6 == null) goto L21;
        r6.close();
    L21:
        throw th;
    L23:
        throw new IllegalArgumentException(A00(125, 14, 123));
    }

    public final void A0D(C3779Ym r6) {
        A05().execSQL(A04);     // Catch: SQLException -> L3
        return;
    L3:
        e = move-exception;
        if (r6.A04().A8z() == false) goto L11;
        Log.e(A07, A00(76, 49, LocationRequest.PRIORITY_NO_POWER), e);
        return;
    }
}
