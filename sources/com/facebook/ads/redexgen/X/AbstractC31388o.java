package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC31388o {
    public static String A00;
    public static byte[] A01;
    public static String[] A02;
    public static final AtomicBoolean A03 = null;
    public static final AtomicReference<String> A04 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 19);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A01 = new byte[]{76, 55, 42, 46, 45, 34, 67, 45, 25, 8, 5, 9, 2, 15, 9, 34, 9, 24, 27, 3, 30, 7, 42, 3, 30, 45, 2, 8, 30, 3, 5, 8, 87, 42, 46, Utf8.REPLACEMENT_BYTE, 34, 67, 71, 87, 42, 46, 45, 58, 67, 81, 44, 40, 40, 60, 69, 101, 24, 28, 18, 29, 113, 30, 99, 103, 118, 115, 10, 32, 36, 39, 36, 73, 16, 20, 0, 5, 121, 94, 71, 81, 64, 91, 66, 66, 20, 47, 42, 47, 46, 54, 47, 1, 24, 20, 22, 85, 29, 26, 24, 30, 25, 20, 20, 16, 85, 26, 31, 8, 85, 18, 21, 15, 30, 9, 21, 26, 23, 85, 14, 26, 53, 55, 60, 55, 32, 59, 49, 49, 45, 45, 41, 119, 56, 62, 60, 55, 45, 38, 32, 54, 33, 12, 50, 52, 54, 61, 39, 60, 58, 44, 59, 22, 40, 46, 44, 39, 61, 22, 37, 40, 58, 61, 22, 59, 44, 47, 59, 44, 58, 33, 48, 34, 37, 24, 49, 46, 34, 48};
    }

    static {
        A02 = new String[]{"Qr1EFu0kx1tI01867m6ODqfSZ9SwtWDI", "3TYgkAWbIjP9kMvunjr7VwfmqgOZ7ZQ4", "kyx9q1x7DLL5BxK3faNs604Sw4dxbCMr", "cJW9lkVABx2P1Kp63XktrUnlRFV2zQAL", "nhxLXaLaMxGTsXNVJcvnwyCHZZV2RS3H", "y9xLyKazRl3zNBUnfIZmAOMjGK0AXhl4", "DTEqb4TbXnNBCaxA5atVnYK0pSb9DMUi", "fZvghiN"};
        A08();
        A00 = A00(80, 7, 82);
        A03 = new AtomicBoolean();
        A04 = new AtomicReference();
    }

    public static String A01(C31087f r0) {
        return WebSettings.getDefaultUserAgent(r0);
    }

    public static String A02(final C31087f r4) {
        FutureTask r3 = new FutureTask(new CallableC31378n(r4));
        int r2 = 0;
    L4:
        if (r2 >= 3) goto L10;
        ExecutorC3441Li.A00(r3);
        return (String) r3.get();
    L7:
        th = move-exception;
        A09(r4, th);
        SystemClock.sleep(500);
        r2 = r2 + 1;
        goto L4
    L10:
        return null;
    }

    public static String A03(C31087f r5, C8K r6) {
        String r7 = r6.A07();
        if (TextUtils.isEmpty(r7) == false) goto L11;
        boolean r3 = A03.getAndSet(true);
        String[] r2 = A02;
        String r1 = r2[4];
        String r4 = r2[3];
        if (r1.charAt(26) != r4.charAt(26)) goto L7;
        String[] r8 = A02;
        r8[1] = "SlGltdwaGCQXXY2U2bjZ1NfeES9SOW6r";
        r8[0] = "AnJMWH4pc3dV3Xqon1tLsffrk7nZCcYt";
        if (r3 == true) goto L11;
        AnonymousClass89 r9 = r5.A07();
        int r10 = C8A.A1Z;
        String bundle = A00(73, 7, 29);
        C8B r11 = new C8B(bundle);
        String bundle2 = A00(116, 7, 65);
        r9.A9a(bundle2, r10, r11);
        goto L11
    L7:
        throw new RuntimeException();
    L11:
        return r7;
    }

    public static String A04(C31087f r15, boolean r16) {
        if (r15 == null) goto L5;
        if (r16 == true) goto L8;
        AtomicReference<String> r12 = A04;
        String r0 = r12.get();
        if (r0 == null) goto L12;
        return r0;
    L12:
        long r17 = AbstractC3368Ig.A01(r15);
        String r4 = A00(143, 23, 90);
        String r6 = A00(133, 10, 64);
        String userAgentString = A00(88, 28, LocationRequest.PRIORITY_LOW_POWER);
        if (r17 <= 0) goto L20;
        SharedPreferences r5 = r15.getSharedPreferences(ProcessUtils.getProcessSpecificName(userAgentString, r15), 0);
        String r3 = r5.getString(r6, null);
        long spUserAgentRefresh = r5.getLong(r4, 0);
        if (TextUtils.isEmpty(r3) == true) goto L20;
        if ((System.currentTimeMillis() - spUserAgentRefresh) >= r17) goto L20;
        r12.set(r3);
        return r3;
    L20:
        String r7 = null;
        if (Build.VERSION.SDK_INT >= 17) goto L38;
    L25:
        if (r7 != null) goto L27;
        r7 = A02(r15);
    L27:
        if (r7 != null) goto L35;
        String r8 = A00;
        String[] r2 = A02;
        String r1 = r2[2];
        String browserUserAgent = r2[6];
        if (r1.charAt(19) == browserUserAgent.charAt(19)) goto L33;
        String[] r9 = A02;
        r9[4] = "StKvz6zSFpxDJ9oVJdJRJeNQczVDnPLD";
        r9[3] = "N8R2WFi4AoJsdw6tflYfsN6oN8Vo9HPM";
        return r8;
    L33:
        throw new RuntimeException();
    L35:
        if (r17 <= 0) goto L37;
        SharedPreferences r10 = r15.getSharedPreferences(ProcessUtils.getProcessSpecificName(userAgentString, r15), 0);
        r10.edit().putString(r6, A04.get()).apply();
        r10.edit().putLong(r4, System.currentTimeMillis()).apply();
    L37:
        return r7;
    L38:
        r7 = A01(r15);     // Catch: Throwable -> L23
        r12.set(r7);     // Catch: Throwable -> L23
    L23:
        t = move-exception;
        A09(r15, t);
        goto L25
    L8:
        return System.getProperty(A00(123, 10, 74));
    L5:
        return A00;
    }

    public static String A05(C8K r4, C31087f r5) {
        if (AbstractC3368Ig.A04(r5) == false) goto L7;
        return A00(63, 5, 117) + A03(r5, r4) + A00(39, 6, 127) + r4.A06() + A00(45, 6, 121) + r4.A04() + A00(38, 1, 111);
    L7:
        return A00(0, 0, 40);
    }

    public static String A06(C8K r4, C31087f r5, boolean r6) {
        return A04(r5, r6) + A00(0, 38, 127) + r5.A04().A8H() + A00(57, 6, 54) + C8K.A04 + A00(38, 1, 111) + A05(r4, r5) + A00(68, 5, 69) + r5.A04().A8I() + A00(51, 6, 77) + Locale.getDefault().toString() + A00(87, 1, 79);
    }

    public static /* synthetic */ AtomicReference A07() {
        return A04;
    }

    public static void A09(C31087f r5, Throwable r6) {
        AnonymousClass89 r7 = r5.A07();
        int r4 = C8A.A2g;
        C8B r3 = new C8B(r6);
        r7.A9a(A00(166, 8, 84), r4, r3);
    }
}
