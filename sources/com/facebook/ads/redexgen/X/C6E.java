package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C6E {
    public static byte[] A00;
    public static String[] A01;
    public static final AtomicReference<C6C> A02 = null;
    public static final AtomicReference<String> A03 = null;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 52);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A00 = new byte[]{-98, -90, -95, -100, -84, -77, -94, -81, -81, -90, -95, -94, -95, -97, -88, -97, -84, -93, -99, -20, -25, -23, -28, -30, -14, -7, -24, -11, -11, -20, -25, -24};
    }

    static {
        A01 = new String[]{"zJ7sRo3sU3MwvYkxVq5sKXU", "uwqdBBQkb", "sk1pAaPClwmr1DZFuM4XEVJDjMgj4luU", "2DEAuAVf", "LM1sVeBw6DNfIdZzIYsj5hqYQDPEhJFy", "hYSBjzGCwuKpFZFqojmwIwdxMJLMCyYz", "BWOi5Qn34m6VEGTMmYfzcDYeX0GTjOOy", "rscTiGR64sMWr7IEiXLU0M2EjoTwZlLg"};
        A05();
        A02 = new AtomicReference();
        A03 = new AtomicReference(A04(0, 0, 68));
    }

    public static C6C A00() {
        C6C r3 = A02.get();
        if (A01[6].charAt(15) != 'M') goto L5;
        String[] r2 = A01;
        r2[3] = "GQnQs3ZS";
        r2[1] = "yTwJu7KeR";
        C6C r4 = r3;
        if (r4 != null) goto L12;
        C6C r5 = C6C.A00();
        String[] r6 = A01;
        String r1 = r6[3];
        String r0 = r6[1];
        if (r1.length() == r0.length()) goto L5;
        A01[0] = "yvynwBtI7EoQ7kGRkYf58OE";
        return r5;
    L12:
        return r4;
    L5:
        throw new RuntimeException();
    }

    public static C6C A01(C31087f r5, C6C r6) {
        if (r6 != null) goto L10;
    L5:
        return C6K.A00(r5);
    L7:
        t = move-exception;
        AnonymousClass89 r7 = r5.A07();
        int r4 = C8A.A1Q;
        C8B r3 = new C8B(t);
        r7.A9a(A04(12, 7, 6), r4, r3);
    L9:
        return r6;
    L10:
        if (TextUtils.isEmpty(r6.A03()) == false) goto L9;
        goto L5
    }

    public static C6C A02(C31087f r6, C6C r7, C6D r8) {
        C6F r5 = null;
    L9:
        th = move-exception;
        AnonymousClass89 r9 = r6.A07();
        int r4 = C8A.A1S;
        C8B r3 = new C8B(th);
        r9.A9a(A04(12, 7, 6), r4, r3);
    L11:
        if (r5 != null) goto L13;
    L15:
        if (r7 != null) goto L23;
        if (r5 != null) goto L18;
        return r7;
    L18:
        if (TextUtils.isEmpty(r5.A00) == false) goto L20;
        return r7;
    L20:
        return new C6C(r5.A00, r5.A02, C6B.A05);
    L23:
        return r7;
    L13:
        if (r5.A01 == null) goto L15;
        A03.set(r5.A01);
        r8.A05(r5.A01);
        goto L15
    L4:
        if (AbstractC3368Ig.A06(r6) == false) goto L11;
        if (r7 != null) goto L7;
    L8:
        r5 = C6G.A00(r6.getContentResolver());     // Catch: Throwable -> L9
        goto L11
    L7:
        if (TextUtils.isEmpty(r7.A03()) == false) goto L11;
        goto L8
    }

    public static String A03() {
        String attributionId = A03.get();
        if (attributionId == null) goto L5;
        return attributionId;
    L5:
        return A04(0, 0, 68);
    }

    public static void A06(C6D r2) {
        C6C r1 = r2.A02();
        A02.set(r1);
        A03.set(r2.A03());
    }

    public static void A07(C31087f r9) {
        C6D r6 = new C6D(r9);     // Catch: Throwable -> L24
        A06(r6);     // Catch: Throwable -> L24
        if (A08() == false) goto L5;
        return;
    L5:
        AtomicReference<C6C> r5 = A02;     // Catch: Throwable -> L24
        C6C r1 = r5.get();     // Catch: Throwable -> L24
        if (r1 != null) goto L8;
    L10:
        long r7 = -1;
    L12:
        if (r7 <= 0) goto L17;
        long cacheTS = System.currentTimeMillis();     // Catch: Throwable -> L24
        if ((cacheTS - r7) >= AbstractC3368Ig.A00(r9)) goto L17;
        return;
    L17:
        if (AbstractC3368Ig.A07(r9) == false) goto L19;
        C6C r2 = A01(r9, A02(r9, null, r6));     // Catch: Throwable -> L24
    L20:
        if (r2 != null) goto L22;
        return;
    L22:
        if (TextUtils.isEmpty(r2.A03()) == true) goto L30;
        r5.set(r2);     // Catch: Throwable -> L24
        r6.A04(r2);     // Catch: Throwable -> L24
        return;
    L30:
        return;
    L19:
        r2 = A02(r9, A01(r9, null), r6);     // Catch: Throwable -> L24
        goto L20
    L8:
        if (TextUtils.isEmpty(r1.A03()) == true) goto L10;
        r7 = r1.A01();     // Catch: Throwable -> L24
    L24:
        t = move-exception;
        AnonymousClass89 r8 = r9.A07();
        int r4 = C8A.A1R;
        C8B r3 = new C8B(t);
        r8.A9a(A04(12, 7, 6), r4, r3);
    }

    public static boolean A08() {
        boolean r6 = false;
        boolean updated = L0.A04();
        if (updated == true) goto L5;
    L11:
        boolean r3 = L0.A04();
        String[] r2 = A01;
        String r1 = r2[5];
        String r4 = r2[4];
        if (r1.charAt(29) == r4.charAt(29)) goto L22;
        A01[6] = "1QSggKSi3jrfAw1MbHCsavUz8mNGSj1M";
        if (r3 == false) goto L25;
    L15:
        String r5 = A04(19, 13, 79);
        boolean updated2 = L0.A05(r5);
        if (updated2 == false) goto L26;
        String r7 = L0.A01(r5);
        AtomicReference<C6C> r8 = A02;
        if (r7 == null) goto L21;
    L19:
        r8.set(new C6C(r7, false, C6B.A04));
        return true;
    L21:
        r7 = A04(0, 0, 68);
        goto L19
    L26:
        return r6;
    L25:
        return r6;
    L22:
        A01[6] = "SqTb5lTJEle7YRZML8ItyxwGEN07wws1";
        if (r3 == true) goto L15;
        return r6;
    L5:
        if (A01[0].length() != 23) goto L7;
        String[] r9 = A01;
        r9[3] = "OqjdKmMb";
        r9[1] = "Sbvi0a9C0";
        String r10 = A04(0, 12, 9);
        boolean updated3 = L0.A05(r10);
        if (updated3 == false) goto L11;
        A03.set(L0.A01(r10));
        r6 = true;
        goto L11
    L7:
        throw new RuntimeException();
    }
}
