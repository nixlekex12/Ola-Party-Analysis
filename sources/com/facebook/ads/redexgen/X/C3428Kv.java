package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3428Kv {
    public static byte[] A00;
    public static String[] A01;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 60);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A00 = new byte[]{-49, -36, -19, -44, -48, -62, -49, -19, -31, -45, -47, -29, -32, -45, -19, -30, -35, -39, -45, -36, -20, -7, 10, -14, -5, -2, 10, -20, -17, 10, -18, -6, -7, -1, -16, -7, -1, -56, -58, -47, -47, -54, -41, -28, -55, -44, -46, -58, -50, -45, -6, 24, 37, -34, 43, -41, 42, 43, 24, 41, 43, -41, -8, 44, 27, 32, 28, 37, 26, 28, 5, 28, 43, 46, 38, 41, 34, -8, 26, 43, 32, 45, 32, 43, 48, -27, -41, 4, 24, 34, 28, -41, 42, 44, 41, 28, -41, 43, 31, 24, 43, -41, 32, 43, -34, 42, -41, 32, 37, -41, 48, 38, 44, 41, -41, -8, 37, 27, 41, 38, 32, 27, 4, 24, 37, 32, 29, 28, 42, 43, -27, 47, 36, 35, -41, 29, 32, 35, 28, -27, -88, -69, -73, -75, -92, -62, -72, -75, -81, -60, -64, -65, -13, -30, -25, -29, -20, -31, -29, -52, -29, -14, -11, -19, -16, -23, -30, -76, -84, -71, -86, -84, -82, -65, -76, -63, -76, -65, -60, -58, -45, -55, -41, -44, -50, -55, -49, -36, -46, -32, -35, -41, -46, -100, -41, -36, -30, -45, -36, -30, -100, -49, -47, -30, -41, -35, -36, -100, -60, -73, -77, -59, -32, -19, -29, -15, -18, -24, -29, -83, -24, -19, -13, -28, -19, -13, -83, -30, -32, -13, -28, -26, -18, -15, -8, -83, -63, -47, -50, -42, -46, -64, -63, -53, -60, -90, -77, -77, -80, -17, -1, -4, 4, 0, -14, -1, -30, -33, -39, -75, -77, -66, -66, -73, -60, -101, -74, -78, -80, -69, -69, -76, -63, -93, -56, -65, -76, -39, -30, -33, -37, -28, -22, -54, -27, -31, -37, -28, -72, -60, -62, -125, -74, -61, -71, -57, -60, -66, -71, -125, -73, -57, -60, -52, -56, -70, -57, -125, -74, -59, -59, -63, -66, -72, -74, -55, -66, -60, -61, -76, -66, -71, -77, -65, -67, 126, -79, -66, -76, -62, -65, -71, -76, 126, -58, -75, -66, -76, -71, -66, -73, -66, -54, -56, -119, -63, -68, -66, -64, -67, -54, -54, -58, -119, -62, -54, -54, -62, -57, -64, -53, -57, -68, -44, -50, -49, -54, -51, -64, -68, -55, -119, -94, -54, -54, -62, -57, -64, -85, -57, -68, -44, -82, -49, -54, -51, -64, -100, -87, -86, -47, -64, -51, -57, -68, -44, -96, -45, -49, -64, -51, -55, -68, -57, -100, -66, -49, -60, -47, -60, -49, -44, 24, 36, 34, -29, 27, 22, 24, 26, 23, 36, 36, 32, -29, 32, 22, 41, 22, 35, 22, -7, 5, 4, -4, -1, -3, -11, 9, 11, 6, 6, 5, 8, 10, 9, -29, 11, 2, 10, -1, -19, -1, 4, -6, 5, 13, -88, -76, -77, -85, -82, -84, -92, -72, -70, -75, -75, -76, -73, -71, -72, -104, -75, -79, -82, -71, -104, -88, -73, -86, -86, -77, -110, -70, -79, -71, -82, -100, -82, -77, -87, -76, -68, -22, -7, -20, -24, -5, -20, -26, -11, -20, -2, -26, -5, -24, -23, -73, -77, -22, -19, -16, -8, -23, -10, -23, -24, -29, -25, -16, -19, -25, -17, -29, -24, -23, -16, -27, -3, -29, -15, -9, -27, -34, -21, -31, -23, -30, -17, -47, -26, -22, -30, 14, 26, 26, 22, -5, 7, 7, 3, -51, -62, -62, 3, -1, -12, 12, -63, -6, 2, 2, -6, -1, -8, -63, -10, 2, 0, -62, 6, 7, 2, 5, -8, -62, -12, 3, 3, 6, -62, -53, -41, -41, -45, -42, -74, -64, -84, -80, -65, -78, -82, -63, -74, -61, -78, -84, -82, -64, -84, -80, -63, -82, -84, -61, 127, -2, -14, 3, -4, -10, 5, 6, 13, -4, 9, 3, -8, 16, -73, -77, -88, -64, 117, -82, -74, -74, -82, -77, -84, 117, -86, -74, -76, -51, -64, -50, -60, -43, -64, -88, -54, -65, -64, -51, -58, -63, -55, -51, -67, -95, -68, 48, 35, 31, 49, 14, 51, 42, 31};
    }

    static {
        A01 = new String[]{"HfGv3264Bq2TQ34NqRtE4P30TXR", "AZVpgJ8fi5FDz5AiC", "FCmmf0GU", "NGZF99o8OEHjBvmOxlLxN", "MEp80XUn5zKurDhCJ73", "hVp2plT6ulDLwck", "CErebgOhZelO8plRL7vU3", "v0a34uu5Y8rm3tpqkSr554RtUBdvL4ru"};
        A08();
    }

    public C3428Kv() {
    }

    private int A00(C3780Yn r6) {
        PackageManager r3 = r6.getPackageManager();     // Catch: Throwable -> L12
        if (r3 == null) goto L10;
        PackageInfo packageInfo = r3.getPackageInfo(A06(412, 19, 121), 0);     // Catch: Throwable -> L12
        if (packageInfo != null) goto L7;
        return -1;
    L7:
        if (TextUtils.isEmpty(packageInfo.versionName) == true) goto L16;
        return Integer.parseInt(packageInfo.versionName.split(A06(166, 2, 74), 2)[0]);
    L16:
        return -1;
    L10:
        return -1;
    L17:
        return -1;
    }

    public static Intent A01(Uri r4) {
        Intent r3 = new Intent(A06(186, 26, 50), r4);
        r3.setComponent(null);
        if (Build.VERSION.SDK_INT < 15) goto L5;
        r3.setSelector(null);
    L5:
        return r3;
    }

    public static Intent A02(C3780Yn r5, Uri r6) {
        Intent r4 = A01(r6);
        r4.addCategory(A06(212, 33, 67));
        r4.addFlags(268435456);
        r4.putExtra(A06(288, 34, 25), r5.getPackageName());
        r4.putExtra(A06(494, 14, 75), false);
        if (C3369Ih.A1b(r5) == false) goto L7;
        String r3 = r6.getScheme();
        if (A06(508, 2, 21).equals(r3) == false) goto L7;
        r4.setPackage(A06(412, 19, 121));
    L7:
        return r4;
    }

    public static Intent A03(C3780Yn r4, Uri r5) {
        Intent r3 = A01(r5);
        r3.setPackage(A06(322, 19, 20));
        r3.putExtra(A06(259, 8, 22), r4.getPackageName());
        r3.putExtra(A06(614, 7, 91), true);
        return r3;
    }

    private final EnumC29360g A04(C3780Yn r3, Uri r4, String r5, Map<String, String> extraData) throws C3416Kh {
        boolean r1 = AbstractC3370Ii.A05(r3);
        boolean isInAppBrowserEnabled = A0E(r4);
        if (isInAppBrowserEnabled == false) goto L7;
        if (r1 == false) goto L7;
        A0B(r3, r4, r5, extraData);
        return EnumC29360g.A07;
    L7:
        r3.A0E().A8f(r1);
        A09(r3, r4);
        return EnumC29360g.A06;
    }

    public static EnumC29360g A05(C3428Kv r4, C3780Yn r5, Uri r6, String r7, Map<String, String> extraData) throws C3416Kh {
        if (A0E(r6) == true) goto L5;
    L11:
        boolean r3 = false;
    L7:
        boolean isGooglePlayWebLink = A06(608, 6, 85).equals(r6.getScheme());
        if (isGooglePlayWebLink == true) goto L16;
        if (r3 == true) goto L16;
        return r4.A04(r5, r6, r7, extraData);
    L16:
        r4.A0A(r5, r6, r7);     // Catch: C3426Kt -> L14
        return EnumC29360g.A02;
    L15:
        return r4.A04(r5, r6, r7, extraData);
    L5:
        if (A06(621, 15, 11).equals(r6.getHost()) == false) goto L11;
        r3 = true;
        goto L7
    }

    private String A07(String r3) {
        return Base64.encodeToString(r3.getBytes(), 0);
    }

    private void A09(C3780Yn r2, Uri r3) throws C3416Kh {
        C3418Kj.A0C(r2, A02(r2, r3));
    }

    private final void A0A(C3780Yn r6, Uri r7, String r8) throws C3426Kt, C3416Kh {
        if (A0G(r6) == false) goto L30;
        if (r6.A0F().A01() == false) goto L9;
        if (C3369Ih.A1F(r6) == false) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == true) goto L20;
        boolean shouldTryToOpenSplitScreen = C3369Ih.A1y(r6);
        if (shouldTryToOpenSplitScreen == false) goto L20;
        boolean shouldTryToOpenSplitScreen2 = C3418Kj.A0D(r6, A03(r6, r7));
        if (shouldTryToOpenSplitScreen2 == false) goto L20;
        return;
    L20:
        boolean shouldTryToOpenSplitScreen3 = A0K(r6, r7, r8);
        if (shouldTryToOpenSplitScreen3 == false) goto L23;
        return;
    L23:
        Intent r3 = A02(r6, r7);
        r3.setPackage(A06(322, 19, 20));
        if (Build.VERSION.SDK_INT < 24) goto L27;
        if (r4 == false) goto L27;
        r3.addFlags(268472320);
    L27:
        C3418Kj.A0C(r6, r3);
        return;
    L9:
        if (C3369Ih.A1c(r6) == true) goto L11;
    L19:
        r4 = false;
        goto L13
    L11:
        if (A0H(r6) == false) goto L19;
    L30:
        throw new C3426Kt();
    }

    private void A0B(C3780Yn r8, Uri r9, String r10, Map<String, String> r11) {
        AdActivityIntent r3 = C3418Kj.A04(r8);
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L5;
        r3.addFlags(268435456);
    L5:
        r3.putExtra(A06(654, 8, 126), KB.A03);
        r3.putExtra(A06(249, 10, 81), r9.toString());
        r3.putExtra(A06(277, 11, 58), r10);
        r3.putExtra(A06(533, 11, 65), System.currentTimeMillis());
        if (r11 == null) goto L17;
        String r1 = A06(267, 10, 19);
        r3.putExtra(r1, r11.get(r1));
        String r2 = A06(587, 21, 17);
        r3.putExtra(r2, r11.get(r2));
        String r4 = A06(510, 23, 72);
        r3.putExtra(r4, r11.get(r4));
        String r5 = A06(646, 8, 28);
        String r0 = r11.get(r5);
        if (r0 == null) goto L17;
        r3.putExtra(r5, r0);
    L17:
        C3418Kj.A0A(r8, r3);     // Catch: C3416Kh -> L11
        return;
    L11:
        e = move-exception;
        Throwable r6 = e.getCause();
        C3416Kh r7 = e;
        if (r6 == null) goto L15;
        r7 = e.getCause();
    L15:
        AnonymousClass89 r12 = r8.A07();
        int r13 = C8A.A0D;
        C8B r14 = new C8B(r7);
        r12.A9a(A06(168, 11, 15), r13, r14);
        Log.e(A06(149, 17, 66), A06(50, 90, 123), r7);
    }

    public static void A0C(C3428Kv r0, C3780Yn r1, Uri r2, String r3) {
        r0.A0L(r1, r2, r3);
    }

    public static void A0D(C3428Kv r1, C3780Yn r2, Uri r3, String r4) throws C3416Kh {
        A05(r1, r2, r3, r4, null);
    }

    public static boolean A0E(Uri r5) {
        if (Build.VERSION.SDK_INT < 24) goto L10;
        boolean r3 = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        String[] r2 = A01;
        String r1 = r2[1];
        String r0 = r2[4];
        if (r1.length() == r0.length()) goto L21;
        A01[7] = "9DaYNTGnU6m41BFJKxw5hEDOoLHVmNBK";
        if (r3 == true) goto L10;
        if (NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(r5.getHost()) == true) goto L10;
        boolean isHttpPermitted = false;
    L11:
        String r4 = r5.getScheme();
        if (isHttpPermitted == false) goto L15;
        boolean isHttpPermitted2 = A06(544, 4, 106).equalsIgnoreCase(r4);
        if (isHttpPermitted2 == false) goto L15;
    L17:
        return true;
    L15:
        boolean isHttpPermitted3 = A06(582, 5, 39).equalsIgnoreCase(r4);
        if (isHttpPermitted3 == true) goto L17;
        return false;
    L21:
        throw new RuntimeException();
    L10:
        isHttpPermitted = true;
        goto L11
    }

    private boolean A0F(C3780Yn r6) {
        if (C3369Ih.A14(r6) == true) goto L5;
        return false;
    L5:
        int r3 = C3369Ih.A0D(r6);
        if (A01[7].charAt(2) != 'a') goto L8;
        A01[2] = "JMUKVK1n";
        int r1 = A00(r6);
        if (r3 == (-1)) goto L13;
        if (r1 == (-1)) goto L13;
        if (r3 > r1) goto L13;
        if (Build.VERSION.SDK_INT >= 28) goto L17;
        return false;
    L17:
        return true;
    L13:
        return false;
    L8:
        throw new RuntimeException();
    }

    private boolean A0G(C3780Yn r7) {
        Uri r3 = AbstractC3431Ky.A00(A06(548, 34, 87));
        Intent playStoreIntent = new Intent(A06(186, 26, 50), r3);
        Iterator<ResolveInfo> r4 = r7.getPackageManager().queryIntentActivities(playStoreIntent, 0).iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (r4.next().activityInfo.applicationInfo.packageName.equals(A06(322, 19, 20)) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static boolean A0H(C3780Yn r13) {
        boolean appResizingSupported = true;
        if (Build.VERSION.SDK_INT < 24) goto L30;
        boolean onAndAboveNOS = true;
    L5:
        boolean r8 = A0I(r13);
        if (onAndAboveNOS == false) goto L29;
        if (r8 == false) goto L29;
        boolean r9 = true;
    L9:
        boolean supportsSplitScreenMultiWindow = true;
        boolean appResizingSupported2 = true;
        boolean r12 = true;
        boolean onAndAboveNOS2 = C3369Ih.A1l(r13);
        if (onAndAboveNOS2 == false) goto L32;
        Resources r5 = Resources.getSystem();
        String r6 = A06(431, 26, 90);
        String r4 = A06(245, 4, 8);
        String r3 = A06(179, 7, 41);
        int r1 = r5.getIdentifier(r6, r4, r3);
        if (r1 == 0) goto L14;
        supportsSplitScreenMultiWindow = Resources.getSystem().getBoolean(r1);
    L14:
        String[] r2 = A01;
        String r7 = r2[6];
        String r0 = r2[3];
        if (r7.length() != r0.length()) goto L17;
        A01[5] = "0rfBgNygkjU7mub";
        int r10 = r5.getIdentifier(A06(457, 37, 9), r4, r3);
        if (r10 == 0) goto L21;
        appResizingSupported2 = Resources.getSystem().getBoolean(r10);
    L21:
        r12 = L6.A0C(r13);
        if (supportsSplitScreenMultiWindow == false) goto L28;
        if (appResizingSupported2 == false) goto L28;
        if (r12 == false) goto L28;
    L25:
        r9 = r9 & appResizingSupported;
        String[] r11 = A01;
        String r14 = r11[6];
        String r15 = r11[3];
        if (r14.length() != r15.length()) goto L17;
        A01[5] = "kny6086MT0ulmqJ";
    L28:
        appResizingSupported = false;
    L17:
        throw new RuntimeException();
    L32:
        r13.A0E().AA7(r8, r9, supportsSplitScreenMultiWindow, appResizingSupported2, r12);
        return r9;
    L29:
        r9 = false;
        goto L9
    L30:
        onAndAboveNOS = false;
        goto L5
    }

    public static boolean A0I(C3780Yn r6) {
        Activity r2 = r6.A0D();     // Catch: IllegalAccessException -> L17 Throwable -> L19 PackageManager.NameNotFoundException -> L21
        PackageManager r3 = r6.getPackageManager();     // Catch: IllegalAccessException -> L17 Throwable -> L19 PackageManager.NameNotFoundException -> L21
        if (r2 == null) goto L6;
        if (r3 == null) goto L6;
        if (Build.VERSION.SDK_INT <= 32) goto L13;
        ActivityInfo r4 = r3.getActivityInfo(r2.getComponentName(), PackageManager.ComponentInfoFlags.of(0));     // Catch: IllegalAccessException -> L17 Throwable -> L19 PackageManager.NameNotFoundException -> L21
    L10:
        Field r1 = ActivityInfo.class.getDeclaredField(A06(636, 10, 31));     // Catch: IllegalAccessException -> L17 Throwable -> L19 PackageManager.NameNotFoundException -> L21
        r1.setAccessible(true);     // Catch: IllegalAccessException -> L17 Throwable -> L19 PackageManager.NameNotFoundException -> L21
        Object r5 = r1.get(r4);     // Catch: IllegalAccessException -> L17 Throwable -> L19 PackageManager.NameNotFoundException -> L21
        if ((r5 instanceof Integer) == false) goto L23;
        if (((Integer) r5).intValue() == 0) goto L26;
        return true;
    L26:
        return false;
    L23:
        return false;
    L13:
        r4 = r3.getActivityInfo(r2.getComponentName(), org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);     // Catch: IllegalAccessException -> L17 Throwable -> L19 PackageManager.NameNotFoundException -> L21
    L6:
        return false;
    L19:
        e = move-exception;
        r6.A0E().AA5(e.getMessage());
        goto L23
    }

    private boolean A0J(C3780Yn r9, Uri r10, String r11) throws C3416Kh {
        Activity r4 = r9.A0D();     // Catch: Throwable -> L20 IllegalStateException -> L22
        String r6 = r10.toString();     // Catch: Throwable -> L20 IllegalStateException -> L22
        if (r4 != null) goto L6;
    L19:
        return false;
    L6:
        if (TextUtils.isEmpty(r6) == true) goto L19;
        Intent fbIntent = new Intent();     // Catch: Throwable -> L20 IllegalStateException -> L22
        if (C3369Ih.A15(r9) == false) goto L14;
        String r5 = AbstractC3883b5.A06(r11);     // Catch: Throwable -> L20 IllegalStateException -> L22
        if (TextUtils.isEmpty(r5) == false) goto L13;
        return false;
    L13:
        fbIntent.putExtra(A06(0, 20, 82), A07(r5));     // Catch: Throwable -> L20 IllegalStateException -> L22
    L14:
        fbIntent.setComponent(new ComponentName(A06(412, 19, 121), A06(341, 71, 31)));     // Catch: Throwable -> L20 IllegalStateException -> L22
        fbIntent.putExtra(A06(140, 9, 39), r6);     // Catch: Throwable -> L20 IllegalStateException -> L22
        fbIntent.putExtra(A06(37, 13, 73), A07(A06(20, 17, 111)));     // Catch: Throwable -> L20 IllegalStateException -> L22
        if (C3418Kj.A0D(r9, fbIntent) == true) goto L27;
        r4.startActivityForResult(fbIntent, 2);     // Catch: Throwable -> L20 IllegalStateException -> L22
        return true;
    L27:
        return true;
    L20:
        e = move-exception;
        r9.A0E().A9e(e.getMessage());
        return false;
    }

    private boolean A0K(C3780Yn r2, Uri r3, String r4) throws C3416Kh {
        if (A0F(r2) == true) goto L5;
    L8:
        return false;
    L5:
        if (A0J(r2, r3, r4) == false) goto L8;
        return true;
    }

    private final boolean A0L(C3780Yn r2, Uri r3, String r4) {
        return C3418Kj.A0H(r2, r3, r4);
    }

    public static boolean A0M(C3428Kv r2, C3780Yn r3, Uri r4, String r5) {
        A0D(r2, r3, r4, r5);     // Catch: C3416Kh -> L3
        return true;
    L3:
        e = move-exception;
        Throwable r0 = e.getCause();
        C3416Kh r1 = e;
        if (r0 == null) goto L7;
        r1 = e.getCause();
    L7:
        AnonymousClass89 r6 = r3.A07();
        int r7 = C8A.A05;
        C8B r8 = new C8B(r1);
        r6.A9a(A06(168, 11, 15), r7, r8);
        return false;
    }
}
