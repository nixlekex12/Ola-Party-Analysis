package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.appsflyer.AFLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class AFf1nSDK extends AFf1rSDK {

    @NonNull
    private final ExecutorService valueOf;
    public final Map<String, Object> values;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFf1nSDK$3, reason: invalid class name */
    final class AnonymousClass3 implements InstallReferrerStateListener {
        final /* synthetic */ AFf1nSDK this$0;
        final /* synthetic */ Context val$context;
        final /* synthetic */ InstallReferrerClient val$referrerClient;

        AnonymousClass3(AFf1nSDK r1, InstallReferrerClient r2, Context r3) {
            this.this$0 = r1;
            this.val$referrerClient = r2;
            this.val$context = r3;
        }

        public static /* synthetic */ void a(AnonymousClass3 r0, InstallReferrerClient r1, Context r2, int r3) {
            r0.lambda$onInstallReferrerSetupFinished$0(r1, r2, r3);
        }

        private /* synthetic */ void lambda$onInstallReferrerSetupFinished$0(InstallReferrerClient r2, Context r3, int r4) {
            AFf1nSDK.AFInAppEventType(this.this$0, r2, r3, r4);
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerServiceDisconnected() {
            AFLogger.afDebugLog("Install Referrer service disconnected");
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerSetupFinished(final int r5) {
            ExecutorService r0 = AFf1nSDK.AFKeystoreWrapper(this.this$0);
            final InstallReferrerClient r1 = this.val$referrerClient;
            final Context r2 = this.val$context;
            r0.execute(new w(this, r1, r2, r5));
        }
    }

    public AFf1nSDK(@NonNull Runnable r3, @NonNull ExecutorService r4) {
        super("store", "google", r3);
        this.values = new HashMap();
        this.valueOf = r4;
    }

    static /* synthetic */ void AFInAppEventType(AFf1nSDK r7, InstallReferrerClient r8, Context r9, int r10) {
        r7.values.put("code", String.valueOf(r10));
        r7.AFInAppEventParameterName.put("api_ver", Long.valueOf(AFa1cSDK.AFInAppEventParameterName(r9, "com.android.vending")));
        r7.AFInAppEventParameterName.put("api_ver_name", AFa1cSDK.values(r9, "com.android.vending"));
        if (r10 == (-1)) goto L39;
        if (r10 != 0) goto L6;
        r7.AFInAppEventParameterName.put("response", "OK");
        AFLogger.afDebugLog("InstallReferrer connected");     // Catch: Throwable -> L37
        if (r8.isReady() == false) goto L35;
        ReferrerDetails r11 = r8.getInstallReferrer();     // Catch: Throwable -> L37
        String r12 = r11.getInstallReferrer();     // Catch: Throwable -> L37
        if (r12 == null) goto L22;
        r7.values.put("val", r12);     // Catch: Throwable -> L37
        r7.AFInAppEventParameterName.put("referrer", r12);     // Catch: Throwable -> L37
    L22:
        long r3 = r11.getReferrerClickTimestampSeconds();     // Catch: Throwable -> L37
        r7.values.put("clk", Long.toString(r3));     // Catch: Throwable -> L37
        r7.AFInAppEventParameterName.put("click_ts", Long.valueOf(r3));     // Catch: Throwable -> L37
        long r4 = r11.getInstallBeginTimestampSeconds();     // Catch: Throwable -> L37
        r7.values.put("install", Long.toString(r4));     // Catch: Throwable -> L37
        r7.AFInAppEventParameterName.put("install_begin_ts", Long.valueOf(r4));     // Catch: Throwable -> L37
        HashMap r13 = new HashMap();     // Catch: Throwable -> L37
        boolean r1 = r11.getGooglePlayInstantParam();     // Catch: NoSuchMethodError -> L25 Throwable -> L37
        r7.values.put("instant", Boolean.valueOf(r1));     // Catch: NoSuchMethodError -> L25 Throwable -> L37
        r13.put("instant", Boolean.valueOf(r1));     // Catch: NoSuchMethodError -> L25 Throwable -> L37
    L43:
        r13.put("click_server_ts", Long.valueOf(r11.getReferrerClickTimestampServerSeconds()));     // Catch: NoSuchMethodError -> L29 Throwable -> L37
        r13.put("install_begin_server_ts", Long.valueOf(r11.getInstallBeginTimestampServerSeconds()));     // Catch: NoSuchMethodError -> L29 Throwable -> L37
        r13.put("install_version", r11.getInstallVersion());     // Catch: NoSuchMethodError -> L29 Throwable -> L37
    L32:
        if (r13.isEmpty() == true) goto L34;
        r7.AFInAppEventParameterName.put("google_custom", r13);     // Catch: Throwable -> L37
    L34:
        r8.endConnection();     // Catch: Throwable -> L37
    L41:
        AFLogger.afDebugLog("Install Referrer collected locally");
        r7.AFInAppEventParameterName();
        return;
    L29:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("some method not exist", e);     // Catch: Throwable -> L37
        goto L32
    L25:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("getGooglePlayInstantParam not exist", e);     // Catch: Throwable -> L37
        goto L43
    L35:
        AFLogger.afWarnLog("ReferrerClient: InstallReferrer is not ready");     // Catch: Throwable -> L37
        r7.values.put("err", "ReferrerClient: InstallReferrer is not ready");     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        StringBuilder r14 = new StringBuilder("Failed to get install referrer: ");
        r14.append(th.getMessage());
        AFLogger.afWarnLog(r14.toString());
        r7.values.put("err", th.getMessage());
        AFLogger.afErrorLogForExcManagerOnly("Failed to get install referrer", th);
        goto L41
    L6:
        if (r10 != 1) goto L8;
        r7.AFInAppEventParameterName.put("response", "SERVICE_UNAVAILABLE");
        String r15 = "InstallReferrer not supported";
    L15:
        AFLogger.afWarnLog(r15);
        goto L41
    L8:
        if (r10 != 2) goto L10;
        AFLogger.afWarnLog("InstallReferrer FEATURE_NOT_SUPPORTED");
        Map<String, Object> r16 = r7.AFInAppEventParameterName;
        String r17 = "FEATURE_NOT_SUPPORTED";
    L40:
        r16.put("response", r17);
        goto L41
    L10:
        if (r10 == 3) goto L12;
        r15 = "responseCode not found.";
        goto L15
    L12:
        AFLogger.afWarnLog("InstallReferrer DEVELOPER_ERROR");
        r16 = r7.AFInAppEventParameterName;
        r17 = "DEVELOPER_ERROR";
        goto L40
    L39:
        AFLogger.afWarnLog("InstallReferrer SERVICE_DISCONNECTED");
        r16 = r7.AFInAppEventParameterName;
        r17 = "SERVICE_DISCONNECTED";
        goto L40
    }

    private static boolean AFInAppEventType(@NonNull Context r3) {
        if (AFf1rSDK.AFKeystoreWrapper(r3) == true) goto L19;
        return false;
    L19:
    L16:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("InstallReferrerClient not found", e);
        StringBuilder r4 = new StringBuilder("Class ");
        r4.append("com.android.installreferrer.api.InstallReferrerClient");
        r4.append(" not found");
        AFLogger.afRDLog(r4.toString());
        return false;
    L13:
        th = move-exception;
        AFLogger.afErrorLog("An error occurred while trying to verify manifest : ".concat("com.android.installreferrer.api.InstallReferrerClient"), th);
        return false;
    L7:
        if (AFa1cSDK.AFInAppEventType(r3, "com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE") == false) goto L11;
        AFLogger.afDebugLog("Install referrer is allowed");     // Catch: Throwable -> L13 ClassNotFoundException -> L16
        return true;
    L11:
        AFLogger.afDebugLog("Install referrer is not allowed");
        return false;
    }

    static /* synthetic */ ExecutorService AFKeystoreWrapper(AFf1nSDK r0) {
        return r0.valueOf;
    }

    @Override // com.appsflyer.internal.AFf1pSDK
    public final void values(Context r3) {
        if (AFInAppEventType(r3) == true) goto L5;
        return;
    L5:
        this.afDebugLog = System.currentTimeMillis();
        this.AFLogger = AFf1pSDK.AFa1vSDK.valueOf;
        addObserver(new AFf1pSDK.AnonymousClass1(this));
        InstallReferrerClient r0 = InstallReferrerClient.newBuilder(r3).build();     // Catch: Throwable -> L8
        AFLogger.afDebugLog("Connecting to Install Referrer Library...");     // Catch: Throwable -> L8
        r0.startConnection(new AnonymousClass3(this, r0, r3));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AFLogger.afErrorLog("referrerClient -> startConnection", th);
    }
}
