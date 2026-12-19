package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VL implements JF {
    public static byte[] A01;
    public final C3780Yn A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 65);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{117, 20, 22, 1, 0, 20, 25, 42, 1, 28, 24, 16, 6, 1, 20, 24, 5, 52, 59, 62, 50, 57, 35, 8, 54, 39, 62, 8, 33, 50, 37, 36, 62, 56, 57, 30, 18, 19, 9, 24, 19, 9, 71, 82, 82, 8, 15, 18, 21, 0, 13, 13, 62, 19, 4, 7, 4, 19, 19, 4, 19, 4, 30, 50, 14, 25, 17, 0, 2, 10, 0, 6, 4, 62, 15, 0, 12, 4};
    }

    public VL(C3780Yn r1) {
        this.A00 = r1;
    }

    public static /* synthetic */ boolean A02(VL r0, String r1, boolean r2, String r3, String r4, String r5, long r6) {
        return r0.A03(r1, r2, r3, r4, r5, r6);
    }

    private boolean A03(String r9, boolean r10, String r11, String r12, String r13, long r14) {
        this.A00.A0E().A9k(r9);
        PackageManager r1 = this.A00.getPackageManager();
        if (r1 != null) goto L6;
        this.A00.A0E().A9p(r9);
        return false;
    L6:
        ContentResolver r5 = this.A00.getContentResolver();
        if (r5 != null) goto L11;
        this.A00.A0E().A9m(r9);
        return false;
    L11:
        if (r1.resolveContentProvider(r9, 0) != null) goto L14;
        this.A00.A0E().A9l(r9);
        return false;
    L14:
        Uri r6 = Uri.parse(A00(35, 10, 60) + r9 + A00(0, 1, 27) + r11);
        ContentValues values = new ContentValues();
        values.put(A00(17, 18, 22), 1);
        values.put(A00(61, 5, 44), Boolean.valueOf(r10));
        values.put(A00(45, 16, 32), r12);
        values.put(A00(66, 12, 32), r13);
        values.put(A00(1, 16, 52), Long.valueOf(r14));
        r5.insert(r6, values);     // Catch: Exception -> L17 UnsupportedOperationException -> L19
        this.A00.A0E().A9r(r9);     // Catch: Exception -> L17 UnsupportedOperationException -> L19
        return true;
    L19:
        this.A00.A0E().A9o(r9);
        return false;
    L17:
        this.A00.A0E().A9n(r9);
        return false;
    }

    public final void A04(boolean r11, String r12, String r13, String r14, long r15, boolean r17) {
        this.A00.A0E().A9q();
        ExecutorC3452Lt.A06.execute(new VM(this, r11, r12, r13, r14, r15, r17));
    }
}
