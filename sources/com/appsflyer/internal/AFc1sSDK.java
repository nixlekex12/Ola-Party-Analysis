package com.appsflyer.internal;

import android.graphics.ImageFormat;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.annotation.WorkerThread;
import com.appsflyer.AFLogger;
import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1sSDK implements AFc1wSDK {
    private static long AFLogger$LogLevel = 0;
    private static int AFVersionDeclaration = 0;
    private static int afErrorLogForExcManagerOnly = 1;
    private static char[] afInfoLog;

    @NotNull
    private AFb1bSDK AFInAppEventParameterName;

    @NotNull
    private final kotlin.j AFInAppEventType;

    @NotNull
    private final kotlin.j AFKeystoreWrapper;

    @NotNull
    private final kotlin.j AFLogger;

    @NotNull
    private final kotlin.j afDebugLog;

    @NotNull
    private final String afErrorLog;

    @NotNull
    private final kotlin.j afRDLog;

    @NotNull
    private final kotlin.j valueOf;

    @NotNull
    private final kotlin.j values;

    static {
        afInfoLog = new char[]{'b', 52895, 40379, 27817, 15312};
        AFLogger$LogLevel = 3959152623767768813L;
    }

    public AFc1sSDK(@NotNull AFb1bSDK r2) {
        Intrinsics.checkNotNullParameter(r2, "");
        this.AFInAppEventParameterName = r2;
        this.valueOf = kotlin.k.b(new AnonymousClass2(this));
        this.values = kotlin.k.b(new AnonymousClass4(this));
        this.AFKeystoreWrapper = kotlin.k.b(new AnonymousClass5(this));
        this.AFInAppEventType = kotlin.k.b(new AnonymousClass6(this));
        this.afDebugLog = kotlin.k.b(new AnonymousClass3(this));
        this.afErrorLog = "6.11.2";
        this.AFLogger = kotlin.k.b(new AnonymousClass1(this));
        this.afRDLog = kotlin.k.b(new AnonymousClass7(this));
    }

    public static final /* synthetic */ AFb1bSDK AFInAppEventParameterName(AFc1sSDK r3) {
        int r0 = AFVersionDeclaration;
        int r1 = r0 + 85;
        afErrorLogForExcManagerOnly = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) != 0) goto L5;
        char r2 = 'c';
    L6:
        AFb1bSDK r4 = r3.AFInAppEventParameterName;
        if (r2 == 'c') goto L15;
    L11:
        int r5 = r0 + 67;
        afErrorLogForExcManagerOnly = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        return r4;
    L15:
        int r7 = 43 / 0;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L5:
        r2 = 'Z';
        goto L6
    }

    private final Map<String, String> AFInAppEventParameterName(AFe1xSDK r9) {
        Object[] r7 = new Object[1];
        AFInAppEventType(ImageFormat.getBitsPerPixel(0) + 6, (-1) - TextUtils.indexOf("", '0', 0, 0), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), r7);
        Map<String, String> r10 = j0.k(new Pair[]{kotlin.o.a(((String) r7[0]).intern(), Build.BRAND), kotlin.o.a("model", Build.MODEL), kotlin.o.a(HiAnalyticsConstant.BI_KEY_APP_ID, afRDLog().AFKeystoreWrapper.valueOf.getPackageName()), kotlin.o.a("p_ex", new AFa1aSDK().AFInAppEventType()), kotlin.o.a("api", String.valueOf(Build.VERSION.SDK_INT)), kotlin.o.a("sdk", afErrorLog()), kotlin.o.a("uid", AFb1xSDK.values(new WeakReference(afRDLog().AFKeystoreWrapper.valueOf))), kotlin.o.a("exc_config", r9.valueOf())});
        int r0 = AFVersionDeclaration + 55;
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        return r10;
    }

    private static void AFInAppEventType(int r10, int r11, char r12, Object[] r13) {
        Object r0 = AFg1pSDK.AFKeystoreWrapper;
        monitor-enter(r0);
        char[] r1 = new char[r10];     // Catch: Throwable -> L12
        AFg1pSDK.valueOf = 0;     // Catch: Throwable -> L12
    L5:
        int r3 = AFg1pSDK.valueOf;     // Catch: Throwable -> L12
        if (r3 >= r10) goto L8;
        r1[r3] = (char) ((((long) afInfoLog[r11 + r3]) ^ (((long) r3) * AFLogger$LogLevel)) ^ ((long) r12));     // Catch: Throwable -> L12
        AFg1pSDK.valueOf = r3 + 1;     // Catch: Throwable -> L12
        goto L5
    L8:
        String r14 = new String(r1);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        r13[0] = r14;
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private static final void AFInAppEventType(AFc1sSDK r3) {
        int r0 = AFVersionDeclaration + 89;
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = false;
    L6:
        Intrinsics.checkNotNullParameter(r3, "");
        r3.afErrorLogForExcManagerOnly();
        if (r1 != true) goto L13;
        return;
    L13:
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = true;
        goto L6
    }

    private static final void AFInAppEventType(AFc1sSDK r5, Throwable r6, String r7) {
        boolean r1 = true;
        int r0 = afErrorLogForExcManagerOnly + 1;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        int r2 = r0 % 2;
        Intrinsics.checkNotNullParameter(r5, "");
        Intrinsics.checkNotNullParameter(r6, "");
        Intrinsics.checkNotNullParameter(r7, "");
        if (r2 == 0) goto L14;
        AFe1xSDK r3 = r5.afWarnLog();
        int r4 = 18 / 0;     // Catch: Throwable -> L12
        if (r3 == null) goto L9;
        char r8 = 11;
    L10:
        if (r8 != 'A') goto L17;
    L19:
        r1 = false;
    L21:
        if (r1 == false) goto L23;
        char r9 = '9';
    L24:
        if (r9 == 18) goto L29;
        r5.AFInAppEventType().AFInAppEventType(r6, r7);
        return;
    L29:
        return;
    L23:
        r9 = 18;
    L17:
        if (r5.AFKeystoreWrapper(r3) != true) goto L19;
        int r10 = afErrorLogForExcManagerOnly + 13;
        AFVersionDeclaration = r10 % TJ.FLAG_FORCESSE3;
        int r11 = r10 % 2;
        goto L21
    L9:
        r8 = 'A';
    L12:
        th = move-exception;
        throw th;
    L14:
        r3 = r5.afWarnLog();
        if (r3 == null) goto L19;
        goto L19
    }

    private final boolean AFInAppEventType(AFe1xSDK r13) {
        long r0 = System.currentTimeMillis();
        long r2 = AFLogger().AFInAppEventType("af_send_exc_to_server_window", -1);
        if (r13.values >= (r0 / 1000)) goto L6;
        return false;
    L6:
        if (r2 == (-1)) goto L45;
        int r4 = afErrorLogForExcManagerOnly + 23;
        AFVersionDeclaration = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L10;
        boolean r5 = false;
    L11:
        if (r5 == false) goto L48;
        if (r2 >= r0) goto L15;
        boolean r1 = false;
    L16:
        if (r1 == false) goto L45;
        int r3 = AFLogger().AFKeystoreWrapper("af_send_exc_min", -1);
        if (r3 == (-1)) goto L20;
        char r6 = '#';
    L21:
        if (r6 != '#') goto L36;
        int r7 = afErrorLogForExcManagerOnly + 27;
        AFVersionDeclaration = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) == 0) goto L35;
        int r8 = 73 / 0;     // Catch: Throwable -> L32
        if (AFInAppEventType().AFInAppEventType() >= r3) goto L29;
        boolean r9 = false;
    L30:
        if (r9 == false) goto L36;
    L37:
        String r14 = r13.AFKeystoreWrapper;
        Intrinsics.checkNotNullExpressionValue(r14, "");
        if (AFc1uSDK.AFa1ySDK.AFInAppEventParameterName(r14) != AFc1uSDK.AFa1ySDK.AFInAppEventParameterName(afErrorLog())) goto L40;
        return true;
    L40:
        return false;
    L29:
        r9 = true;
    L32:
        th = move-exception;
        throw th;
    L35:
        if (AFInAppEventType().AFInAppEventType() >= r3) goto L37;
    L36:
        return false;
    L20:
        r6 = '\t';
        goto L21
    L15:
        r1 = true;
        goto L16
    L48:
        throw null;     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        throw th;
    L10:
        r5 = true;
    L45:
        return false;
    }

    private static Map<String, Object> AFKeystoreWrapper(Map<String, ? extends Object> r4, List<AFc1xSDK> r5) {
        int r0 = afErrorLogForExcManagerOnly + 111;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        char r2 = 0;
        Map<String, Object> r6 = j0.k(new Pair[]{kotlin.o.a("deviceInfo", r4), kotlin.o.a("excs", AFc1uSDK.AFa1ySDK.values(r5))});
        int r7 = AFVersionDeclaration + 23;
        afErrorLogForExcManagerOnly = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) != 0) goto L5;
        r2 = 'C';
    L5:
        if (r2 != 0) goto L11;
        return r6;
    L11:
        throw null;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private static final void AFKeystoreWrapper(AFc1sSDK r2) {
        int r0 = afErrorLogForExcManagerOnly + 87;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        Intrinsics.checkNotNullParameter(r2, "");
        r2.getLevel();
        int r3 = AFVersionDeclaration + 85;
        afErrorLogForExcManagerOnly = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) != 0) goto L5;
        char r4 = '\t';
    L6:
        if (r4 != '[') goto L13;
        return;
    L13:
        int r5 = 39 / 0;     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L5:
        r4 = '[';
        goto L6
    }

    @WorkerThread
    private final void AFKeystoreWrapper(String r3, String r4) {
        int r0 = AFVersionDeclaration + 95;
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        byte[] r2 = r3.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r2, "");
        Map<String, String> r5 = j0.e(kotlin.o.a("Authorization", AFb1wSDK.AFInAppEventType(r3, r4)));
        AFVersionDeclaration().AFInAppEventParameterName(r2, r5, AdError.SERVER_ERROR_CODE);
        int r6 = afErrorLogForExcManagerOnly + 33;
        AFVersionDeclaration = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) == 0) goto L5;
        char r7 = 'K';
    L6:
        if (r7 == 'K') goto L13;
        return;
    L13:
        int r8 = 36 / 0;     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L5:
        r7 = '\f';
        goto L6
    }

    private final boolean AFKeystoreWrapper(AFe1xSDK r14) {
        int r0 = afErrorLogForExcManagerOnly + 113;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        long r2 = System.currentTimeMillis();
        long r3 = AFLogger().AFInAppEventType("af_send_exc_to_server_window", -1);
        if (r14.values < (r2 / 1000)) goto L5;
        boolean r6 = false;
    L6:
        if (r6 == false) goto L9;
    L25:
        int r15 = AFVersionDeclaration + 99;
        afErrorLogForExcManagerOnly = r15 % TJ.FLAG_FORCESSE3;
        int r16 = r15 % 2;
        return false;
    L9:
        if (r3 == (-1)) goto L11;
        char r4 = ':';
    L12:
        if (r4 == ':') goto L15;
    L19:
        return false;
    L15:
        if (r3 >= r2) goto L17;
        boolean r5 = true;
    L18:
        if (r5 == true) goto L19;
        String r17 = r14.AFKeystoreWrapper;
        Intrinsics.checkNotNullExpressionValue(r17, "");
        if (AFc1uSDK.AFa1ySDK.AFInAppEventParameterName(r17) != AFc1uSDK.AFa1ySDK.AFInAppEventParameterName(afErrorLog())) goto L23;
        char r18 = '1';
    L24:
        if (r18 != '1') goto L25;
        return true;
    L23:
        r18 = 'Z';
        goto L24
    L17:
        r5 = false;
        goto L18
    L11:
        r4 = ',';
        goto L12
    L5:
        r6 = true;
        goto L6
    }

    private final AFb1fSDK AFLogger() {
        int r0 = AFVersionDeclaration + 23;
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = '*';
    L6:
        if (r1 == '*') goto L9;
        AFb1fSDK r2 = (AFb1fSDK) this.AFKeystoreWrapper.getValue();
        int r3 = AFVersionDeclaration + 23;
        afErrorLogForExcManagerOnly = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return r2;
    L9:
        AFb1fSDK r5 = (AFb1fSDK) this.AFKeystoreWrapper.getValue();
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = 'E';
        goto L6
    }

    private final synchronized void AFLogger$LogLevel() {
        monitor-enter(this);
        int r0 = afErrorLogForExcManagerOnly + 25;     // Catch: Throwable -> L52
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L52
        if ((r0 % 2) == 0) goto L12;
        AFe1xSDK r1 = afWarnLog();     // Catch: Throwable -> L52
        int r3 = 54 / 0;     // Catch: Throwable -> L10
        if (r1 != null) goto L17;
    L18:
        long r4 = -1;
    L19:
        long r5 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L52
        AFe1xSDK r2 = afWarnLog();     // Catch: NullPointerException -> L29 Throwable -> L52
        if (r2 == null) goto L24;
        String r6 = r2.AFKeystoreWrapper;     // Catch: NullPointerException -> L29 Throwable -> L52
    L25:
        if (r6 != null) goto L31;
        int r7 = afErrorLogForExcManagerOnly + 13;     // Catch: Throwable -> L52
        AFVersionDeclaration = r7 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L52
        int r8 = r7 % 2;     // Catch: Throwable -> L52
        r6 = "";
    L31:
        if (r4 >= r5) goto L36;
        Intrinsics.checkNotNullParameter("TTL is already passed", "");     // Catch: Throwable -> L52
        AFLogger.afRDLog("[Exception Manager]: ".concat("TTL is already passed"));     // Catch: Throwable -> L52
        AFLogger().valueOf("af_send_exc_to_server_window");     // Catch: Throwable -> L52
        AFInAppEventType().values();     // Catch: Throwable -> L52
        monitor-exit(this);
        return;
    L36:
        if (AFc1uSDK.AFa1ySDK.AFInAppEventParameterName(r6) == (-1)) goto L38;
        char r9 = '(';
    L39:
        if (r9 == '(') goto L42;
    L49:
        AFLogger().valueOf("af_send_exc_to_server_window");     // Catch: Throwable -> L52
        AFInAppEventType().values();     // Catch: Throwable -> L52
        monitor-exit(this);
        return;
    L42:
        if (AFc1uSDK.AFa1ySDK.AFInAppEventParameterName(r6) > AFc1uSDK.AFa1ySDK.AFInAppEventParameterName(afErrorLog())) goto L44;
        char r10 = 'W';
    L45:
        if (r10 == '*') goto L49;
        AFInAppEventType().valueOf(new String[]{afErrorLog()});     // Catch: Throwable -> L52
        int r11 = afErrorLogForExcManagerOnly + 61;     // Catch: Throwable -> L52
        AFVersionDeclaration = r11 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L52
        int r12 = r11 % 2;     // Catch: Throwable -> L52
        monitor-exit(this);
        return;
    L44:
        r10 = '*';
        goto L45
    L38:
        r9 = 6;
        goto L39
    L24:
        r6 = null;
    L29:
        r6 = "NOT_DETECTED";
    L17:
        r4 = r1.values;     // Catch: Throwable -> L52
        goto L19
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L52
    L12:
        r1 = afWarnLog();     // Catch: Throwable -> L52
        if (r1 == null) goto L15;
        boolean r13 = true;
    L16:
        if (r13 == false) goto L18;
    L15:
        r13 = false;
    L52:
        th = move-exception;
        throw th;
    }

    @NotNull
    private AFc1uSDK AFVersionDeclaration() {
        int r0 = afErrorLogForExcManagerOnly + 63;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L6:
        if (r1 == false) goto L13;
        return (AFc1uSDK) this.afRDLog.getValue();
    L13:
        int r2 = 40 / 0;     // Catch: Throwable -> L11
        return (AFc1uSDK) this.afRDLog.getValue();
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = true;
        goto L6
    }

    public static /* synthetic */ void a(AFc1sSDK r0) {
        AFKeystoreWrapper(r0);
    }

    private final AFe1pSDK afDebugLog() {
        int r0 = afErrorLogForExcManagerOnly + 27;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFe1pSDK r2 = (AFe1pSDK) this.AFInAppEventType.getValue();
        int r3 = AFVersionDeclaration + 9;
        afErrorLogForExcManagerOnly = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) != 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == true) goto L13;
        return r2;
    L13:
        int r5 = 95 / 0;     // Catch: Throwable -> L10
        return r2;
    L10:
        th = move-exception;
        throw th;
    L5:
        r4 = false;
        goto L6
    }

    @NotNull
    private String afErrorLog() {
        int r0 = AFVersionDeclaration;
        int r1 = r0 + 65;
        afErrorLogForExcManagerOnly = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        String r3 = this.afErrorLog;
        int r4 = r0 + 7;
        afErrorLogForExcManagerOnly = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L5;
        char r5 = '%';
    L6:
        if (r5 == '%') goto L13;
        return r3;
    L13:
        int r6 = 80 / 0;     // Catch: Throwable -> L11
        return r3;
    L11:
        th = move-exception;
        throw th;
    L5:
        r5 = '\t';
        goto L6
    }

    private final void afErrorLogForExcManagerOnly() {
        int r0 = afErrorLogForExcManagerOnly + 101;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = '8';
    L6:
        if (r1 != 28) goto L19;
        AFe1xSDK r2 = afWarnLog();
        if (r2 != null) goto L10;
        return;
    L10:
        if (AFInAppEventType(r2) == false) goto L17;
        String r3 = afDebugLog().AFInAppEventParameterName;
        if (r3 == null) goto L15;
        String r4 = new JSONObject(AFKeystoreWrapper(AFInAppEventParameterName(r2), AFInAppEventType().AFKeystoreWrapper())).toString();
        Intrinsics.checkNotNullExpressionValue(r4, "");
        Intrinsics.checkNotNullExpressionValue(r3, "");
        AFKeystoreWrapper(r4, r3);
        return;
    L15:
        int r5 = AFVersionDeclaration + 113;
        afErrorLogForExcManagerOnly = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        return;
    L17:
        Intrinsics.checkNotNullParameter("skipping", "");
        AFLogger.afRDLog("[Exception Manager]: ".concat("skipping"));
        return;
    L19:
        afWarnLog();
        throw null;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L5:
        r1 = 28;
        goto L6
    }

    private final ExecutorService afInfoLog() {
        int r0 = afErrorLogForExcManagerOnly + 45;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        ExecutorService r2 = (ExecutorService) this.afDebugLog.getValue();
        int r3 = AFVersionDeclaration + 69;
        afErrorLogForExcManagerOnly = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return r2;
    }

    private final AFb1dSDK afRDLog() {
        int r0 = AFVersionDeclaration + 83;
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = false;
    L6:
        if (r1 == true) goto L8;
        AFb1dSDK r2 = (AFb1dSDK) this.values.getValue();
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L8:
        return (AFb1dSDK) this.values.getValue();
    L5:
        r1 = true;
        goto L6
    }

    private final AFe1xSDK afWarnLog() {
        AFf1zSDK r0 = valueOf().valueOf();
        if (r0 == null) goto L5;
        char r2 = 14;
    L7:
        if (r2 == '[') goto L16;
        int r1 = afErrorLogForExcManagerOnly;
        int r3 = r1 + 53;
        AFVersionDeclaration = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        AFe1kSDK r5 = r0.AFKeystoreWrapper;
        if (r4 != 0) goto L24;
        if (r5 == null) goto L16;
        AFe1xSDK r6 = r5.AFInAppEventType;
        int r7 = r1 + 33;
        AFVersionDeclaration = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return r6;
    L24:
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L16:
        int r9 = AFVersionDeclaration + 29;
        afErrorLogForExcManagerOnly = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) == 0) goto L22;
        return null;
    L22:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L5:
        r2 = '[';
        goto L7
    }

    public static /* synthetic */ void b(AFc1sSDK r0, Throwable r1, String r2) {
        AFInAppEventType(r0, r1, r2);
    }

    public static /* synthetic */ void c(AFc1sSDK r0) {
        values(r0);
    }

    public static /* synthetic */ void d(AFc1sSDK r0) {
        AFInAppEventType(r0);
    }

    private final synchronized void getLevel() {
        monitor-enter(this);
        int r0 = AFVersionDeclaration + 93;     // Catch: Throwable -> L29
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L29
        boolean r1 = false;
        if ((r0 % 2) != 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == true) goto L24;
        AFe1xSDK r3 = afWarnLog();     // Catch: Throwable -> L29
        if (r3 == null) goto L22;
        int r4 = afErrorLogForExcManagerOnly + 85;     // Catch: Throwable -> L29
        AFVersionDeclaration = r4 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L29
        int r5 = r4 % 2;     // Catch: Throwable -> L29
        if (r3.AFInAppEventParameterName != (-1)) goto L16;
        AFLogger().valueOf("af_send_exc_to_server_window");     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L16:
        if (AFLogger().AFInAppEventType("af_send_exc_to_server_window", -1) != (-1)) goto L18;
        r1 = true;
    L18:
        if (r1 == false) goto L20;
        int r6 = r3.AFInAppEventType;     // Catch: Throwable -> L29
        long r7 = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(r3.AFInAppEventParameterName);     // Catch: Throwable -> L29
        AFb1fSDK r8 = AFLogger();     // Catch: Throwable -> L29
        r8.AFKeystoreWrapper("af_send_exc_to_server_window", r7);     // Catch: Throwable -> L29
        r8.AFInAppEventType("af_send_exc_min", r6);     // Catch: Throwable -> L29
    L20:
        monitor-exit(this);
        return;
    L22:
        monitor-exit(this);
        return;
    L24:
        afWarnLog();     // Catch: Throwable -> L29
        throw null;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L6:
        r2 = false;
    L29:
        th = move-exception;
        throw th;
    }

    private final AFc1tSDK valueOf() {
        int r0 = AFVersionDeclaration + 35;
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = false;
    L6:
        if (r1 == false) goto L13;
        return (AFc1tSDK) this.valueOf.getValue();
    L13:
        int r2 = 36 / 0;     // Catch: Throwable -> L11
        return (AFc1tSDK) this.valueOf.getValue();
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = true;
        goto L6
    }

    private static final void values(AFc1sSDK r4) {
        int r0 = afErrorLogForExcManagerOnly + 35;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L6:
        Intrinsics.checkNotNullParameter(r4, "");
        r4.AFLogger$LogLevel();
        if (r1 != true) goto L14;
        return;
    L14:
        int r5 = 26 / 0;     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = true;
        goto L6
    }

    @Override // com.appsflyer.internal.AFc1wSDK
    public final void AFInAppEventParameterName() {
        int r0 = afErrorLogForExcManagerOnly + 35;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        afInfoLog().execute(new o(this));
        int r2 = AFVersionDeclaration + 13;
        afErrorLogForExcManagerOnly = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
    }

    @NotNull
    public final AFc1vSDK AFInAppEventType() {
        int r0 = afErrorLogForExcManagerOnly + LocationRequest.PRIORITY_NO_POWER;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = '>';
    L6:
        if (r1 == '>') goto L9;
        AFc1vSDK r2 = (AFc1vSDK) this.AFLogger.getValue();
        int r3 = afErrorLogForExcManagerOnly + 117;
        AFVersionDeclaration = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return r2;
    L9:
        AFc1vSDK r5 = (AFc1vSDK) this.AFLogger.getValue();
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = 'J';
        goto L6
    }

    @Override // com.appsflyer.internal.AFc1wSDK
    public final void AFKeystoreWrapper() {
        int r0 = AFVersionDeclaration + 103;
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L9;
        afInfoLog().execute(new q(this));
        int r2 = afErrorLogForExcManagerOnly + 65;
        AFVersionDeclaration = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
        return;
    L9:
        afInfoLog().execute(new q(this));
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.appsflyer.internal.AFc1wSDK
    public final void AFKeystoreWrapper(@NotNull final Throwable r3, @NotNull final String r4) {
        int r0 = afErrorLogForExcManagerOnly + 67;
        AFVersionDeclaration = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        Intrinsics.checkNotNullParameter(r3, "");
        Intrinsics.checkNotNullParameter(r4, "");
        afInfoLog().execute(new p(this, r3, r4));
        int r5 = afErrorLogForExcManagerOnly + 115;
        AFVersionDeclaration = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
    }

    @Override // com.appsflyer.internal.AFc1wSDK
    public final void values() {
        int r0 = AFVersionDeclaration + 111;
        afErrorLogForExcManagerOnly = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        afInfoLog().execute(new r(this));
        int r2 = AFVersionDeclaration + 117;
        afErrorLogForExcManagerOnly = r2 % TJ.FLAG_FORCESSE3;
        if ((r2 % 2) != 0) goto L5;
        char r3 = '?';
    L6:
        if (r3 == '?') goto L12;
        return;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r3 = 'Q';
        goto L6
    }
}
