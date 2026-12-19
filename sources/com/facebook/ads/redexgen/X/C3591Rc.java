package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3591Rc {
    public static RI A00;
    public static byte[] A01;
    public static String[] A02;
    public static final Set<String> A03 = null;
    public static final Set<String> A04 = null;
    public static final AtomicBoolean A05 = null;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 56);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A01 = new byte[]{36, 101, 110, 8, 85, 68, 11, 77, 77, 2, 127, 10, 123, 99, 73, 104, 8, 85, 98, 15, 86, 84, 94, 81, 8, 82, 77, 74, 8, 111, 85, 73, 81, 7, 48, 127, 32, 7, 58, 38, 2, Utf8.REPLACEMENT_BYTE, 42, 33, 62, 34, 103, 27, 33, 42, 8, 36, 58, 62, 126, 37, 26, 36, 99, 53, 30, Utf8.REPLACEMENT_BYTE, 113, 70, 13, 127, 119, 30, 59, 10, 123, 54, 3, 12, 43, 35, 38, 123, 61, Utf8.REPLACEMENT_BYTE, 59, 54, 62, 14, 10, 44, 53, 23, 0, 42, 14, 114, 69, 107, 64, 81, 82, 74, 87, 78, 76, 75, 66, 5, 71, 64, 67, 74, 87, 64, 5, 76, 75, 76, 81, 4, 113, 115, 113, 96, 31, 72, 71, 115, 75, 77, 98, 79, 2, 93, 72, 124, 123, 77, 71, 80, 124, 97, 28, 64, 89, 78, 100, 20, 35, 54, 62, 37, 39, 59, 54, 57, 50, 8, 58, 56, 51, 50, 8, 56, 57, 7, 12, 29, 30, 6, 27, 2, 19, 8, 61, 85, 32, 53, 9, 53, 13, 36, 94, 55, 82, 49, 49, 50, 3, 36, 23, 40, 21, 33, 47, 95, 11, 1, 54, 90, 109};
    }

    static {
        A02 = new String[]{"b", "jWWIi2TrnHAAyoG5itvaKpzBpE6rwsKb", "4piz2zd6PBPCOA5LKuru6huyc0Gk9hmI", "ThWxRwfxtMClt6xxWNEGrvPqHoOGiBgN", "VC0ltrZe3ujZ5yBmE9F34w5pTHRf8GMT", "g0Z7XyqsbnnTrD4DkPgr08gcmreNHhpx", "VVYGWntGozQ2sTcwE1XxLnyTeGzWkyyX", "XVqTwdXEkxL4UUDwn3dakWK60VTsxJd5"};
        A07();
        HashSet r4 = new HashSet();
        A03 = r4;
        HashSet r3 = new HashSet();
        A04 = r3;
        r4.add(A05(6, 29, 2));
        r3.add(A05(168, 29, 95));
        r3.add(A05(35, 29, 116));
        r3.add(A05(64, 29, 119));
        r3.add(A05(116, 29, 17));
        A05 = new AtomicBoolean();
    }

    public C3591Rc() {
    }

    public static RK A00(C31087f r1) {
        return A03(true, r1);
    }

    public static RK A01(C31087f r1) {
        return A02(true, r1);
    }

    public static RK A02(boolean r6, C31087f r7) {
        RO r4 = new RO();
        RR r5 = A04(r7);
        if (A0B(r7) == true) goto L6;
        r4.A02(A04);
        r4.A01(A03);
    L6:
        if (L0.A04() == false) goto L10;
        Map<String, String> r3 = L0.A02();
        String[] r2 = A02;
        String r1 = r2[2];
        String r8 = r2[1];
        if (r1.charAt(7) == r8.charAt(7)) goto L13;
        String[] r9 = A02;
        r9[5] = "6CjO7LbqJIONUadrRHmx0RuGBypxStir";
        r9[3] = "VKsjD9ddp6JrHwn0FL0Df9QGs7RhJ4JT";
        r5.A08(r3);
        goto L10
    L13:
        throw new RuntimeException();
    L10:
        C3403Jt r10 = RM.A00();
        RO networkModuleConfigurationBuilder = r4.A00(r5.A09());
        RO networkModuleConfigurationBuilder2 = networkModuleConfigurationBuilder.A03(r6).A04(r7.A04().A8z());
        return r10.A00(networkModuleConfigurationBuilder2.A05(), r7.A07(), ExecutorC3452Lt.A01());
    }

    public static RK A03(boolean r4, C31087f r5) {
        return RM.A00().A00(new RO().A03(r4).A00(A04(r5).A09()).A04(r5.A04().A8z()).A05(), r5.A07(), ExecutorC3452Lt.A01());
    }

    public static RR A04(C31087f r4) {
        A08(r4);
        RR r3 = new RR();
        if (A0B(r4) == false) goto L5;
    L6:
        r3.A02(360000).A04(120000);
    L7:
        r3.A03(C3369Ih.A09(r4)).A05(C3369Ih.A0B(r4)).A06(C3369Ih.A0C(r4));
        monitor-enter(C3591Rc.class);
        RI r1 = A00;     // Catch: Throwable -> L18
        if (r1 != null) goto L14;
    L16:
        monitor-exit(C3591Rc.class);     // Catch: Throwable -> L18
        return r3;
    L14:
        if ((r1 instanceof RI) == false) goto L16;
        r3.A07(r1);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L5:
        if (L0.A04() == true) goto L6;
        r3.A02(C3369Ih.A08(r4)).A04(C3369Ih.A0A(r4));
        goto L7
    }

    public static void A06() {
        A05.set(true);
    }

    public static void A08(C31087f r5) {
        if (A05.get() == true) goto L6;
        AnonymousClass89 r6 = r5.A07();
        int r4 = C8A.A21;
        C8B r3 = new C8B(A05(93, 23, 29));
        r6.A9a(A05(161, 7, 81), r4, r3);
        return;
    }

    public static synchronized void A09(RI r2) {
        monitor-enter(C3591Rc.class);
        A00 = r2;     // Catch: Throwable -> L7
        monitor-exit(C3591Rc.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static boolean A0A(C31087f r6) {
        int r5 = Build.VERSION.SDK_INT;
        String r2 = A05(145, 16, 111);
        if (r5 < 17) goto L5;
        int r3 = Settings.Global.getInt(r6.getContentResolver(), r2, 0);
        if (A02[0].length() != 1) goto L11;
        String[] r4 = A02;
        r4[2] = "6SlcDzdssqL5L6jmaJN4q0YtRJ9ZiIN0";
        r4[1] = "IhCDgNyX5tEXKuNPsF1SGphg5lyX1n5g";
        if (r3 == 0) goto L15;
        return true;
    L15:
        return false;
    L11:
        throw new RuntimeException();
    L5:
        if (Settings.System.getInt(r6.getContentResolver(), r2, 0) == 0) goto L7;
        return true;
    L7:
        return false;
    }

    public static boolean A0B(C31087f r3) {
        String r4 = r3.A04().A8F();
        if (TextUtils.isEmpty(r4) == true) goto L10;
        String urlPrefix = A05(3, 3, 30);
        if (r4.endsWith(urlPrefix) == true) goto L8;
        String urlPrefix2 = A05(0, 3, 50);
        if (r4.endsWith(urlPrefix2) == false) goto L10;
    L8:
        return true;
    L10:
        return false;
    }
}
