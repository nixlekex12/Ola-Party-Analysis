package com.facebook.ads.redexgen.X;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8K {
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public final C31087f A00;
    public final String A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 84);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{-17, -4, -14, 0, -3, -9, -14, -68, -2, -13, 0, -5, -9, 1, 1, -9, -3, -4, -68, -48, -41, -36, -46, -19, -49, -47, -47, -45, -31, -31, -41, -48, -41, -38, -41, -30, -25, -19, -31, -45, -32, -28, -41, -47, -45, -47, -49, -40, -49, -36, -45, -51, -13, -21, -14, -15, -24};
    }

    static {
        A03 = new String[]{"4UXivJ9bWzVmUKEORuimcsc25E9yHKjM", "eA36e27H2SQKTgfHA43cU1z3ajsDp04A", "C0QLMKXu1JepGMQqxbYq5t6gzwkqhJGP", "Vxu4w1TEkVm1YGegZeLuyUzWRGhVVehU", "9DWEeZJi13noDyT5Fh2XUwX4KzxcmXKd", "eTzqs10iSeQQ2KrnCOv26Mt4rNMbsJLV", "s8UczS0FAxqS0Axd9J", "JShALZiYLlnObKc6igiSgdntorMevFdl"};
        A02();
        A04 = Build.VERSION.RELEASE;
    }

    public C8K(C31087f r2) {
        this(r2, null);
    }

    public C8K(C31087f r1, String r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    private String A00() {
        String r0 = this.A01;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (Build.VERSION.SDK_INT < 23) goto L12;
        int r2 = 67108864;
    L8:
        PendingIntent r4 = PendingIntent.getActivity(this.A00, 0, new Intent(), r2);
        if (r4 == null) goto L11;
        int r3 = Build.VERSION.SDK_INT;
        String[] r5 = A03;
        String r1 = r5[4];
        String r6 = r5[7];
        int r7 = r1.charAt(10);
        int flags = r6.charAt(10);
        if (r7 != flags) goto L16;
        String[] r8 = A03;
        r8[4] = "M2XECY7QMXn1FrH7rdbJ4411TvNMNnZf";
        r8[7] = "sSn4zkmjSjnaGqTVBa9HJwb0pjYj5M5c";
        if (r3 < 17) goto L22;
        return r4.getCreatorPackage();
    L22:
        return r4.getTargetPackage();
    L16:
        throw new RuntimeException();
    L11:
        return A01(0, 0, 80);
    L12:
        r2 = 0;
        goto L8
    }

    public final int A03() {
        return L6.A01(this.A00);
    }

    public final int A04() {
        return this.A00.getPackageManager().getPackageInfo(A00(), 0).versionCode;
    L5:
        t = move-exception;
        AnonymousClass89 r5 = this.A00.A07();
        int r4 = C8A.A1M;
        C8B r3 = new C8B(t);
        r5.A9a(A01(45, 7, 22), r4, r3);
        return 0;
    }

    public final String A05() {
        ApplicationInfo r1 = this.A00.getPackageManager().getApplicationInfo(A00(), 0);     // Catch: Throwable -> L8
        CharSequence appLabel = this.A00.getPackageManager().getApplicationLabel(r1);     // Catch: Throwable -> L8
        if (appLabel == null) goto L11;
        if (appLabel.length() <= 0) goto L11;
        return appLabel.toString();
    L11:
        if (A03[6].length() != 18) goto L13;
        A03[6] = "1fZ6UIp0jk3A9Vyxip";
        return A01(0, 0, 80);
    L13:
        throw new RuntimeException();
    L8:
        th = move-exception;
        AnonymousClass89 r5 = this.A00.A07();
        int r4 = C8A.A1M;
        C8B r3 = new C8B(th);
        r5.A9a(A01(45, 7, 22), r4, r3);
        goto L11
    }

    public final String A06() {
        String r6 = null;
        r6 = this.A00.getPackageManager().getPackageInfo(A00(), 0).versionName;     // Catch: Throwable -> L4
    L7:
        if (TextUtils.isEmpty(r6) == true) goto L12;
        return r6;
    L12:
        return A01(0, 0, 80);
    L4:
        t = move-exception;
        AnonymousClass89 r5 = this.A00.A07();
        int r4 = C8A.A1M;
        C8B r3 = new C8B(t);
        String appVersionName = A01(45, 7, 22);
        r5.AA2(appVersionName, r4, r3);
        goto L7
    }

    public final String A07() {
        String bundleOverride = this.A00.A04().A6E();
        if (bundleOverride == null) goto L6;
        return bundleOverride;
    L6:
        return A00();
    }

    public final String A08() {
        TelephonyManager telephonyManager = (TelephonyManager) this.A00.getSystemService(A01(52, 5, 47));
        if (telephonyManager == null) goto L9;
        String operatorName = telephonyManager.getNetworkOperatorName();
        if (operatorName == null) goto L9;
        if (operatorName.length() <= 0) goto L9;
        return operatorName;
    L9:
        String[] r2 = A03;
        String r1 = r2[5];
        String r3 = r2[2];
        if (r1.charAt(29) != r3.charAt(29)) goto L12;
        A03[0] = "4uAFXpJjJNyMuVCL4IR188dhDRybrTml";
        return A01(0, 0, 80);
    L12:
        throw new RuntimeException();
    }

    public final String A09() {
        if (Build.MANUFACTURER == null) goto L13;
        int r3 = Build.MANUFACTURER.length();
        String[] r2 = A03;
        String r1 = r2[5];
        String r4 = r2[2];
        if (r1.charAt(29) != r4.charAt(29)) goto L7;
        A03[0] = "4KWcrXNI2CiMu5mhxtQIP5VVZPBJmlLQ";
        if (r3 <= 0) goto L13;
        return Build.MANUFACTURER;
    L7:
        throw new RuntimeException();
    L13:
        return A01(0, 0, 80);
    }

    public final String A0A() {
        if (Build.MODEL == null) goto L9;
        if (Build.MODEL.length() <= 0) goto L9;
        return Build.MODEL;
    L9:
        return A01(0, 0, 80);
    }

    public final String A0B() {
        String r1 = A00();     // Catch: Throwable -> L11
        if (r1 == null) goto L14;
        if (r1.length() < 0) goto L14;
        String installer_name = this.A00.getPackageManager().getInstallerPackageName(r1);     // Catch: Throwable -> L11
        if (installer_name == null) goto L14;
        if (installer_name.length() <= 0) goto L14;
        return installer_name;
    L14:
        return A01(0, 0, 80);
    L11:
        th = move-exception;
        AnonymousClass89 r5 = this.A00.A07();
        int r4 = C8A.A1M;
        C8B r3 = new C8B(th);
        r5.AA2(A01(45, 7, 22), r4, r3);
        goto L14
    }

    public final boolean A0C() {
        if (this.A00.checkCallingOrSelfPermission(A01(0, 45, 58)) != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
