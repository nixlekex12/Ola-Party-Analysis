package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.database.Cursor;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C6G {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[2].charAt(14) != 'i') goto L6;
        String[] r2 = A01;
        r2[3] = "5u7aTW8yax3G";
        r2[6] = "UvSwr6xgQWJsIweShl";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 109);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A00 = new byte[]{118, 126, 115, 115, 124, 118, 96, 125, 123, 118, 123, 118, 40, 36, 37, Utf8.REPLACEMENT_BYTE, 46, 37, Utf8.REPLACEMENT_BYTE, 113, 100, 100, 40, 36, 38, 101, 45, 42, 40, 46, 41, 36, 36, 32, 101, 32, 42, Utf8.REPLACEMENT_BYTE, 42, 37, 42, 101, 59, 57, 36, 61, 34, 47, 46, 57, 101, 10, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 57, 34, 41, 62, Utf8.REPLACEMENT_BYTE, 34, 36, 37, 2, 47, 27, 57, 36, 61, 34, 47, 46, 57, 37, 32, 36, 32, 61, 22, 61, 59, 40, 42, 34, 32, 39, 46};
    }

    static {
        A01 = new String[]{"BBXCQ1c8lWMx5iTCFSjBAsNmZ8", "uWpSMDe8Dl1QwAjraNXmi3HjN39WCwvV", "Nl77HN8SOPKSqciG8lmOC8DFY50qabgT", "qKAuPB5zte0w", "tHnAlNrx5zeOSNOAYBdYTMmeA", "muO01a58leOoeMmtxXp9cvgd3", "skgH0VF5dzwRL9wPv5", "Mbe4svBdXamA1BIwkYK5rcxDOVieSFVl"};
        A02();
    }

    public static C6F A00(ContentResolver r14) {
        String r5 = A01(72, 14, 36);
        String r6 = A01(3, 9, 127);
        String r7 = A01(0, 3, 122);
        Cursor c = null;
        Cursor c2 = r14.query(AbstractC3431Ky.A00(A01(12, 60, 38)), new String[]{r7, r6, r5}, null, null, null);     // Catch: Throwable -> L15
        if (c2 != null) goto L6;
    L7:
        C6F r0 = new C6F(null, null, false);     // Catch: Throwable -> L15
        if (c2 == null) goto L10;
        c2.close();
    L10:
        return r0;
    L6:
        if (c2.moveToFirst() == false) goto L7;
        String r4 = c2.getString(c2.getColumnIndex(r7));     // Catch: Throwable -> L15
        String attributionId = c2.getString(c2.getColumnIndex(r6));     // Catch: Throwable -> L15
        C6F r1 = new C6F(r4, attributionId, Boolean.valueOf(c2.getString(c2.getColumnIndex(r5))).booleanValue());     // Catch: Throwable -> L15
        if (c2 == null) goto L14;
        c2.close();
    L14:
        return r1;
    L15:
        th = move-exception;
        if (0 == 0) goto L18;
        c.close();
    L18:
        throw th;
    }
}
