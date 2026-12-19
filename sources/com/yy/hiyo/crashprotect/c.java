package com.yy.hiyo.crashprotect;

import android.content.res.Resources;
import android.os.Looper;
import android.util.Log;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.TryCatchSwitchConfig;
import com.yy.appbase.util.i;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.r1;
import com.yy.hiyo.aab.IDFMService;
import com.yy.hiyo.app.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static volatile boolean a;
    private static volatile boolean b;
    private static volatile int c;
    private static Thread.UncaughtExceptionHandler d;

    class a implements Thread.UncaughtExceptionHandler {
        a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread r2, Throwable r3) {
            Throwable r0 = r1.a(r3);
            if (r0 == null) goto L6;
            r3 = r0;
        L6:
            c.b(r2, r3);
        }
    }

    static {
    }

    public static /* synthetic */ boolean a(String r0, Throwable r1) {
        return o(r0, r1);
    }

    static /* synthetic */ void b(Thread r0, Throwable r1) {
        g(r0, r1);
    }

    private static boolean c(String r1, Throwable r2) {
        if (TryCatchSwitchConfig.d(r1, r2) == true) goto L5;
        return false;
    L5:
        if (TryCatchSwitchConfig.e(r1) == false) goto L11;
        com.yy.hiyo.app.perf.b.s(r2, r1, TryCatchSwitchConfig.g(r1));
        return true;
    L11:
        return true;
    }

    public static List<String> d(Throwable r3) {
        ArrayList r0 = new ArrayList();
        int r1 = 10;
    L3:
        if (r3 == null) goto L9;
        if (p1.G(r3.getMessage()) == false) goto L7;
        r0.add(r3.getMessage().trim());
    L7:
        r3 = r3.getCause();
        r1 = r1 - 1;
        if (r1 > 0) goto L3;
    L9:
        return r0;
    }

    public static boolean e(Throwable r3, boolean r4) {
        if (r3 == null) goto L4;
        String r0 = r3.toString();
    L5:
        q("handleCachedExe:" + r0);
        boolean r5 = t(r3, r4, r0);
        if (r5 == true) goto L8;
        r1.c(r3);
    L8:
        return r5;
    L4:
        r0 = "";
        goto L5
    }

    private static boolean f(Throwable r6, String r7, String r8) {
        if ((r6 instanceof TimeoutException) == false) goto L12;
        if (r8 != null) goto L6;
    L11:
        StringBuilder r9 = new StringBuilder();
    L21:
        r9.append(c);
        r9.append(",TimeoutException not catch:");
        r9.append(r7);
        q(r9.toString());
        return false;
    L6:
        if (r8.contains("finalize") == false) goto L11;
        if (c >= 20) goto L11;
    L9:
        com.yy.hiyo.app.perf.b.t(r6, r7, null);
        c++;
        return true;
    L12:
        if (r8 != null) goto L14;
    L20:
        r9 = new StringBuilder();
        goto L21
    L14:
        if (r8.contains("java.util.concurrent.TimeoutException") == false) goto L20;
        if (r8.contains("finalize") == false) goto L20;
        if (c >= 20) goto L20;
        goto L20
    }

    private static void g(Thread r2, Throwable r3) {
        if (r3 == null) goto L4;
        String r0 = r3.toString();
    L5:
        i.a("CrashProtecter");
        if (r2 != Looper.getMainLooper().getThread()) goto L12;
        if (t(r3, true, r0) == false) goto L10;
        r(r3);
        s();
        return;
    L10:
        r(r3);
        d.uncaughtException(r2, r3);
        return;
    L12:
        if (f(r3, r0, r0) == false) goto L15;
        return;
    L15:
        if (t(r3, false, r0) == false) goto L10;
        r(r3);
        return;
    L4:
        r0 = "";
        goto L5
    }

    public static boolean h(Throwable r11, String r12) {
        if (r11 == null) goto L11;
        if (p1.G(r11.getMessage()) == false) goto L11;
        if (r11.getMessage().contains("did not then call Service.startForeground") == false) goto L11;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L11:
        if (r11 != null) goto L13;
        return false;
    L13:
        String r3 = r11.getMessage();
        if (p1.E(r3) == false) goto L17;
        return false;
    L17:
        if (r3.contains("MissingWebViewPackageException") == false) goto L21;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L21:
        if (r3.contains("Bad notification posted from package com.live.party") == false) goto L25;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L25:
        if (r3.contains("android.os.DeadSystemException") == false) goto L29;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L29:
        if ((r11 instanceof VerifyError) == false) goto L35;
        if (r3.contains("Verifier rejected class com.bytedance.sdk.component.adexpress.dynamic.fug.zXS") == false) goto L35;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L35:
        if (d1.q() == false) goto L44;
        if (d1.g("catch_risk_crash", true) == false) goto L44;
        if ((r11 instanceof NullPointerException) == false) goto L44;
        if (r3.contains("com.google.android.gms.ads.nonagon.omid.p com.google.android.gms.ads.internal.webview") == false) goto L44;
        return true;
    L44:
        if (r3.contains("Using WebView from more than one process at once with the same data directory") == true) goto L118;
        if ((r11 instanceof RuntimeException) == false) goto L51;
        if (r3.contains("at org.chromium.android_webview.AwBrowserProcess.b(PG:11)") == true) goto L118;
    L51:
        if (r3.contains("android.app.RemoteServiceException") == false) goto L57;
        if (r3.contains("Bad notification posted from package") == false) goto L57;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L57:
        if (r3.contains("void android.location.LocationListener.onProviderEnabled(java.lang.String)") == false) goto L61;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L61:
        if (m(r11, r12) == false) goto L65;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L65:
        if (l(r11, r12) == false) goto L68;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L68:
        List<String> r4 = d(r11);
        if (r4.isEmpty() == false) goto L72;
        return false;
    L72:
        if (r4.contains("Cannot load WebView") == false) goto L75;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L75:
        Iterator<String> r5 = r4.iterator();
    L77:
        if (r5.hasNext() == false) goto L116;
        String r6 = r5.next();
        if (r6.contains("dlopen failed") == false) goto L85;
        if (r6.contains("libmonochrome") == false) goto L85;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L85:
        if (r6.contains("I/O error)") == false) goto L95;
        StackTraceElement[] r7 = r11.getStackTrace();
        int r8 = r7.length;
        int r9 = 0;
    L87:
        if (r9 >= 10) goto L95;
        if (r9 >= r8) goto L95;
        if (r7[r9].getMethodName().equals("installProvider") == true) goto L91;
        r9 = r9 + 1;
        goto L87
    L91:
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L95:
        if (r6.contains("Attempt to invoke virtual method 'boolean android.os.UserManager.isUserUnlockingOrUnlocked(int)' on a null object reference") == true) goto L96;
        if (r6.contains("open failed: EACCES (Permission denied)") == false) goto L105;
        if (n(r11) == false) goto L105;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L105:
        if (r6.contains("NetworkCallback was not registered") == false) goto L111;
        if (n(r11) == false) goto L111;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L111:
        if (r6.contains("Resource ID #0x") == false) goto L77;
        if (n(r11) == false) goto L77;
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L96:
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    L116:
        return false;
    L118:
        if (d1.q() == false) goto L120;
        d1.u("adnotusemultiprocess", true);
    L120:
        com.yy.hiyo.app.perf.b.t(r11, r12, null);
        return true;
    }

    public static synchronized void i() {
        monitor-enter(c.class);
        k();     // Catch: Throwable -> L7
        j();     // Catch: Throwable -> L7
        monitor-exit(c.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void j() {
        if (b == false) goto L6;
        return;
    L6:
        if (TryCatchSwitchConfig.c() == true) goto L8;
        return;
    L8:
        b = true;
        com.yy.base.crash.b.d(new b());
    }

    private static void k() {
        if (a == false) goto L6;
        return;
    L6:
        if (g.e() == false) goto L9;
        return;
    L9:
        if (g.e() == false) goto L15;
        boolean r0 = d1.g("pageautoswitch", false);
        boolean r1 = d1.g("pageautovoiceswitch", false);
        if (r0 == true) goto L15;
        if (r1 == true) goto L15;
        return;
    L15:
        if (com.yy.base.g.f == false) goto L17;
    L19:
        q("init!");
        a = true;
        d = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new a());
        return;
    L17:
        if (d1.g("crashprotectswitch", true) == true) goto L19;
    }

    private static boolean l(Throwable r3, String r4) {
        if (ServiceManager.v().b(IDFMService.class) == true) goto L5;
    L23:
        m.l("CrashProtecter", "isAabWebViewException not init aab or not had install df", new Object[0]);
        return false;
    L5:
        if (((IDFMService) ServiceManager.v().U(IDFMService.class)).NK() == false) goto L23;
        if ((r3 instanceof Resources.NotFoundException) == false) goto L15;
        if (r4.contains("Resource ID #0x") == true) goto L13;
        return false;
    L13:
        return n(r3);
    L15:
        if (r4.contains("Illegal meta data value: the child service doesn't exist") == false) goto L19;
        return n(r3);
    L19:
        if (r4.contains("Already registered a list of actions in this process") == true) goto L21;
        return false;
    L21:
        return n(r3);
    }

    private static boolean m(Throwable r2, String r3) {
        if ((r2 instanceof NumberFormatException) == true) goto L5;
        return false;
    L5:
        if (r3 != null) goto L7;
    L17:
        return false;
    L7:
        if (r3.contains("java.lang.NumberFormatException: For input string") == false) goto L17;
        StackTraceElement[] r4 = r2.getStackTrace();
        if (r4 == null) goto L17;
        if (r4.length < 4) goto L17;
        if (p1.k(r4[3].getClassName(), "ninja.com.device.faker.util.sensor.FakeLightSensorUtil") == false) goto L17;
        return true;
    }

    private static boolean n(Throwable r5) {
        StackTraceElement[] r6 = r5.getStackTrace();
        int r0 = r6.length;
        int r2 = 0;
    L4:
        if (r2 >= 10) goto L18;
        if (r2 >= r0) goto L18;
        if (r6[r2].getClassName().contains(".chromium.") == true) goto L13;
        if (r6[r2].getClassName().contains("android.webkit.WebView") == true) goto L13;
        r2 = r2 + 1;
    L13:
        if (c <= 3) goto L16;
        m.l("CrashProtecter", "isWebViewException not protect sProtectTimes: %d", new Object[]{Integer.valueOf(c)});
        return false;
    L16:
        m.l("CrashProtecter", "isWebViewException protect sProtectTimes: %d", new Object[]{Integer.valueOf(c)});
        com.yy.hiyo.aab.b.a.d(true, true);
        return true;
    L18:
        return false;
    }

    private static /* synthetic */ boolean o(String r1, Throwable r2) {
        if (com.yy.base.g.f == false) goto L7;
        return false;
    L7:
        return c(r1, r2);
    }

    private static void p(StackTraceElement r4, String r5) {
        if (r4 == null) goto L16;
        String r0 = r4.getClassName();
        String r1 = r4.getFileName();
        String r2 = r4.getMethodName();
        int r6 = r4.getLineNumber();
        StringBuilder r3 = new StringBuilder();
        r3.append(r5);
        r3.append(" className:");
        if (r0 != null) goto L7;
        r0 = "";
    L7:
        r3.append(r0);
        r3.append(",fileName:");
        if (r1 != null) goto L11;
        r1 = "";
    L11:
        r3.append(r1);
        r3.append(",methodName:");
        if (r2 != null) goto L15;
        r2 = "";
    L15:
        r3.append(r2);
        r3.append(",lineNumber");
        r3.append(r6);
        String r7 = r3.toString();
    L17:
        q(r7);
        return;
    L16:
        r7 = r5 + " null";
        goto L17
    }

    private static void q(String r2) {
        m.d("CrashProtecter", r2, new Object[0]);
        Log.e("CrashProtecter", r2);
    }

    private static void r(Throwable r1) {
        m.e("CrashProtecter", r1);
    }

    private static void s() {
        com.yy.hiyo.crashprotect.a.b++;
        c++;
        Looper.loop();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        String r2 = th.toString();
        q("Looper.loop catch:" + r2);
        if (t(th, true, r2) == false) goto L9;
        s();
        return;
    L9:
        Thread.UncaughtExceptionHandler r1 = d;
        if (r1 == null) goto L12;
        r1.uncaughtException(Looper.getMainLooper().getThread(), th);
        return;
    L12:
        r1.c(th);
    }

    private static boolean t(Throwable r3, boolean r4, String r5) {
        if (r3 != null) goto L18;
        return false;
    L18:
    L15:
        th = move-exception;
        q("needCatch:" + th.toString());
        return false;
    L6:
        if (h(r3, r5) == false) goto L9;
        return true;
    L9:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.CRASH_PROTECT);     // Catch: Throwable -> L15
        if ((r1 instanceof com.yy.appbase.unifyconfig.config.opt.crash.protect.a) == true) goto L12;
        q("config is Empty!");     // Catch: Throwable -> L15
        return com.yy.hiyo.crashprotect.a.m(r3, r4);
    L12:
        return u(r3, r4, r5, (com.yy.appbase.unifyconfig.config.opt.crash.protect.a) r1);
    }

    private static boolean u(Throwable r3, boolean r4, String r5, com.yy.appbase.unifyconfig.config.opt.crash.protect.a r6) {
        if (r6.j(r4, c, r3) == false) goto L6;
        com.yy.hiyo.app.perf.b.t(r3, r5, null);
        return true;
    L6:
        androidx.core.util.d<Boolean, String> r7 = r6.i(r4, r3, c);
        if (r7.a.booleanValue() == false) goto L21;
        com.yy.hiyo.app.perf.b.t(r3, r5, r7.b);
    L19:
        return r7.a.booleanValue();
    L21:
        StackTraceElement[] r8 = r3.getStackTrace();     // Catch: Throwable -> L20
        if (r8.length <= 4) goto L14;
        StackTraceElement r9 = r8[0];
        StackTraceElement r10 = r8[1];
        p(r9, "StackTraceElement elementOne");
        p(r10, "StackTraceElement elementTwo");
        goto L19
    L14:
        if (r8.length < 1) goto L16;
        p(r8[0], "StackTraceElement elementOne");
    L16:
        q(c + ",StackTraceElement length not valid:" + r8.length);
    L20:
        return false;
    }
}
