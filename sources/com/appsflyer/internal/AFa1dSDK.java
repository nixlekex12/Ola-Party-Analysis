package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.appcompat.widget.j0;
import com.appsflyer.AFKeystoreWrapper;
import com.appsflyer.AFLogger;
import com.appsflyer.AFVersionDeclaration;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.net.URI;
import java.nio.charset.Charset;
import java.security.KeyStoreException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1dSDK extends AppsFlyerLib {
    static AppsFlyerInAppPurchaseValidatorListener AFInAppEventParameterName = null;
    public static final String AFKeystoreWrapper = null;

    @VisibleForTesting
    private static String AFLogger = null;

    @VisibleForTesting
    private static AFa1dSDK afRDLog = null;
    private static char[] onAppOpenAttribution = null;
    private static int onAttributionFailure = 0;
    private static boolean onDeepLinking = false;
    private static int onResponseError = 0;
    private static boolean onValidateInApp = false;
    private static int onValidateInAppFailure = 1;
    public static final String valueOf = null;
    static final String values = null;
    public volatile AppsFlyerConversionListener AFInAppEventType;
    private long AFLogger$LogLevel;
    private String AFVersionDeclaration;
    private boolean AppsFlyer2dXConversionCallback;
    String afDebugLog;
    public AFa1fSDK afErrorLog;
    private boolean afErrorLogForExcManagerOnly;
    private long afInfoLog;
    private Map<Long, String> afWarnLog;
    private long getLevel;
    private Application init;
    private boolean onAppOpenAttributionNative;
    private String onAttributionFailureNative;
    private final Executor onConversionDataFail;
    private boolean onConversionDataSuccess;
    private SharedPreferences onDeepLinkingNative;
    private final AFa1aSDK onInstallConversionDataLoadedNative;
    private boolean onInstallConversionFailureNative;

    @NonNull
    private final AFb1aSDK onResponse;
    private Map<String, Object> onResponseErrorNative;
    private AFb1kSDK onResponseNative;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFa1dSDK$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] AFKeystoreWrapper = null;

        static {
            int[] r0 = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            AFKeystoreWrapper = r0;
            r0[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            AFKeystoreWrapper[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    class AFa1xSDK implements Runnable {
        private final AFa1qSDK AFInAppEventType;
        private /* synthetic */ AFa1dSDK valueOf;

        private AFa1xSDK(AFa1dSDK r1, AFa1qSDK r2) {
            this.valueOf = r1;
            this.AFInAppEventType = r2;
        }

        /* synthetic */ AFa1xSDK(AFa1dSDK r1, AFa1qSDK r2, byte r3) {
            this(r1, r2);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.AFInAppEventType.AFKeystoreWrapper() == false) goto L5;
            AFd1eSDK r0 = new AFd1eSDK(this.AFInAppEventType, this.valueOf.AFInAppEventParameterName());
            r0.getLevel = AFa1dSDK.AFInAppEventType(this.valueOf);
            AFd1wSDK r1 = r0;
        L6:
            AFd1xSDK r2 = this.valueOf.AFInAppEventParameterName().afWarnLog();
            r2.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r2, r1));
            return;
        L5:
            r1 = new AFd1gSDK(this.AFInAppEventType, this.valueOf.AFInAppEventParameterName());
            goto L6
        }
    }

    class AFa1ySDK implements AFd1vSDK {
        private /* synthetic */ AFa1dSDK AFKeystoreWrapper;

        private AFa1ySDK(AFa1dSDK r1) {
            this.AFKeystoreWrapper = r1;
        }

        /* synthetic */ AFa1ySDK(AFa1dSDK r1, byte r2) {
            this(r1);
        }

        private boolean AFInAppEventParameterName() {
            if (this.AFKeystoreWrapper.AFInAppEventType == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.appsflyer.internal.AFd1vSDK
        public final void AFInAppEventParameterName(AFd1wSDK<?> r1) {
        }

        @Override // com.appsflyer.internal.AFd1vSDK
        public final void valueOf(AFd1wSDK<?> r2) {
            if ((r2 instanceof AFd1eSDK) == false) goto L6;
            this.AFKeystoreWrapper.AFInAppEventParameterName().afRDLog().values(((AFd1gSDK) r2).afInfoLog.afInfoLog);
            return;
        }

        @Override // com.appsflyer.internal.AFd1vSDK
        public final void valueOf(AFd1wSDK<?> r8, AFc1bSDK r9) {
            if ((r8 instanceof AFd1gSDK) == false) goto L34;
            AFd1gSDK r0 = (AFd1gSDK) r8;
            boolean r1 = r8 instanceof AFd1eSDK;
            if (r1 == false) goto L17;
            if (AFInAppEventParameterName() == false) goto L17;
            AFd1eSDK r3 = (AFd1eSDK) r8;
            boolean r6 = true;
            if (r3.AFKeystoreWrapper != AFc1bSDK.AFInAppEventType) goto L11;
        L14:
            if (r6 == false) goto L17;
            AFe1oSDK r4 = new AFe1oSDK(r3, this.AFKeystoreWrapper.AFInAppEventParameterName().afErrorLog());
            AFd1xSDK r5 = this.AFKeystoreWrapper.AFInAppEventParameterName().afWarnLog();
            r5.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r5, r4));
            goto L17
        L11:
            if (r3.AFInAppEventParameterName == 1) goto L14;
            r6 = false;
        L17:
            if (r9 != AFc1bSDK.AFInAppEventType) goto L39;
            AFa1dSDK r10 = this.AFKeystoreWrapper;
            r10.valueOf(AFa1dSDK.AFInAppEventParameterName(r10)).valueOf("sentSuccessfully", "true");
            if ((r8 instanceof AFd1cSDK) == true) goto L25;
            AFb1qSDK r11 = new AFe1sSDK(AFa1dSDK.AFInAppEventParameterName(this.AFKeystoreWrapper)).AFKeystoreWrapper();
            if (r11 == null) goto L25;
            if (r11.AFInAppEventType() == false) goto L25;
            String r12 = r11.AFInAppEventParameterName;
            AFLogger.afDebugLog("Resending Uninstall token to AF servers: ".concat(String.valueOf(r12)));
            AFe1sSDK.values(r12);
        L25:
            ResponseNetwork r13 = r0.AFLogger;
            if (r13 == null) goto L30;
            JSONObject r14 = AFb1uSDK.AFInAppEventParameterName((String) r13.getBody());
            if (r14 == null) goto L30;
            AFa1dSDK.AFInAppEventType(this.AFKeystoreWrapper, r14.optBoolean("send_background", false));
        L30:
            if (r1 == false) goto L40;
            AFa1dSDK.AFInAppEventType(this.AFKeystoreWrapper, System.currentTimeMillis());
            return;
        L40:
            return;
        L39:
            return;
        L34:
            if ((r8 instanceof AFe1oSDK) == true) goto L36;
            return;
        L36:
            if (r9 == AFc1bSDK.AFInAppEventType) goto L42;
            AFe1rSDK r15 = new AFe1rSDK(this.AFKeystoreWrapper.AFInAppEventParameterName());
            AFd1xSDK r16 = this.AFKeystoreWrapper.AFInAppEventParameterName().afWarnLog();
            r16.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r16, r15));
            return;
        }
    }

    class AFa1zSDK implements Runnable {
        private final AFa1qSDK AFInAppEventParameterName;
        private /* synthetic */ AFa1dSDK AFKeystoreWrapper;

        private AFa1zSDK(AFa1dSDK r1, AFa1qSDK r2) {
            this.AFKeystoreWrapper = r1;
            this.AFInAppEventParameterName = r2;
        }

        /* synthetic */ AFa1zSDK(AFa1dSDK r1, AFa1qSDK r2, byte r3) {
            this(r1, r2);
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFa1dSDK.valueOf(this.AFKeystoreWrapper, this.AFInAppEventParameterName);
        }
    }

    static {
        values();
        values = "252";
        int r1 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127;
        Object[] r2 = new Object[1];
        AFInAppEventParameterName(null, null, "\u0094", r1, r2);
        String r0 = "6.11.2".substring(0, "6.11.2".lastIndexOf(((String) r2[0]).intern()));
        AFKeystoreWrapper = r0;
        AFLogger = "https://%sstats.%s/stats";
        StringBuilder r3 = new StringBuilder();
        r3.append(r0);
        r3.append("/androidevent?buildnumber=6.11.2&app_id=");
        valueOf = r3.toString();
        AFInAppEventParameterName = null;
        afRDLog = new AFa1dSDK();
        int r4 = onResponseError + 25;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
    }

    @VisibleForTesting
    public AFa1dSDK() {
        this.afInfoLog = -1;
        this.AFLogger$LogLevel = -1;
        this.getLevel = TimeUnit.SECONDS.toMillis(5);
        this.afErrorLogForExcManagerOnly = false;
        this.onInstallConversionDataLoadedNative = new AFa1aSDK();
        this.onInstallConversionFailureNative = false;
        this.onConversionDataSuccess = false;
        this.onConversionDataFail = com.yy.base.taskexecutor.hook.a.h("\u200bcom.appsflyer.internal.AFa1dSDK", "com.appsflyer.internal.AFa1dSDK#<init>");
        AFVersionDeclaration.init();
        this.onResponse = new AFb1aSDK();
        AFd1xSDK r1 = AFInAppEventParameterName().afWarnLog();
        AFa1ySDK r2 = new AFa1ySDK(this, 0);
        r1.AFKeystoreWrapper.add(r2);
    }

    private int AFInAppEventParameterName(SharedPreferences r3) {
        int r0 = onResponseError + 51;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        int r4 = AFKeystoreWrapper(r3, "appsFlyerAdRevenueCount", true);
        int r2 = onResponseError + 41;
        onValidateInAppFailure = r2 % TJ.FLAG_FORCESSE3;
        int r5 = r2 % 2;
        return r4;
    }

    static /* synthetic */ Application AFInAppEventParameterName(AFa1dSDK r3) {
        int r0 = onResponseError;
        int r1 = r0 + 121;
        onValidateInAppFailure = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        Application r4 = r3.init;
        int r5 = r0 + 107;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        return r4;
    }

    public static synchronized SharedPreferences AFInAppEventParameterName(Context r4) {
        monitor-enter(AFa1dSDK.class);
        int r1 = onResponseError + 93;     // Catch: Throwable -> L13
        onValidateInAppFailure = r1 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L13
        int r2 = r1 % 2;     // Catch: Throwable -> L13
        if (AFInAppEventType().onDeepLinkingNative != null) goto L7;
        char r3 = 5;
    L8:
        if (r3 == 'N') goto L10;
        int r5 = onValidateInAppFailure + 103;     // Catch: Throwable -> L13
        onResponseError = r5 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L13
        int r6 = r5 % 2;     // Catch: Throwable -> L13
        AFa1dSDK r7 = AFInAppEventType();     // Catch: Throwable -> L13
        r7.onDeepLinkingNative = r4.getApplicationContext().getSharedPreferences("appsflyer-data", 0);     // Catch: Throwable -> L13
    L10:
        SharedPreferences r8 = AFInAppEventType().onDeepLinkingNative;     // Catch: Throwable -> L13
        monitor-exit(AFa1dSDK.class);
        return r8;
    L7:
        r3 = 'N';
    L13:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"PrivateApi"})
    private static String AFInAppEventParameterName(String r8) {
        int r2 = onValidateInAppFailure + 77;
        onResponseError = r2 % TJ.FLAG_FORCESSE3;
        if ((r2 % 2) == 0) goto L5;
        char r3 = '#';
    L25:
        if (r3 == '#') goto L10;
        Object r9 = Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{String.class}).invoke(null, new Object[]{r8});     // Catch: Throwable -> L12
    L9:
        String r10 = (String) r9;     // Catch: Throwable -> L12
    L14:
        int r0 = onValidateInAppFailure + 15;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L17;
        char r1 = 'A';
    L18:
        if (r1 != 'Y') goto L23;
        return r10;
    L23:
        throw null;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L17:
        r1 = 'Y';
        goto L18
    L10:
        Method r4 = Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{String.class});     // Catch: Throwable -> L12
        Object[] r5 = new Object[1];     // Catch: Throwable -> L12
        r5[1] = r8;     // Catch: Throwable -> L12
        r9 = r4.invoke(null, r5);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th);
        r10 = null;
        goto L14
    L5:
        r3 = 'R';
        goto L25
    }

    private String AFInAppEventParameterName(SimpleDateFormat r5, Context r6) {
        int r0 = onValidateInAppFailure + 113;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 'Y';
    L7:
        if (r1 == 'Y') goto L22;
        String r2 = AFInAppEventParameterName(r6).getString("appsFlyerFirstInstall", null);
        if (r2 != null) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == true) goto L15;
    L20:
        AFLogger.afInfoLog("AppsFlyer: first launch date: ".concat(String.valueOf(r2)));
        return r2;
    L15:
        if (afRDLog(r6) == false) goto L18;
        AFLogger.afDebugLog("AppsFlyer: first launch detected");
        String r7 = r5.format(new Date());
    L17:
        r2 = r7;
        valueOf(r6).valueOf("appsFlyerFirstInstall", r2);
        goto L20
    L18:
        int r8 = onResponseError + 51;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        r7 = "";
        goto L17
    L11:
        r3 = false;
        goto L12
    L22:
        AFInAppEventParameterName(r6).getString("appsFlyerFirstInstall", null);
        throw null;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L5:
        r1 = 'K';
        goto L7
    }

    @SuppressLint({"HardwareIds"})
    private void AFInAppEventParameterName(Context r10, Map<String, Object> r11) {
        AppsFlyerProperties r1 = AppsFlyerProperties.getInstance();
        boolean r3 = false;
        if (r1.getBoolean("deviceTrackingDisabled", false) == false) goto L6;
        r11.put("deviceTrackingDisabled", "true");
        return;
    L6:
        AFb1fSDK r2 = AFInAppEventParameterName().afErrorLog();
        String r4 = AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventType(r2);
        if (AFb1tSDK.valueOf(r4) == true) goto L9;
        char r5 = '6';
    L10:
        if (r5 != '6') goto L13;
        int r6 = onValidateInAppFailure + 91;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        r11.put("imei", r4);
    L13:
        boolean r8 = r1.getBoolean("collectAndroidId", false);
        String r9 = r2.AFInAppEventParameterName("androidIdCached", null);
        if (r8 == true) goto L16;
    L47:
        String r12 = this.afDebugLog;
        if (r12 == null) goto L50;
        r3 = true;
    L50:
        if (r3 == true) goto L54;
    L52:
        r12 = null;
    L54:
        if (r12 == null) goto L56;
        char r13 = '^';
    L57:
        if (r13 == '^') goto L59;
        AFLogger.afInfoLog("Android ID was not collected.");
    L61:
        AFc1uSDK.AFa1ySDK r14 = AFa1fSDK.valueOf(r10);
        if (r14 == null) goto L76;
        HashMap r0 = new HashMap();
        r0.put("isManual", r14.AFInAppEventType);
        r0.put("val", r14.values);
        Boolean r15 = r14.AFKeystoreWrapper;
        if (r15 == null) goto L66;
        r0.put("isLat", r15);
    L66:
        r11.put("oaid", r0);
        return;
    L76:
        return;
    L59:
        int r16 = onValidateInAppFailure + 83;
        onResponseError = r16 % TJ.FLAG_FORCESSE3;
        int r17 = r16 % 2;
        r2.valueOf("androidIdCached", r12);
        r11.put("android_id", r12);
        if (r17 == 0) goto L61;
        throw null;     // Catch: Throwable -> L69
    L69:
        th = move-exception;
        throw th;
    L56:
        r13 = '/';
        goto L57
    L16:
        if (AFb1tSDK.valueOf(this.afDebugLog) == false) goto L18;
        boolean r18 = true;
    L19:
        if (r18 == false) goto L47;
        if (AFLogger(r10) == false) goto L52;
        r12 = Settings.Secure.getString(r10.getContentResolver(), "android_id");     // Catch: Exception -> L40
        if (r12 != null) goto L54;
        if (r9 == null) goto L28;
        char r19 = '4';
    L29:
        if (r19 == '4') goto L31;
        r9 = null;
    L46:
        r12 = r9;
        goto L54
    L31:
        int r20 = onValidateInAppFailure + 41;
        onResponseError = r20 % TJ.FLAG_FORCESSE3;
        if ((r20 % 2) != 0) goto L34;
        AFLogger.afDebugLog("use cached AndroidId: ".concat(String.valueOf(r9)));     // Catch: Exception -> L40
        goto L46
    L34:
        AFLogger.afDebugLog("use cached AndroidId: ".concat(String.valueOf(r9)));     // Catch: Exception -> L40
        throw null;     // Catch: Throwable -> L36 Exception -> L38
    L38:
        e = e;
        String r21 = r9;
    L42:
        if (r9 == null) goto L44;
        AFLogger.afDebugLog("use cached AndroidId: ".concat(r9));
    L45:
        AFLogger.afErrorLog(e.getMessage(), e);
        goto L46
    L44:
        r9 = r21;
    L36:
        th = move-exception;
        throw th;
    L28:
        r19 = 'L';
    L40:
        e = e;
        r21 = null;
        goto L42
    L18:
        r18 = false;
        goto L19
    L9:
        r5 = '_';
        goto L10
    }

    private static void AFInAppEventParameterName(Context r7, Map<String, Object> r8, String r9) {
        int r1 = onResponseError + 99;
        onValidateInAppFailure = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        SharedPreferences r10 = AFInAppEventParameterName(r7);
        SharedPreferences.Editor r3 = r10.edit();
        String r4 = r10.getString("prev_event_name", null);     // Catch: Exception -> L10
        if (r4 == null) goto L8;
        JSONObject r5 = new JSONObject();     // Catch: Exception -> L10
        r5.put("prev_event_timestamp", r10.getLong("prev_event_timestamp", -1));     // Catch: Exception -> L10
        r5.put("prev_event_name", r4);     // Catch: Exception -> L10
        r8.put("prev_event", r5);     // Catch: Exception -> L10
        int r11 = onValidateInAppFailure + 87;
        onResponseError = r11 % TJ.FLAG_FORCESSE3;
        int r12 = r11 % 2;
    L8:
        r3.putString("prev_event_name", r9).putLong("prev_event_timestamp", System.currentTimeMillis()).apply();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        AFLogger.afErrorLog("Error while processing previous event.", e);
    }

    private void AFInAppEventParameterName(AFa1qSDK r5) {
        int r0 = onResponseError;
        int r1 = r0 + 31;
        onValidateInAppFailure = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L37;
        byte r2 = 0;
        if (r5.afRDLog != null) goto L7;
        boolean r3 = false;
    L8:
        if (r3 == false) goto L10;
        boolean r4 = false;
    L12:
        if (AFKeystoreWrapper() == false) goto L14;
        boolean r6 = true;
    L15:
        if (r6 == false) goto L18;
        AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
        return;
    L18:
        if (r4 == true) goto L20;
    L35:
        valueOf(AFInAppEventParameterName().values(), new AFa1zSDK(this, r5, r2), 0, TimeUnit.MILLISECONDS);
        return;
    L20:
        if (AppsFlyerProperties.getInstance().getBoolean("launchProtectEnabled", true) == false) goto L22;
        boolean r7 = false;
    L23:
        if (r7 == false) goto L26;
        AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
    L30:
        this.afInfoLog = System.currentTimeMillis();
        int r8 = onValidateInAppFailure + 121;
        onResponseError = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        goto L35
    L26:
        if (afErrorLog() == false) goto L28;
        boolean r10 = true;
    L29:
        if (r10 != true) goto L30;
        AppsFlyerRequestListener r11 = r5.valueOf;
        if (r11 == null) goto L43;
        r11.onError(10, "Event timeout. Check 'minTimeBetweenSessions' param");
        return;
    L43:
        return;
    L28:
        r10 = false;
        goto L29
    L22:
        r7 = true;
        goto L23
    L14:
        r6 = false;
        goto L15
    L10:
        int r12 = r0 + 47;
        onValidateInAppFailure = r12 % TJ.FLAG_FORCESSE3;
        int r13 = r12 % 2;
        r4 = true;
        goto L12
    L7:
        r3 = true;
        goto L8
    L37:
        String r14 = r5.afRDLog;
        throw null;     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void AFInAppEventParameterName(AFd1aSDK r3) {
        if (r3 != AFd1aSDK.values) goto L5;
        char r4 = '2';
    L6:
        if (r4 == 'N') goto L8;
        int r5 = onValidateInAppFailure + 103;
        onResponseError = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        AFInAppEventParameterName().onDeepLinking().AFKeystoreWrapper();
    L8:
        int r7 = onResponseError + 15;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return;
    L5:
        r4 = 'N';
        goto L6
    }

    private static void AFInAppEventParameterName(String r2, boolean r3) {
        int r0 = onResponseError + 121;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AppsFlyerProperties.getInstance().set(r2, r3);
        int r4 = onResponseError + 69;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == true) goto L13;
        return;
    L13:
        int r6 = 11 / 0;     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L5:
        r5 = false;
        goto L6
    }

    private static void AFInAppEventParameterName(String r6, int[] r7, String r8, int r9, Object[] r10) {
        if (r8 == null) goto L4;
        Object r11 = r8.getBytes("ISO-8859-1");
    L4:
        byte[] r12 = (byte[]) r11;
        Object r13 = r6;
        if (r6 == null) goto L7;
        r13 = r6.toCharArray();
    L7:
        char[] r14 = (char[]) r13;
        Object r0 = AFg1mSDK.AFInAppEventParameterName;
        monitor-enter(r0);
        char[] r1 = onAppOpenAttribution;     // Catch: Throwable -> L37
        int r2 = onAttributionFailure;     // Catch: Throwable -> L37
        if (onValidateInApp == false) goto L20;
        int r15 = r12.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r15;     // Catch: Throwable -> L37
        char[] r16 = new char[r15];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L13:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L15;
        int r17 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r3 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r5 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r16[r17] = (char) (r1[r12[r3 - r5] + r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r5 + 1;     // Catch: Throwable -> L37
        goto L13
    L15:
        String r18 = new String(r16);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r18;
        return;
    L20:
        if (onDeepLinking == false) goto L29;
        int r19 = r14.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r19;     // Catch: Throwable -> L37
        char[] r20 = new char[r19];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L23:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L25;
        int r21 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r4 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r22 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r20[r21] = (char) (r1[r14[r4 - r22] - r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r22 + 1;     // Catch: Throwable -> L37
        goto L23
    L25:
        String r23 = new String(r20);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r23;
        return;
    L29:
        int r24 = r7.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r24;     // Catch: Throwable -> L37
        char[] r25 = new char[r24];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L31:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L33;
        int r26 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r27 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r28 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r25[r26] = (char) (r1[r7[r27 - r28] - r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r28 + 1;     // Catch: Throwable -> L37
        goto L31
    L33:
        String r29 = new String(r25);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r29;
        return;
    L37:
        th = move-exception;
        throw th;
    }

    private static void AFInAppEventParameterName(Map<String, Object> r6) {
        int r0 = onResponseError + 29;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = false;
    L6:
        char r3 = ' ';
        if (r1 == true) goto L18;
        String r2 = AppsFlyerProperties.getInstance().getString("oneLinkSlug");
        String r4 = AppsFlyerProperties.getInstance().getString("onelinkVersion");
        int r5 = 32 / 0;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        char r7 = 'E';
    L14:
        if (r7 != 'E') goto L22;
    L20:
        r6.put("onelink_id", r2);
    L22:
        if (r4 == null) goto L24;
        char r8 = '!';
    L25:
        if (r8 == '_') goto L27;
        int r9 = onResponseError + 47;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
        r6.put("onelink_ver", r4);
    L27:
        int r11 = onValidateInAppFailure + 19;
        onResponseError = r11 % TJ.FLAG_FORCESSE3;
        if ((r11 % 2) != 0) goto L31;
        r3 = ';';
    L31:
        if (r3 != ';') goto L37;
        return;
    L37:
        throw null;     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;
    L24:
        r8 = '_';
        goto L25
    L13:
        r7 = '%';
    L16:
        th = move-exception;
        throw th;
    L18:
        r2 = AppsFlyerProperties.getInstance().getString("oneLinkSlug");
        r4 = AppsFlyerProperties.getInstance().getString("onelinkVersion");
        if (r2 == null) goto L22;
    L5:
        r1 = true;
        goto L6
    }

    static /* synthetic */ long AFInAppEventType(AFa1dSDK r3, long r4) {
        int r0 = onResponseError + 117;
        int r1 = r0 % TJ.FLAG_FORCESSE3;
        onValidateInAppFailure = r1;
        if ((r0 % 2) != 0) goto L5;
        boolean r2 = true;
    L6:
        r3.AFLogger$LogLevel = r4;
        if (r2 == true) goto L23;
        int r5 = r1 + 69;
        onResponseError = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) == 0) goto L11;
        char r6 = '#';
    L12:
        if (r6 == '#') goto L25;
        return r4;
    L25:
        int r7 = 81 / 0;     // Catch: Throwable -> L17
        return r4;
    L17:
        th = move-exception;
        throw th;
    L11:
        r6 = 'R';
        goto L12
    L23:
        throw null;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L5:
        r2 = false;
        goto L6
    }

    public static AFa1dSDK AFInAppEventType() {
        int r0 = onValidateInAppFailure + 41;
        int r1 = r0 % TJ.FLAG_FORCESSE3;
        onResponseError = r1;
        int r2 = r0 % 2;
        AFa1dSDK r3 = afRDLog;
        int r4 = r1 + 81;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return r3;
    }

    @NonNull
    @Deprecated
    public static String AFInAppEventType(HttpURLConnection r11) {
        StringBuilder r1 = new StringBuilder();
        BufferedReader r2 = null;
        InputStream r3 = r11.getErrorStream();     // Catch: Throwable -> L35
        if (r3 != null) goto L10;
        int r4 = onValidateInAppFailure + 41;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L9;
        r3 = r11.getInputStream();     // Catch: Throwable -> L35
        int r5 = 99 / 0;     // Catch: Throwable -> L35
        goto L10
    L9:
        r3 = r11.getInputStream();     // Catch: Throwable -> L35
    L10:
        InputStreamReader r6 = new InputStreamReader(r3, Charset.defaultCharset());     // Catch: Throwable -> L35
        BufferedReader r7 = new BufferedReader(r6);     // Catch: Throwable -> L33
        boolean r8 = false;
    L76:
        String r9 = r7.readLine();     // Catch: Throwable -> L31
        if (r9 == null) goto L16;
        boolean r10 = false;
    L17:
        if (r10 == true) goto L18;
        int r12 = onResponseError + 73;
        int r13 = r12 % TJ.FLAG_FORCESSE3;
        onValidateInAppFailure = r13;
        int r14 = r12 % 2;
        if (r8 == false) goto L23;
        char r15 = 'K';
    L24:
        if (r15 == 'K') goto L28;
        Object r16 = "";
        int r17 = r13 + 13;
        onResponseError = r17 % TJ.FLAG_FORCESSE3;
        int r18 = r17 % 2;
    L29:
        r1.append(r16);     // Catch: Throwable -> L31
        r1.append(r9);     // Catch: Throwable -> L31
        r8 = true;
        goto L76
    L28:
        r16 = '\n';     // Catch: Throwable -> L31
        goto L29
    L23:
        r15 = 'E';
        goto L24
    L18:
        r7.close();     // Catch: Throwable -> L40
        r6.close();     // Catch: Throwable -> L40
    L46:
        String r19 = r1.toString();
        new JSONObject(r19);     // Catch: JSONException -> L49
        return r19;
    L49:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("error while parsing readServerResponse", e);
        JSONObject r0 = new JSONObject();
        r0.put("string_response", r19);     // Catch: JSONException -> L53
        return r0.toString();
    L53:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("RESPONSE_NOT_JSON error", e);
        return new JSONObject().toString();
    L16:
        r10 = true;
    L31:
        th = move-exception;
        th = th;
        r2 = r7;
    L80:
        StringBuilder r20 = new StringBuilder("Could not read connection response from: ");     // Catch: Throwable -> L56
        r20.append(r11.getURL().toString());     // Catch: Throwable -> L56
        AFLogger.afErrorLog(r20.toString(), th);     // Catch: Throwable -> L56
        if (r2 == null) goto L42;
        r2.close();     // Catch: Throwable -> L40
    L42:
        if (r6 == null) goto L46;
        r6.close();     // Catch: Throwable -> L40
    L56:
        th = move-exception;
        if (r2 == null) goto L62;
        r2.close();     // Catch: Throwable -> L59
    L59:
        th = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("readServerResponse error", th);
    L70:
        throw th;
    L62:
        if (r6 == null) goto L64;
        char r21 = ',';
    L65:
        if (r21 != ',') goto L70;
        r6.close();     // Catch: Throwable -> L59
        goto L70
    L64:
        r21 = '&';
    L33:
        th = th;
    L40:
        th = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("readServerResponse error", th);
    L35:
        th = th;
        r6 = null;
        goto L80
    }

    public static String AFInAppEventType(SimpleDateFormat r1, long r2) {
        r1.setTimeZone(TimeZone.getTimeZone("UTC"));
        String r3 = r1.format(new Date(r2));
        int r4 = onResponseError + 39;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return r3;
    }

    static /* synthetic */ Map AFInAppEventType(AFa1dSDK r5) {
        int r0 = onValidateInAppFailure;
        int r1 = r0 + 13;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        boolean r2 = false;
        if ((r1 % 2) == 0) goto L5;
        boolean r3 = false;
    L6:
        Map<String, Object> r6 = r5.onResponseErrorNative;
        if (r3 != true) goto L21;
        int r4 = r0 + 11;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L11;
        r2 = true;
    L11:
        if (r2 == true) goto L19;
        return r6;
    L19:
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L21:
        throw null;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L5:
        r3 = true;
        goto L6
    }

    private void AFInAppEventType(Context r4, Map<String, Object> r5) {
        int r0 = onValidateInAppFailure + 79;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == true) goto L12;
        AFb1eSDK.AFa1vSDK r6 = AFInAppEventParameterName().onConversionDataSuccess().values(r4);
        r5.put("btl", Float.toString(r6.AFInAppEventParameterName));
        String r7 = r6.valueOf;
        if (r7 == null) goto L18;
        r5.put("btch", r7);
        int r8 = onResponseError + 77;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        return;
    L18:
        return;
    L12:
        r5.put("btl", Float.toString(AFInAppEventParameterName().onConversionDataSuccess().values(r4).AFInAppEventParameterName));
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L5:
        r1 = false;
        goto L7
    }

    private static void AFInAppEventType(String r2) {
    L14:
        e = move-exception;
        AFLogger.afErrorLog("Error parsing JSON for preinstall", e);
        return;
    L4:
        if (new JSONObject(r2).has("pid") == false) goto L6;
        boolean r0 = false;
    L7:
        if (r0 == true) goto L11;
        int r1 = onResponseError + 27;
        onValidateInAppFailure = r1 % TJ.FLAG_FORCESSE3;
        int r3 = r1 % 2;
        values("preInstallName", r2);     // Catch: JSONException -> L14
        return;
    L11:
        AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");     // Catch: JSONException -> L14
        int r4 = onValidateInAppFailure + 39;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return;
    L6:
        r0 = true;
        goto L7
    }

    private void AFInAppEventType(Map<String, Object> r6) {
        int r0 = onValidateInAppFailure + 33;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r2 = false;
        char r3 = 'I';
        if (AppsFlyerProperties.getInstance().getBoolean("collectAndroidIdForceByUser", false) == true) goto L8;
        int r4 = onValidateInAppFailure + 73;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        if (AppsFlyerProperties.getInstance().getBoolean("collectIMEIForceByUser", false) == true) goto L8;
        boolean r7 = false;
    L10:
        if (r7 == true) goto L12;
        char r8 = 'F';
    L13:
        if (r8 != 'F') goto L56;
        int r9 = onResponseError + 37;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) == 0) goto L20;
        r3 = '[';
    L20:
        if (r3 == '[') goto L22;
        r6.get("advertiserId");
        throw null;     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        throw th;
    L22:
        if (r6.get("advertiserId") == null) goto L55;
    L42:
        e = move-exception;
        AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e);
        return;
    L24:
        if (AFb1tSDK.valueOf(this.afDebugLog) == false) goto L26;
        boolean r10 = false;
    L27:
        if (r10 == false) goto L30;
    L36:
        if (AFb1tSDK.valueOf(AFInAppEventParameterName().onInstallConversionDataLoadedNative().valueOf) == true) goto L38;
        return;
    L38:
        if (r6.remove("imei") == null) goto L54;
        AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");     // Catch: Exception -> L42
        int r11 = onResponseError + 51;
        onValidateInAppFailure = r11 % TJ.FLAG_FORCESSE3;
        int r12 = r11 % 2;
        return;
    L54:
        return;
    L30:
        if (r6.remove("android_id") == null) goto L32;
        r2 = true;
    L32:
        if (r2 != true) goto L36;
        AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");     // Catch: Exception -> L42
        goto L36
    L26:
        r10 = true;
        goto L27
    L55:
        return;
    L56:
        return;
    L12:
        r8 = 'N';
    L8:
        r7 = true;
        goto L10
    }

    static /* synthetic */ boolean AFInAppEventType(AFa1dSDK r2, boolean r3) {
        int r0 = onValidateInAppFailure + 71;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 'E';
    L6:
        r2.onInstallConversionFailureNative = r3;
        if (r1 != '\n') goto L13;
        return r3;
    L13:
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = '\n';
        goto L6
    }

    private int AFKeystoreWrapper(SharedPreferences r5, String r6, boolean r7) {
        int r1 = r5.getInt(r6, 0);
        boolean r2 = true;
        if (r7 == false) goto L13;
        int r8 = onResponseError + 125;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        if ((r8 % 2) != 0) goto L7;
        char r9 = 7;
    L8:
        if (r9 == 7) goto L11;
        r1 = r1 + 1;
    L10:
        r5.edit().putInt(r6, r1).apply();
        goto L13
    L11:
        r1 = r1 + 24;
        goto L10
    L7:
        r9 = 1;
    L13:
        if (AFInAppEventParameterName().getLevel().afErrorLog() == false) goto L15;
        AFInAppEventParameterName().getLevel().values(String.valueOf(r1));
    L15:
        int r10 = onResponseError + 97;
        onValidateInAppFailure = r10 % TJ.FLAG_FORCESSE3;
        if ((r10 % 2) != 0) goto L18;
        r2 = false;
    L18:
        if (r2 == false) goto L25;
        return r1;
    L25:
        int r11 = 55 / 0;     // Catch: Throwable -> L23
        return r1;
    L23:
        th = move-exception;
        throw th;
    }

    private AFd1fSDK.AFa1zSDK AFKeystoreWrapper(final Map<String, String> r3) {
        AFd1fSDK.AFa1zSDK r0 = new AnonymousClass4(this, r3);
        int r4 = onResponseError + 61;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L5;
        char r5 = 28;
    L6:
        if (r5 == 28) goto L12;
        return r0;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r5 = '!';
        goto L6
    }

    @Nullable
    @VisibleForTesting
    private String AFKeystoreWrapper(Context r6, String r7) {
        int r0 = onValidateInAppFailure + 123;
        int r1 = r0 % TJ.FLAG_FORCESSE3;
        onResponseError = r1;
        boolean r2 = false;
        if ((r0 % 2) == 0) goto L5;
        boolean r3 = false;
    L7:
        if (r3 == false) goto L24;
        if (r6 != null) goto L10;
        r2 = true;
    L10:
        if (r2 == true) goto L13;
        AFInAppEventType(r6);
        return AFInAppEventParameterName().AFInAppEventParameterName().values(r7);
    L13:
        int r4 = r1 + 111;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L22;
        return null;
    L22:
        throw null;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L24:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L5:
        r3 = true;
        goto L7
    }

    private static String AFKeystoreWrapper(String r2) {
        int r0 = onResponseError + 109;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        String r3 = AppsFlyerProperties.getInstance().getString(r2);
        int r4 = onResponseError + 93;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return r3;
    }

    private static void AFKeystoreWrapper(Context r3, Map<String, Object> r4) {
        int r0 = onValidateInAppFailure + 73;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        WindowManager r5 = (WindowManager) r3.getSystemService("window");
        if (r5 == null) goto L5;
        char r2 = '6';
    L6:
        if (r2 == '-') goto L21;
        int r6 = r5.getDefaultDisplay().getRotation();
        if (r6 != 0) goto L10;
        String r7 = "p";
    L19:
        r4.put("sc_o", r7);
        return;
    L10:
        if (r6 == 1) goto L17;
        if (r6 != 2) goto L13;
        r7 = "pr";
        goto L19
    L13:
        if (r6 == 3) goto L15;
        r7 = "";
        goto L19
    L15:
        r7 = "lr";
        goto L19
    L17:
        int r8 = onResponseError + 5;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        r7 = "l";
        goto L19
    L21:
        return;
    L5:
        r2 = '-';
        goto L6
    }

    private void AFKeystoreWrapper(AFa1qSDK r14) {
        Context r0 = AFInAppEventParameterName().init().valueOf;
        if (r0 != null) goto L6;
        AFLogger.afDebugLog("sendWithEvent - got null context. skipping event/launch.");
        return;
    L6:
        SharedPreferences r1 = AFInAppEventParameterName(r0);
        AppsFlyerProperties.getInstance().saveProperties(r1);
        if (AFInAppEventParameterName().onInstallConversionDataLoadedNative().valueOf() == true) goto L9;
        StringBuilder r2 = new StringBuilder("sendWithEvent from activity: ");
        r2.append(r0.getClass().getName());
        AFLogger.afInfoLog(r2.toString());
    L9:
        boolean r3 = r14.AFKeystoreWrapper();
        Map<String, ?> r4 = valueOf(r14);
        String r5 = (String) r4.get("appsflyerKey");
        if (r5 == null) goto L12;
        char r6 = 'R';
    L13:
        if (r6 != 7) goto L15;
    L92:
        AFLogger.afDebugLog("Not sending data yet, waiting for dev key");
        AppsFlyerRequestListener r15 = r14.valueOf;
        if (r15 == null) goto L101;
        r15.onError(41, "No dev key");
        return;
    L101:
        return;
    L15:
        if (r5.length() == 0) goto L92;
        if (isStopped() == true) goto L20;
        AFLogger.afInfoLog("AppsFlyerLib.sendWithEvent");
    L20:
        byte r7 = 0;
        int r8 = AFKeystoreWrapper(r1, false);
        AFf1cSDK r9 = new AFf1cSDK(this.onResponse);
        String r10 = "";
        Intrinsics.checkNotNullParameter(r14, "");
        boolean r11 = r14.AFKeystoreWrapper();
        boolean r12 = r14 instanceof AFe1jSDK;
        boolean r13 = r14 instanceof AFe1gSDK;
        if ((r14 instanceof AFe1hSDK) == true) goto L23;
        boolean r16 = true;
    L25:
        if (r16 == false) goto L48;
        if (r13 == true) goto L48;
        if (r12 == false) goto L32;
        String r17 = AFf1cSDK.afInfoLog;
        if (r17 != null) goto L55;
        AFf1bSDK r18 = r9.AFInAppEventType;
        String r19 = AFf1cSDK.AFKeystoreWrapper;
    L47:
        r17 = r18.valueOf(r19);
    L55:
        StringBuilder r20 = new StringBuilder();
        r20.append(r17);
        r20.append(r9.AFInAppEventParameterName.AFInAppEventParameterName().AFKeystoreWrapper.valueOf.getPackageName());
        String r21 = AFf1cSDK.AFInAppEventParameterName(r20.toString(), r12);
        StringBuilder r22 = new StringBuilder();
        r22.append(r21);
        String r23 = r9.AFInAppEventParameterName.AFInAppEventParameterName().values();
        if (r23 == null) goto L58;
        String r24 = "&channel=".concat(r23);
    L59:
        if (r24 == null) goto L62;
        r10 = r24;
    L62:
        r22.append(r10);
        String r25 = r22.toString();
        AFInAppEventType(r4);
        AFa1xSDK r26 = new AFa1xSDK(this, r14.AFInAppEventParameterName(r25).AFInAppEventType(r4).AFKeystoreWrapper(r8), r7);
        if (r3 == false) goto L78;
        AFf1pSDK[] r110 = afErrorLogForExcManagerOnly();
        int r27 = r110.length;
        int r28 = 0;
        boolean r29 = false;
    L65:
        if (r28 >= r27) goto L71;
        AFf1pSDK r30 = r110[r28];
        if (r30.AFLogger != AFf1pSDK.AFa1vSDK.valueOf) goto L69;
        StringBuilder r31 = new StringBuilder("Failed to get ");
        r31.append(r30.AFKeystoreWrapper);
        r31.append(" referrer, wait ...");
        AFLogger.afDebugLog(r31.toString());
        r29 = true;
    L69:
        r28 = r28 + 1;
        goto L65
    L71:
        if (this.onConversionDataSuccess == false) goto L76;
        if (afWarnLog() == true) goto L76;
        AFLogger.afDebugLog("fetching Facebook deferred AppLink data, wait ...");
        r29 = true;
    L76:
        if (AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventType() == false) goto L79;
        r29 = true;
    L79:
        ScheduledExecutorService r111 = AFInAppEventParameterName().values();
        if (r29 == false) goto L89;
        int r32 = onValidateInAppFailure + 125;
        onResponseError = r32 % TJ.FLAG_FORCESSE3;
        if ((r32 % 2) == 0) goto L84;
        r7 = 1;
    L84:
        if (r7 == 1) goto L96;
        long r33 = 500;
    L90:
        valueOf(r111, r26, r33, TimeUnit.MILLISECONDS);
        return;
    L96:
        throw null;     // Catch: Throwable -> L87
    L87:
        th = move-exception;
        throw th;
    L89:
        r33 = 0;
        goto L90
    L78:
        r29 = false;
        goto L79
    L58:
        r24 = null;
        goto L59
    L32:
        if (r11 == false) goto L44;
        if (r8 >= 2) goto L41;
        r17 = AFf1cSDK.afRDLog;
        if (r17 != null) goto L37;
        boolean r34 = false;
    L38:
        if (r34 == true) goto L55;
        r17 = r9.AFInAppEventType.valueOf(AFf1cSDK.values);
        int r35 = onValidateInAppFailure + 49;
        onResponseError = r35 % TJ.FLAG_FORCESSE3;
        int r36 = r35 % 2;
        goto L55
    L37:
        r34 = true;
        goto L38
    L41:
        r17 = AFf1cSDK.afWarnLog;
        if (r17 != null) goto L55;
        int r37 = onValidateInAppFailure + 113;
        onResponseError = r37 % TJ.FLAG_FORCESSE3;
        int r38 = r37 % 2;
        r18 = r9.AFInAppEventType;
        r19 = AFf1cSDK.AFLogger;
        goto L47
    L44:
        r17 = AFf1cSDK.afErrorLogForExcManagerOnly;
        if (r17 != null) goto L55;
        int r39 = onValidateInAppFailure + 109;
        onResponseError = r39 % TJ.FLAG_FORCESSE3;
        int r40 = r39 % 2;
        r18 = r9.AFInAppEventType;
        r19 = AFf1cSDK.afDebugLog;
    L48:
        String r41 = AFf1cSDK.afErrorLog;
        if (r41 != null) goto L51;
        char r42 = 'Y';
    L52:
        if (r42 == 'R') goto L54;
        int r43 = onValidateInAppFailure + 53;
        onResponseError = r43 % TJ.FLAG_FORCESSE3;
        int r44 = r43 % 2;
        r18 = r9.AFInAppEventType;
        r19 = AFf1cSDK.valueOf;
        goto L47
    L54:
        r17 = r41;
        goto L55
    L51:
        r42 = 'R';
        goto L52
    L23:
        r16 = false;
        goto L25
    L12:
        r6 = 7;
        goto L13
    }

    private /* synthetic */ void AFKeystoreWrapper(AFf1nSDK r7) {
        int r0 = onResponseError + 95;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        boolean r4 = false;
        if ((r0 % 2) != 0) goto L10;
        SharedPreferences r1 = AFInAppEventParameterName(this.init);
        int r2 = AFInAppEventParameterName().AFInAppEventParameterName().values.AFKeystoreWrapper("appsFlyerCount", 0);
        boolean r3 = r1.getBoolean("newGPReferrerSent", true);
        if (r7.AFLogger != AFf1pSDK.AFa1vSDK.AFKeystoreWrapper) goto L7;
        char r8 = ' ';
    L8:
        if (r8 != '8') goto L12;
    L13:
        int r9 = onResponseError + 63;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
        boolean r11 = false;
    L14:
        if (r2 != 1) goto L16;
        r4 = true;
    L16:
        if (r4 != true) goto L32;
        if (r11 == true) goto L27;
        int r12 = onResponseError + 63;
        onValidateInAppFailure = r12 % TJ.FLAG_FORCESSE3;
        if ((r12 % 2) == 0) goto L29;
        if (r3 == true) goto L27;
        return;
    L29:
        throw null;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L27:
        AFKeystoreWrapper(new AFe1hSDK());
        return;
    L32:
        return;
    L12:
        int r13 = onValidateInAppFailure + 83;
        onResponseError = r13 % TJ.FLAG_FORCESSE3;
        int r14 = r13 % 2;
        r11 = true;
        goto L14
    L7:
        r8 = '8';
        goto L8
    L10:
        SharedPreferences r5 = AFInAppEventParameterName(this.init);
        r2 = AFInAppEventParameterName().AFInAppEventParameterName().values.AFKeystoreWrapper("appsFlyerCount", 0);
        r3 = r5.getBoolean("newGPReferrerSent", false);
        if (r7.AFLogger != AFf1pSDK.AFa1vSDK.AFKeystoreWrapper) goto L13;
        goto L12
    }

    private static void AFKeystoreWrapper(Map<String, Object> r3, AFe1fSDK r4) {
        HashMap r0 = new HashMap(r4.AFInAppEventParameterName);
        r4.AFInAppEventParameterName.clear();
        r4.valueOf.valueOf("gcd");
        if (r0.isEmpty() == true) goto L5;
        boolean r5 = false;
    L6:
        if (r5 == true) goto L10;
        int r6 = onValidateInAppFailure + 83;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        values(r3).put("gcd", r0);
        int r8 = onValidateInAppFailure + 117;
        onResponseError = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        return;
    L10:
        return;
    L5:
        r5 = true;
        goto L6
    }

    private static void AFKeystoreWrapper(JSONObject r15) {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = r15.keys();
    L3:
        boolean r3 = false;
        if (r1.hasNext() == false) goto L19;
        JSONArray r5 = new JSONArray((String) r15.get(r1.next()));     // Catch: JSONException -> L17
        int r2 = 0;
    L8:
        if (r2 >= r5.length()) goto L3;
        int r6 = onValidateInAppFailure + 15;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) == 0) goto L12;
        boolean r7 = false;
    L13:
        if (r7 == true) goto L14;
        r0.add(Long.valueOf(r5.getLong(r2)));     // Catch: JSONException -> L17
        r2 = r2 + 72;
        goto L8
    L14:
        r0.add(Long.valueOf(r5.getLong(r2)));     // Catch: JSONException -> L17
        r2 = r2 + 1;     // Catch: JSONException -> L17
        goto L8
    L12:
        r7 = true;
    L17:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e);
        goto L3
    L19:
        Collections.sort(r0);
        Iterator<String> r4 = r15.keys();
    L20:
        String r8 = null;
    L22:
        if (r4.hasNext() == false) goto L60;
        int r9 = onResponseError + 59;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) == 0) goto L72;
        if (r8 != null) goto L60;
    L32:
        String r10 = r4.next();
        JSONArray r11 = new JSONArray((String) r15.get(r10));     // Catch: JSONException -> L58
        int r12 = 0;
    L35:
        if (r12 >= r11.length()) goto L37;
        boolean r13 = true;
    L38:
        if (r13 != true) goto L22;
        int r14 = onResponseError + 93;
        onValidateInAppFailure = r14 % TJ.FLAG_FORCESSE3;
        int r16 = r14 % 2;
        if (r11.getLong(r12) == ((Long) r0.get(0)).longValue()) goto L45;
        char r17 = 'E';
    L46:
        if (r17 == 'X') goto L57;
        int r18 = onResponseError + 45;
        onValidateInAppFailure = r18 % TJ.FLAG_FORCESSE3;
        int r19 = r18 % 2;
        if (r11.getLong(r12) == ((Long) r0.get(1)).longValue()) goto L57;
        if (r11.getLong(r12) != ((Long) r0.get(r0.size() - 1)).longValue()) goto L54;
        boolean r20 = false;
    L55:
        if (r20 == false) goto L57;
        r12 = r12 + 1;
        r8 = r10;
        goto L35
    L54:
        r20 = true;
    L57:
        int r21 = onValidateInAppFailure + 49;
        onResponseError = r21 % TJ.FLAG_FORCESSE3;
        int r22 = r21 % 2;
        goto L20
    L45:
        r17 = 'X';
        goto L46
    L37:
        r13 = false;
    L58:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e);
        goto L22
    L72:
        int r23 = 23 / 0;     // Catch: Throwable -> L29
        if (r8 != null) goto L60;
    L29:
        th = move-exception;
        throw th;
    L60:
        if (r8 != null) goto L63;
        r3 = true;
    L63:
        if (r3 == true) goto L66;
        r15.remove(r8);
    L66:
        int r110 = onResponseError + 59;
        onValidateInAppFailure = r110 % TJ.FLAG_FORCESSE3;
        int r111 = r110 % 2;
    }

    public static boolean AFKeystoreWrapper(Context r3) {
        int r0 = onResponseError + 73;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(r3) != 0) goto L7;
        char r2 = 6;
    L8:
        if (r2 == ':') goto L19;
        int r4 = onResponseError + 7;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return true;
    L19:
        r3.getPackageManager().getPackageInfo("com.google.android.gms", 0);     // Catch: PackageManager.NameNotFoundException -> L16
        return true;
    L16:
        e = move-exception;
        AFLogger.afErrorLog("WARNING:  Google Play Services is unavailable. ", e);
        return false;
    L7:
        r2 = ':';
    L11:
        th = move-exception;
        AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th);
        goto L19
    }

    private static boolean AFKeystoreWrapper(File r4) {
        if (r4 == null) goto L5;
        char r1 = '-';
    L7:
        if (r1 == '7') goto L14;
        int r0 = onResponseError + LocationRequest.PRIORITY_NO_POWER;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r2 = r0 % 2;
        if (r4.exists() == true) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == true) goto L14;
        return false;
    L11:
        r5 = false;
    L14:
        int r6 = onResponseError + 79;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) == 0) goto L22;
        return true;
    L22:
        int r7 = 19 / 0;     // Catch: Throwable -> L19
        return true;
    L19:
        th = move-exception;
        throw th;
    L5:
        r1 = '7';
        goto L7
    }

    private AFf1nSDK AFLogger() {
        AFf1nSDK r0 = new AFf1nSDK(new d(this), AFInAppEventParameterName().AFKeystoreWrapper());
        int r1 = onValidateInAppFailure + 103;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L13;
        return r0;
    L13:
        int r3 = 23 / 0;     // Catch: Throwable -> L11
        return r0;
    L11:
        th = move-exception;
        throw th;
    L5:
        r2 = false;
        goto L6
    }

    private static boolean AFLogger(Context r4) {
        int r0 = onValidateInAppFailure + 1;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        if (AppsFlyerProperties.getInstance().getBoolean("collectAndroidIdForceByUser", false) == true) goto L16;
        int r2 = onValidateInAppFailure + 29;
        onResponseError = r2 % TJ.FLAG_FORCESSE3;
        if ((r2 % 2) == 0) goto L13;
        if (AppsFlyerProperties.getInstance().getBoolean("collectIMEIForceByUser", true) == false) goto L9;
        char r3 = '!';
    L10:
        if (r3 == '!') goto L16;
    L15:
        boolean r5 = false;
    L17:
        if (r5 == true) goto L19;
        boolean r6 = true;
    L20:
        if (r6 == true) goto L22;
    L27:
        int r7 = onResponseError + 75;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return true;
    L22:
        if (AFKeystoreWrapper(r4) == true) goto L24;
        boolean r9 = false;
    L25:
        if (r9 == false) goto L27;
        return false;
    L24:
        r9 = true;
        goto L25
    L19:
        r6 = false;
        goto L20
    L9:
        r3 = 26;
        goto L10
    L13:
        if (AppsFlyerProperties.getInstance().getBoolean("collectIMEIForceByUser", false) == false) goto L15;
    L16:
        int r10 = onValidateInAppFailure + 1;
        onResponseError = r10 % TJ.FLAG_FORCESSE3;
        int r11 = r10 % 2;
        r5 = true;
        goto L17
    }

    private String AFLogger$LogLevel(Context r6) {
        SharedPreferences r0 = AFInAppEventParameterName(r6);
        String r2 = AFKeystoreWrapper("preInstallName");
        if (r2 == null) goto L11;
        int r7 = onResponseError + 39;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) == 0) goto L35;
        return r2;
    L35:
        throw null;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    L11:
        if (r0.contains("preInstallName") == false) goto L14;
        String r8 = r0.getString("preInstallName", null);
    L29:
        if (r8 == null) goto L31;
        boolean r3 = false;
    L32:
        if (r3 == true) goto L34;
        values("preInstallName", r8);
    L34:
        return r8;
    L31:
        r3 = true;
        goto L32
    L14:
        if (afRDLog(r6) == false) goto L16;
        char r1 = '9';
    L17:
        if (r1 == 23) goto L25;
        int r4 = onResponseError + 15;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        r2 = AFVersionDeclaration(r6);
        if (r2 == null) goto L21;
        char r9 = ';';
    L22:
        if (r9 != 'S') goto L25;
        r2 = AFKeystoreWrapper(r6, "AF_PRE_INSTALL_NAME");
        goto L25
    L21:
        r9 = 'S';
    L25:
        if (r2 == null) goto L27;
        int r10 = onValidateInAppFailure + 85;
        onResponseError = r10 % TJ.FLAG_FORCESSE3;
        int r11 = r10 % 2;
        valueOf(r6).valueOf("preInstallName", r2);
    L27:
        r8 = r2;
        goto L29
    L16:
        r1 = 23;
        goto L17
    }

    private /* synthetic */ void AFLogger$LogLevel() {
        AFe1hSDK r0 = new AFe1hSDK();     // Catch: Throwable -> L22
        if (valueOf(r0, AFInAppEventParameterName(this.init)) == false) goto L13;
        int r1 = onResponseError + 95;
        onValidateInAppFailure = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == true) goto L11;
        AFKeystoreWrapper(r0);     // Catch: Throwable -> L22
        goto L13
    L11:
        AFKeystoreWrapper(r0);     // Catch: Throwable -> L22
        throw null;     // Catch: Throwable -> L22
    L8:
        r2 = false;
    L13:
        int r3 = onValidateInAppFailure + 17;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) == 0) goto L16;
        char r4 = 'R';
    L17:
        if (r4 == 'R') goto L25;
        return;
    L25:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L16:
        r4 = 14;
    L22:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th);
    }

    private String AFVersionDeclaration(Context r6) {
        int r0 = onResponseError + 69;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        boolean r2 = true;
        if ((r0 % 2) != 0) goto L10;
        File r1 = afInfoLog(AFInAppEventParameterName("ro.appsflyer.preinstall.path"));
        int r4 = 89 / 0;     // Catch: Throwable -> L8
        if (AFKeystoreWrapper(r1) == false) goto L17;
    L15:
        r1 = afInfoLog(AFKeystoreWrapper(r6, "AF_PRE_INSTALL_PATH"));
    L17:
        if (AFKeystoreWrapper(r1) == false) goto L31;
        int r3 = onResponseError + 57;
        onValidateInAppFailure = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) != 0) goto L21;
        boolean r5 = true;
    L23:
        if (r5 == false) goto L29;
        r1 = afInfoLog("/data/local/tmp/pre_install.appsflyer");
        int r7 = 50 / 0;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    L29:
        r1 = afInfoLog("/data/local/tmp/pre_install.appsflyer");
        goto L31
    L21:
        r5 = false;
    L31:
        if (AFKeystoreWrapper(r1) == false) goto L33;
        char r8 = '\\';
    L34:
        if (r8 != '\\') goto L38;
        r1 = afInfoLog("/etc/pre_install.appsflyer");
    L38:
        if (AFKeystoreWrapper(r1) == false) goto L40;
        r2 = false;
    L40:
        if (r2 == true) goto L42;
        return null;
    L42:
        return valueOf(r1, r6.getPackageName());
    L33:
        r8 = 'b';
    L8:
        th = move-exception;
        throw th;
    L10:
        r1 = afInfoLog(AFInAppEventParameterName("ro.appsflyer.preinstall.path"));
        if (AFKeystoreWrapper(r1) == false) goto L13;
        boolean r9 = false;
    L14:
        if (r9 == true) goto L17;
    L13:
        r9 = true;
        goto L14
    }

    private /* synthetic */ void AFVersionDeclaration() {
        int r0 = onResponseError + 109;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 'V';
    L7:
        if (r1 == '<') goto L9;
        ScheduledExecutorService r2 = AFInAppEventParameterName().values();
        Runnable r3 = new b(this);
    L10:
        valueOf(r2, r3, 0, TimeUnit.MILLISECONDS);
        int r4 = onResponseError + 101;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L13;
        boolean r5 = false;
    L14:
        if (r5 != true) goto L20;
        return;
    L20:
        throw null;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L13:
        r5 = true;
        goto L14
    L9:
        r2 = AFInAppEventParameterName().values();
        r3 = new b(this);
        goto L10
    L5:
        r1 = '<';
        goto L7
    }

    public static /* synthetic */ void a(AFa1dSDK r0, AFf1nSDK r1) {
        r0.AFKeystoreWrapper(r1);
    }

    private static void afDebugLog(Context r4) {
        if (AFa1cSDK.valueOf() == false) goto L5;
        int r0 = 23;
        AFLogger.afRDLog("OPPO device found");
    L6:
        int r1 = Build.VERSION.SDK_INT;
        if (r1 >= r0) goto L9;
    L34:
        StringBuilder r5 = new StringBuilder("OS SDK is=");
        r5.append(r1);
        r5.append("; no KeyStore usage");
        AFLogger.afRDLog(r5.toString());
        return;
    L9:
        if (values("keyPropDisableAFKeystore", true) == true) goto L34;
        StringBuilder r2 = new StringBuilder("OS SDK is=");
        r2.append(r1);
        r2.append("; use KeyStore");
        AFLogger.afRDLog(r2.toString());
        AFKeystoreWrapper r3 = new AFKeystoreWrapper(r4);
        if (r3.AFKeystoreWrapper() == true) goto L14;
        r3.valueOf = AFb1xSDK.values(new WeakReference(r4));
        r3.AFInAppEventType = 0;
    L13:
        r3.valueOf(r3.AFInAppEventParameterName());
        values("KSAppsFlyerId", r3.AFInAppEventType());
        values("KSAppsFlyerRICounter", String.valueOf(r3.valueOf()));
        return;
    L14:
        String r6 = r3.AFInAppEventParameterName();
        Object r7 = r3.AFInAppEventParameterName;
        monitor-enter(r7);
        r3.AFInAppEventType++;     // Catch: Throwable -> L31
        AFLogger.afInfoLog("Deleting key with alias: ".concat(String.valueOf(r6)));     // Catch: Throwable -> L31
        Object r8 = r3.AFInAppEventParameterName;     // Catch: KeyStoreException -> L25 Throwable -> L31
        monitor-enter(r8);     // Catch: KeyStoreException -> L25 Throwable -> L31
        r3.AFKeystoreWrapper.deleteEntry(r6);     // Catch: Throwable -> L22
        monitor-exit(r8);     // Catch: Throwable -> L22
    L27:
        monitor-exit(r7);     // Catch: Throwable -> L31
    L22:
        th = move-exception;
        throw th;     // Catch: KeyStoreException -> L25 Throwable -> L31
    L25:
        e = move-exception;
        StringBuilder r9 = new StringBuilder("Exception ");     // Catch: Throwable -> L31
        r9.append(e.getMessage());     // Catch: Throwable -> L31
        r9.append(" occurred");     // Catch: Throwable -> L31
        AFLogger.afErrorLog(r9.toString(), e);     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;
    L5:
        r0 = 18;
        goto L6
    }

    @VisibleForTesting
    private boolean afDebugLog() {
        int r0 = onResponseError + 99;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r2 = AFInAppEventParameterName().AFInAppEventParameterName().AFInAppEventType("AF_PREINSTALL_DISABLED");
        int r3 = onValidateInAppFailure + 117;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) == 0) goto L5;
        char r4 = '5';
    L6:
        if (r4 == '5') goto L12;
        return r2;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r4 = 'X';
        goto L6
    }

    private String afErrorLog(Context r7) {
        SharedPreferences r0 = AFInAppEventParameterName(r7);
        boolean r3 = false;
        if (r0.contains("INSTALL_STORE") == false) goto L5;
        boolean r2 = true;
    L6:
        String r5 = null;
        if (r2 == false) goto L17;
        int r8 = onValidateInAppFailure + 101;
        onResponseError = r8 % TJ.FLAG_FORCESSE3;
        if ((r8 % 2) != 0) goto L12;
        String r9 = r0.getString("INSTALL_STORE", null);
        int r1 = onValidateInAppFailure + 9;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        int r4 = r1 % 2;
        return r9;
    L12:
        r0.getString("INSTALL_STORE", null);
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L17:
        if (afRDLog(r7) == true) goto L20;
        r3 = true;
    L20:
        if (r3 == true) goto L28;
        int r6 = onValidateInAppFailure + 19;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) != 0) goto L24;
        r5 = getLevel(r7);
        goto L28
    L24:
        getLevel(r7);
        throw null;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    L28:
        valueOf(r7).valueOf("INSTALL_STORE", r5);
        return r5;
    L5:
        r2 = false;
        goto L6
    }

    private boolean afErrorLog() {
        int r0 = onValidateInAppFailure + 39;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = '5';
    L6:
        long r7 = this.afInfoLog;
        if (r1 == '5') goto L12;
        if (r7 <= 0) goto L33;
    L13:
        long r2 = System.currentTimeMillis() - this.afInfoLog;
        Locale r4 = Locale.US;
        SimpleDateFormat r3 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", r4);
        String r8 = AFInAppEventType(r3, this.afInfoLog);
        String r5 = AFInAppEventType(r3, this.AFLogger$LogLevel);
        if (r2 >= this.getLevel) goto L16;
        boolean r9 = false;
    L18:
        if (r9 == true) goto L25;
        if (isStopped() == true) goto L25;
        AFLogger.afInfoLog(String.format(r4, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", new Object[]{r8, r5, Long.valueOf(r2), Long.valueOf(this.getLevel)}));
        return true;
    L25:
        if (isStopped() == true) goto L27;
        boolean r10 = true;
    L28:
        if (r10 != true) goto L31;
        AFLogger.afInfoLog(String.format(r4, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", new Object[]{r8, r5, Long.valueOf(r2)}));
    L31:
        int r6 = onResponseError + 29;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        int r11 = r6 % 2;
    L39:
        return false;
    L27:
        r10 = false;
        goto L28
    L16:
        r9 = true;
    L33:
        if (isStopped() == true) goto L35;
        boolean r12 = true;
    L36:
        if (r12 != true) goto L39;
        int r13 = onResponseError + 35;
        onValidateInAppFailure = r13 % TJ.FLAG_FORCESSE3;
        int r14 = r13 % 2;
        AFLogger.afInfoLog("Sending first launch for this session!");
        goto L39
    L35:
        r12 = false;
        goto L36
    L12:
        if (r7 <= 0) goto L33;
    L5:
        r1 = '?';
        goto L6
    }

    private long afErrorLogForExcManagerOnly(Context r9) {
        long r4 = AFInAppEventParameterName(r9).getLong("AppsFlyerTimePassedSincePrevLaunch", 0);
        long r6 = System.currentTimeMillis();
        valueOf(r9).AFKeystoreWrapper("AppsFlyerTimePassedSincePrevLaunch", r6);
        if (r4 <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L18;
        int r10 = onResponseError + 27;
        onValidateInAppFailure = r10 % TJ.FLAG_FORCESSE3;
        if ((r10 % 2) != 0) goto L10;
        char r11 = '\'';
    L11:
        if (r11 != '\f') goto L20;
        return -1;
    L20:
        int r12 = 21 / 0;     // Catch: Throwable -> L15
        return -1;
    L15:
        th = move-exception;
        throw th;
    L10:
        r11 = '\f';
        goto L11
    L18:
        int r13 = onValidateInAppFailure + 67;
        onResponseError = r13 % TJ.FLAG_FORCESSE3;
        int r14 = r13 % 2;
        return (r6 - r4) / 1000;
    L5:
        r1 = false;
        goto L6
    }

    @NonNull
    private AFf1pSDK[] afErrorLogForExcManagerOnly() {
        int r0 = onResponseError + 53;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 29;
    L6:
        boolean r2 = false;
        if (r1 == 29) goto L9;
        AFf1pSDK[] r3 = AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventParameterName();
    L11:
        int r4 = onValidateInAppFailure + 47;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L15;
        r2 = true;
    L15:
        if (r2 != true) goto L23;
        return r3;
    L23:
        throw null;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    L9:
        r3 = AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventParameterName();
        int r5 = 73 / 0;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L5:
        r1 = 7;
        goto L6
    }

    private static File afInfoLog(String r5) {
        int r0 = onValidateInAppFailure;
        int r1 = r0 + 73;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        boolean r3 = false;
        if (r5 == null) goto L5;
        boolean r4 = false;
    L7:
        if (r4 == true) goto L21;
        int r6 = r0 + 87;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) != 0) goto L22;
        r3 = true;
    L22:
        if (r3 == true) goto L14;
        r5.trim().length();     // Catch: Throwable -> L19
        throw null;     // Catch: Throwable -> L19
    L14:
        if (r5.trim().length() <= 0) goto L21;
        return new File(r5.trim());
    L19:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th);
    L21:
        return null;
    L5:
        r4 = true;
        goto L7
    }

    private void afInfoLog() {
        AFf1kSDK r0 = AFInAppEventParameterName().afErrorLogForExcManagerOnly();
        AFf1nSDK r1 = AFLogger();
        Runnable r2 = valueOf(r1);
        r0.valueOf(r1);
        r0.valueOf(new AFf1iSDK(r2));
        r0.valueOf(new AFf1oSDK(r2, AFInAppEventParameterName()));
        r0.valueOf(new AFf1hSDK(r2, AFInAppEventParameterName()));
        if (afDebugLog() == true) goto L5;
        char r3 = '%';
    L6:
        int r4 = 0;
        if (r3 == 'E') goto L18;
        int r5 = onResponseError + 13;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) != 0) goto L11;
        boolean r6 = false;
    L12:
        if (r6 == false) goto L14;
        r0.valueOf(this.init, r2, AFInAppEventParameterName());
        goto L18
    L14:
        r0.valueOf(this.init, r2, AFInAppEventParameterName());
        throw null;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    L11:
        r6 = true;
    L18:
        AFf1pSDK[] r7 = r0.AFInAppEventParameterName();
        int r8 = r7.length;
    L19:
        if (r4 >= r8) goto L24;
        int r9 = onValidateInAppFailure + 3;
        onResponseError = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) != 0) goto L22;
        r7[r4].values(this.init);
        r4 = r4 + 1;
        goto L19
    L22:
        r7[r4].values(this.init);
        r4 = r4 + 74;
        goto L19
    L24:
        return;
    L5:
        r3 = 'E';
        goto L6
    }

    private static void afInfoLog(Context r3) {
    L25:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("checkBackupRules Exception", e);
        AFLogger.afRDLog("checkBackupRules Exception: ".concat(String.valueOf(e)));
        return;
    L4:
        if ((r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).applicationInfo.flags & 32768) == 0) goto L6;
        char r0 = '&';
    L7:
        if (r0 == '<') goto L23;
        int r1 = onResponseError + 123;
        onValidateInAppFailure = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        if (r3.getResources().getIdentifier("appsflyer_backup_rules", "xml", r3.getPackageName()) == 0) goto L12;
        char r4 = 23;
    L13:
        if (r4 == 23) goto L16;
        AFLogger.valueOf("'allowBackup' is set to true; appsflyer_backup_rules.xml not detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules");     // Catch: Exception -> L25
        goto L23
    L16:
        int r5 = onResponseError + 19;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) == 0) goto L21;
    L21:
        AFLogger.afInfoLog("appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);     // Catch: Exception -> L25
        return;
    L12:
        r4 = '+';
    L23:
        int r6 = onResponseError + 101;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        return;
    L6:
        r0 = '<';
        goto L7
    }

    private static String afRDLog() {
        int r0 = onValidateInAppFailure + 13;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L9;
        AFKeystoreWrapper(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L9:
        return AFKeystoreWrapper(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
    L5:
        r1 = false;
        goto L7
    }

    private static boolean afRDLog(Context r2) {
        int r0 = onResponseError + 19;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        if (AFInAppEventParameterName(r2).contains("appsFlyerCount") == true) goto L5;
        char r3 = ')';
    L6:
        if (r3 == ')') goto L9;
        return false;
    L9:
        int r4 = onResponseError + 121;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return true;
    L5:
        r3 = 'C';
        goto L6
    }

    private boolean afWarnLog() {
        int r0 = onValidateInAppFailure + 79;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = '\\';
    L6:
        if (r1 != 'G') goto L27;
        Map<String, Object> r2 = this.onResponseErrorNative;
        if (r2 != null) goto L10;
    L22:
        return false;
    L10:
        if (r2.isEmpty() == true) goto L22;
        int r3 = onValidateInAppFailure + 123;
        int r4 = r3 % TJ.FLAG_FORCESSE3;
        onResponseError = r4;
        int r5 = r3 % 2;
        int r6 = r4 + 77;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) != 0) goto L14;
        boolean r7 = false;
    L15:
        if (r7 == false) goto L29;
        return true;
    L29:
        int r8 = 27 / 0;     // Catch: Throwable -> L20
        return true;
    L20:
        th = move-exception;
        throw th;
    L14:
        r7 = true;
        goto L15
    L27:
        throw null;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L5:
        r1 = 'G';
        goto L6
    }

    private static boolean afWarnLog(Context r10) {
        if (r10 == null) goto L5;
        char r1 = 'N';
    L7:
        if (r1 == 'N') goto L55;
    L54:
        return false;
    L55:
        if (Build.VERSION.SDK_INT < 23) goto L36;
        ConnectivityManager r11 = (ConnectivityManager) r10.getSystemService("connectivity");     // Catch: Exception -> L34
        Network[] r0 = r11.getAllNetworks();     // Catch: Exception -> L34
        int r2 = r0.length;     // Catch: Exception -> L34
        int r6 = onResponseError + 115;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        int r8 = 0;
    L13:
        if (r8 >= r2) goto L33;
        int r9 = onResponseError + 37;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) != 0) goto L17;
        boolean r12 = true;
    L19:
        if (r12 == false) goto L26;
        NetworkCapabilities r13 = r11.getNetworkCapabilities(r0[r8]);     // Catch: Exception -> L34
        if (r13.hasTransport(4) == false) goto L23;
        boolean r14 = true;
    L24:
        if (r14 != true) goto L32;
    L28:
        int r15 = onValidateInAppFailure + 19;
        onResponseError = r15 % TJ.FLAG_FORCESSE3;
        int r16 = r15 % 2;
        if (r13.hasCapability(15) == true) goto L32;
        return true;
    L32:
        r8 = r8 + 1;
        goto L13
    L23:
        r14 = false;
        goto L24
    L26:
        r13 = r11.getNetworkCapabilities(r0[r8]);     // Catch: Exception -> L34
        if (r13.hasTransport(4) == false) goto L32;
    L17:
        r12 = false;
        goto L19
    L33:
        return false;
    L36:
        ArrayList r17 = new ArrayList();
        Iterator r3 = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();     // Catch: Exception -> L34
    L39:
        if (r3.hasNext() == false) goto L41;
        boolean r4 = true;
    L42:
        if (r4 != true) goto L44;
        NetworkInterface r5 = (NetworkInterface) r3.next();     // Catch: Exception -> L34
        if (r5.isUp() == false) goto L48;
        char r18 = 2;
    L49:
        if (r18 != 2) goto L39;
        int r19 = onResponseError + 83;
        onValidateInAppFailure = r19 % TJ.FLAG_FORCESSE3;
        int r20 = r19 % 2;
        r17.add(r5.getName());     // Catch: Exception -> L34
        goto L39
    L48:
        r18 = 5;
        goto L49
    L44:
        return r17.contains("tun0");
    L41:
        r4 = false;
    L34:
        e = move-exception;
        AFLogger.afErrorLog("Failed collecting ivc data", e);
        goto L54
    L5:
        r1 = 'U';
        goto L7
    }

    public static /* synthetic */ void b(AFa1dSDK r0, AFd1aSDK r1) {
        r0.AFInAppEventParameterName(r1);
    }

    public static /* synthetic */ void c(AFa1dSDK r0) {
        r0.AFLogger$LogLevel();
    }

    public static /* synthetic */ void d(AFa1dSDK r0) {
        r0.AFVersionDeclaration();
    }

    public static /* synthetic */ void e(AFa1dSDK r0, Context r1, Intent r2) {
        r0.values(r1, r2);
    }

    private String getLevel(Context r4) {
        int r0 = onValidateInAppFailure + 95;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 'J';
    L7:
        if (r1 == 'J') goto L17;
        String r2 = AppsFlyerProperties.getInstance().getString("api_store_value");
        if (r2 == null) goto L11;
        char r3 = 31;
    L12:
        if (r3 != 31) goto L14;
        int r5 = onValidateInAppFailure;
        int r6 = r5 + 69;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        int r8 = r5 + 107;
        onResponseError = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        return r2;
    L14:
        return AFKeystoreWrapper(r4, "AF_STORE");
    L11:
        r3 = 'L';
        goto L12
    L17:
        AppsFlyerProperties.getInstance().getString("api_store_value");
        throw null;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    L5:
        r1 = 'O';
        goto L7
    }

    private void getLevel() {
        if (AFd1kSDK.afErrorLog() == false) goto L6;
        int r0 = onValidateInAppFailure + 89;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        return;
    L6:
        AFb1bSDK r2 = AFInAppEventParameterName();
        AFd1xSDK r3 = r2.afWarnLog();
        AFd1kSDK r4 = new AFd1kSDK(r2);
        r3.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r3, r4));
        int r5 = onResponseError + 87;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) != 0) goto L9;
        char r6 = '8';
    L10:
        if (r6 == '8') goto L17;
        return;
    L17:
        int r7 = 37 / 0;     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L9:
        r6 = '\\';
        goto L10
    }

    private int valueOf(SharedPreferences r3, boolean r4) {
        int r0 = onResponseError + 93;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        int r5 = AFKeystoreWrapper(r3, "appsFlyerInAppEventCount", r4);
        int r6 = onValidateInAppFailure + 63;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        return r5;
    }

    private Runnable valueOf(final AFf1nSDK r3) {
        int r0 = onResponseError + 115;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        Runnable r2 = new c(this, r3);
        int r4 = onResponseError + 83;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return r2;
    }

    public static String valueOf() {
        int r0 = onResponseError + 67;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 'K';
    L7:
        if (r1 == 'K') goto L10;
        String r2 = AFKeystoreWrapper("AppUserId");
        int r3 = onValidateInAppFailure + 63;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return r2;
    L10:
        AFKeystoreWrapper("AppUserId");
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L5:
        r1 = '\r';
        goto L7
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003f -> B:34:0x0062). Please report as a decompilation issue!!! */
    private static String valueOf(File r5, String r6) {
        Properties r1 = new Properties();     // Catch: Throwable -> L12 FileNotFoundException -> L20
        InputStreamReader r2 = new InputStreamReader(new FileInputStream(r5), Charset.defaultCharset());     // Catch: Throwable -> L12 FileNotFoundException -> L20
        r1.load(r2);     // Catch: Throwable -> L10 FileNotFoundException -> L33
        AFLogger.afInfoLog("Found PreInstall property!");     // Catch: Throwable -> L10 FileNotFoundException -> L33
        String r7 = r1.getProperty(r6);     // Catch: Throwable -> L10 FileNotFoundException -> L33
        r2.close();     // Catch: Throwable -> L7
    L9:
        return r7;
    L7:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th);
        goto L9
    L10:
        th = th;
    L14:
        AFLogger.afErrorLog(th.getMessage(), th);     // Catch: Throwable -> L25
        if (r2 == null) goto L34;
        r2.close();     // Catch: Throwable -> L18
    L34:
        return null;
    L21:
        StringBuilder r8 = new StringBuilder("PreInstall file wasn't found: ");     // Catch: Throwable -> L25
        r8.append(r5.getAbsolutePath());     // Catch: Throwable -> L25
        AFLogger.afDebugLog(r8.toString());     // Catch: Throwable -> L25
        if (r2 == null) goto L34;
        r2.close();     // Catch: Throwable -> L18
        goto L34
    L25:
        th = move-exception;
        if (r2 != null) goto L37;
    L31:
        int r9 = onValidateInAppFailure + 23;
        onResponseError = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
    L32:
        throw th;
    L37:
        r2.close();     // Catch: Throwable -> L29
        int r11 = onValidateInAppFailure + 87;
        onResponseError = r11 % TJ.FLAG_FORCESSE3;
        int r12 = r11 % 2;
    L29:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th);
    L20:
        r2 = null;
    L12:
        th = th;
        r2 = null;
    L18:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th);
        goto L34
    }

    private static String valueOf(@Nullable String r12) {
        if (r12 != null) goto L6;
        return null;
    L6:
        if (r12.matches("fb\\d*?://authorize.*") == false) goto L66;
        int r1 = onValidateInAppFailure + 67;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L10;
        r12.contains("access_token");
        throw null;     // Catch: Throwable -> L64
    L64:
        th = move-exception;
        throw th;
    L10:
        if (r12.contains("access_token") == false) goto L66;
        int r2 = onResponseError + 1;
        onValidateInAppFailure = r2 % TJ.FLAG_FORCESSE3;
        if ((r2 % 2) == 0) goto L58;
        String r3 = values(r12);
        if (r3.length() != 0) goto L16;
        return r12;
    L16:
        ArrayList r5 = new ArrayList();
        if (r3.contains(ContainerUtils.FIELD_DELIMITER) == false) goto L19;
        r5 = new ArrayList(Arrays.asList(r3.split(ContainerUtils.FIELD_DELIMITER)));
    L20:
        StringBuilder r7 = new StringBuilder();
        Iterator r6 = r5.iterator();
        int r8 = onResponseError + 63;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
    L22:
        if (r6.hasNext() == false) goto L24;
        char r10 = 2;
    L25:
        if (r10 != 2) goto L27;
        int r11 = onResponseError + 21;
        onValidateInAppFailure = r11 % TJ.FLAG_FORCESSE3;
        boolean r13 = false;
        if ((r11 % 2) != 0) goto L36;
        String r14 = (String) r6.next();
        int r15 = 82 / 0;     // Catch: Throwable -> L34
        if (r14.contains("access_token") == false) goto L40;
    L38:
        r6.remove();
    L40:
        if (r7.length() != 0) goto L43;
        r13 = true;
    L43:
        if (r13 == true) goto L46;
        int r16 = onResponseError + 85;
        onValidateInAppFailure = r16 % TJ.FLAG_FORCESSE3;
        int r17 = r16 % 2;
        r7.append(ContainerUtils.FIELD_DELIMITER);
    L57:
        r7.append(r14);
        goto L22
    L46:
        if (r14.startsWith("?") == true) goto L57;
        int r18 = onValidateInAppFailure + 31;
        onResponseError = r18 % TJ.FLAG_FORCESSE3;
        if ((r18 % 2) == 0) goto L50;
        char r19 = 30;
    L51:
        r7.append("?");
        if (r19 != 30) goto L57;
        throw null;     // Catch: Throwable -> L55
    L55:
        th = move-exception;
        throw th;
    L50:
        r19 = 11;
    L34:
        th = move-exception;
        throw th;
    L36:
        r14 = (String) r6.next();
        if (r14.contains("access_token") == false) goto L40;
    L27:
        return r12.replace(r3, r7.toString());
    L24:
        r10 = 7;
        goto L25
    L19:
        r5.add(r3);
        goto L20
    L58:
        values(r12).length();
        throw null;     // Catch: Throwable -> L60
    L60:
        th = move-exception;
        throw th;
    L66:
        return r12;
    }

    @VisibleForTesting
    private void valueOf(Context r3, String r4, Map<String, Object> r5, String r6, String r7) {
        if (r4 == null) goto L5;
        char r1 = 'P';
    L6:
        if (r1 == '*') goto L11;
        int r0 = onValidateInAppFailure + 69;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r2 = r0 % 2;
        if (r4.trim().isEmpty() == true) goto L11;
        AFa1qSDK r8 = new AFe1dSDK();
    L12:
        AFInAppEventType(r3);
        r8.afRDLog = r4;
        r8.values = r5;
        r8.afDebugLog = r6;
        r8.AFKeystoreWrapper = r7;
        AFInAppEventParameterName(r8);
        int r9 = onResponseError + 97;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) != 0) goto L15;
        boolean r10 = false;
    L16:
        if (r10 != true) goto L23;
        return;
    L23:
        int r11 = 44 / 0;     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    L15:
        r10 = true;
    L11:
        r8 = new AFe1eSDK();
        goto L12
    L5:
        r1 = '*';
        goto L6
    }

    static /* synthetic */ void valueOf(AFa1dSDK r2) {
        int r0 = onResponseError + 117;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = ')';
    L6:
        r2.getLevel();
        if (r1 == ')') goto L13;
        return;
    L13:
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = 'V';
        goto L6
    }

    static /* synthetic */ void valueOf(AFa1dSDK r2, AFa1qSDK r3) {
        int r0 = onResponseError + 27;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = true;
    L6:
        r2.AFKeystoreWrapper(r3);
        if (r1 == true) goto L14;
        int r4 = onValidateInAppFailure + 87;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return;
    L14:
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L5:
        r1 = false;
        goto L6
    }

    private void valueOf(Map<String, Object> r3, boolean r4) {
        int r0 = onValidateInAppFailure + 107;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L14;
        r3.put("platformextension", this.onInstallConversionDataLoadedNative.AFInAppEventType());
        int r1 = 5 / 0;     // Catch: Throwable -> L12
        if (r4 == false) goto L9;
        char r5 = '+';
    L10:
        if (r5 != '+') goto L21;
    L16:
        r3.put("platform_extension_v2", AFInAppEventParameterName().AppsFlyer2dXConversionCallback().AFInAppEventType());
        int r6 = onValidateInAppFailure + 101;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        return;
    L21:
        return;
    L9:
        r5 = 'B';
    L12:
        th = move-exception;
        throw th;
    L14:
        r3.put("platformextension", this.onInstallConversionDataLoadedNative.AFInAppEventType());
        if (r4 == true) goto L16;
    }

    private static void valueOf(@NonNull ScheduledExecutorService r2, Runnable r3, long r4, TimeUnit r6) {
        int r0 = onResponseError + 51;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        r2.schedule(r3, r4, r6);     // Catch: Throwable -> L6 RejectedExecutionException -> L10
        int r5 = onResponseError + 29;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        int r7 = r5 % 2;
        return;
    L10:
        e = e;
        String r8 = "scheduleJob failed with RejectedExecutionException Exception";
    L8:
        AFLogger.afErrorLog(r8, e);
        return;
    L6:
        e = th;
        r8 = "scheduleJob failed with Exception";
        goto L8
    }

    private static boolean valueOf(@NonNull SharedPreferences r3) {
        int r0 = onResponseError + 33;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r4 = Boolean.parseBoolean(r3.getString("sentSuccessfully", null));
        int r2 = onResponseError + 51;
        onValidateInAppFailure = r2 % TJ.FLAG_FORCESSE3;
        if ((r2 % 2) != 0) goto L5;
        char r5 = '*';
    L6:
        if (r5 != 'M') goto L11;
        return r4;
    L11:
        throw null;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L5:
        r5 = 'M';
        goto L6
    }

    private boolean valueOf(AFa1qSDK r7, SharedPreferences r8) {
        int r1 = AFKeystoreWrapper(r8, false);
        char r2 = 2;
        if (r1 != 1) goto L22;
        int r4 = onValidateInAppFailure + 15;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L7;
        char r5 = 11;
    L8:
        boolean r9 = r7 instanceof AFe1hSDK;
        if (r5 != 'H') goto L36;
        if (r9 == true) goto L22;
    L21:
        boolean r10 = true;
    L24:
        if (r8.getBoolean("newGPReferrerSent", false) == true) goto L27;
        if (r1 != 1) goto L27;
        int r11 = onValidateInAppFailure + 19;
        onResponseError = r11 % TJ.FLAG_FORCESSE3;
        int r12 = r11 % 2;
        boolean r13 = true;
    L29:
        if (r13 == true) goto L31;
        r2 = '7';
    L31:
        if (r2 != '7') goto L34;
        if (r10 == true) goto L34;
        return false;
    L34:
        return true;
    L27:
        int r14 = onValidateInAppFailure + 1;
        onResponseError = r14 % TJ.FLAG_FORCESSE3;
        int r15 = r14 % 2;
        r13 = false;
        goto L29
    L36:
        int r6 = 66 / 0;     // Catch: Throwable -> L18
        if (r9 == true) goto L15;
        char r16 = 'P';
    L16:
        if (r16 == 'P') goto L21;
    L15:
        r16 = 'Y';
    L18:
        th = move-exception;
        throw th;
    L7:
        r5 = 'H';
    L22:
        r10 = false;
        goto L24
    }

    private static String values(Activity r6) {
        int r1 = onResponseError + 69;
        int r2 = r1 % TJ.FLAG_FORCESSE3;
        onValidateInAppFailure = r2;
        boolean r3 = false;
        String r4 = null;
        if ((r1 % 2) == 0) goto L37;
        if (r6 == null) goto L34;
    L11:
        int r5 = r2 + 21;
        onResponseError = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) != 0) goto L30;
        Intent r7 = r6.getIntent();
        if (r7 == null) goto L34;
        int r8 = onResponseError + 27;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        if ((r8 % 2) == 0) goto L27;
        Bundle r9 = r7.getExtras();     // Catch: Throwable -> L25
        if (r9 == null) goto L34;
        r4 = r9.getString("af");     // Catch: Throwable -> L25
        if (r4 == null) goto L22;
        r3 = true;
    L22:
        if (r3 != true) goto L34;
        AFLogger.afInfoLog("Push Notification received af payload = ".concat(String.valueOf(r4)));     // Catch: Throwable -> L25
        r9.remove("af");     // Catch: Throwable -> L25
        r6.setIntent(r7.putExtras(r9));     // Catch: Throwable -> L25
        goto L34
    L27:
        r7.getExtras();     // Catch: Throwable -> L25
        throw null;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th);
        goto L34
    L30:
        r6.getIntent();
        throw null;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    L34:
        return r4;
    L37:
        int r10 = 41 / 0;     // Catch: Throwable -> L8
        if (r6 == null) goto L34;
    L8:
        th = move-exception;
        throw th;
    }

    public static String values(AFb1fSDK r4, String r5) {
        int r0 = onResponseError + 57;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L12;
        String r1 = r4.AFInAppEventParameterName("CACHED_CHANNEL", null);
        if (r1 == null) goto L7;
        char r3 = 30;
    L8:
        if (r3 == 30) goto L11;
        r4.valueOf("CACHED_CHANNEL", r5);
        int r6 = onValidateInAppFailure + 77;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        return r5;
    L11:
        return r1;
    L7:
        r3 = 28;
        goto L8
    L12:
        r4.AFInAppEventParameterName("CACHED_CHANNEL", null);
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    private static String values(String r3) {
        int r0 = r3.indexOf(63);
        if (r0 != (-1)) goto L5;
        char r1 = 'L';
    L6:
        if (r1 == 27) goto L9;
        int r4 = onValidateInAppFailure + 85;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return "";
    L9:
        String r6 = r3.substring(r0);
        int r2 = onResponseError + 115;
        onValidateInAppFailure = r2 % TJ.FLAG_FORCESSE3;
        int r7 = r2 % 2;
        return r6;
    L5:
        r1 = 27;
        goto L6
    }

    public static Map<String, Object> values(Map<String, Object> r4) {
        int r0 = onValidateInAppFailure + 121;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        r4.containsKey("meta");
        throw null;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L5:
        if (r4.containsKey("meta") == false) goto L7;
        char r1 = 'R';
    L8:
        if (r1 == '9') goto L10;
        int r2 = onResponseError + 75;
        onValidateInAppFailure = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
        Map<String, Object> r5 = (Map) r4.get("meta");
    L11:
        int r6 = onResponseError + 117;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) != 0) goto L14;
        boolean r7 = true;
    L15:
        if (r7 == true) goto L26;
        return r5;
    L26:
        throw null;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L14:
        r7 = false;
        goto L15
    L10:
        HashMap r8 = new HashMap();
        r4.put("meta", r8);
        r5 = r8;
        goto L11
    L7:
        r1 = '9';
        goto L8
    }

    static void values() {
        onDeepLinking = true;
        onAppOpenAttribution = new char[]{192, 197, 190, 211, 200, 204, 196, 210, 207, 144, 193, 209, 205, 195, 171, 212, 194, 199, 163, 141};
        onValidateInApp = true;
        onAttributionFailure = 95;
    }

    private void values(Context r13) {
        this.onResponseErrorNative = new HashMap();
        final long r0 = System.currentTimeMillis();
        final AFa1rSDK.AFa1vSDK r2 = new AnonymousClass5(this, r0);
        com.facebook.w r1 = com.facebook.w.a;     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        boolean r3 = true;
        com.facebook.w.class.getMethod("sdkInitialize", new Class[]{Context.class}).invoke(null, new Object[]{r13});     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        final Class<com.facebook.applinks.a> r4 = com.facebook.applinks.a.class;
        int r5 = com.facebook.applinks.a.h;     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        Method r6 = com.facebook.applinks.a.class.getMethod("fetchDeferredAppLinkData", new Class[]{Context.class, String.class, com.facebook.applinks.a.b.class});     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        InvocationHandler r8 = new AFa1rSDK.AnonymousClass5(r4, r2);     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        Object r7 = Proxy.newProxyInstance(com.facebook.applinks.a.b.class.getClassLoader(), new Class[]{com.facebook.applinks.a.b.class}, r8);     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        String r9 = r13.getString(r13.getResources().getIdentifier("facebook_app_id", "string", r13.getPackageName()));     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        if (TextUtils.isEmpty(r9) == false) goto L6;
        boolean r10 = false;
    L7:
        if (r10 == false) goto L10;
        r6.invoke(null, new Object[]{r13, r9, r7});     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        return;
    L10:
        int r14 = onResponseError + 59;
        onValidateInAppFailure = r14 % TJ.FLAG_FORCESSE3;
        int r15 = r14 % 2;
        r2.AFKeystoreWrapper("Facebook app id not defined in resources");     // Catch: IllegalAccessException -> L22 ClassNotFoundException -> L24 InvocationTargetException -> L26 NoSuchMethodException -> L28
        int r16 = onValidateInAppFailure + 115;
        onResponseError = r16 % TJ.FLAG_FORCESSE3;
        if ((r16 % 2) == 0) goto L15;
        r3 = false;
    L15:
        if (r3 == false) goto L36;
        return;
    L36:
        int r17 = 52 / 0;     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    L6:
        r10 = true;
    L24:
        e = e;
        String r11 = "FB class missing error";
    L31:
        AFLogger.afErrorLogForExcManagerOnly(r11, e);
        r2.AFKeystoreWrapper(e.toString());
        return;
    L22:
        e = e;
        r11 = "FB illegal access";
    L28:
        e = e;
        r11 = "FB method missing error";
    L26:
        e = e;
        r11 = "FB invocation error";
        goto L31
    }

    private /* synthetic */ void values(Context r9, Intent r10) {
        int r0 = onResponseError + 35;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFInAppEventType(r9);
        AFb1sSDK r2 = AFInAppEventParameterName().onResponseErrorNative();
        AFb1fSDK r3 = AFInAppEventParameterName().afErrorLog();
        if (r10 != null) goto L5;
    L16:
        Uri r4 = null;
    L17:
        boolean r5 = false;
        if (r4 != null) goto L20;
    L25:
        boolean r6 = false;
    L27:
        if (r3.AFInAppEventParameterName("ddl_sent") == true) goto L30;
        r5 = true;
    L30:
        if (r5 == true) goto L36;
        int r7 = onValidateInAppFailure + 17;
        onResponseError = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        if (r6 == true) goto L36;
        r2.values("No direct deep link", null);
        return;
    L36:
        r2.AFKeystoreWrapper(new HashMap(), r10, r9);
        return;
    L20:
        if (r4.toString().isEmpty() == true) goto L22;
        boolean r11 = false;
    L23:
        if (r11 == true) goto L25;
        int r12 = onValidateInAppFailure;
        int r13 = r12 + 87;
        onResponseError = r13 % TJ.FLAG_FORCESSE3;
        int r14 = r13 % 2;
        int r15 = r12 + 43;
        onResponseError = r15 % TJ.FLAG_FORCESSE3;
        int r16 = r15 % 2;
        r6 = true;
        goto L27
    L22:
        r11 = true;
        goto L23
    L5:
        if ("android.intent.action.VIEW".equals(r10.getAction()) == false) goto L7;
        char r17 = 20;
    L8:
        if (r17 == '\\') goto L16;
        int r18 = onResponseError + 25;
        onValidateInAppFailure = r18 % TJ.FLAG_FORCESSE3;
        if ((r18 % 2) == 0) goto L12;
        r4 = r10.getData();
        goto L17
    L12:
        r10.getData();
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L7:
        r17 = '\\';
        goto L8
    }

    private void values(Context r4, AFe1mSDK r5) {
        AFInAppEventType(r4);
        AFe1fSDK r0 = AFInAppEventParameterName().afRDLog();
        AFe1nSDK r6 = AFa1tSDK.AFInAppEventType(r4);
        if (r0.values() == false) goto L5;
        boolean r1 = false;
    L6:
        if (r1 == true) goto L8;
        int r2 = onResponseError + 5;
        onValidateInAppFailure = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
        r0.AFInAppEventType.put("api_name", r5.toString());
        r0.values(r6);
    L8:
        r0.AFInAppEventType();
        int r7 = onResponseError + 31;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return;
    L5:
        r1 = true;
        goto L6
    }

    private void values(Context r6, String r7) {
        byte r3 = 0;
        AFa1qSDK r0 = new AFe1gSDK().AFKeystoreWrapper(AFInAppEventParameterName().AFInAppEventParameterName().values.AFKeystoreWrapper("appsFlyerCount", 0));
        r0.afDebugLog = r7;
        if (r7 == null) goto L5;
        boolean r2 = false;
    L6:
        if (r2 == true) goto L20;
        int r1 = onValidateInAppFailure + 101;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L10;
        char r4 = '-';
    L11:
        int r8 = r7.length();
        if (r4 == '-') goto L15;
        if (r8 > 5) goto L17;
        return;
    L17:
        if (valueOf(r0, AFInAppEventParameterName(r6)) == false) goto L23;
        valueOf(AFInAppEventParameterName().values(), new AFa1zSDK(this, r0, r3), 5, TimeUnit.MILLISECONDS);
        int r9 = onResponseError + 85;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
        return;
    L23:
        return;
    L15:
        if (r8 > 5) goto L17;
        return;
    L10:
        r4 = 16;
        goto L11
    L20:
        return;
    L5:
        r2 = true;
        goto L6
    }

    private void values(Context r4, String r5, Map<String, Object> r6) {
        AFe1dSDK r0 = new AFe1dSDK();
        r0.afRDLog = r5;
        r0.values = r6;
        if ((r4 instanceof Activity) == false) goto L5;
        boolean r7 = false;
    L6:
        Activity r1 = null;
        if (r7 == true) goto L18;
        int r8 = onResponseError + 39;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        if ((r8 % 2) != 0) goto L11;
        char r9 = 1;
    L12:
        if (r9 == 1) goto L14;
        r1 = (Activity) r4;
    L19:
        AFInAppEventType(r0, r1);
        return;
    L14:
        Activity r10 = (Activity) r4;
        throw null;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    L11:
        r9 = ')';
        goto L12
    L18:
        int r11 = onResponseError + 31;
        onValidateInAppFailure = r11 % TJ.FLAG_FORCESSE3;
        int r12 = r11 % 2;
        goto L19
    L5:
        r7 = true;
        goto L6
    }

    private void values(Context r4, boolean r5, Map<String, Object> r6, int r7) {
        HashMap r0 = new HashMap();
        r0.put("cpu_abi", AFInAppEventParameterName("ro.product.cpu.abi"));
        r0.put("cpu_abi2", AFInAppEventParameterName("ro.product.cpu.abi2"));
        r0.put("arch", AFInAppEventParameterName("os.arch"));
        r0.put("build_display_id", AFInAppEventParameterName("ro.build.display.id"));
        if (r5 == false) goto L18;
        int r8 = onResponseError + 91;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        AFInAppEventType(r4, r0);
        if (r9 != 0) goto L13;
        if (r7 > 3) goto L9;
        char r10 = 27;
    L10:
        if (r10 != 27) goto L18;
    L17:
        r0.putAll(AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventParameterName());
        goto L18
    L9:
        r10 = '\f';
        goto L10
    L13:
        if (r7 > 2) goto L15;
        boolean r11 = false;
    L16:
        if (r11 == true) goto L18;
    L15:
        r11 = true;
    L18:
        r0.put("dim", AFInAppEventParameterName().onDeepLinkingNative().AFInAppEventParameterName(r4));
        r6.put("deviceData", r0);
        int r12 = onResponseError + 97;
        onValidateInAppFailure = r12 % TJ.FLAG_FORCESSE3;
        int r13 = r12 % 2;
    }

    private void values(AppsFlyerConversionListener r5) {
        int r0 = onValidateInAppFailure + 5;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        boolean r1 = false;
        if ((r0 % 2) == 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == true) goto L24;
        if (r5 != null) goto L10;
        return;
    L10:
        this.AFInAppEventType = r5;
        int r6 = onValidateInAppFailure + 39;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) != 0) goto L14;
        r1 = true;
    L14:
        if (r1 != true) goto L22;
        return;
    L22:
        throw null;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L24:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L5:
        r2 = false;
        goto L7
    }

    private static void values(String r4, String r5) {
        int r0 = onValidateInAppFailure + 37;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        boolean r1 = false;
        if ((r0 % 2) == 0) goto L5;
        boolean r2 = false;
    L7:
        if (r2 == false) goto L17;
        AppsFlyerProperties.getInstance().set(r4, r5);
        int r6 = onResponseError + 9;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) == 0) goto L12;
        r1 = true;
    L12:
        if (r1 != true) goto L23;
        return;
    L23:
        throw null;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L17:
        AppsFlyerProperties.getInstance().set(r4, r5);
        throw null;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    L5:
        r2 = true;
        goto L7
    }

    private static boolean values(String r2, boolean r3) {
        int r0 = onResponseError + 19;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = '9';
    L6:
        if (r1 != '9') goto L8;
        AppsFlyerProperties.getInstance().getBoolean(r2, r3);
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L8:
        return AppsFlyerProperties.getInstance().getBoolean(r2, r3);
    L5:
        r1 = '_';
        goto L6
    }

    public final AFb1bSDK AFInAppEventParameterName() {
        int r0 = onValidateInAppFailure + 79;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L13;
        return this.onResponse;
    L13:
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = false;
        goto L6
    }

    public final void AFInAppEventType(@NonNull Context r4) {
        AFb1aSDK r0 = this.onResponse;
        if (r4 == null) goto L14;
        int r1 = onValidateInAppFailure + 35;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == true) goto L10;
        AFc1ySDK r3 = r0.AFKeystoreWrapper;
        r3.valueOf = r4.getApplicationContext();
        int r5 = onValidateInAppFailure + 49;
        onResponseError = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        return;
    L10:
        AFc1ySDK r7 = r0.AFKeystoreWrapper;
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L7:
        r2 = false;
        goto L8
    }

    public final void AFInAppEventType(Context r16, String r17) {
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(r17)));
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L43 JSONException -> L46
        String r4 = AFInAppEventParameterName(r16).getString("extraReferrers", null);     // Catch: Throwable -> L43 JSONException -> L46
        if (r4 != null) goto L6;
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L43 JSONException -> L46
        JSONArray r6 = new JSONArray();     // Catch: Throwable -> L43 JSONException -> L46
    L13:
        boolean r12 = true;
        if (r6.length() >= 5) goto L16;
        boolean r7 = false;
    L18:
        if (r7 == true) goto L30;
        int r8 = onResponseError + 113;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        if ((r8 % 2) != 0) goto L22;
        char r9 = '\f';
    L23:
        if (r9 != 'V') goto L26;
        r6.put(r2);     // Catch: Throwable -> L43 JSONException -> L46
        int r3 = onValidateInAppFailure + 21;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        int r10 = r3 % 2;
        goto L30
    L26:
        r6.put(r2);     // Catch: Throwable -> L43 JSONException -> L46
        throw null;     // Catch: Throwable -> L43
    L22:
        r9 = 'V';
    L30:
        if (r5.length() >= 4) goto L33;
        r12 = false;
    L33:
        if (r12 == false) goto L41;
        int r11 = onValidateInAppFailure + 43;
        onResponseError = r11 % TJ.FLAG_FORCESSE3;
        if ((r11 % 2) == 0) goto L37;
        char r13 = 'Z';
    L38:
        if (r13 == 'Z') goto L40;
        AFKeystoreWrapper(r5);     // Catch: Throwable -> L43 JSONException -> L46
        goto L41
    L40:
        AFKeystoreWrapper(r5);     // Catch: Throwable -> L43 JSONException -> L46
        int r14 = 86 / 0;     // Catch: Throwable -> L43 JSONException -> L46
        goto L41
    L37:
        r13 = 20;
    L41:
        r5.put(r17, r6.toString());     // Catch: Throwable -> L43 JSONException -> L46
        valueOf(r16).valueOf("extraReferrers", r5.toString());     // Catch: Throwable -> L43 JSONException -> L46
        return;
    L16:
        r7 = true;
        goto L18
    L6:
        JSONObject r15 = new JSONObject(r4);     // Catch: Throwable -> L43 JSONException -> L46
        if (r15.has(r17) == false) goto L10;
        JSONArray r18 = new JSONArray((String) r15.get(r17));     // Catch: Throwable -> L43 JSONException -> L46
    L9:
        r6 = r18;
        r5 = r15;
        goto L13
    L10:
        r18 = new JSONArray();     // Catch: Throwable -> L43 JSONException -> L46
        int r19 = onValidateInAppFailure + 25;
        onResponseError = r19 % TJ.FLAG_FORCESSE3;
        int r20 = r19 % 2;
    L46:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e);
        return;
    L43:
        th = move-exception;
        StringBuilder r21 = new StringBuilder("Couldn't save referrer - ");
        r21.append(r17);
        r21.append(": ");
        AFLogger.afErrorLog(r21.toString(), th);
    }

    @VisibleForTesting
    final void AFInAppEventType(@NonNull AFa1qSDK r6, @Nullable Activity r7) {
        Context r0 = AFInAppEventParameterName().init().valueOf;
        String r1 = "";
        if (r7 != null) goto L5;
    L16:
        String r8 = "";
    L18:
        if (AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName != null) goto L20;
        char r2 = 21;
    L22:
        if (r2 == 'W') goto L30;
        AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
        AppsFlyerRequestListener r9 = r6.valueOf;
        if (r9 == null) goto L44;
        int r10 = onResponseError + 15;
        onValidateInAppFailure = r10 % TJ.FLAG_FORCESSE3;
        if ((r10 % 2) != 0) goto L28;
        r9.onError(65, "No dev key");
        return;
    L28:
        r9.onError(41, "No dev key");
        return;
    L44:
        return;
    L30:
        String r3 = AppsFlyerProperties.getInstance().getReferrer(r0);
        if (r3 != null) goto L39;
        int r4 = onResponseError + 41;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L42;
    L40:
        r6.afDebugLog = r1;
        r6.AFKeystoreWrapper = r8;
        AFInAppEventParameterName(r6);
        return;
    L42:
        throw null;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;
    L39:
        r1 = r3;
        goto L40
    L20:
        r2 = 'W';
        goto L22
    L5:
        if (r7.getIntent() == null) goto L7;
        boolean r5 = false;
    L8:
        if (r5 == true) goto L16;
        Uri r11 = AFb1qSDK.AFInAppEventType(r7);
        if (r11 == null) goto L13;
        char r12 = '4';
    L14:
        if (r12 == 20) goto L16;
        int r13 = onValidateInAppFailure + 103;
        onResponseError = r13 % TJ.FLAG_FORCESSE3;
        int r14 = r13 % 2;
        r8 = r11.toString();
        goto L18
    L13:
        r12 = 20;
        goto L14
    L7:
        r5 = true;
        goto L8
    }

    public final int AFKeystoreWrapper(SharedPreferences r4, boolean r5) {
        int r0 = onValidateInAppFailure + 23;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L7:
        if (r1 == true) goto L9;
        AFKeystoreWrapper(r4, "appsFlyerCount", r5);
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L9:
        return AFKeystoreWrapper(r4, "appsFlyerCount", r5);
    L5:
        r1 = true;
        goto L7
    }

    public final void AFKeystoreWrapper(Context r9, Map<String, Object> r10, Uri r11) {
        int r0 = onValidateInAppFailure + 91;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFInAppEventType(r9);
        boolean r2 = false;
        if (r10.containsKey("af_deeplink") == true) goto L5;
        boolean r3 = false;
    L6:
        if (r3 == true) goto L21;
        String r4 = valueOf(r11.toString());
        AFb1sSDK r5 = AFInAppEventParameterName().onResponseErrorNative();
        String r6 = r5.AFKeystoreWrapper;
        if (r6 == null) goto L20;
        int r7 = onResponseError + 67;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        if (r5.AFInAppEventParameterName == null) goto L12;
        r2 = true;
    L12:
        if (r2 == false) goto L20;
        if (r4.contains(r6) == false) goto L20;
        Uri.Builder r12 = Uri.parse(r4).buildUpon();
        Uri.Builder r13 = Uri.EMPTY.buildUpon();
        Iterator<Map.Entry<String, String>> r14 = r5.AFInAppEventParameterName.entrySet().iterator();
    L17:
        if (r14.hasNext() == false) goto L19;
        Map.Entry<String, String> r15 = r14.next();
        r12.appendQueryParameter(r15.getKey(), r15.getValue());
        r13.appendQueryParameter(r15.getKey(), r15.getValue());
        goto L17
    L19:
        r4 = r12.build().toString();
        r10.put("appended_query_params", r13.build().getEncodedQuery());
        int r16 = onValidateInAppFailure + 99;
        onResponseError = r16 % TJ.FLAG_FORCESSE3;
        int r17 = r16 % 2;
    L20:
        r10.put("af_deeplink", r4);
    L21:
        HashMap r18 = new HashMap();
        r18.put("link", r11.toString());
        AFd1fSDK r19 = new AFd1fSDK(AFInAppEventParameterName(), UUID.randomUUID(), r11);
        if (r19.afErrorLogForExcManagerOnly() == false) goto L24;
        r10.put("isBrandedDomain", Boolean.TRUE);
    L24:
        AFa1cSDK.valueOf(r9, r18, r11);
        if (r19.getLevel() == false) goto L28;
        r19.afInfoLog = AFKeystoreWrapper(r18);
        AFd1xSDK r20 = AFInAppEventParameterName().afWarnLog();
        r20.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r20, r19));
        return;
    L28:
        AFInAppEventParameterName().onResponseErrorNative().AFKeystoreWrapper(r18);
        return;
    L5:
        r3 = true;
        goto L6
    }

    public final boolean AFKeystoreWrapper() {
        int r0 = onResponseError + 111;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r2 = false;
        if (values("waitForCustomerId", false) == true) goto L5;
    L19:
        return false;
    L5:
        if (valueOf() != null) goto L7;
        char r3 = '1';
    L8:
        if (r3 != '1') goto L19;
        int r4 = onResponseError + 117;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L13;
        r2 = true;
    L13:
        if (r2 == true) goto L20;
        return true;
    L20:
        throw null;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L7:
        r3 = '*';
        goto L8
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... r4) {
        int r0 = onResponseError + 57;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        List<String> r5 = Arrays.asList(r4);
        List<List<String>> r2 = AFInAppEventParameterName().onResponseErrorNative().valueOf;
        if (r2.contains(r5) == true) goto L5;
        char r3 = 6;
    L6:
        if (r3 != 6) goto L9;
        int r6 = onValidateInAppFailure + 37;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        r2.add(r5);
    L9:
        int r8 = onValidateInAppFailure + 123;
        onResponseError = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        return;
    L5:
        r3 = 24;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean r5) {
        int r0 = onResponseError + 103;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("anonymizeUser", new String[]{String.valueOf(r5)});
        AppsFlyerProperties.getInstance().set("deviceTrackingDisabled", r5);
        int r6 = onValidateInAppFailure + 103;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) == 0) goto L5;
        char r7 = 'P';
    L6:
        if (r7 == 'P') goto L12;
        return;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r7 = '!';
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String r3, Map<String, String> r4) {
        int r0 = onResponseError + 91;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFb1sSDK r2 = AFInAppEventParameterName().onResponseErrorNative();
        r2.AFKeystoreWrapper = r3;
        r2.AFInAppEventParameterName = r4;
        int r5 = onValidateInAppFailure + 73;
        onResponseError = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean r3) {
        int r0 = onValidateInAppFailure + 93;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 'Q';
    L6:
        this.onConversionDataSuccess = r3;
        if (r1 == 'Q') goto L14;
        return;
    L14:
        int r4 = 4 / 0;     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L5:
        r1 = '<';
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Nullable
    public final String getAppsFlyerUID(@NonNull Context r5) {
        int r0 = onResponseError + 95;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = false;
    L7:
        if (r1 == false) goto L11;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("getAppsFlyerUID", new String[0]);
        if (r5 == null) goto L20;
    L18:
        AFInAppEventType(r5);
        String r6 = AFb1xSDK.values(new WeakReference(AFInAppEventParameterName().AFInAppEventParameterName().AFKeystoreWrapper.valueOf));
        int r2 = onValidateInAppFailure + 111;
        onResponseError = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
        return r6;
    L20:
        return null;
    L11:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("getAppsFlyerUID", new String[1]);
        if (r5 != null) goto L14;
        char r4 = 'Y';
    L15:
        if (r4 == 'O') goto L18;
        return null;
    L14:
        r4 = 'O';
        goto L15
    L5:
        r1 = true;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context r3) {
        String r4 = new AFa1eSDK(r3, AFInAppEventParameterName()).AFKeystoreWrapper();     // Catch: Throwable -> L5
        int r0 = onValidateInAppFailure + 61;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        return r4;
    L5:
        th = move-exception;
        AFLogger.afErrorLog("Could not collect facebook attribution id. ", th);
        return null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        int r0 = onResponseError + 65;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        String r2 = AFInAppEventParameterName().onAppOpenAttributionNative().AFInAppEventParameterName();
        int r3 = onValidateInAppFailure + 83;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) == 0) goto L5;
        char r4 = '\"';
    L6:
        if (r4 != 28) goto L12;
        return r2;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r4 = 28;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        int r0 = onResponseError + 113;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        String r2 = AFInAppEventParameterName().onAppOpenAttributionNative().valueOf();
        int r3 = onValidateInAppFailure + 69;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) == 0) goto L5;
        boolean r4 = false;
    L6:
        if (r4 == false) goto L12;
        return r2;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r4 = true;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context r5) {
        int r0 = onValidateInAppFailure + 121;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 3;
    L7:
        if (r1 == 3) goto L17;
        String r2 = AppsFlyerProperties.getInstance().getString("api_store_value");
        if (r2 == null) goto L11;
        return r2;
    L11:
        String r6 = AFKeystoreWrapper(r5, "AF_STORE");
        if (r6 == null) goto L15;
        int r3 = onValidateInAppFailure + 99;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return r6;
    L15:
        AFLogger.afInfoLog("No out-of-store value set");
        return null;
    L17:
        AppsFlyerProperties.getInstance().getString("api_store_value");
        throw null;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    L5:
        r1 = 'V';
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        int r0 = onResponseError + 125;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFb1bSDK r2 = AFInAppEventParameterName();
        r2.getLevel().AFInAppEventParameterName("getSdkVersion", new String[0]);
        r2.AFInAppEventParameterName();
        String r3 = AFb1dSDK.AFKeystoreWrapper();
        int r4 = onResponseError + 97;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == true) goto L13;
        return r3;
    L13:
        int r6 = 86 / 0;     // Catch: Throwable -> L10
        return r3;
    L10:
        th = move-exception;
        throw th;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(@NonNull String r7, AppsFlyerConversionListener r8, @NonNull Context r9) {
        if (this.AppsFlyer2dXConversionCallback == false) goto L5;
        return this;
    L5:
        this.AppsFlyer2dXConversionCallback = true;
        AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName = r7;
        AFc1qSDK.AFKeystoreWrapper(r7);
        if (r9 == null) goto L8;
        boolean r2 = true;
    L10:
        if (r2 == true) goto L12;
        AFLogger.afWarnLog("context is null, Google Install Referrer will be not initialized");
    L13:
        AFb1ySDK r10 = AFInAppEventParameterName().getLevel();
        String[] r3 = new String[2];
        r3[0] = r7;
        if (r8 != null) goto L16;
        String r11 = "null";
    L17:
        r3[1] = r11;
        r10.AFInAppEventParameterName("init", r3);
        AFLogger.AFKeystoreWrapper(String.format("Initializing AppsFlyer SDK: (v%s.%s)", new Object[]{"6.11.2", values}));
        this.AFInAppEventType = r8;
        return this;
    L16:
        r11 = "conversionDataListener";
        goto L17
    L12:
        int r4 = onResponseError + 11;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        this.init = (Application) r9.getApplicationContext();
        AFInAppEventType(r9);
        AFInAppEventParameterName().afRDLog().values = System.currentTimeMillis();
        AFInAppEventParameterName().onDeepLinking().values();
        AFInAppEventParameterName().AFLogger().AFInAppEventParameterName(new a(this));
        afInfoLog();
        this.onResponse.onInstallConversionDataLoadedNative().AFKeystoreWrapper();
        AFb1lSDK.valueOf = this.init;
        int r12 = onValidateInAppFailure + 1;
        onResponseError = r12 % TJ.FLAG_FORCESSE3;
        int r13 = r12 % 2;
        goto L13
    L8:
        r2 = false;
        goto L10
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final boolean isPreInstalledApp(Context r4) {
        int r0 = onResponseError + 35;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        if ((r4.getPackageManager().getApplicationInfo(r4.getPackageName(), 0).flags & 1) == 0) goto L7;
        char r5 = 'A';
    L8:
        if (r5 == '^') goto L10;
        return true;
    L10:
        int r6 = onResponseError + 57;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
    L13:
        return false;
    L7:
        r5 = '^';
    L11:
        e = move-exception;
        AFLogger.afErrorLog("Could not check if app is pre installed", e);
        goto L13
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        int r0 = onValidateInAppFailure + 39;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r2 = AFInAppEventParameterName().onInstallConversionDataLoadedNative().valueOf();
        int r3 = onValidateInAppFailure + 43;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) == 0) goto L5;
        char r4 = ';';
    L6:
        if (r4 != 15) goto L13;
        return r2;
    L13:
        int r5 = 17 / 0;     // Catch: Throwable -> L10
        return r2;
    L10:
        th = move-exception;
        throw th;
    L5:
        r4 = 15;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context r5, String r6, Map<String, Object> r7) {
        int r0 = onValidateInAppFailure + 101;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L6:
        logEvent(r5, r6, r7, null);
        if (r1 != true) goto L24;
    L13:
        int r8 = onValidateInAppFailure + 71;
        onResponseError = r8 % TJ.FLAG_FORCESSE3;
        if ((r8 % 2) == 0) goto L16;
        char r9 = 'F';
    L17:
        if (r9 == 'F') goto L22;
        return;
    L22:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L16:
        r9 = 'U';
        goto L17
    L24:
        int r10 = 23 / 0;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = true;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(@NonNull Context r8, String r9, Map<String, Object> r10, AppsFlyerRequestListener r11) {
        Activity r0 = null;
        if (r10 != null) goto L5;
        HashMap r1 = null;
    L6:
        AFInAppEventType(r8);
        AFe1dSDK r12 = new AFe1dSDK();
        r12.afRDLog = r9;
        r12.valueOf = r11;
        if (r1 != null) goto L9;
    L15:
        r12.values = r1;
        AFb1ySDK r13 = AFInAppEventParameterName().getLevel();
        String[] r2 = new String[2];
        r2[0] = r9;
        Map r4 = r12.values;
        if (r4 != null) goto L18;
        r4 = new HashMap();
    L18:
        r2[1] = new JSONObject(r4).toString();
        r13.AFInAppEventParameterName("logEvent", r2);
        if (r9 != null) goto L22;
        values(r8, AFe1mSDK.valueOf);
    L22:
        if ((r8 instanceof Activity) == false) goto L24;
        r0 = (Activity) r8;
    L24:
        AFInAppEventType(r12, r0);
        return;
    L9:
        if (r1.containsKey("af_touch_obj") == false) goto L15;
        HashMap r3 = new HashMap();
        Object r5 = r1.get("af_touch_obj");
        if ((r5 instanceof MotionEvent) == false) goto L13;
        MotionEvent r6 = (MotionEvent) r5;
        HashMap r7 = new HashMap();
        r7.put("x", Float.valueOf(r6.getX()));
        r7.put("y", Float.valueOf(r6.getY()));
        r3.put("loc", r7);
        r3.put("pf", Float.valueOf(r6.getPressure()));
        r3.put("rad", Float.valueOf(r6.getTouchMajor() / 2.0f));
    L14:
        Map<String, ?> r14 = Collections.singletonMap("tch_data", r3);
        r1.remove("af_touch_obj");
        r12.AFInAppEventType(r14);
        goto L15
    L13:
        r3.put("error", "Parsing failed due to invalid input in 'af_touch_obj'.");
        AFLogger.valueOf("Parsing failed due to invalid input in 'af_touch_obj'.");
        goto L14
    L5:
        r1 = new HashMap(r10);
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context r7, double r8, double r10) {
        boolean r4 = false;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("logLocation", new String[]{String.valueOf(r8), String.valueOf(r10)});
        HashMap r0 = new HashMap();
        r0.put("af_long", Double.toString(r10));
        r0.put("af_lat", Double.toString(r8));
        values(r7, "af_location_coordinates", r0);
        int r9 = onResponseError + 93;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) != 0) goto L5;
        r4 = true;
    L5:
        if (r4 == true) goto L11;
        return;
    L11:
        throw null;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context r4) {
        int r0 = onResponseError + 75;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("logSession", new String[0]);
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName();
        values(r4, AFe1mSDK.AFInAppEventType);
        values(r4, null, null);
        int r5 = onValidateInAppFailure + 97;
        onResponseError = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) == 0) goto L5;
        char r6 = 3;
    L6:
        if (r6 == 3) goto L11;
        return;
    L11:
        throw null;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L5:
        r6 = 'S';
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context r3) {
        int r0 = onValidateInAppFailure + 5;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L6:
        if (r1 != true) goto L9;
        AFInAppEventParameterName().onResponseNative().AFInAppEventType(r3);
        return;
    L9:
        AFInAppEventParameterName().onResponseNative().AFInAppEventType(r3);
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r1 = true;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(@NonNull Context r6, @NonNull URI r7) {
        int r0 = onValidateInAppFailure;
        int r1 = r0 + 3;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) != 0) goto L35;
        if (r7 == null) goto L22;
    L14:
        int r2 = r0 + 107;
        onResponseError = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
        if (r7.toString().isEmpty() == true) goto L22;
        if (r6 != null) goto L20;
        AFb1sSDK r8 = AFInAppEventParameterName().onResponseErrorNative();
        StringBuilder r4 = new StringBuilder("Context is \"");
        r4.append(r6);
        r4.append("\"");
        r8.values(r4.toString(), DeepLinkResult.Error.NETWORK);
        return;
    L20:
        AFInAppEventParameterName().onResponseErrorNative().valueOf(r6, new HashMap(), Uri.parse(r7.toString()));
        return;
    L22:
        AFb1sSDK r9 = AFInAppEventParameterName().onResponseErrorNative();
        StringBuilder r5 = new StringBuilder("Link is \"");
        r5.append(r7);
        r5.append("\"");
        r9.values(r5.toString(), DeepLinkResult.Error.NETWORK);
        int r10 = onValidateInAppFailure + 29;
        onResponseError = r10 % TJ.FLAG_FORCESSE3;
        if ((r10 % 2) == 0) goto L25;
        boolean r11 = true;
    L26:
        if (r11 == true) goto L33;
        return;
    L33:
        int r12 = 65 / 0;     // Catch: Throwable -> L31
        return;
    L31:
        th = move-exception;
        throw th;
    L25:
        r11 = false;
        goto L26
    L35:
        int r13 = 32 / 0;     // Catch: Throwable -> L11
        if (r7 == null) goto L8;
        boolean r14 = true;
    L9:
        if (r14 == false) goto L22;
    L8:
        r14 = false;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void performOnDeepLinking(@NonNull final Intent r4, @NonNull Context r5) {
        int r0 = onValidateInAppFailure + 117;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L22;
        boolean r1 = false;
        if (r4 != null) goto L7;
        boolean r2 = false;
    L8:
        if (r2 == false) goto L16;
        if (r5 != null) goto L11;
        r1 = true;
    L11:
        if (r1 == true) goto L14;
        final Context r6 = r5.getApplicationContext();
        AFInAppEventType(r6);
        AFInAppEventParameterName().AFKeystoreWrapper().execute(new e(this, r6, r4));
        return;
    L14:
        AFInAppEventParameterName().onResponseErrorNative().values("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
        return;
    L16:
        AFInAppEventParameterName().onResponseErrorNative().values("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
        int r7 = onValidateInAppFailure + 107;
        onResponseError = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return;
    L7:
        r2 = true;
        goto L8
    L22:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context r3, AppsFlyerConversionListener r4) {
        int r5 = onResponseError + LocationRequest.PRIORITY_NO_POWER;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("registerConversionListener", new String[0]);
        values(r4);
        int r7 = onResponseError + 109;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerValidatorListener(Context r5, AppsFlyerInAppPurchaseValidatorListener r6) {
        int r7 = onResponseError + 115;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) != 0) goto L5;
        boolean r8 = false;
    L7:
        if (r8 == true) goto L11;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("registerValidatorListener", new String[1]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if (r6 == null) goto L16;
    L18:
        AFInAppEventParameterName = r6;
        return;
    L16:
        AFLogger.afDebugLog("registerValidatorListener null listener");
        int r9 = onValidateInAppFailure + 55;
        onResponseError = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
        return;
    L11:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("registerValidatorListener", new String[0]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if (r6 != null) goto L14;
        char r0 = 20;
    L15:
        if (r0 == 'C') goto L18;
    L14:
        r0 = 'C';
        goto L15
    L5:
        r8 = true;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdRevenue(Context r5, Map<String, Object> r6) {
        AFInAppEventType(r5);
        AFe1jSDK r0 = new AFe1jSDK();
        int r1 = AFInAppEventParameterName(AFInAppEventParameterName(r5));
        r0.valueOf().put("ad_network", r6);
        r0.valueOf().put("adrevenue_counter", Integer.valueOf(r1));
        if ((r5 instanceof Activity) == false) goto L5;
        char r7 = 'X';
    L6:
        if (r7 == 20) goto L8;
        int r8 = onValidateInAppFailure + 23;
        onResponseError = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        Activity r10 = (Activity) r5;
    L9:
        AFInAppEventType(r0, r10);
        int r11 = onValidateInAppFailure + 81;
        onResponseError = r11 % TJ.FLAG_FORCESSE3;
        if ((r11 % 2) == 0) goto L12;
        char r12 = 6;
    L13:
        if (r12 != 0) goto L20;
        return;
    L20:
        int r13 = 60 / 0;     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    L12:
        r12 = 0;
        goto L13
    L8:
        r10 = null;
        goto L9
    L5:
        r7 = 20;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context r4, Map<String, Object> r5, PurchaseHandler.PurchaseValidationCallback r6) {
        int r0 = onValidateInAppFailure + 23;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = true;
    L6:
        AFInAppEventType(r4);
        PurchaseHandler r7 = AFInAppEventParameterName().afInfoLog();
        if (r1 == false) goto L12;
        String[] r2 = new String[1];
        r2[1] = "purchases";
        if (r7.AFInAppEventType(r5, r6, r2) == true) goto L13;
    L14:
        int r8 = onValidateInAppFailure + 85;
        onResponseError = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        return;
    L13:
        AFd1mSDK r3 = new AFd1mSDK(r5, r6, r7.AFInAppEventType);
        AFd1xSDK r10 = r7.values;
        r10.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r10, r3));
        goto L14
    L12:
        if (r7.AFInAppEventType(r5, r6, new String[]{"purchases"}) == false) goto L14;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context r3, Map<String, Object> r4, PurchaseHandler.PurchaseValidationCallback r5) {
        int r0 = onResponseError + 81;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFInAppEventType(r3);
        PurchaseHandler r6 = AFInAppEventParameterName().afInfoLog();
        if (r6.AFInAppEventType(r4, r5, new String[]{"subscriptions"}) == false) goto L5;
        AFd1pSDK r2 = new AFd1pSDK(r4, r5, r6.AFInAppEventType);
        AFd1xSDK r7 = r6.values;
        r7.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r7, r2));
    L5:
        int r8 = onResponseError + 23;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPushNotificationData(@Nullable Activity r20) {
        if (r20 == null) goto L17;
        int r7 = onResponseError + 53;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) != 0) goto L7;
        char r8 = 'J';
    L8:
        if (r8 != 'J') goto L10;
        r20.getIntent();
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L10:
        if (r20.getIntent() == null) goto L17;
        AFb1ySDK r9 = AFInAppEventParameterName().getLevel();
        StringBuilder r10 = new StringBuilder("activity_intent_");
        r10.append(r20.getIntent().toString());
        r9.AFInAppEventParameterName("sendPushNotificationData", new String[]{r20.getLocalClassName(), r10.toString()});
    L27:
        String r4 = values(r20);
        this.AFVersionDeclaration = r4;
        if (r4 == null) goto L80;
        int r5 = onValidateInAppFailure + 25;
        onResponseError = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        long r11 = System.currentTimeMillis();
        if (this.afWarnLog != null) goto L71;
        AFLogger.afInfoLog("pushes: initializing pushes history..");
        this.afWarnLog = new ConcurrentHashMap();
        long r12 = r11;
    L66:
        if (this.afWarnLog.size() != AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) goto L68;
        StringBuilder r0 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
        r0.append(r12);
        r0.append(")");
        AFLogger.afInfoLog(r0.toString());
        this.afWarnLog.remove(Long.valueOf(r12));
    L68:
        this.afWarnLog.put(Long.valueOf(r11), this.AFVersionDeclaration);
        start(r20);
        return;
    L71:
        long r13 = AppsFlyerProperties.getInstance().getLong("pushPayloadMaxAging", 1800000);     // Catch: Throwable -> L62
        Iterator<Long> r14 = this.afWarnLog.keySet().iterator();     // Catch: Throwable -> L62
        r12 = r11;
    L70:
    L60:
        th = th;
    L64:
        StringBuilder r2 = new StringBuilder("Error while handling push notification measurement: ");
        r2.append(th.getClass().getSimpleName());
        AFLogger.afErrorLog(r2.toString(), th);
        goto L66
    L35:
        if (r14.hasNext() == false) goto L66;
        Long r15 = r14.next();     // Catch: Throwable -> L60
        JSONObject r16 = new JSONObject(this.AFVersionDeclaration);     // Catch: Throwable -> L60
        JSONObject r3 = new JSONObject(this.afWarnLog.get(r15));     // Catch: Throwable -> L60
        if (r16.opt("pid").equals(r3.opt("pid")) == false) goto L39;
        boolean r17 = true;
    L40:
        if (r17 == false) goto L50;
        int r18 = onValidateInAppFailure + 3;
        onResponseError = r18 % TJ.FLAG_FORCESSE3;
        if ((r18 % 2) != 0) goto L47;
        if (r16.opt("c").equals(r3.opt("c")) == false) goto L50;
        StringBuilder r1 = new StringBuilder("PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: ");     // Catch: Throwable -> L60
        r1.append(r3);     // Catch: Throwable -> L60
        r1.append(", new: ");     // Catch: Throwable -> L60
        r1.append(r16);     // Catch: Throwable -> L60
        r1.append(")");     // Catch: Throwable -> L60
        AFLogger.afInfoLog(r1.toString());     // Catch: Throwable -> L60
        this.AFVersionDeclaration = null;     // Catch: Throwable -> L60
        return;
    L47:
        r16.opt("c").equals(r3.opt("c"));     // Catch: Throwable -> L60
        throw null;     // Catch: Throwable -> L60
    L50:
        if ((r11 - r15.longValue()) <= r13) goto L52;
        boolean r19 = false;
    L54:
        if (r19 == true) goto L57;
        this.afWarnLog.remove(r15);     // Catch: Throwable -> L60
    L57:
        if (r15.longValue() > r12) goto L70;
        r12 = r15.longValue();     // Catch: Throwable -> L60
        goto L70
    L52:
        r19 = true;
        goto L54
    L39:
        r17 = false;
    L62:
        th = th;
        r12 = r11;
        goto L64
    L80:
        return;
    L7:
        r8 = 'E';
    L17:
        if (r20 == null) goto L26;
        int r21 = onResponseError + 123;
        onValidateInAppFailure = r21 % TJ.FLAG_FORCESSE3;
        if ((r21 % 2) != 0) goto L21;
        char r22 = '<';
    L23:
        if (r22 == 28) goto L25;
        AFb1ySDK r23 = AFInAppEventParameterName().getLevel();
        String[] r24 = new String[4];
        r24[1] = r20.getLocalClassName();
        r24[1] = "activity_intent_null";
        r23.AFInAppEventParameterName("sendPushNotificationData", r24);
        goto L27
    L25:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("sendPushNotificationData", new String[]{r20.getLocalClassName(), "activity_intent_null"});
        goto L27
    L21:
        r22 = 28;
        goto L23
    L26:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("sendPushNotificationData", new String[]{"activity_null"});
        goto L27
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> r5) {
        int r0 = onValidateInAppFailure + 15;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        if (r5 == null) goto L6;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setAdditionalData", new String[]{r5.toString()});
        AppsFlyerProperties.getInstance().setCustomData(new JSONObject(r5).toString());
        int r6 = onResponseError + 17;
        onValidateInAppFailure = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        return;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String r6) {
        int r0 = onValidateInAppFailure + 57;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 'X';
    L7:
        if (r1 == 29) goto L9;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setAndroidIdData", new String[]{r6});
    L10:
        this.afDebugLog = r6;
        return;
    L9:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setAndroidIdData", new String[]{r6});
        goto L10
    L5:
        r1 = 29;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String r6) {
        int r0 = onValidateInAppFailure + 33;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == true) goto L10;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setAppId", new String[]{r6});
    L9:
        values(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r6);
        return;
    L10:
        AFb1ySDK r2 = AFInAppEventParameterName().getLevel();
        String[] r3 = new String[0];
        r3[0] = r6;
        r2.AFInAppEventParameterName("setAppId", r3);
        goto L9
    L5:
        r1 = false;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppInviteOneLink(String r8) {
        int r0 = onResponseError + 31;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = '\t';
    L6:
        boolean r6 = true;
        if (r1 == '\t') goto L14;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setAppInviteOneLink", new String[]{r8});
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(r8)));
        if (r8 == null) goto L11;
        boolean r2 = false;
    L12:
        if (r2 == true) goto L18;
    L16:
        int r3 = onResponseError + LocationRequest.PRIORITY_NO_POWER;
        onValidateInAppFailure = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        if (r8.equals(AppsFlyerProperties.getInstance().getString("oneLinkSlug")) == false) goto L18;
    L19:
        values("oneLinkSlug", r8);
        int r9 = onValidateInAppFailure + 97;
        onResponseError = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) == 0) goto L22;
        r6 = false;
    L22:
        if (r6 == false) goto L29;
        return;
    L29:
        int r10 = 44 / 0;     // Catch: Throwable -> L27
        return;
    L27:
        th = move-exception;
        throw th;
    L18:
        AppsFlyerProperties.getInstance().remove("onelinkDomain");
        AppsFlyerProperties.getInstance().remove("onelinkVersion");
        AppsFlyerProperties.getInstance().remove("onelinkScheme");
        goto L19
    L11:
        r2 = true;
        goto L12
    L14:
        AFb1ySDK r5 = AFInAppEventParameterName().getLevel();
        String[] r7 = new String[1];
        r7[1] = r8;
        r5.AFInAppEventParameterName("setAppInviteOneLink", r7);
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(r8)));
        if (r8 == null) goto L18;
    L5:
        r1 = '/';
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean r8) {
        int r0 = onResponseError + 123;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = '.';
    L7:
        if (r1 == 'Y') goto L10;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setCollectAndroidID", new String[]{String.valueOf(r8)});
    L9:
        values("collectAndroidId", Boolean.toString(r8));
        values("collectAndroidIdForceByUser", Boolean.toString(r8));
        int r9 = onResponseError + 121;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
        return;
    L10:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setCollectAndroidID", new String[]{String.valueOf(r8)});
        goto L9
    L5:
        r1 = 'Y';
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean r8) {
        int r0 = onResponseError + 121;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = false;
    L7:
        if (r1 == true) goto L10;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setCollectIMEI", new String[]{String.valueOf(r8)});
    L9:
        values("collectIMEI", Boolean.toString(r8));
        values("collectIMEIForceByUser", Boolean.toString(r8));
        return;
    L10:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setCollectIMEI", new String[]{String.valueOf(r8)});
        goto L9
    L5:
        r1 = true;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean r7) {
        int r0 = onValidateInAppFailure + 117;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = '3';
    L7:
        if (r1 == 28) goto L9;
        AFb1ySDK r2 = AFInAppEventParameterName().getLevel();
        String[] r3 = new String[0];
        r3[1] = String.valueOf(r7);
        r2.AFInAppEventParameterName("setCollectOaid", r3);
    L10:
        values("collectOAID", Boolean.toString(r7));
        return;
    L9:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setCollectOaid", new String[]{String.valueOf(r7)});
        goto L10
    L5:
        r1 = 28;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String r6) {
        int r0 = onResponseError + 33;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 22;
    L7:
        if (r1 == ')') goto L10;
        AFb1ySDK r2 = AFInAppEventParameterName().getLevel();
        String[] r3 = new String[0];
        r3[0] = r6;
        r2.AFInAppEventParameterName("setCurrencyCode", r3);
    L9:
        AppsFlyerProperties.getInstance().set("currencyCode", r6);
        return;
    L10:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setCurrencyCode", new String[]{r6});
        goto L9
    L5:
        r1 = ')';
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String r9, @NonNull Context r10) {
        if (r10 == null) goto L5;
        char r1 = '\"';
    L6:
        if (r1 == 31) goto L40;
        int r0 = onValidateInAppFailure + 85;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L36;
        boolean r2 = AFKeystoreWrapper();
        setCustomerUserId(r9);
        if (r2 == false) goto L35;
        StringBuilder r3 = new StringBuilder("CustomerUserId set: ");
        r3.append(r9);
        r3.append(" - Initializing AppsFlyer Tacking");
        AFLogger.afInfoLog(r3.toString(), true);
        String r11 = AppsFlyerProperties.getInstance().getReferrer(r10);
        values(r10, AFe1mSDK.values);
        String r4 = AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName;
        boolean r5 = false;
        if (r11 != null) goto L14;
        boolean r6 = true;
    L15:
        if (r6 == false) goto L27;
        int r12 = onValidateInAppFailure + 79;
        onResponseError = r12 % TJ.FLAG_FORCESSE3;
        if ((r12 % 2) == 0) goto L19;
        boolean r13 = true;
    L20:
        if (r13 == true) goto L41;
    L24:
        r11 = "";
        goto L27
    L41:
        int r14 = 28 / 0;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L19:
        r13 = false;
    L27:
        String r7 = r11;
        if ((r10 instanceof Activity) == true) goto L31;
        r5 = true;
    L31:
        if (r5 == true) goto L33;
        ((Activity) r10).getIntent();
    L33:
        valueOf(r10, null, null, r7, null);
        return;
    L14:
        r6 = false;
        goto L15
    L35:
        AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(r9)), true);
        return;
    L36:
        AFKeystoreWrapper();
        throw null;     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;
    L40:
        return;
    L5:
        r1 = 31;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String r6) {
        int r0 = onValidateInAppFailure + 73;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r3 = false;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setCustomerUserId", new String[]{r6});
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(r6)));
        values("AppUserId", r6);
        AFInAppEventParameterName("waitForCustomerId", false);
        int r7 = onResponseError + 109;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) != 0) goto L5;
        r3 = true;
    L5:
        if (r3 == true) goto L11;
        return;
    L11:
        throw null;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean r5) {
        int r0 = onValidateInAppFailure;
        int r1 = r0 + 99;
        onResponseError = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L5;
        boolean r2 = false;
    L6:
        if (r2 != true) goto L22;
        if (r5 == false) goto L19;
    L18:
        int r3 = r0 + 7;
        onResponseError = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        AFLogger.LogLevel r6 = AFLogger.LogLevel.DEBUG;
    L20:
        setLogLevel(r6);
        return;
    L19:
        r6 = AFLogger.LogLevel.NONE;
        int r7 = onResponseError + 85;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        goto L20
    L22:
        int r9 = 87 / 0;     // Catch: Throwable -> L15
        if (r5 == false) goto L12;
        char r10 = 'H';
    L13:
        if (r10 == ',') goto L19;
    L12:
        r10 = ',';
    L15:
        th = move-exception;
        throw th;
    L5:
        r2 = true;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean r5) {
        int r0 = onValidateInAppFailure + 103;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        boolean r1 = true;
        if ((r0 % 2) == 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == true) goto L16;
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(r5)));
        if (r5 == true) goto L11;
        char r6 = '[';
    L12:
        if (r6 == '[') goto L14;
        int r7 = onResponseError + 103;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        r1 = false;
    L14:
        AFa1fSDK.AFInAppEventParameterName = Boolean.valueOf(r1);
        AppsFlyerProperties.getInstance().remove("advertiserIdEnabled");
        AppsFlyerProperties.getInstance().remove("advertiserId");
        return;
    L11:
        r6 = 'U';
        goto L12
    L16:
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(r5)));
        throw null;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L5:
        r2 = false;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean r3) {
        int r0 = onValidateInAppFailure + 45;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(r3)));
        AFInAppEventParameterName("disableCollectNetworkData", r3);
        int r4 = onResponseError + 29;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L5;
        boolean r5 = false;
    L6:
        if (r5 == false) goto L13;
        return;
    L13:
        int r6 = 87 / 0;     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L5:
        r5 = true;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String r6) {
        int r0 = onValidateInAppFailure + 81;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L7:
        if (r1 == false) goto L9;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setExtension", new String[]{r6});
    L10:
        AppsFlyerProperties.getInstance().set("sdkExtension", r6);
        return;
    L9:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setExtension", new String[]{r6});
        goto L10
    L5:
        r1 = true;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(@Nullable String r4, @NonNull String r5) {
        int r0 = onResponseError + 101;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        AFb1tSDK.AFInAppEventType(r5);
        throw null;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    L5:
        if (AFb1tSDK.AFInAppEventType(r5) == false) goto L7;
        AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
        return;
    L7:
        if (r4 == null) goto L9;
        char r2 = 30;
    L10:
        if (r2 == 30) goto L12;
        String r6 = "";
    L13:
        AFc1cSDK.valueOf(new AFd1ySDK(r6, r5.trim()));
        int r7 = onValidateInAppFailure + 63;
        onResponseError = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) == 0) goto L16;
        char r8 = 23;
    L17:
        if (r8 != 26) goto L30;
        return;
    L30:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L16:
        r8 = 26;
        goto L17
    L12:
        r6 = r4.trim();
        goto L13
    L9:
        r2 = 'E';
        goto L10
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String r4) {
        int r0 = onResponseError + 97;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setImeiData", new String[]{r4});
        AFInAppEventParameterName().onInstallConversionDataLoadedNative().valueOf = r4;
        int r5 = onValidateInAppFailure + 31;
        onResponseError = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean r7) {
        int r0 = onValidateInAppFailure + 9;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = '.';
    L7:
        if (r1 == '9') goto L10;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setIsUpdate", new String[]{String.valueOf(r7)});
    L9:
        AppsFlyerProperties.getInstance().set("IS_UPDATE", r7);
        int r8 = onResponseError + 3;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        return;
    L10:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setIsUpdate", new String[]{String.valueOf(r7)});
        goto L9
    L5:
        r1 = '9';
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(@NonNull AFLogger.LogLevel r5) {
        int r0 = onValidateInAppFailure + 81;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        if (r5.getLevel() <= AFLogger.LogLevel.NONE.getLevel()) goto L5;
        char r2 = '$';
    L7:
        if (r2 == '$') goto L9;
        boolean r3 = false;
    L10:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("log", new String[]{String.valueOf(r3)});
        AppsFlyerProperties.getInstance().set("logLevel", r5.getLevel());
        return;
    L9:
        int r4 = onValidateInAppFailure + 47;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        int r6 = r4 % 2;
        r3 = true;
        goto L10
    L5:
        r2 = 24;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int r4) {
        int r0 = onValidateInAppFailure + 69;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = ']';
    L6:
        if (r1 == 29) goto L12;
        this.getLevel = TimeUnit.SECONDS.toMillis(r4);
        int r5 = 67 / 0;     // Catch: Throwable -> L10
    L13:
        int r6 = onValidateInAppFailure + 79;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        return;
    L10:
        th = move-exception;
        throw th;
    L12:
        this.getLevel = TimeUnit.SECONDS.toMillis(r4);
        goto L13
    L5:
        r1 = 29;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String r5) {
        int r0 = onResponseError + 65;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L9;
        AFb1ySDK r2 = AFInAppEventParameterName().getLevel();
        String[] r3 = new String[1];
        r3[1] = r5;
        r2.AFInAppEventParameterName("setOaidData", r3);
    L10:
        AFa1fSDK.valueOf = r5;
        return;
    L9:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setOaidData", new String[]{r5});
        goto L10
    L5:
        r1 = false;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... r5) {
        int r0 = onValidateInAppFailure + 111;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == true) goto L10;
        String r2 = String.format("setOneLinkCustomDomain %s", new Object[]{Arrays.toString(r5)});
    L9:
        AFLogger.afDebugLog(r2);
        AFInAppEventParameterName().onResponseErrorNative().afInfoLog = r5;
        return;
    L10:
        Object[] r3 = new Object[0];
        r3[1] = Arrays.toString(r5);
        r2 = String.format("setOneLinkCustomDomain %s", r3);
        goto L9
    L5:
        r1 = false;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOutOfStore(String r6) {
        boolean r0 = true;
        if (r6 == null) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L17;
        int r3 = onResponseError + 81;
        onValidateInAppFailure = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) != 0) goto L10;
        boolean r4 = false;
    L12:
        if (r4 == false) goto L15;
        String r7 = r6.toLowerCase(Locale.getDefault());
        AppsFlyerProperties.getInstance().set("api_store_value", r7);
        AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(r7)), true);
        return;
    L15:
        String r8 = r6.toLowerCase(Locale.getDefault());
        AppsFlyerProperties.getInstance().set("api_store_value", r8);
        AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(r8)), false);
        return;
    L10:
        r4 = true;
        goto L12
    L17:
        AFLogger.valueOf("Cannot set setOutOfStore with null");
        int r9 = onValidateInAppFailure + 11;
        onResponseError = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) == 0) goto L20;
        r0 = false;
    L20:
        if (r0 == false) goto L26;
        return;
    L26:
        throw null;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPartnerData(@NonNull String r5, Map<String, Object> r6) {
        if (this.onResponseNative != null) goto L5;
        this.onResponseNative = new AFb1kSDK();
        int r0 = onResponseError + 119;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
    L5:
        AFb1kSDK r2 = this.onResponseNative;
        if (r5 == null) goto L8;
        char r3 = 28;
    L9:
        if (r3 != 'c') goto L11;
    L36:
        AFLogger.afWarnLog("Partner ID is missing or `null`");
        return;
    L11:
        if (r5.isEmpty() == false) goto L13;
        boolean r4 = false;
    L14:
        if (r4 != true) goto L36;
        if (r6 == null) goto L19;
        char r7 = 'W';
    L20:
        if (r7 != 'W') goto L25;
        int r8 = onResponseError + 89;
        onValidateInAppFailure = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        if (r6.isEmpty() == true) goto L25;
        StringBuilder r10 = new StringBuilder("Setting partner data for ");
        r10.append(r5);
        r10.append(": ");
        r10.append(r6);
        AFLogger.afDebugLog(r10.toString());
        int r11 = new JSONObject(r6).toString().length();
        if (r11 <= 1000) goto L34;
        AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
        HashMap r12 = new HashMap();
        r12.put("error", "limit exceeded: ".concat(String.valueOf(r11)));
        r2.AFInAppEventParameterName.put(r5, r12);
        return;
    L34:
        r2.AFInAppEventType.put(r5, r6);
        r2.AFInAppEventParameterName.remove(r5);
        return;
    L25:
        if (r2.AFInAppEventType.remove(r5) != null) goto L27;
        int r13 = onResponseError + 1;
        onValidateInAppFailure = r13 % TJ.FLAG_FORCESSE3;
        int r14 = r13 % 2;
        String r15 = "Partner data is missing or `null`";
    L28:
        AFLogger.afWarnLog(r15);
        return;
    L27:
        r15 = "Cleared partner data for ".concat(r5);
        goto L28
    L19:
        r7 = '[';
        goto L20
    L13:
        r4 = true;
        goto L14
    L8:
        r3 = 'c';
        goto L9
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String r3) {
        int r0 = onValidateInAppFailure + 13;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L6:
        this.onAttributionFailureNative = AFb1wSDK.AFKeystoreWrapper(r3);
        if (r1 != true) goto L14;
        int r4 = onResponseError + 111;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return;
    L14:
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L5:
        r1 = true;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(@NonNull PluginInfo r3) {
        int r0 = onValidateInAppFailure + 109;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        Objects.requireNonNull(r3);
        AFInAppEventParameterName().AppsFlyer2dXConversionCallback().AFKeystoreWrapper(r3);
        int r4 = onValidateInAppFailure + 113;
        onResponseError = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L5;
        char r5 = '+';
    L6:
        if (r5 == '+') goto L12;
        return;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r5 = 'B';
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String r5, String r6, String r7) {
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject r0 = new JSONObject();
        if (r5 == null) goto L9;
        int r2 = onValidateInAppFailure + 85;
        onResponseError = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
        r0.put("pid", r5);     // Catch: JSONException -> L6
    L6:
        e = move-exception;
        AFLogger.afErrorLog(e.getMessage(), e);
    L20:
        if (r0.has("pid") == false) goto L22;
        boolean r8 = true;
    L23:
        if (r8 == true) goto L26;
        AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
        return;
    L26:
        values("preInstallName", r0.toString());
        return;
    L22:
        r8 = false;
    L9:
        if (r6 == null) goto L11;
        char r4 = '_';
    L12:
        if (r4 == '*') goto L14;
        r0.put("c", r6);     // Catch: JSONException -> L6
    L14:
        if (r7 == null) goto L18;
        r0.put("af_siteid", r7);     // Catch: JSONException -> L6
    L18:
        int r9 = onValidateInAppFailure + 101;
        onResponseError = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
        goto L20
    L11:
        r4 = '*';
        goto L12
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... r5) {
        int r0 = onResponseError + 97;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r3 = false;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", new Object[]{Arrays.toString(r5)}));
        AFb1sSDK r2 = AFInAppEventParameterName().onResponseErrorNative();
        r2.afDebugLog.clear();
        r2.afDebugLog.addAll(Arrays.asList(r5));
        int r6 = onValidateInAppFailure + 69;
        onResponseError = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) != 0) goto L6;
        r3 = true;
    L6:
        if (r3 != true) goto L12;
        return;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(@NonNull String... r3) {
        int r0 = onResponseError + 83;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        setSharingFilterForPartners(r3);
        int r4 = onResponseError + 55;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int r0 = onResponseError + 33;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        setSharingFilterForPartners(new String[]{"all"});
        int r2 = onValidateInAppFailure + 45;
        onResponseError = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... r2) {
        this.afErrorLog = new AFa1fSDK(r2);
        int r3 = onResponseError + 61;
        onValidateInAppFailure = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType r11, String... r12) {
        ArrayList r0 = new ArrayList(r12.length + 1);
        r0.add(r11.toString());
        r0.addAll(Arrays.asList(r12));
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setUserEmails", (String[]) r0.toArray(new String[r12.length + 1]));
        AppsFlyerProperties.getInstance().set("userEmailsCryptType", r11.getValue());
        HashMap r1 = new HashMap();
        String r2 = null;
        ArrayList r3 = new ArrayList();
        int r4 = r12.length;
        int r5 = onResponseError + 63;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L5;
        boolean r8 = true;
    L6:
        if (r8 != true) goto L7;
        String r9 = r12[r7];
        if (AnonymousClass1.AFKeystoreWrapper[r11.ordinal()] == 2) goto L12;
        r3.add(AFb1wSDK.AFKeystoreWrapper(r9));
        int r10 = onResponseError + 63;
        onValidateInAppFailure = r10 % TJ.FLAG_FORCESSE3;
        int r13 = r10 % 2;
        r2 = "sha256_el_arr";
    L13:
        r7 = r7 + 1;
        goto L3
    L12:
        r3.add(r9);
        r2 = "plain_el_arr";
        goto L13
    L7:
        r1.put(r2, r3);
        JSONObject r14 = new JSONObject(r1);
        AppsFlyerProperties.getInstance().setUserEmails(r14.toString());
        return;
    L5:
        r8 = false;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... r4) {
        int r0 = onValidateInAppFailure + 19;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L7:
        if (r1 == false) goto L10;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setUserEmails", r4);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, r4);
        int r5 = onResponseError + 1;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        return;
    L10:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("setUserEmails", r4);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, r4);
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L5:
        r1 = true;
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context r4) {
        int r0 = onValidateInAppFailure + 71;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 'O';
    L6:
        start(r4, null);
        if (r1 == 'O') goto L14;
        return;
    L14:
        int r5 = 32 / 0;     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L5:
        r1 = 'V';
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context r3, String r4) {
        int r0 = onValidateInAppFailure + 83;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        start(r3, r4, null);
        int r5 = onResponseError + 51;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context r10, String r11, final AppsFlyerRequestListener r12) {
        if (AFInAppEventParameterName().onResponseNative().AFInAppEventParameterName() == false) goto L5;
        return;
    L5:
        boolean r3 = false;
        if (this.AppsFlyer2dXConversionCallback == true) goto L15;
        AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! The API call 'start()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
        if (r11 != null) goto L10;
        boolean r0 = true;
    L11:
        if (r0 == false) goto L15;
        if (r12 == null) goto L51;
        r12.onError(41, "No dev key");
        return;
    L51:
        return;
    L10:
        r0 = false;
    L15:
        AFInAppEventType(r10);
        final AFe1fSDK r1 = AFInAppEventParameterName().afRDLog();
        r1.values(AFa1tSDK.AFInAppEventType(r10));
        this.init = (Application) r10.getApplicationContext();
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("start", new String[]{r11});
        String r7 = values;
        AFLogger.afInfoLog(String.format("Starting AppsFlyer: (v%s.%s)", new Object[]{"6.11.2", r7}));
        StringBuilder r6 = new StringBuilder("Build Number: ");
        r6.append(r7);
        AFLogger.afInfoLog(r6.toString());
        AppsFlyerProperties.getInstance().loadProperties(this.init.getApplicationContext());
        if (TextUtils.isEmpty(r11) == true) goto L19;
        AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName = r11;
        AFc1qSDK.AFKeystoreWrapper(r11);
    L29:
        AFInAppEventParameterName().AFLogger().AFInAppEventParameterName(null);
        getLevel();
        afInfoLog(this.init.getBaseContext());
        if (this.onConversionDataSuccess == true) goto L33;
        r3 = true;
    L33:
        if (r3 == true) goto L38;
        int r13 = onResponseError + 53;
        onValidateInAppFailure = r13 % TJ.FLAG_FORCESSE3;
        if ((r13 % 2) == 0) goto L43;
        values(this.init.getApplicationContext());
        goto L38
    L43:
        values(this.init.getApplicationContext());
        throw null;     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        throw th;
    L38:
        AFb1aSDK r14 = this.onResponse;
        if (r14.AFInAppEventType != null) goto L41;
        r14.AFInAppEventType = new AFb1jSDK(r14.AFInAppEventType(), r14.onResponseErrorNative());
    L41:
        r14.AFInAppEventType.valueOf(r10, new AnonymousClass2(this, r1, r12));
        return;
    L19:
        if (TextUtils.isEmpty(AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName) == false) goto L29;
        AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
        if (r12 == null) goto L23;
        r12.onError(41, "No dev key");
        int r15 = onValidateInAppFailure + 115;
        onResponseError = r15 % TJ.FLAG_FORCESSE3;
        int r16 = r15 % 2;
    L23:
        int r17 = onResponseError + 31;
        onValidateInAppFailure = r17 % TJ.FLAG_FORCESSE3;
        if ((r17 % 2) == 0) goto L47;
        return;
    L47:
        throw null;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean r4, Context r5) {
        int r0 = onValidateInAppFailure + 69;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFInAppEventType(r5);
        AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventType = r4;
        AFInAppEventParameterName().onInstallConversionFailureNative().valueOf();
        if (r4 == false) goto L5;
        boolean r6 = false;
    L6:
        if (r6 == true) goto L13;
        int r7 = onResponseError + 5;
        onValidateInAppFailure = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) == 0) goto L11;
    L11:
        valueOf(r5).AFKeystoreWrapper("is_stop_tracking_used", true);
        return;
    L13:
        return;
    L5:
        r6 = true;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(@NonNull DeepLinkListener r5) {
        int r0 = onResponseError + 15;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 5;
    L7:
        if (r1 == 5) goto L9;
        subscribeForDeepLink(r5, TimeUnit.SECONDS.toMillis(3));
        return;
    L9:
        subscribeForDeepLink(r5, TimeUnit.SECONDS.toMillis(3));
        int r6 = 45 / 0;     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L5:
        r1 = 'R';
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(@NonNull DeepLinkListener r3, long r4) {
        int r0 = onValidateInAppFailure + 37;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFInAppEventParameterName().onResponseErrorNative().values = r3;
        AFInAppEventParameterName().onResponseErrorNative().afRDLog = r4;
        int r5 = onResponseError + 93;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) != 0) goto L5;
        boolean r6 = false;
    L6:
        if (r6 != true) goto L12;
        return;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r6 = true;
        goto L6
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        int r0 = onResponseError + 35;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 3;
    L7:
        if (r1 == 'M') goto L10;
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("unregisterConversionListener", new String[1]);
    L9:
        this.AFInAppEventType = null;
        int r2 = onValidateInAppFailure + 51;
        onResponseError = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
        return;
    L10:
        AFInAppEventParameterName().getLevel().AFInAppEventParameterName("unregisterConversionListener", new String[0]);
        goto L9
    L5:
        r1 = 'M';
        goto L7
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context r8, String r9) {
        AFInAppEventType(r8);
        AFe1sSDK r0 = new AFe1sSDK(r8);
        if (r9 != null) goto L5;
    L22:
        AFLogger.afWarnLog("[register] Firebase Token is either empty or null and was not registered.");
        return;
    L5:
        if (r9.trim().isEmpty() == true) goto L22;
        AFLogger.afInfoLog("[register] Firebase Refreshed Token = ".concat(r9));
        AFb1qSDK r10 = r0.AFKeystoreWrapper();
        if (r10 != null) goto L10;
    L11:
        long r1 = System.currentTimeMillis();
        if (r10 != null) goto L14;
    L17:
        boolean r11 = true;
    L18:
        AFb1qSDK r3 = new AFb1qSDK(r9, r1, !r11);
        r0.valueOf.valueOf("afUninstallToken", r3.AFInAppEventParameterName);
        r0.valueOf.AFKeystoreWrapper("afUninstallToken_received_time", r3.valueOf);
        r0.valueOf.AFKeystoreWrapper("afUninstallToken_queued", r3.AFInAppEventType());
        if (r11 == false) goto L25;
        AFe1sSDK.values(r9);
        return;
    L25:
        return;
    L14:
        if ((r1 - r10.valueOf) > TimeUnit.SECONDS.toMillis(2)) goto L17;
        r11 = false;
        goto L18
    L10:
        if (r9.equals(r10.AFInAppEventParameterName) == false) goto L11;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(Context r13, String r14, String r15, String r16, String r17, String r18, Map<String, String> r19) {
        AFb1ySDK r1 = AFInAppEventParameterName().getLevel();
        String[] r2 = new String[6];
        r2[0] = r14;
        r2[1] = r15;
        r2[2] = r16;
        r2[3] = r17;
        r2[4] = r18;
        if (r19 != null) goto L5;
        String r3 = "";
    L6:
        r2[5] = r3;
        r1.AFInAppEventParameterName("validateAndTrackInAppPurchase", r2);
        if (isStopped() == true) goto L9;
        StringBuilder r4 = new StringBuilder("Validate in app called with parameters: ");
        r4.append(r16);
        r4.append(" ");
        r4.append(r17);
        r4.append(" ");
        r4.append(r18);
        AFLogger.afInfoLog(r4.toString());
    L9:
        if (r14 == null) goto L20;
        if (r17 == null) goto L20;
        if (r15 == null) goto L20;
        if (r18 == null) goto L20;
        if (r16 == null) goto L20;
        Context r5 = r13.getApplicationContext();
        String r6 = AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName;
        if ((r13 instanceof Activity) == false) goto L18;
        Intent r0 = ((Activity) r13).getIntent();
    L19:
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new AFa1hSDK(r5, r6, r14, r15, r16, r17, r18, r19, r0), "\u200bcom.appsflyer.internal.AFa1dSDK", "com.appsflyer.internal.AFa1dSDK#validateAndLogInAppPurchase"), "\u200bcom.appsflyer.internal.AFa1dSDK").start();
        return;
    L18:
        r0 = null;
    L20:
        AppsFlyerInAppPurchaseValidatorListener r7 = AFInAppEventParameterName;
        if (r7 == null) goto L25;
        r7.onValidateInAppFailure("Please provide purchase parameters");
        return;
    L25:
        return;
    L5:
        r3 = r19.toString();
        goto L6
    }

    public final AFb1fSDK valueOf(Context r3) {
        int r0 = onValidateInAppFailure + LocationRequest.PRIORITY_NO_POWER;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = false;
    L6:
        AFInAppEventType(r3);
        AFb1bSDK r4 = AFInAppEventParameterName();
        if (r1 == true) goto L9;
        r4.afErrorLog();
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L9:
        return r4.afErrorLog();
    L5:
        r1 = true;
        goto L6
    }

    @WorkerThread
    final Map<String, Object> valueOf(AFa1qSDK r29) {
        Context r12 = AFInAppEventParameterName().init().valueOf;
        String r13 = AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName;
        String r14 = r29.afRDLog;
        Map r3 = r29.values;
        if (r3 != null) goto L5;
        r3 = new HashMap();
    L5:
        String r4 = new JSONObject(r3).toString();
        String r15 = r29.afDebugLog;
        SharedPreferences r5 = AFInAppEventParameterName(r12);
        boolean r6 = r29.AFKeystoreWrapper();
        String r7 = r29.AFKeystoreWrapper;
        Map<String, Object> r2 = r29.AFInAppEventType;
        AFa1fSDK.AFInAppEventType(r12, r2);
        Boolean r20 = AFa1fSDK.AFInAppEventParameterName;
        if (r20 == null) goto L11;
        if (r20.booleanValue() == true) goto L11;
        values(r2).put("ad_ids_disabled", Boolean.TRUE);
    L11:
        long r8 = new Date().getTime();
        Object[] r9 = new Object[1];
        AFInAppEventParameterName(null, null, "\u0089\u0086\u0081\u0084\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", TextUtils.lastIndexOf("", '0', 0) + TJ.FLAG_FORCESSE3, r9);
        r2.put(((String) r9[0]).intern(), Long.toString(r8));
        String r10 = AFb1cSDK.AFInAppEventParameterName(r12, r8);
        if (r10 == null) goto L309;
        r2.put("cksm_v1", r10);
    L309:
    L278:
        th = move-exception;
        AFLogger.afErrorLog(th.getLocalizedMessage(), th, true);
    L280:
        return r2;
    L15:
        if (isStopped() == true) goto L22;
        StringBuilder r11 = new StringBuilder("******* sendTrackingWithEvent: ");     // Catch: Throwable -> L278
        if (r6 == false) goto L19;
        String r16 = "Launch";
    L20:
        r11.append(r16);     // Catch: Throwable -> L278
        String r17 = r11.toString();     // Catch: Throwable -> L278
    L21:
        AFLogger.afInfoLog(r17);     // Catch: Throwable -> L278
        AFInAppEventParameterName().onInstallConversionFailureNative().values();     // Catch: Throwable -> L278
        List r18 = Arrays.asList(r12.getPackageManager().getPackageInfo(r12.getPackageName(), 4096).requestedPermissions);     // Catch: Exception -> L36 Throwable -> L278
        if (r18.contains("android.permission.INTERNET") == true) goto L28;
        AFLogger.afWarnLog("Permission android.permission.INTERNET is missing in the AndroidManifest.xml");     // Catch: Exception -> L36 Throwable -> L278
    L28:
        if (r18.contains("android.permission.ACCESS_NETWORK_STATE") == true) goto L31;
        AFLogger.afWarnLog("Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");     // Catch: Exception -> L36 Throwable -> L278
    L31:
        if (Build.VERSION.SDK_INT > 32) goto L33;
    L39:
        Object[] r19 = new Object[1];     // Catch: Throwable -> L278
        AFInAppEventParameterName(null, null, "\u008a", 127 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), r19);     // Catch: Throwable -> L278
        r2.put("af_events_api", ((String) r19[0]).intern());     // Catch: Throwable -> L278
        Object[] r21 = new Object[1];     // Catch: Throwable -> L278
        AFInAppEventParameterName(null, null, "\u008e\u008d\u0081\u008c\u008b", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, r21);     // Catch: Throwable -> L278
        r2.put(((String) r21[0]).intern(), Build.BRAND);     // Catch: Throwable -> L278
        r2.put("device", Build.DEVICE);     // Catch: Throwable -> L278
        r2.put("product", Build.PRODUCT);     // Catch: Throwable -> L278
        int r22 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L278
        r2.put("sdk", Integer.toString(r22));     // Catch: Throwable -> L278
        r2.put("model", Build.MODEL);     // Catch: Throwable -> L278
        r2.put("deviceType", Build.TYPE);     // Catch: Throwable -> L278
        AFKeystoreWrapper(r12, r2);     // Catch: Throwable -> L278
        AppsFlyerProperties r23 = AppsFlyerProperties.getInstance();     // Catch: Throwable -> L278
        AFe1tSDK r24 = AFInAppEventParameterName().AFLogger$LogLevel();     // Catch: Throwable -> L278
        AFe1fSDK r25 = AFInAppEventParameterName().afRDLog();     // Catch: Throwable -> L278
        if (r6 == true) goto L42;
        AFe1tSDK r26 = r24;
        AFInAppEventParameterName(r12, r2, r14);     // Catch: Throwable -> L278
    L91:
        String r27 = AFKeystoreWrapper("KSAppsFlyerId");     // Catch: Throwable -> L278
        String r28 = AFKeystoreWrapper("KSAppsFlyerRICounter");     // Catch: Throwable -> L278
        if (r27 == null) goto L97;
        if (r28 == null) goto L97;
        if (Integer.parseInt(r28) <= 0) goto L97;
        r2.put("reinstallCounter", r28);     // Catch: Throwable -> L278
        r2.put("originalAppsflyerId", r27);     // Catch: Throwable -> L278
    L97:
        String r30 = AFKeystoreWrapper("additionalCustomData");     // Catch: Throwable -> L278
        if (r30 == null) goto L100;
        r2.put("customData", r30);     // Catch: Throwable -> L278
    L100:
        r2.putAll(this.onResponse.afDebugLog().AFKeystoreWrapper());     // Catch: Throwable -> L278
        String r31 = r23.getString("sdkExtension");     // Catch: Throwable -> L278
        if (r31 != null) goto L103;
    L105:
        String r32 = AFInAppEventParameterName().AFInAppEventParameterName().values();     // Catch: Throwable -> L278
        String r33 = values(valueOf(r12), r32);     // Catch: Throwable -> L278
        if (r33 != null) goto L108;
    L109:
        if (r33 != null) goto L112;
        if (r32 == null) goto L112;
    L111:
        r2.put("af_latestchannel", r32);     // Catch: Throwable -> L278
    L112:
        String r34 = afErrorLog(r12);     // Catch: Throwable -> L278
        if (r34 == null) goto L115;
        r2.put("af_installstore", r34.toLowerCase(Locale.getDefault()));     // Catch: Throwable -> L278
    L115:
        String r35 = AFLogger$LogLevel(r12);     // Catch: Throwable -> L278
        if (r35 == null) goto L118;
        r2.put("af_preinstall_name", r35.toLowerCase(Locale.getDefault()));     // Catch: Throwable -> L278
    L118:
        String r36 = getLevel(r12);     // Catch: Throwable -> L278
        if (r36 == null) goto L122;
        r2.put("af_currentstore", r36.toLowerCase(Locale.getDefault()));     // Catch: Throwable -> L278
    L122:
        if (r13 != null) goto L124;
    L127:
        String r37 = AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName;     // Catch: Throwable -> L278
        if (r37 != null) goto L130;
    L275:
        AFLogger.afInfoLog("AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ");     // Catch: Throwable -> L278
        AFLogger.afInfoLog("AppsFlyer will not track this event.");     // Catch: Throwable -> L278
        return null;
    L130:
        if (r37.length() <= 0) goto L275;
    L126:
        r2.put("appsflyerKey", r37);     // Catch: Throwable -> L278
        String r38 = valueOf();     // Catch: Throwable -> L278
        if (r38 == null) goto L135;
        r2.put("appUserId", r38);     // Catch: Throwable -> L278
    L135:
        String r39 = r23.getString("userEmails");     // Catch: Throwable -> L278
        if (r39 == null) goto L139;
        String r40 = "user_emails";
    L138:
        r2.put(r40, r39);     // Catch: Throwable -> L278
    L142:
        if (r14 == null) goto L145;
        r2.put("eventName", r14);     // Catch: Throwable -> L278
        r2.put("eventValue", r4);     // Catch: Throwable -> L278
    L145:
        if (afRDLog() == null) goto L147;
        r2.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, AFKeystoreWrapper(HiAnalyticsConstant.HaKey.BI_KEY_APPID));     // Catch: Throwable -> L278
    L147:
        String r41 = AFKeystoreWrapper("currencyCode");     // Catch: Throwable -> L278
        if (r41 != null) goto L150;
    L153:
        String r42 = AFKeystoreWrapper("IS_UPDATE");     // Catch: Throwable -> L278
        if (r42 == null) goto L156;
        r2.put("isUpdate", r42);     // Catch: Throwable -> L278
    L156:
        r2.put("af_preinstalled", Boolean.toString(isPreInstalledApp(r12)));     // Catch: Throwable -> L278
        if (r23.getBoolean("collectFacebookAttrId", true) == true) goto L289;
    L172:
        AFInAppEventParameterName(r12, r2);     // Catch: Throwable -> L278
        String r43 = AFb1xSDK.values(new WeakReference(r12));     // Catch: Exception -> L177 Throwable -> L278
        if (r43 == null) goto L307;
        r2.put("uid", r43);     // Catch: Exception -> L177 Throwable -> L278
    L307:
        r2.put("lang", Locale.getDefault().getDisplayLanguage());     // Catch: Exception -> L182 Throwable -> L278
    L301:
        r2.put("lang_code", Locale.getDefault().getLanguage());     // Catch: Exception -> L187 Throwable -> L278
    L283:
        r2.put("country", Locale.getDefault().getCountry());     // Catch: Exception -> L192 Throwable -> L278
    L195:
        valueOf(r2, r6);     // Catch: Throwable -> L278
        valueOf(r12, r2);     // Catch: Throwable -> L278
        SimpleDateFormat r44 = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);     // Catch: Throwable -> L278
        r2.put("installDate", AFInAppEventType(r44, r12.getPackageManager().getPackageInfo(r12.getPackageName(), 0).firstInstallTime));     // Catch: Exception -> L198 Throwable -> L278
    L281:
        PackageInfo r45 = r12.getPackageManager().getPackageInfo(r12.getPackageName(), 0);     // Catch: Throwable -> L222
        int r110 = r5.getInt("versionCode", 0);     // Catch: Throwable -> L222
        if (r45.versionCode <= r110) goto L204;
        valueOf(r12).AFInAppEventType("versionCode", r45.versionCode);     // Catch: Throwable -> L222
    L204:
        AFb1dSDK r111 = AFInAppEventParameterName().AFInAppEventParameterName();     // Catch: Throwable -> L222
        r2.put("app_version_code", Integer.toString(r45.versionCode));     // Catch: Throwable -> L222
        Context r112 = r111.AFKeystoreWrapper.valueOf;     // Catch: Throwable -> L222
        r2.put("app_version_name", AFa1cSDK.values(r112, r112.getPackageName()));     // Catch: Throwable -> L222
        r2.put("targetSDKver", Integer.valueOf(r111.AFKeystoreWrapper.valueOf.getApplicationInfo().targetSdkVersion));     // Catch: Throwable -> L222
        long r113 = r45.firstInstallTime;     // Catch: Throwable -> L222
        AFe1tSDK r114 = r26;
        long r46 = r45.lastUpdateTime;     // Catch: Throwable -> L220
        AFe1tSDK r115 = r114;
        AppsFlyerProperties r210 = r23;
        Locale r47 = Locale.US;     // Catch: Throwable -> L216
        SimpleDateFormat r116 = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", r47);     // Catch: Throwable -> L216
        String r211 = r14;
        r2.put("date1", r116.format(new Date(r113)));     // Catch: Throwable -> L214
        r2.put("date2", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", r47).format(new Date(r46)));     // Catch: Throwable -> L214
        String r48 = AFInAppEventParameterName(r44, r12);     // Catch: Throwable -> L214
        Object[] r117 = new Object[1];     // Catch: Throwable -> L214
        AFInAppEventParameterName(null, null, "\u0087\u0084\u0081\u0093\u0092\u0091\u008d\u0090\u0081\u008f\u0084\u0088\u008c\u0085\u0082", ((Process.getThreadPriority(0) + 20) >> 6) + 127, r117);     // Catch: Throwable -> L214
        r2.put(((String) r117[0]).intern(), r48);     // Catch: Throwable -> L214
    L227:
        this.onAppOpenAttributionNative = AFe1sSDK.valueOf(r12);     // Catch: Throwable -> L278
        StringBuilder r49 = new StringBuilder("didConfigureTokenRefreshService=");     // Catch: Throwable -> L278
        r49.append(this.onAppOpenAttributionNative);     // Catch: Throwable -> L278
        AFLogger.afDebugLog(r49.toString());     // Catch: Throwable -> L278
        if (this.onAppOpenAttributionNative == true) goto L230;
        r2.put("tokenRefreshConfigured", Boolean.FALSE);     // Catch: Throwable -> L278
    L230:
        if (r6 == true) goto L232;
    L238:
        if (r6 == true) goto L245;
        r2.putAll(AFInAppEventParameterName().AFVersionDeclaration().valueOf());     // Catch: Exception -> L241 Throwable -> L278
    L241:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("error while getting sensors data", e);     // Catch: Throwable -> L278
        StringBuilder r50 = new StringBuilder("Unexpected exception from AFSensorManager: ");     // Catch: Throwable -> L278
        r50.append(e.getMessage());     // Catch: Throwable -> L278
        AFLogger.afRDLog(r50.toString());     // Catch: Throwable -> L278
    L245:
        if (AFKeystoreWrapper("advertiserId") != null) goto L251;
        AFa1fSDK.AFInAppEventType(r12, r2);     // Catch: Throwable -> L278
        if (AFKeystoreWrapper("advertiserId") == null) goto L249;
        boolean r51 = true;
    L250:
        r2.put("GAID_retry", String.valueOf(r51));     // Catch: Throwable -> L278
        goto L251
    L249:
        r51 = false;
    L251:
        AFc1uSDK.AFa1ySDK r52 = AFa1fSDK.AFKeystoreWrapper(r12.getContentResolver());     // Catch: Throwable -> L278
        if (r52 == null) goto L254;
        r2.put("amazon_aid", r52.values);     // Catch: Throwable -> L278
        r2.put("amazon_aid_limit", String.valueOf(r52.AFKeystoreWrapper));     // Catch: Throwable -> L278
    L254:
        r2.put("registeredUninstall", Boolean.valueOf(AFe1sSDK.AFInAppEventType(r5)));     // Catch: Throwable -> L278
        int r53 = AFKeystoreWrapper(r5, r6);     // Catch: Throwable -> L278
        r2.put("counter", Integer.toString(r53));     // Catch: Throwable -> L278
        if (r211 == null) goto L257;
        boolean r54 = true;
    L258:
        r2.put("iaecounter", Integer.toString(valueOf(r5, r54)));     // Catch: Throwable -> L278
        if (r6 == false) goto L264;
        if (r53 != 1) goto L264;
        r210.AFInAppEventType = true;     // Catch: Throwable -> L278
    L264:
        if (valueOf(r5) == true) goto L266;
        boolean r55 = true;
    L267:
        r2.put("isFirstCall", Boolean.toString(r55));     // Catch: Throwable -> L278
        values(r12, r6, r2, r53);     // Catch: Throwable -> L278
        new AFb1wSDK();     // Catch: Throwable -> L278
        r2.put("af_v", AFb1wSDK.AFInAppEventParameterName(r2));     // Catch: Throwable -> L278
        new AFb1wSDK();     // Catch: Throwable -> L278
        r2.put("af_v2", AFb1wSDK.AFInAppEventType(r2));     // Catch: Throwable -> L278
        r2.put("ivc", Boolean.valueOf(afWarnLog(r12)));     // Catch: Throwable -> L278
        if (r5.contains("is_stop_tracking_used") == false) goto L270;
        r2.put("istu", String.valueOf(r5.getBoolean("is_stop_tracking_used", false)));     // Catch: Throwable -> L278
    L270:
        HashMap r56 = new HashMap();     // Catch: Throwable -> L278
        r56.put("mcc", Integer.valueOf(r12.getResources().getConfiguration().mcc));     // Catch: Throwable -> L278
        r56.put("mnc", Integer.valueOf(r12.getResources().getConfiguration().mnc));     // Catch: Throwable -> L278
        r2.put("cell", r56);     // Catch: Throwable -> L278
        r2.put("sig", r115.valueOf());     // Catch: Throwable -> L278
        r2.put("last_boot_time", Long.valueOf(r115.values()));     // Catch: Throwable -> L278
        r2.put("disk", r115.AFKeystoreWrapper());     // Catch: Throwable -> L278
        AFa1fSDK r57 = this.afErrorLog;     // Catch: Throwable -> L278
        if (r57 == null) goto L280;
        String[] r58 = r57.values;     // Catch: Throwable -> L278
        if (r58 == null) goto L280;
        r2.put("sharing_filter", r58);     // Catch: Throwable -> L278
        goto L280
    L266:
        r55 = false;
        goto L267
    L257:
        r54 = false;
        goto L258
    L232:
        if (this.AFVersionDeclaration != null) goto L234;
    L237:
        this.AFVersionDeclaration = null;     // Catch: Throwable -> L278
        r2.put("open_referrer", r7);     // Catch: Throwable -> L278
        goto L238
    L234:
        if (r2.get("af_deeplink") == null) goto L236;
        AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");     // Catch: Throwable -> L278
        goto L237
    L236:
        JSONObject r59 = new JSONObject(this.AFVersionDeclaration);     // Catch: Throwable -> L278
        r59.put("isPush", "true");     // Catch: Throwable -> L278
        r2.put("af_deeplink", r59.toString());     // Catch: Throwable -> L278
    L214:
        th = th;
    L226:
        AFLogger.afErrorLog("Exception while collecting app version data ", th, true);     // Catch: Throwable -> L278
    L216:
        th = th;
    L224:
        r211 = r14;
    L218:
        th = th;
        r210 = r23;
    L220:
        th = th;
        r210 = r23;
        r115 = r114;
    L222:
        th = th;
        r210 = r23;
        r115 = r26;
        goto L224
    L198:
        e = move-exception;
        AFLogger.afErrorLog("Exception while collecting install date. ", e);     // Catch: Throwable -> L278
        goto L281
    L192:
        e = move-exception;
        AFLogger.afErrorLog("Exception while collecting country name. ", e);     // Catch: Throwable -> L278
        goto L195
    L187:
        e = move-exception;
        AFLogger.afErrorLog("Exception while collecting display language code. ", e);     // Catch: Throwable -> L278
        goto L283
    L182:
        e = move-exception;
        AFLogger.afErrorLog("Exception while collecting display language name. ", e);     // Catch: Throwable -> L278
    L177:
        e = move-exception;
        StringBuilder r60 = new StringBuilder("ERROR: could not get uid ");     // Catch: Throwable -> L278
        r60.append(e.getMessage());     // Catch: Throwable -> L278
        AFLogger.afErrorLog(r60.toString(), e);     // Catch: Throwable -> L278
        goto L307
    L289:
        r12.getPackageManager().getApplicationInfo("com.facebook.katana", 0);     // Catch: PackageManager.NameNotFoundException -> L161 Throwable -> L163
        String r61 = getAttributionId(r12);     // Catch: PackageManager.NameNotFoundException -> L161 Throwable -> L163
    L170:
        if (r61 == null) goto L172;
        r2.put("fb", r61);     // Catch: Throwable -> L278
        goto L172
    L161:
        e = move-exception;
        PackageManager.NameNotFoundException r62 = e;
    L169:
        AFLogger.afErrorLogForExcManagerOnly("com.facebook.katana not found", r62, true);     // Catch: Throwable -> L278
        AFLogger.afWarnLog("Exception while collecting facebook's attribution ID. ");     // Catch: Throwable -> L278
    L166:
        r61 = null;
    L163:
        th = move-exception;
        AFLogger.afErrorLog("Exception while collecting facebook's attribution ID. ", th);     // Catch: Throwable -> L278
    L167:
        e = move-exception;
        r62 = e;
        goto L169
    L150:
        if (r41.length() == 3) goto L152;
        StringBuilder r63 = new StringBuilder("WARNING: currency code should be 3 characters!!! '");     // Catch: Throwable -> L278
        r63.append(r41);     // Catch: Throwable -> L278
        r63.append("' is not a legal value.");     // Catch: Throwable -> L278
        AFLogger.afWarnLog(r63.toString());     // Catch: Throwable -> L278
    L152:
        r2.put("currency", r41);     // Catch: Throwable -> L278
        goto L153
    L139:
        String r64 = AFKeystoreWrapper("userEmail");     // Catch: Throwable -> L278
        if (r64 == null) goto L142;
        r40 = "sha1_el";
        r39 = AFb1wSDK.AFInAppEventType(r64);     // Catch: Throwable -> L278
        goto L138
    L124:
        if (r13.length() <= 0) goto L127;
        r37 = r13;
        goto L126
    L108:
        if (r33.equals(r32) == false) goto L111;
    L103:
        if (r31.length() <= 0) goto L105;
        r2.put("sdkExtension", r31);     // Catch: Throwable -> L278
        goto L105
    L42:
        if (afRDLog(r12) == true) goto L44;
    L58:
        r2.put("timepassedsincelastlaunch", Long.toString(afErrorLogForExcManagerOnly(r12)));     // Catch: Throwable -> L278
        AFInAppEventParameterName(r2);     // Catch: Throwable -> L278
        AFKeystoreWrapper(r2, r25);     // Catch: Throwable -> L278
        String r65 = this.onAttributionFailureNative;     // Catch: Throwable -> L278
        if (r65 == null) goto L63;
        r2.put("phone", r65);     // Catch: Throwable -> L278
    L63:
        if (TextUtils.isEmpty(r15) == true) goto L65;
        r2.put("referrer", r15);     // Catch: Throwable -> L278
    L65:
        String r118 = r5.getString("extraReferrers", null);     // Catch: Throwable -> L278
        if (r118 == null) goto L68;
        r2.put("extraReferrers", r118);     // Catch: Throwable -> L278
    L68:
        String r66 = r23.getReferrer(r12);     // Catch: Throwable -> L278
        if (TextUtils.isEmpty(r66) == false) goto L71;
    L73:
        long r119 = r25.afWarnLog;     // Catch: Throwable -> L278
        r26 = r24;
        if (r119 == 0) goto L76;
        r2.put("prev_session_dur", Long.valueOf(r119));     // Catch: Throwable -> L278
    L76:
        Application r120 = AFb1lSDK.valueOf;     // Catch: Throwable -> L278
        if (r120 != null) goto L80;
        long r67 = -1;
    L81:
        r2.put("exception_number", Long.valueOf(r67));     // Catch: Throwable -> L278
        AFb1kSDK r68 = this.onResponseNative;     // Catch: Throwable -> L278
        if (r68 == null) goto L91;
        if (r68.AFInAppEventType.isEmpty() == true) goto L88;
        r2.put("partner_data", r68.AFInAppEventType);     // Catch: Throwable -> L278
    L88:
        if (r68.AFInAppEventParameterName.isEmpty() == true) goto L91;
        values(r2).put("partner_data", r68.AFInAppEventParameterName);     // Catch: Throwable -> L278
        r68.AFInAppEventParameterName = new HashMap();     // Catch: Throwable -> L278
        goto L91
    L80:
        r67 = AFInAppEventParameterName(r120).getLong("exception_number", 0);     // Catch: Throwable -> L278
        goto L81
    L71:
        if (r2.get("referrer") != null) goto L73;
        r2.put("referrer", r66);     // Catch: Throwable -> L278
        goto L73
    L44:
        if (r23.isOtherSdkStringDisabled() == true) goto L46;
        r2.put("batteryLevel", String.valueOf(AFInAppEventParameterName().onConversionDataSuccess().values(r12).AFInAppEventParameterName));     // Catch: Throwable -> L278
    L46:
        afDebugLog(r12);     // Catch: Throwable -> L278
        if (r22 < 23) goto L50;
        Object r69 = j0.a(r12, UiModeManager.class);     // Catch: Throwable -> L278
    L49:
        UiModeManager r70 = (UiModeManager) r69;     // Catch: Throwable -> L278
        if (r70 == null) goto L56;
        if (r70.getCurrentModeType() != 4) goto L56;
        r2.put("tv", Boolean.TRUE);     // Catch: Throwable -> L278
    L56:
        if (AFe1lSDK.AFInAppEventType(r12) == false) goto L58;
        r2.put("inst_app", Boolean.TRUE);     // Catch: Throwable -> L278
        goto L58
    L50:
        r69 = r12.getSystemService("uimode");     // Catch: Throwable -> L278
        goto L49
    L33:
        if (r18.contains("com.google.android.gms.permission.AD_ID") == true) goto L39;
        AFLogger.afWarnLog("Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");     // Catch: Exception -> L36 Throwable -> L278
    L36:
        e = move-exception;
        AFLogger.afErrorLog("Exception while validation permissions. ", e);     // Catch: Throwable -> L278
        goto L39
    L19:
        r16 = r14;
        goto L20
    L22:
        r17 = "Reporting has been stopped";
        goto L21
    }

    public final void valueOf(Context r5, Intent r6) {
        int r0 = onResponseError + 21;
        onValidateInAppFailure = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        char r3 = 'X';
        if (r6.getStringExtra("appsflyer_preinstall") == null) goto L5;
        char r2 = '\'';
    L6:
        if (r2 != '\'') goto L9;
        AFInAppEventType(r6.getStringExtra("appsflyer_preinstall"));
    L9:
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String r7 = r6.getStringExtra("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(r7)));
        if (r7 != null) goto L13;
        r3 = 'J';
    L13:
        if (r3 == 'J') goto L31;
        valueOf(r5).valueOf("referrer", r7);
        AppsFlyerProperties r4 = AppsFlyerProperties.getInstance();
        r4.set("AF_REFERRER", r7);
        r4.AFInAppEventParameterName = r7;
        if (AppsFlyerProperties.getInstance().AFInAppEventType() == false) goto L17;
        char r8 = '[';
    L18:
        if (r8 != '[') goto L35;
        int r9 = onResponseError + 115;
        onValidateInAppFailure = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) != 0) goto L23;
        boolean r10 = false;
    L24:
        AFLogger.afInfoLog("onReceive: isLaunchCalled");
        if (r10 == false) goto L27;
        values(r5, AFe1mSDK.AFInAppEventParameterName);
        values(r5, r7);
        return;
    L27:
        values(r5, AFe1mSDK.AFInAppEventParameterName);
        values(r5, r7);
        throw null;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    L23:
        r10 = true;
        goto L24
    L35:
        return;
    L17:
        r8 = '_';
        goto L18
    L31:
        return;
    L5:
        r2 = 'X';
        goto L6
    }

    public final void valueOf(Context r7, Map<String, ? super String> r8) {
        int r0 = onValidateInAppFailure + 17;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r2 = false;
        boolean r3 = values("disableCollectNetworkData", false);
        AFa1iSDK.AFa1ySDK r9 = AFInAppEventParameterName().onAttributionFailureNative().AFInAppEventParameterName(r7);
        r8.put("network", r9.AFKeystoreWrapper);
        if (r3 == true) goto L17;
        String r4 = r9.AFInAppEventParameterName;
        if (r4 == null) goto L17;
        int r5 = onResponseError + 97;
        onValidateInAppFailure = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) != 0) goto L9;
        boolean r6 = false;
    L10:
        r8.put("operator", r4);
        if (r6 == true) goto L17;
        int r10 = 10 / 0;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L9:
        r6 = true;
    L17:
        if (r3 == true) goto L19;
        boolean r11 = false;
    L20:
        if (r11 == true) goto L42;
        int r12 = onResponseError + 47;
        onValidateInAppFailure = r12 % TJ.FLAG_FORCESSE3;
        if ((r12 % 2) != 0) goto L32;
        int r13 = 49 / 0;     // Catch: Throwable -> L29
        if (r9.AFInAppEventType == null) goto L27;
        r2 = true;
    L27:
        if (r2 == false) goto L43;
    L36:
        r8.put("carrier", r9.AFInAppEventType);
        int r14 = onResponseError + 23;
        onValidateInAppFailure = r14 % TJ.FLAG_FORCESSE3;
        int r15 = r14 % 2;
        return;
    L43:
        return;
    L29:
        th = move-exception;
        throw th;
    L32:
        if (r9.AFInAppEventType != null) goto L35;
        r2 = true;
    L35:
        if (r2 != true) goto L36;
        return;
    L42:
        return;
    L19:
        r11 = true;
        goto L20
    }

    final void valueOf(WeakReference<Context> r14) {
        if (r14.get() != null) goto L5;
        return;
    L5:
        AFLogger.afInfoLog("app went to background");
        SharedPreferences r0 = AFInAppEventParameterName(r14.get());
        AppsFlyerProperties.getInstance().saveProperties(r0);
        long r1 = AFInAppEventParameterName().afRDLog().afWarnLog;
        HashMap r3 = new HashMap();
        String r4 = AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName;
        if (r4 != null) goto L14;
        int r15 = onResponseError + 13;
        onValidateInAppFailure = r15 % TJ.FLAG_FORCESSE3;
        int r16 = r15 % 2;
        AFLogger.afWarnLog("[callStats] AppsFlyer's SDK cannot send any event without providing DevKey.");
        if (r16 == 0) goto L42;
        return;
    L42:
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L14:
        String r6 = AFKeystoreWrapper("KSAppsFlyerId");
        if (AppsFlyerProperties.getInstance().getBoolean("deviceTrackingDisabled", false) == false) goto L17;
        r3.put("deviceTrackingDisabled", "true");
    L17:
        AFc1uSDK.AFa1ySDK r7 = AFa1fSDK.AFKeystoreWrapper(r14.get().getContentResolver());
        if (r7 == null) goto L20;
        boolean r10 = true;
    L21:
        if (r10 != true) goto L24;
        r3.put("amazon_aid", r7.values);
        r3.put("amazon_aid_limit", String.valueOf(r7.AFKeystoreWrapper));
    L24:
        String r8 = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (r8 == null) goto L27;
        char r12 = 'H';
    L28:
        if (r12 == '^') goto L30;
        r3.put("advertiserId", r8);
        int r9 = onValidateInAppFailure + 65;
        onResponseError = r9 % TJ.FLAG_FORCESSE3;
        int r11 = r9 % 2;
    L30:
        r3.put(HiAnalyticsConstant.BI_KEY_APP_ID, r14.get().getPackageName());
        r3.put("devkey", r4);
        r3.put("uid", AFb1xSDK.values(r14));
        r3.put("time_in_app", String.valueOf(r1));
        r3.put("statType", "user_closed_app");
        r3.put("platform", "Android");
        r3.put("launch_counter", Integer.toString(AFKeystoreWrapper(r0, false)));
        r3.put("channel", AFInAppEventParameterName().AFInAppEventParameterName().values());
        if (r6 == null) goto L33;
        boolean r17 = true;
    L34:
        if (r17 == true) goto L36;
        r6 = "";
    L36:
        r3.put("originalAppsflyerId", r6);
        if (this.onInstallConversionFailureNative == false) goto L40;
        AFf1vSDK r18 = new AFf1vSDK();
        r18.AFLogger = isStopped();
        AFd1gSDK r2 = new AFd1gSDK((AFf1vSDK) r18.AFKeystoreWrapper(AFInAppEventParameterName().AFInAppEventParameterName().values.AFKeystoreWrapper("appsFlyerCount", 0)).AFInAppEventType(r3).AFInAppEventParameterName(String.format(AFLogger, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFInAppEventType().getHostName()})), AFInAppEventParameterName());
        AFd1xSDK r19 = AFInAppEventParameterName().afWarnLog();
        r19.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r19, r2));
        return;
    L40:
        AFLogger.afDebugLog("Stats call is disabled, ignore ...");
        return;
    L33:
        r17 = false;
        goto L34
    L27:
        r12 = '^';
        goto L28
    L20:
        r10 = false;
        goto L21
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean r3) {
        int r0 = onValidateInAppFailure + 87;
        onResponseError = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFLogger.afInfoLog("initAfterCustomerUserID: ".concat(String.valueOf(r3)), true);
        AFInAppEventParameterName("waitForCustomerId", r3);
        int r4 = onResponseError + 115;
        onValidateInAppFailure = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L5;
        char r5 = 31;
    L6:
        if (r5 != 'a') goto L13;
        return;
    L13:
        int r6 = 42 / 0;     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L5:
        r5 = 'a';
        goto L6
    }
}
