package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8Y {
    public static boolean A00;
    public static boolean A01;
    public static byte[] A02;
    public static String[] A03;
    public static final AtomicBoolean A04 = null;
    public static final AtomicBoolean A05 = null;
    public static final AtomicBoolean A06 = null;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A03[1].charAt(3) == 'A') goto L11;
        String[] r2 = A03;
        r2[4] = "IDfTBPjSyvL4biEe7dLkbKSavqcQmadb";
        r2[2] = "Oy3yacq1X2KDRnpIDSUXWs28RTZJmhMt";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 60);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A03() {
        A02 = new byte[]{-55, -11, -55, -57, -12, -59, -54, -53, -66, -70, -71, -19, -36, -31, -35, -26, -37, -35, -58, -35, -20, -17, -25, -22, -29, -62, -77, -70, -113, -40, -35, -40, -29, -40, -48, -37, -40, -23, -48, -29, -40, -34, -35, -113, -30, -29, -48, -31, -29, -44, -45, -60, -43, -36, -111, -24, -46, -28, -111, -46, -35, -29, -42, -46, -43, -22, -111, -38, -33, -38, -27, -38, -46, -35, -38, -21, -42, -43, -110, -111, -60, -36, -38, -31, -31, -38, -33, -40, -97, -62, -40, -34, -119, -51, -40, -41, -112, -35, -119, -52, -54, -43, -43, -119, -86, -34, -51, -46, -50, -41, -52, -50, -73, -50, -35, -32, -40, -37, -44, -86, -51, -36, -105, -46, -41, -46, -35, -46, -54, -43, -46, -29, -50, -111, -110, -105, -119, -68, -40, -42, -50, -119, -49, -34, -41, -52, -35, -46, -40, -41, -54, -43, -46, -35, -30, -119, -42, -54, -30, -119, -41, -40, -35, -119, -32, -40, -37, -44, -119, -39, -37, -40, -39, -50, -37, -43, -30, -105, -66, -51, -58, -31, -33, -24, -33, -20, -29, -35, -9, -4, -9, 2, -9, -17, -6, -9, 8, -13, 5, 10, 5, 16, 5, -3, 8, 5, 22, 1, -60, -59, -68, 10, 11, 16, -68, -1, -3, 8, 8, 1, 0, -54};
    }

    static {
        A03 = new String[]{"qrNp1wG", "4f9SKAEMWw8LBpPH9ClfYFaSVVluVAOE", "62aVnpwn360RV3u8SEcmxFYidJmBvefX", "Gce9ySP9MgoEln4cNVrEo5sJO8CSkBrv", "GAv6eBsy68sSiadtgyjEU9blJSusD372", "OMedkGV5dbFzDsS0dZcen", "wlEAAxVLaYYUt0VSnPi", "2B4l1t7rFez9Iyb0KdS6JKEUq9HBo8Fu"};
        A03();
        A06 = new AtomicBoolean();
        A04 = new AtomicBoolean();
        A05 = new AtomicBoolean();
    }

    public C8Y() {
    }

    public static YX A00() {
        return new YX();
    }

    public static YW A01(C3779Ym r1) {
        return new YW(r1);
    }

    public static void A04(AudienceNetworkAds.InitListener r2, AudienceNetworkAds.InitResult r3) {
        ExecutorC3441Li.A01.execute(new YY(r2, r3));
    }

    public static /* synthetic */ void A05(AudienceNetworkAds.InitListener r0, AudienceNetworkAds.InitResult r1) {
        A04(r0, r1);
    }

    public static void A06(C3779Ym r5) {
        if (Ij.A0P(r5) == true) goto L5;
        return;
    L5:
        if (A05.getAndSet(true) == true) goto L13;
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = new AnonymousClass80(Thread.getDefaultUncaughtExceptionHandler(), r5, new YU());     // Catch: Exception -> L7
        Thread.setDefaultUncaughtExceptionHandler(defaultUncaughtExceptionHandler);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        AnonymousClass89 r6 = r5.A07();
        int r4 = C8A.A1X;
        C8B r3 = new C8B(e);
        r6.A9a(A02(181, 7, 62), r4, r3);
        return;
    }

    public static void A07(C3779Ym r2) {
        A0G(r2, null, null, 3);
    }

    public static void A08(C3779Ym r2) {
        A0G(r2, null, null, 3);
    }

    public static void A09(C3779Ym r1) {
        if (C3369Ih.A1u(r1) == false) goto L6;
        A0E(r1, 0);
    L6:
        if (C3369Ih.A21(r1) == false) goto L9;
        A0B(r1);
        return;
    }

    public static void A0A(C3779Ym r2) {
        if (C3369Ih.A1v(r2) == false) goto L6;
        A0F(r2, null, 3);
        return;
    }

    public static void A0B(C3779Ym r2) {
        ExecutorC3452Lt.A06.execute(new YZ(r2));
    }

    public static void A0C(C3779Ym r3) {
        if (AbstractC3371Ik.A0A(r3) == false) goto L5;
        new C2C(r3).A0A(AbstractC3371Ik.A01.get());
    L5:
        AnonymousClass84.A0C(r3, new YT(r3), new C3770Yd(), BuildConfigApi.isDebug());
        r3.A09();
    }

    public static /* synthetic */ void A0D(C3779Ym r0) {
        A0C(r0);
    }

    public static void A0E(C3779Ym r6, int r7) {
        AbstractC31077e.A01(r6);
        if (A04.getAndSet(true) == false) goto L6;
        return;
    L6:
        if (AdInternalSettings.isDebugBuild() == false) goto L8;
    L9:
        AbstractC3399Jp.A02();
    L10:
        A06(r6);
        KW.A00(C3369Ih.A0l(r6), BuildConfigApi.isDebug(), A00(), A01(r6));
        C6N.A03(C3369Ih.A03(r6));
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L14;
        C3591Rc.A09(new YV(r6));
    L14:
        if (r7 != 3) goto L16;
        Log.e(A02(8, 17, 60), A02(89, 89, 45));
        r6.A07().AA2(A02(178, 3, 33), C8A.A0R, new C8B(A02(198, 24, 96)));
    L16:
        ActivityUtils.A04(r6, AudienceNetworkActivity.class);
        ExecutorC3452Lt.A05(r6);
        JD.A05(r6);
        C29510w.A01(r6);
        if (C3369Ih.A0x(r6) == false) goto L20;
        C5J.A00(r6);
    L20:
        if (C3369Ih.A1W(r6) == false) goto L23;
        YL.A02().A7s(r6);
        return;
    L23:
        return;
    L8:
        if (AdInternalSettings.isDebuggerOn() == false) goto L10;
        goto L9
    }

    public static void A0F(C3779Ym r5, AudienceNetworkAds.InitListener r6, int r7) {
        AbstractC31077e.A01(r5);
        boolean r2 = false;
        monitor-enter(C8Y.class);
        boolean execute = A00;     // Catch: Throwable -> L25
        if (execute == true) goto L16;
        if (r7 != 1) goto L8;
    L15:
        A00 = true;     // Catch: Throwable -> L25
        r2 = true;
        goto L16
    L8:
        if (r7 == 2) goto L15;
        if (r7 != 3) goto L16;
        boolean execute2 = A01;     // Catch: Throwable -> L25
        if (execute2 == true) goto L16;
        A01 = true;     // Catch: Throwable -> L25
        r2 = true;
    L16:
        monitor-exit(C8Y.class);     // Catch: Throwable -> L25
        if (r2 == false) goto L20;
        A0E(r5, r7);
        ExecutorC3452Lt.A08.execute(new C3767Ya(r5, r6));
        return;
    L20:
        if (r7 != 1) goto L30;
        String r3 = A02(51, 38, 53);
        if (r6 == null) goto L24;
        A04(r6, new C8X(true, r3));
        return;
    L24:
        Log.w(A02(8, 17, 60), r3);
        return;
    L30:
        return;
    L25:
        th = move-exception;
        throw th;
    }

    public static void A0G(C3779Ym r5, MultithreadedBundleWrapper r6, AudienceNetworkAds.InitListener r7, int r8) {
        String r4 = A02(25, 26, 51);
        String r3 = A02(0, 8, 87);
        AbstractC3399Jp.A05(A02(188, 10, 82), r4, r3);
        C3591Rc.A06();
        A0F(r5, r7, r8);
    }

    public static synchronized boolean A0H() {
        monitor-enter(C8Y.class);
        boolean r0 = A00;     // Catch: Throwable -> L7
        monitor-exit(C8Y.class);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }
}
