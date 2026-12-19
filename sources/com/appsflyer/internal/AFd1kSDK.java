package com.appsflyer.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1kSDK extends AFd1wSDK<Boolean> {
    private static volatile boolean AFLogger;
    private final AFa1bSDK afDebugLog;
    private Boolean afErrorLog;
    private final AFb1bSDK afInfoLog;
    private final AFd1xSDK afRDLog;

    static {
    }

    public AFd1kSDK(@NonNull AFb1bSDK r4) {
        super(AFd1tSDK.AFInAppEventType, new AFd1tSDK[0], "LoadCachedRequests");
        this.afDebugLog = r4.onInstallConversionFailureNative();
        this.afRDLog = r4.afWarnLog();
        this.afInfoLog = r4;
    }

    private static String AFKeystoreWrapper(AFa1tSDK r7) {
        long r0 = System.currentTimeMillis();
        long r2 = Long.parseLong(r7.AFInAppEventType, 10);
        String r8 = r7.AFInAppEventParameterName;
        return Uri.parse(r8).buildUpon().appendQueryParameter("isCachedRequest", "true").appendQueryParameter("timeincache", String.valueOf((r0 - r2) / 1000)).toString();
    L5:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("Couldn't parse the uri", e);
        return r8;
    }

    public static boolean afErrorLog() {
        return AFLogger;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final boolean AFInAppEventParameterName() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final long AFInAppEventType() {
        return CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    @NonNull
    public final AFc1bSDK valueOf() throws Exception {
        Iterator<AFa1tSDK> r0 = this.afDebugLog.AFInAppEventParameterName().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        AFa1tSDK r1 = r0.next();
        StringBuilder r2 = new StringBuilder("CACHE: resending request: ");
        r2.append(r1.AFInAppEventParameterName);
        AFLogger.afInfoLog(r2.toString());
        AFe1cSDK r3 = new AFe1cSDK(AFKeystoreWrapper(r1), r1.AFInAppEventType(), r1.AFInAppEventType, r1.AFKeystoreWrapper);     // Catch: Exception -> L8
        AFd1xSDK r4 = this.afRDLog;     // Catch: Exception -> L8
        AFd1hSDK r5 = new AFd1hSDK(r3, this.afInfoLog);     // Catch: Exception -> L8
        r4.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r4, r5));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        AFLogger.afErrorLog("QUEUE: Failed to resend cached request", e);
        goto L4
    L10:
        this.afErrorLog = Boolean.TRUE;
        AFLogger = true;
        return AFc1bSDK.AFInAppEventType;
    }
}
