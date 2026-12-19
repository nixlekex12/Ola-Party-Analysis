package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31248a {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;
    public static final AtomicBoolean A03 = null;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 105);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A00 = new byte[]{19, 39, 90, 78, 81, 73, 40, 84, 83, 75, 78, 76, 40, 85, 75, 89, 86, 80, 75, 7, 58, 43, 50, 7, 73, 92, 80, 83, 91, 7, 77, 86, 89, 7, 95, 31, 29, 14, 33, 21, 24, 16, 43, 32, 37, 28, 17, -34, 10, 16, 7, -1, -69, 9, 10, 15, -69, -4, -1, -1, -69, 11, -4, 13, -4, 8, 0, 15, 0, 13, -43, -82, -81, -84, -65, -79, 41, 81, 89, 80, 69, 88, 83, 86, -3, 27, 36, 47, 35, 37, 42, 31, 37, 36, 7, -24, -6, -2, 13, 8, -4, 16, 6, 23, 2, 59, 74, 74, 57, 77, 78, 59, 76, 78, Utf8.REPLACEMENT_BYTE, 62, 57, 76, Utf8.REPLACEMENT_BYTE, 59, 77, 73, 72, 43, 62, 50, 53, 45, 40, 61, 66, 57, 46, 10, 11, 8, 27, 13, 5, 28, 7, 18, 27, 11, 69, 67, 76, 67, 80, 71, 65, 52, 60, 60, 52, 57, 50, 44, 64, 49, 56, 65, 75, 55, 60, 61, 58, 77, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 57, 58, 68, 61, 81, 91, 71, 77, 85, 93, 38, 27, 31, 23, 44, 33, 32, 23, 17, 33, 24, 24, 37, 23, 38, 59, 52, 49, 52, 53, 61, 52};
    }

    static {
        A01 = new String[]{"Zl9Gy", "71kQi3IibsstuH4HIc9NqplK3KKhyeB5", "mg3crekamZV3aPoxR2E4kv0bqU3kjrTA", "tDWcsuqYwEAdFujtzhVkOh2ka7NI4A0", "PNHzgcYnRnalJ1JX3eWvzB80MfZWvl", "qlQSSPcQAlkQmsVxSKI5q3x7hOoP3mTT", "zrCnzE5ZwKYUMsAQc774FEfNlTnoEqKy", "Bh9hDulTgnsRRUxUYqeR6BXC7"};
        A06();
        A02 = C31248a.class.getSimpleName();
        A03 = new AtomicBoolean();
    }

    public C31248a() {
    }

    public static int A00() {
        return TimeZone.getDefault().getRawOffset();
    }

    public static long A01(C31087f r9, String r10) {
        PackageManager r0 = r9.getPackageManager();     // Catch: Exception -> L8
        if (r0 == null) goto L7;
        return new File(r0.getApplicationInfo(r10, 0).publicSourceDir).length();
    L7:
        return -1;
    L8:
        e = move-exception;
        if (A01[3].length() != 31) goto L12;
        String[] r2 = A01;
        r2[2] = "oe4F4jbO0w2iVgNeZk473rpjN0tMfGSd";
        r2[1] = "Wn3TxTRecHzs8MsCsRbpFUd8m0ZaHJcx";
        if (A03.compareAndSet(false, true) == false) goto L16;
        AnonymousClass89 r5 = r9.A07();
        int r4 = C8A.A1E;
        C8B r3 = new C8B(e);
        r5.A9a(A02(144, 7, 117), r4, r3);
    L16:
        return -1;
    L12:
        throw new RuntimeException();
    }

    public static String A03(Context r3) {
        Field buildType = Class.forName(r3.getPackageName() + A02(0, 12, 124)).getDeclaredField(A02(37, 10, 99));     // Catch: Exception -> L4
        return (String) buildType.get(null);
    L5:
        return A02(94, 3, 80);
    }

    public static String A04(Context r3) {
        Field buildType = Class.forName(r3.getPackageName() + A02(0, 12, 124)).getDeclaredField(A02(71, 5, 1));     // Catch: Exception -> L4
        return String.valueOf(buildType.getBoolean(null));
    L5:
        return A02(94, 3, 80);
    }

    public static String A05(C31087f r5, String r6) {
        JSONObject r3 = new JSONObject();
        String r4 = String.valueOf(A08());
        A07(r5, r3, A02(174, 6, 127), r4);
        String r7 = String.valueOf(A01(r5, r6));
        A07(r5, r3, A02(97, 8, 52), r7);
        String r8 = String.valueOf(A00());
        A07(r5, r3, A02(180, 15, 73), r8);
        String r9 = String.valueOf(AbstractC3413Ke.A01(r5));
        A07(r5, r3, A02(LocationRequest.PRIORITY_NO_POWER, 18, 113), r9);
        String r10 = String.valueOf(A09(r5));
        A07(r5, r3, A02(161, 13, 111), r10);
        A07(r5, r3, A02(133, 11, 61), A04(r5));
        A07(r5, r3, A02(123, 10, 96), A03(r5));
        return r3.toString();
    }

    public static void A07(C31087f r1, JSONObject r2, String r3, String r4) {
        r2.put(r3, r4);     // Catch: JSONException -> L3
        return;
    L3:
        e = move-exception;
        if (r1.A04().A8z() == false) goto L11;
        Log.e(A02, A02(47, 24, 50), e);
        return;
    }

    public static boolean A08() {
        String r3 = Build.FINGERPRINT;
        String r4 = A02(144, 7, 117);
        if (r3.contains(r4) == false) goto L5;
    L26:
        return true;
    L5:
        if (Build.FINGERPRINT.startsWith(A02(195, 7, 93)) == true) goto L26;
        String r5 = Build.MODEL;
        String r6 = A02(151, 10, 100);
        boolean r7 = r5.contains(r6);
        String[] r2 = A01;
        String r1 = r2[2];
        String r8 = r2[1];
        if (r1.charAt(18) == r8.charAt(18)) goto L13;
        String[] r9 = A01;
        r9[2] = "pyp5tHHiNqtWEHhOUDcaxWXpzbT8klnO";
        r9[1] = "oLUMgMxReJrH8Y2AxnJ9tXY49GWGMSpB";
        if (r7 == true) goto L26;
        String r10 = Build.MODEL;
        if (A01[3].length() != 31) goto L13;
        A01[3] = "kPRAmUopJCVKL3kgnj9rN6E7NTwJXhY";
        if (r10.contains(A02(76, 8, 123)) == true) goto L26;
        if (Build.MODEL.contains(A02(12, 25, 126)) == true) goto L26;
        if (Build.MANUFACTURER.contains(A02(84, 10, 77)) == true) goto L26;
        if (Build.BRAND.startsWith(r4) == false) goto L25;
        if (Build.DEVICE.startsWith(r4) == true) goto L26;
    L25:
        if (r6.equals(Build.PRODUCT) == true) goto L26;
        return false;
    L13:
        throw new RuntimeException();
    }

    public static boolean A09(Context r0) {
        if ((r0.getApplicationInfo().flags & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
