package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.84, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass84 {
    public static SparseIntArray A00;
    public static Executor A01;
    public static boolean A02;
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05;
    public static final List<Integer> A06 = null;
    public static final List<AnonymousClass85> A07 = null;
    public static final AtomicBoolean A08 = null;
    public static final AtomicInteger A09 = null;
    public static final AtomicReference<AnonymousClass82> A0A = null;
    public static final AtomicReference<AnonymousClass83> A0B = null;
    public static final AtomicReference<Boolean> A0C = null;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 39);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A04 = new byte[]{-93, -105, -40, -37, -37, -32, -21, -32, -26, -27, -40, -29, -64, -27, -35, -26, -105, -76, -105, -110, -122, -45, -53, -39, -39, -57, -51, -53, -122, -93, -122, 91, 79, -94, -92, -111, -93, -88, -97, -108, 114, -98, -109, -108, 79, 108, 79, 116, -66, -36, -23, -94, -17, -101, -25, -22, -30, -101, -65, -32, -35, -16, -30, -101, -64, -15, -32, -23, -17, -87, -101, -66, -22, -23, -17, -32, -13, -17, -101, -28, -18, -101, -23, -16, -25, -25, -87, 119, -93, -87, -94, -88, -103, -90, 110, 84, -79, -46, -49, -30, -44, -115, -48, -33, -50, -32, -43, -115, -49, -46, -48, -50, -30, -32, -46, -115, -36, -45, -115, -46, -29, -46, -37, -31, -115, -28, -42, -31, -43, -115, -32, -30, -49, -31, -26, -35, -46, -115, -86, -115, 108, -97, -118, -116, -116, -117, -116, -117, 71, -112, -107, 84, -108, -116, -108, -106, -103, -96, 71, -109, -106, -114, 71, -109, -112, -108, -112, -101, 72, 71, 115, -120, -102, -101, 71, -116, -99, -116, -107, -101, 97, 71, -108, -57, -78, -76, -65, -61, -72, -66, -67, 111, -109, -76, -79, -60, -74, 111, -108, -59, -76, -67, -61, 111, -58, -72, -61, -73, 111, -62, -60, -79, -61, -56, -65, -76, 111, -116, 111, -97, -46, -67, -65, -54, -50, -61, -55, -56, 122, -66, -49, -52, -61, -56, -63, 122, -58, -55, -63, -63, -61, -56, -63, 122, -66, -65, -68, -49, -63, 122, -65, -48, -65, -56, -50, -120, -27, 24, 3, 5, 16, 20, 9, 15, 14, -64, 19, 8, 15, 21, 12, 4, -64, 14, 15, 20, -64, 8, 1, 16, 16, 5, 14, -64, 8, 5, 18, 5, -50, -101, -105, -106, -54, -71, -66, -70, -61, -72, -70, -93, -70, -55, -52, -60, -57, -64, -28, 9, 1, 10, -69, -33, 0, -3, 16, 2, -69, -32, 17, 0, 9, 15, -69, 18, 4, 15, 3, -69, 14, 16, -3, 15, 20, 11, 0, -69, -40, -69, -53, -26, -26, -105, -28, -40, -27, -16, -105, -36, -19, -36, -27, -21, -22, -105, -26, -35, -105, -22, -20, -39, -21, -16, -25, -36, -105, -38, -26, -37, -36, -79, -105, -101, -99, -104, -99, -102, -83, -102, -104, -91, -88, -96, -96, -94, -89, -96, -21, -8, -3, -24, -19, -18, -3, -18, -20, -3, -14, -8, -9, -24, 0, -8, -24, -4, -14, -16, -9, -22, -11, -24, -19, -22, -3, -22, -24, -11, -8, -16, -16, -14, -9, -16, -62, -64, -62, -57, -60, -57, -58, -49, -62, -41, -56, -42, -41, -4, -3, -9, 4, 7, -1, -1, 1, 6, -1, -52, -37, -44, -44, -53, -46, -41, -34, -47, -51, -28, -49, -38, -41, -46, -49, -30, -41, -35, -36, 0, -9, 6, 9, 1, 4, -3};
    }

    static {
        A05 = new String[]{"lfqbOpCQc8eNVWWSF0ti", "aQ5ZOD0I", "7f7up0GBGRCd1p0enpCjG4lcj76", "dHBYXWbpLBdqteinvxBO5bOixoP3oT04", "DPNUUQYEctncegz3shse9IBb8Vdl47", "4q0rwT09y0cbatV7Yp", "6l64E9SK9p5G", "edaEIeRSccYYgTnyelVwcwdzoe4C2sfO"};
        A04();
        A00 = new SparseIntArray();
        A03 = false;
        A0B = new AtomicReference();
        A0A = new AtomicReference();
        A01 = Executors.newSingleThreadExecutor();
        A06 = Arrays.asList(new Integer[]{10, 50, 100, 1000});
        A07 = Collections.synchronizedList(new ArrayList());
        A09 = new AtomicInteger();
        A08 = new AtomicBoolean();
        A0C = new AtomicReference(false);
        A02 = false;
    }

    public AnonymousClass84() {
    }

    public static int A00(String r4, int r5, C31087f r6) {
        if (A01(465, 7, 107).equals(r4) == false) goto L8;
        if (C8A.A20 != r5) goto L8;
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L8:
        if (A01(422, 5, 56).equals(r4) == false) goto L11;
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L11:
        if (A01(445, 6, 63).equals(r4) == false) goto L14;
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L14:
        if (A01(386, 36, 98).equals(r4) == false) goto L18;
        return 50;
    L18:
        if (A01(371, 15, 18).equals(r4) == false) goto L22;
        return Ij.A05(r6);
    L22:
        if (A05[3].charAt(3) != 'Y') goto L24;
        A05[7] = "MSKlPe4okWTggpeViHGlBF3nlCraGBz9";
        return -1;
    L24:
        throw new RuntimeException();
    }

    public static /* synthetic */ List A02() {
        List<AnonymousClass85> r3 = A07;
        String[] r2 = A05;
        String r1 = r2[4];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L7;
        A05[1] = "TV2BvPAOYvnRV0R5I88rwwfNZOOU8";
        return r3;
    L7:
        throw new RuntimeException();
    }

    public static /* synthetic */ AtomicReference A03() {
        return A0A;
    }

    public static void A05(C31087f r5, int r6, int r7) {
        r5.A07().A9a(A01(435, 10, 113), C8A.A2X, new C8B(A01(338, 33, 80) + r6, A01(87, 9, 13) + r7));
    }

    @Deprecated
    public static void A06(C31087f r6, String r7, int r8, C8B r9) {
        if (r6 != null) goto L6;
        A0F(new RuntimeException(A01(48, 39, 84)));
        return;
    L6:
        AbstractC31077e.A01(r6.A01());
        if (A02 == true) goto L9;
    L17:
    L14:
        t = move-exception;
        A0F(t);
        return;
    L12:
        if (A0J(r6, r7, r8, Math.random(), r9) == false) goto L19;
        A09(r6, r7, r8, r9);     // Catch: Throwable -> L14
        return;
    L19:
        return;
    L9:
        if (r9.A01() != 0) goto L17;
        A0D(new RuntimeException(A01(96, 44, 70) + r7 + A01(31, 16, 8) + r8, r9));
        goto L17
    }

    @Deprecated
    public static void A07(C31087f r3, String r4, int r5, C8B r6) {
        r6.A05(2);     // Catch: Throwable -> L8
        r6.A0A(false);     // Catch: Throwable -> L8
        r6.A06(1);     // Catch: Throwable -> L8
        if (Ij.A0Q(r3) == false) goto L7;
        r6.A08(true);     // Catch: Throwable -> L8
    L6:
        A06(r3, r4, r5, r6);     // Catch: Throwable -> L8
        return;
    L7:
        r6.A08(false);     // Catch: Throwable -> L8
    L8:
        t = move-exception;
        A0F(t);
    }

    @Deprecated
    public static void A08(C31087f r1, String r2, int r3, C8B r4) {
        r4.A05(2);     // Catch: Throwable -> L4
        r4.A08(false);     // Catch: Throwable -> L4
        A06(r1, r2, r3, r4);     // Catch: Throwable -> L4
        return;
    L4:
        t = move-exception;
        A0F(t);
    }

    public static void A09(C31087f r8, String r9, int r10, C8B r11) {
        monitor-enter(AnonymousClass84.class);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (A03 == true) goto L14;
        int r3 = Ij.A01(r8);     // Catch: Throwable -> L16
        AtomicInteger r2 = A09;     // Catch: Throwable -> L16
        int threshold = r2.getAndIncrement();     // Catch: Throwable -> L16
        if (threshold >= (r3 - 1)) goto L12;
        A07.add(new AnonymousClass85(r9, r10, r11));     // Catch: Throwable -> L16
    L9:
        monitor-exit(AnonymousClass84.class);     // Catch: Throwable -> L16
        return;
    L12:
        if (r2.get() != r3) goto L9;
        A07.add(new AnonymousClass85(A01(435, 10, 113), C8A.A2U, new C8B(A01(140, 42, 0) + r9 + A01(47, 1, 19) + r10)));     // Catch: Throwable -> L16
        goto L9
    L14:
        A0A(r8, r9, r10, r11, true);     // Catch: Throwable -> L16
        goto L9
    }

    public static void A0A(C31087f r10, String r11, int r12, C8B r13, boolean r14) {
        AnonymousClass83 r9 = A0B.get();
        if (r9 != null) goto L5;
    L19:
        boolean r1 = false;
    L8:
        if (A08.get() == true) goto L10;
        if (r1 == true) goto L10;
    L13:
        C3771Ye r4 = new C3771Ye(r10, r11, r12, r13, r9);
        if (r14 == false) goto L17;
        A01.execute(r4);
        return;
    L17:
        r4.run();
        return;
    L10:
        int r3 = r13.A01();
        String r5 = A01(289, 17, 46);
        String r6 = A01(31, 16, 8);
        if (r3 != 0) goto L18;
        Log.e(r5, A01(182, 37, 40) + r11 + r6 + r12, r13);
        goto L13
    L18:
        Log.i(r5, A01(306, 32, 116) + r11 + r6 + r12 + A01(19, 12, 63) + r13.getMessage() + A01(0, 19, 80) + r13.A03());
        goto L13
    L5:
        if (r9.A9G() == false) goto L19;
        r1 = true;
        goto L8
    }

    public static /* synthetic */ void A0B(C31087f r0, String r1, int r2, C8B r3, boolean r4) {
        A0A(r0, r1, r2, r3, r4);
    }

    public static void A0C(C3779Ym r3, AnonymousClass83 r4, AnonymousClass82 r5, boolean r6) {
        A0A.set(r5);
        A0B.set(r4);
        A08.set(r6);
        monitor-enter(AnonymousClass84.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (A03 == true) goto L7;
        A03 = true;     // Catch: Throwable -> L9
        A01.execute(new C3772Yf(r3));     // Catch: Throwable -> L9
    L7:
        monitor-exit(AnonymousClass84.class);     // Catch: Throwable -> L9
    }

    public static void A0D(final RuntimeException r2) {
        if (A02 == false) goto L6;
        new Handler(Looper.getMainLooper()).post(new AnonymousClass81(r2));
        return;
    }

    @Deprecated
    public static void A0E(Throwable r3) {
        if (A02 == false) goto L6;
        A0D(new RuntimeException(A01(256, 33, 121), r3));
        return;
    }

    public static void A0F(Throwable r4) {
        Log.e(A01(289, 17, 46), A01(219, 37, 51), r4);
        if (A02 == false) goto L6;
        A0D(new RuntimeException(r4));
        return;
    }

    public static /* synthetic */ void A0G(Throwable r0) {
        A0F(r0);
    }

    public static boolean A0H(C31087f r2) {
        Boolean shouldSkipFunnelEventsForSession = A0C.get();
        if (shouldSkipFunnelEventsForSession == null) goto L8;
        if (shouldSkipFunnelEventsForSession.booleanValue() == false) goto L8;
        return false;
    L8:
        if (Ij.A0A(r2) == 0) goto L11;
        return true;
    L11:
        return false;
    }

    public static boolean A0I(C31087f r6) {
        Boolean shouldSkipFunnelEventsForSession = A0C.get();
        if (shouldSkipFunnelEventsForSession != null) goto L5;
    L7:
        double funnelEventLogProbability = 1.0d / ((double) Ij.A0A(r6));
        if (r6.A08().A00() > funnelEventLogProbability) goto L11;
        return true;
    L11:
        return false;
    L5:
        if (shouldSkipFunnelEventsForSession.booleanValue() == false) goto L7;
        return false;
    }

    public static boolean A0J(C31087f r12, String r13, int r14, double r15, C8B r17) {
        int r2 = Ij.A04(r12);     // Catch: Throwable -> L148
        if (r2 >= 1) goto L6;
        return false;
    L6:
        HashMap<String, Integer> r4 = Ij.A0M(r12);     // Catch: Throwable -> L148
        Set<String> r7 = r4.keySet();     // Catch: Throwable -> L148
        String r0 = r13 + A01(47, 1, 19) + r14;     // Catch: Throwable -> L148
        boolean r10 = r7.contains(r0);     // Catch: Throwable -> L148
        if (r10 == false) goto L24;
        Integer r1 = r4.get(r0);     // Catch: Throwable -> L148
        if (r1 == null) goto L11;
        int additionalDebugLoggingSamplingPercentage = r1.intValue();     // Catch: Throwable -> L148
    L12:
        if (additionalDebugLoggingSamplingPercentage != 0) goto L14;
        return false;
    L14:
        if (additionalDebugLoggingSamplingPercentage > 0) goto L16;
        int additionalDebugLoggingSamplingPercentage2 = Ij.A03(r12);     // Catch: Throwable -> L148
        if (additionalDebugLoggingSamplingPercentage2 >= 1) goto L22;
        return false;
    L22:
        double r3 = ((double) (r2 * additionalDebugLoggingSamplingPercentage2)) / 10000.0d;     // Catch: Throwable -> L148
    L27:
        double r8 = r12.A08().A00();     // Catch: Throwable -> L148
        if (A01(422, 5, 56).equals(r13) == false) goto L47;
        if (r12.A04().A8z() == false) goto L32;
        return true;
    L32:
        int additionalDebugLoggingSamplingPercentage3 = Ij.A06(r12);     // Catch: Throwable -> L148
        if (additionalDebugLoggingSamplingPercentage3 != 0) goto L35;
        return false;
    L35:
        if (additionalDebugLoggingSamplingPercentage3 <= 0) goto L47;
        double r6 = 1.0d / ((double) additionalDebugLoggingSamplingPercentage3);     // Catch: Throwable -> L148
        if (r10 == false) goto L43;
        if (r8 > (r6 * r3)) goto L153;
        return true;
    L153:
        return false;
    L43:
        if (r8 > r6) goto L154;
        return true;
    L154:
        return false;
    L47:
        if (A01(465, 7, 107).equals(r13) == false) goto L69;
        if (C8A.A20 != r14) goto L69;
        if (A08.get() == true) goto L54;
        int additionalDebugLoggingSamplingPercentage4 = Ij.A0E(r12);     // Catch: Throwable -> L148
    L55:
        if (additionalDebugLoggingSamplingPercentage4 != 0) goto L57;
        return false;
    L57:
        if (additionalDebugLoggingSamplingPercentage4 <= 0) goto L69;
        double r9 = 1.0d / ((double) additionalDebugLoggingSamplingPercentage4);     // Catch: Throwable -> L148
        if (r10 == false) goto L65;
        if (r8 > (r9 * r3)) goto L155;
        return true;
    L155:
        return false;
    L65:
        if (r8 > r9) goto L156;
        return true;
    L156:
        return false;
    L54:
        additionalDebugLoggingSamplingPercentage4 = 1;
    L69:
        if (A01(427, 8, 60).equals(r13) == false) goto L73;
        return true;
    L73:
        if (A01(445, 6, 63).equals(r13) == false) goto L118;
        if (Ij.A0S(r12) == false) goto L79;
        if (r17.A0C() == false) goto L79;
    L110:
        if (r10 == true) goto L112;
        return true;
    L112:
        if (r15 < (1.0d - r3)) goto L159;
        return true;
    L159:
        return false;
    L79:
        if (r17.A00() == 1) goto L110;
        if (r17.A00() != 2) goto L84;
        return false;
    L84:
        AtomicReference<Boolean> r5 = A0C;     // Catch: Throwable -> L148
        Boolean r11 = r5.get();     // Catch: Throwable -> L148
        if (r11 != null) goto L87;
    L89:
        int additionalDebugLoggingSamplingPercentage5 = Ij.A0A(r12);     // Catch: Throwable -> L148
        if (additionalDebugLoggingSamplingPercentage5 != 0) goto L93;
        r5.set(true);     // Catch: Throwable -> L148
        return false;
    L93:
        if (additionalDebugLoggingSamplingPercentage5 <= 0) goto L118;
        double r16 = 1.0d / ((double) additionalDebugLoggingSamplingPercentage5);     // Catch: Throwable -> L148
        if (r10 == false) goto L106;
        double r18 = r16 * r3;
        if (A05[7].charAt(14) == 'T') goto L104;
        A05[1] = "";
        if (r8 > r18) goto L102;
        return true;
    L102:
        return false;
    L104:
        throw new RuntimeException();
    L106:
        if (r8 > r16) goto L109;
        return true;
    L109:
        return false;
    L87:
        if (r11.booleanValue() == false) goto L89;
        return false;
    L118:
        if (A01(451, 14, 71).equals(r13) == true) goto L120;
        boolean r19 = true;
    L145:
        if (r15 < (1.0d - r3)) goto L147;
        return r19;
    L147:
        return false;
    L120:
        if (r12.A04().A8z() == false) goto L123;
        return true;
    L123:
        r19 = true;
        int additionalDebugLoggingSamplingPercentage6 = Ij.A0B(r12);     // Catch: Throwable -> L148
        if (additionalDebugLoggingSamplingPercentage6 != 0) goto L127;
        return false;
    L127:
        if (additionalDebugLoggingSamplingPercentage6 <= 0) goto L145;
        double r20 = 1.0d / ((double) additionalDebugLoggingSamplingPercentage6);
        String[] r21 = A05;
        if (r21[4].length() == r21[0].length()) goto L136;
        String[] r22 = A05;
        r22[5] = "ZRfXbaaC8JHltzId8j";
        r22[2] = "p93qQE3ecw2IkDe7w04Viu4gQwe";
        if (r10 == false) goto L140;
    L133:
        if (r8 > (r20 * r3)) goto L135;
        return true;
    L135:
        return false;
    L140:
        if (r8 > r20) goto L142;
        return true;
    L142:
        return false;
    L136:
        String[] r23 = A05;
        r23[4] = "G6VE2UuXyW1KY5FJsZ9oDF6i4Fckld";
        r23[0] = "Rw4UZ8099etu0WhLVqAg";
        if (r10 == false) goto L140;
    L16:
        if (r15 > (1.0d / ((double) additionalDebugLoggingSamplingPercentage))) goto L152;
        return true;
    L152:
        return false;
    L11:
        additionalDebugLoggingSamplingPercentage = -1;
        goto L12
    L24:
        if (r17.A0B() == true) goto L26;
        r3 = 0.0d;
        goto L27
    L26:
        r3 = ((double) r2) / 100.0d;     // Catch: Throwable -> L148
    L148:
        t = move-exception;
        A0F(t);
        return false;
    }

    public static boolean A0K(C31087f r6, String r7, int r8, C8B r9) {
        if (Ij.A0P(r6) == true) goto L5;
        return true;
    L5:
        int customLimit = A00.get(r8);
        int eventsLimit = Ij.A00(r6);
        if (r9.A02() == (-1)) goto L15;
        eventsLimit = r9.A02();
    L8:
        if (customLimit >= eventsLimit) goto L10;
        A00.put(r8, customLimit + 1);
        return false;
    L10:
        if (A06.contains(Integer.valueOf(customLimit)) == false) goto L21;
        boolean r4 = r9.A0D();
        if (A05[3].charAt(3) != 'Y') goto L14;
        String[] r2 = A05;
        r2[5] = "DtDXz8TrFQQZw1pkgy";
        r2[2] = "wKGFu6BM2pQR03pr0dyvmA98nTz";
        if (r4 == false) goto L21;
        A05(r6, r8, customLimit);
        goto L21
    L14:
        throw new RuntimeException();
    L21:
        A00.put(r8, customLimit + 1);
        return true;
    L15:
        int currentCounter = A00(r7, r8, r6);
        if (eventsLimit >= currentCounter) goto L8;
        eventsLimit = currentCounter;
        goto L8
    }
}
