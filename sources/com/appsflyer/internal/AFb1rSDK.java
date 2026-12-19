package com.appsflyer.internal;

import android.net.Uri;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1rSDK extends AFe1iSDK {

    @VisibleForTesting
    private static String AFLogger$LogLevel = "https://%sdlsdk.%s/v1.0/android/";
    private final CountDownLatch AFVersionDeclaration;
    private final ExecutorService AppsFlyer2dXConversionCallback;
    private final List<AFf1pSDK> afErrorLogForExcManagerOnly;
    private final AFb1dSDK afWarnLog;
    private final AFe1fSDK getLevel;
    private final AFf1kSDK init;
    private final AFe1pSDK onAppOpenAttributionNative;
    private int onConversionDataSuccess;
    private int onDeepLinkingNative;
    private final AFb1ySDK onInstallConversionDataLoadedNative;
    private final AFb1sSDK onInstallConversionFailureNative;
    private int onResponseErrorNative;
    private boolean onResponseNative;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFb1rSDK$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] AFInAppEventType = null;

        static {
            int[] r0 = new int[AFf1pSDK.AFa1vSDK.values().length];
            AFInAppEventType = r0;
            r0[AFf1pSDK.AFa1vSDK.AFInAppEventParameterName.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            AFInAppEventType[AFf1pSDK.AFa1vSDK.valueOf.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static {
    }

    public AFb1rSDK(AFb1bSDK r7) {
        super(null, AFLogger$LogLevel, Boolean.FALSE, Boolean.TRUE, null);
        this.afErrorLogForExcManagerOnly = new ArrayList();
        this.AFVersionDeclaration = new CountDownLatch(1);
        this.getLevel = r7.afRDLog();
        this.afWarnLog = r7.AFInAppEventParameterName();
        this.onAppOpenAttributionNative = r7.onInstallConversionDataLoadedNative();
        this.init = r7.afErrorLogForExcManagerOnly();
        this.AppsFlyer2dXConversionCallback = r7.AFKeystoreWrapper();
        this.onInstallConversionDataLoadedNative = r7.getLevel();
        this.onInstallConversionFailureNative = r7.onResponseErrorNative();
    }

    static /* synthetic */ void AFInAppEventParameterName(final AFb1rSDK r7) {
        ArrayList r0 = new ArrayList();
        AFf1pSDK[] r1 = r7.init.AFInAppEventParameterName();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L10;
        AFf1pSDK r4 = r1[r3];
        if (r4 == null) goto L9;
        if (r4.AFLogger == AFf1pSDK.AFa1vSDK.AFKeystoreWrapper) goto L9;
        r0.add(r4);
    L9:
        r3 = r3 + 1;
        goto L3
    L10:
        r7.onDeepLinkingNative = r0.size();
        Iterator r5 = r0.iterator();
    L12:
        if (r5.hasNext() == false) goto L20;
        final AFf1pSDK r6 = (AFf1pSDK) r5.next();
        int r8 = AnonymousClass2.AFInAppEventType[r6.AFLogger.ordinal()];
        if (r8 != 1) goto L16;
        StringBuilder r9 = new StringBuilder("[DDL] ");
        r9.append(r6.AFInAppEventParameterName.get("source"));
        r9.append(" referrer collected earlier");
        AFLogger.afDebugLog(r9.toString());
        r7.values(r6);
        goto L12
    L16:
        if (r8 != 2) goto L12;
        r6.addObserver(new AnonymousClass1(r7, r6));
        goto L12
    }

    private static Map<String, String> AFInAppEventType(AFf1pSDK r3) {
        if (r3.AFLogger != AFf1pSDK.AFa1vSDK.AFInAppEventParameterName) goto L8;
        HashMap r0 = new HashMap();
        String r1 = (String) r3.AFInAppEventParameterName.get("referrer");
        if (r1 == null) goto L10;
        r0.put("source", (String) r3.AFInAppEventParameterName.get("source"));
        r0.put("value", r1);
        return r0;
    L10:
        return null;
    L8:
        return null;
    }

    static /* synthetic */ void AFKeystoreWrapper(AFb1rSDK r0) {
        r0.getLevel();
    }

    private boolean afWarnLog() {
        List r0 = (List) this.AFInAppEventType.get("referrers");
        if (r0 == null) goto L5;
        int r1 = r0.size();
    L7:
        if (r1 < this.onDeepLinkingNative) goto L9;
    L12:
        return false;
    L9:
        if (this.AFInAppEventType.containsKey("referrers") == true) goto L12;
        return true;
    L5:
        r1 = 0;
        goto L7
    }

    private void getLevel() {
        boolean r1 = true;
        this.onConversionDataSuccess++;
        StringBuilder r0 = new StringBuilder("[DDL] Preparing request ");
        r0.append(this.onConversionDataSuccess);
        AFLogger.afDebugLog(r0.toString());
        if (this.onConversionDataSuccess != 1) goto L18;
        AFa1dSDK r2 = AFa1dSDK.AFInAppEventType();
        Map<String, Object> r3 = this.AFInAppEventType;
        if (this.afWarnLog.values.AFKeystoreWrapper("appsFlyerCount", 0) == 0) goto L8;
        r1 = false;
    L8:
        r3.put("is_first", Boolean.valueOf(r1));
        Map<String, Object> r4 = this.AFInAppEventType;
        StringBuilder r5 = new StringBuilder();
        r5.append(Locale.getDefault().getLanguage());
        r5.append("-");
        r5.append(Locale.getDefault().getCountry());
        r4.put("lang", r5.toString());
        this.AFInAppEventType.put("os", Build.VERSION.RELEASE);
        this.AFInAppEventType.put("type", Build.MODEL);
        this.AFInAppEventType.put("request_id", AFb1xSDK.values(new WeakReference(this.afWarnLog.AFKeystoreWrapper.valueOf)));
        AFa1fSDK r6 = r2.afErrorLog;
        if (r6 == null) goto L13;
        String[] r7 = r6.values;
        if (r7 == null) goto L13;
        this.AFInAppEventType.put("sharing_filter", r7);
    L13:
        Map<String, Object> r8 = values(AFa1fSDK.AFInAppEventType(this.afWarnLog.AFKeystoreWrapper.valueOf, new HashMap()));
        Map<String, Object> r9 = values(AFa1fSDK.valueOf(this.afWarnLog.AFKeystoreWrapper.valueOf));
        if (r8 == null) goto L16;
        this.AFInAppEventType.put("gaid", r8);
    L16:
        if (r9 == null) goto L18;
        this.AFInAppEventType.put("oaid", r9);
    L18:
        Map<String, Object> r10 = this.AFInAppEventType;
        SimpleDateFormat r11 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        long r12 = System.currentTimeMillis();
        r11.setTimeZone(TimeZone.getTimeZone("UTC"));
        r10.put("timestamp", r11.format(new Date(r12)));
        this.AFInAppEventType.put("request_count", Integer.valueOf(this.onConversionDataSuccess));
        ArrayList r13 = new ArrayList();
        Iterator<AFf1pSDK> r14 = this.afErrorLogForExcManagerOnly.iterator();
    L20:
        if (r14.hasNext() == false) goto L25;
        Map<String, String> r15 = AFInAppEventType(r14.next());
        if (r15 == null) goto L20;
        r13.add(r15);
        goto L20
    L25:
        if (r13.isEmpty() == true) goto L27;
        this.AFInAppEventType.put("referrers", r13);
    L27:
        AFInAppEventParameterName(onAppOpenAttributionNative());
    }

    @VisibleForTesting
    private String onAppOpenAttributionNative() {
        String r0 = this.onAppOpenAttributionNative.AFInAppEventParameterName;
        String r1 = this.afWarnLog.AFKeystoreWrapper.valueOf.getPackageName();
        String r2 = this.afWarnLog.values();
        if (r2 != null) goto L5;
    L7:
        String r3 = "";
    L8:
        Uri.Builder r4 = Uri.parse(String.format(AFLogger$LogLevel, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()})).buildUpon();
        StringBuilder r5 = new StringBuilder();
        r5.append(r1);
        r5.append(r3);
        Uri.Builder r6 = r4.appendPath(r5.toString());
        StringBuilder r7 = new StringBuilder();
        r7.append(this.AFInAppEventType.get("timestamp"));
        r7.append(r0);
        return r6.appendQueryParameter("af_sig", AFb1wSDK.AFInAppEventType(r7.toString(), r0)).appendQueryParameter(HianalyticsBaseData.SDK_VERSION, AFa1dSDK.AFKeystoreWrapper).build().toString();
    L5:
        if (r2.trim().isEmpty() == true) goto L7;
        r3 = "-".concat(r2);
        goto L8
    }

    static /* synthetic */ DeepLinkResult valueOf(AFb1rSDK r13) throws IOException, JSONException, InterruptedException {
    L2:
        AFe1fSDK r0 = r13.getLevel;
        int r1 = r13.onConversionDataSuccess;
        if (r1 <= 0) goto L12;
        if (r1 > 2) goto L12;
        int r2 = r1 - 1;
        r0.afDebugLog[r2] = System.currentTimeMillis();
        if (r2 != 0) goto L13;
        long r7 = r0.afErrorLog;
        if (r7 == 0) goto L11;
        r0.AFKeystoreWrapper.put("from_fg", Long.valueOf(r0.afDebugLog[r2] - r7));
        r0.valueOf.valueOf("ddl", new JSONObject(r0.AFKeystoreWrapper).toString());
        goto L13
    L11:
        AFLogger.afInfoLog("Metrics: fg ts is missing");
    L13:
        HttpURLConnection r3 = new AFa1rSDK(r13, r13.onInstallConversionDataLoadedNative).valueOf(r13.onAppOpenAttributionNative.AFInAppEventParameterName);
        AFe1fSDK r4 = r13.getLevel;
        int r8 = r13.onConversionDataSuccess;
        if (r8 <= 0) goto L21;
        if (r8 > 2) goto L21;
        int r9 = r8 - 1;
        r4.afRDLog[r9] = System.currentTimeMillis();
        long r10 = r4.afDebugLog[r9];
        if (r10 == 0) goto L20;
        long[] r5 = r4.afInfoLog;
        r5[r9] = r4.afRDLog[r9] - r10;
        r4.AFKeystoreWrapper.put("net", r5);
        r4.valueOf.valueOf("ddl", new JSONObject(r4.AFKeystoreWrapper).toString());
    L23:
        if (r3.getResponseCode() != 200) goto L48;
        JSONObject r6 = new JSONObject(AFa1dSDK.AFInAppEventType(r3));
        r13.onResponseNative = r6.optBoolean("is_second_ping", true);
        if (r6.optBoolean("found") == true) goto L27;
        DeepLink r11 = null;
    L28:
        if (r11 != null) goto L30;
        if (r13.onConversionDataSuccess > 1) goto L47;
        if (r13.afWarnLog() == false) goto L47;
        if (r13.onResponseNative == false) goto L47;
        AFLogger.afDebugLog("[DDL] Waiting for referrers...");
        r13.AFVersionDeclaration.await();
        AFe1fSDK r12 = r13.getLevel;
        long r14 = System.currentTimeMillis();
        long r15 = r12.afRDLog[0];
        if (r15 == 0) goto L40;
        r12.AFKeystoreWrapper.put("rfr_wait", Long.valueOf(r14 - r15));
        r12.valueOf.valueOf("ddl", new JSONObject(r12.AFKeystoreWrapper).toString());
    L42:
        if (r13.onResponseErrorNative == r13.onDeepLinkingNative) goto L44;
        r13.getLevel();
        goto L2
    L44:
        return new DeepLinkResult(null, null);
    L40:
        AFLogger.afInfoLog("Metrics: ddlEnd[0] ts is missing");
    L47:
        return new DeepLinkResult(null, null);
    L30:
        return new DeepLinkResult(r11, null);
    L27:
        r11 = DeepLink.values(r6.optJSONObject("click_event"));
        r11.AFInAppEventParameterName.put("is_deferred", true);
        goto L28
    L48:
        StringBuilder r16 = new StringBuilder("[DDL] Error occurred. Server response code = ");
        r16.append(r3.getResponseCode());
        AFLogger.afDebugLog(r16.toString());
        return new DeepLinkResult(null, DeepLinkResult.Error.HTTP_STATUS_CODE);
    L20:
        StringBuilder r17 = new StringBuilder("Metrics: ddlStart[");
        r17.append(r9);
        r17.append("] ts is missing");
        AFLogger.afInfoLog(r17.toString());
    L21:
        AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - end", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(r8))));
    L12:
        AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - start", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(r1))));
        goto L13
    }

    static /* synthetic */ void valueOf(AFb1rSDK r0, AFf1pSDK r1) {
        r0.values(r1);
    }

    private static boolean valueOf(AFf1pSDK r6) {
        Long r7 = (Long) r6.AFInAppEventParameterName.get("click_ts");
        if (r7 != null) goto L6;
        return false;
    L6:
        if ((System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(r7.longValue())) >= TimeUnit.DAYS.toMillis(1)) goto L9;
        return true;
    L9:
        return false;
    }

    @Nullable
    private Map<String, Object> values(final AFc1uSDK.AFa1ySDK r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L11:
        if (r0 == true) goto L13;
        return null;
    L13:
        return new AnonymousClass5(this, r3);
    L5:
        if (r3.values == null) goto L11;
        Boolean r1 = r3.AFKeystoreWrapper;
        if (r1 != null) goto L9;
    L10:
        r0 = true;
        goto L11
    L9:
        if (r1.booleanValue() == true) goto L11;
        goto L10
    }

    private void values(AFf1pSDK r3) {
        if (valueOf(r3) == false) goto L6;
        this.afErrorLogForExcManagerOnly.add(r3);
        this.AFVersionDeclaration.countDown();
        StringBuilder r0 = new StringBuilder("[DDL] Added non-organic ");
        r0.append(r3.getClass().getSimpleName());
        AFLogger.afDebugLog(r0.toString());
        return;
    L6:
        int r4 = this.onResponseErrorNative + 1;
        this.onResponseErrorNative = r4;
        if (r4 != this.onDeepLinkingNative) goto L10;
        this.AFVersionDeclaration.countDown();
        return;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFd1tSDK AFInAppEventType() {
        return AFd1tSDK.AFLogger;
    }

    public final DeepLinkResult afDebugLog() {
        AFLogger.afDebugLog("[DDL] start");
        FutureTask r0 = new FutureTask(new AnonymousClass4(this));
        this.AppsFlyer2dXConversionCallback.execute(r0);
        DeepLinkResult r1 = (DeepLinkResult) r0.get(this.onInstallConversionFailureNative.afRDLog, TimeUnit.MILLISECONDS);     // Catch: TimeoutException -> L5 InterruptedException -> L7 ExecutionException -> L9
        this.getLevel.AFInAppEventType(r1, this.onInstallConversionFailureNative.afRDLog);     // Catch: TimeoutException -> L5 InterruptedException -> L7 ExecutionException -> L9
        this.onInstallConversionFailureNative.valueOf(r1);     // Catch: TimeoutException -> L5 InterruptedException -> L7 ExecutionException -> L9
        return r1;
    L7:
        e = e;
    L10:
        AFLogger.afErrorLog("[DDL] Error occurred", e, true);
        if ((e.getCause() instanceof IOException) == false) goto L13;
        DeepLinkResult.Error r2 = DeepLinkResult.Error.NETWORK;
    L14:
        DeepLinkResult r3 = new DeepLinkResult(null, r2);
        this.getLevel.AFInAppEventType(r3, this.onInstallConversionFailureNative.afRDLog);
        this.onInstallConversionFailureNative.valueOf(r3);
        return r3;
    L13:
        r2 = DeepLinkResult.Error.UNEXPECTED;
    L9:
        e = e;
    L5:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("[DDL] Timeout", e);
        StringBuilder r4 = new StringBuilder("[DDL] Timeout, didn't manage to find deferred deep link after ");
        r4.append(this.onConversionDataSuccess);
        r4.append(" attempt(s) within ");
        r4.append(this.onInstallConversionFailureNative.afRDLog);
        r4.append(" milliseconds");
        AFLogger.afDebugLog(r4.toString());
        DeepLinkResult r5 = new DeepLinkResult(null, DeepLinkResult.Error.TIMEOUT);
        this.getLevel.AFInAppEventType(r5, this.onInstallConversionFailureNative.afRDLog);
        this.onInstallConversionFailureNative.valueOf(r5);
        return r5;
    }
}
