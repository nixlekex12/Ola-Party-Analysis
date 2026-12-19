package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.google.android.gms.common.ConnectionResult;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1bSDK extends AFd1wSDK<AFd1aSDK> {
    private final AFe1vSDK AFLogger;
    private final AFb1uSDK AFLogger$LogLevel;
    private final AFc1nSDK AFVersionDeclaration;
    public AFf1wSDK afDebugLog;
    private final AFb1dSDK afErrorLog;
    private final AFe1pSDK afErrorLogForExcManagerOnly;

    @Nullable
    public final AFe1zSDK afInfoLog;

    @Nullable
    public AFd1aSDK afRDLog;
    private final String afWarnLog;
    private final AFe1uSDK getLevel;

    public AFd1bSDK(@NonNull AFe1vSDK r4, @NonNull AFb1dSDK r5, @NonNull AFe1pSDK r6, @NonNull AFb1uSDK r7, @NonNull AFc1nSDK r8, @NonNull AFe1uSDK r9, @NonNull String r10, @Nullable AFe1zSDK r11) {
        super(AFd1tSDK.valueOf, new AFd1tSDK[0], "UpdateRemoteConfiguration");
        this.AFLogger = r4;
        this.afErrorLog = r5;
        this.afErrorLogForExcManagerOnly = r6;
        this.AFLogger$LogLevel = r7;
        this.AFVersionDeclaration = r8;
        this.getLevel = r9;
        this.afWarnLog = r10;
        this.afInfoLog = r11;
    }

    private void AFInAppEventParameterName(String r17, long r18, @Nullable AFc1fSDK<?> r20, AFf1zSDK r21, AFf1uSDK r22, @Nullable String r23, @Nullable Throwable r24) {
        if (r20 == null) goto L5;
        long r3 = r20.AFKeystoreWrapper.AFInAppEventType;
        int r12 = r20.getStatusCode();
    L7:
        if ((r24 instanceof HttpException) == false) goto L9;
        Throwable r0 = r24.getCause();
        Throwable r15 = r0;
        long r8 = ((HttpException) r24).getMetrics().AFInAppEventType;
    L10:
        if (r21 == null) goto L12;
        String r1 = r21.AFInAppEventParameterName;
    L13:
        this.afDebugLog = new AFf1wSDK(r1, r17, r8, System.currentTimeMillis() - r18, r12, r22, r23, r15);
        return;
    L12:
        r1 = null;
        goto L13
    L9:
        r15 = r24;
        r8 = r3;
        goto L10
    L5:
        r3 = 0;
        r12 = 0;
        goto L7
    }

    private void AFInAppEventParameterName(String r11, long r12, AFf1uSDK r14, @Nullable String r15, @Nullable AFc1fSDK<AFf1zSDK> r16) {
        if (r16 == null) goto L5;
        AFf1zSDK r6 = r16.getBody();
    L6:
        if (r15 == null) goto L8;
        String r8 = r15;
    L9:
        AFInAppEventParameterName(r11, r12, r16, r6, r14, r8, null);
        return;
    L8:
        r8 = null;
        goto L9
    L5:
        r6 = null;
        goto L6
    }

    private AFd1aSDK afDebugLog() throws InterruptedException, InterruptedIOException {
        long r8 = System.currentTimeMillis();
        String r1 = this.afWarnLog;
        String r2 = this.afErrorLogForExcManagerOnly.AFInAppEventParameterName;
        if (r2 != null) goto L5;
    L10:
        AFLogger.afWarnLog("CFG: Dev key is not set, SDK is not started.");
    L11:
        String r14 = null;
    L12:
        if (r14 != null) goto L54;
        AFLogger.afRDLog("CFG: can't create CDN token, skipping fetch config");
        return AFd1aSDK.AFKeystoreWrapper;
    L54:
    L43:
        e = move-exception;
        StringBuilder r3 = new StringBuilder("CFG: failed to fetch remote config: ");
        r3.append(e.getMessage());
        AFLogger.afErrorLog(r3.toString(), e, true, false, false);
        if ((e instanceof ParsingException) == false) goto L47;
        AFc1fSDK<String> r5 = ((ParsingException) e).getRawResponse();
    L48:
        AFInAppEventParameterName(r14, r8, r5, null, null, null, e);
        if ((e.getCause() instanceof InterruptedIOException) == true) goto L53;
        return AFd1aSDK.AFKeystoreWrapper;
    L53:
        throw ((InterruptedIOException) e.getCause());
    L47:
        r5 = null;
    L36:
        th = move-exception;
        StringBuilder r4 = new StringBuilder("CFG: failed to update remote config: ");
        r4.append(th.getMessage());
        AFLogger.afErrorLog(r4.toString(), th, true, false, false);
        AFInAppEventParameterName(r14, r8, null, null, null, null, th);
        if ((th.getCause() instanceof InterruptedException) == true) goto L42;
        return AFd1aSDK.AFKeystoreWrapper;
    L42:
        throw ((InterruptedException) th.getCause());
    L16:
        if (this.getLevel.AFKeystoreWrapper() == false) goto L34;
        AFLogger.afInfoLog("CFG: Cached config is expired, updating...");     // Catch: Throwable -> L36 IOException -> L43
        AFc1fSDK<AFf1zSDK> r15 = this.AFVersionDeclaration.AFInAppEventType(this.getLevel.values(), this.getLevel.AFInAppEventType(), r14, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED).values();     // Catch: Throwable -> L36 IOException -> L43
        if (r15.isSuccessful() == false) goto L32;
        AFf1zSDK r6 = r15.getBody();     // Catch: Throwable -> L36 IOException -> L43
        String r7 = r15.AFInAppEventParameterName("x-amz-meta-af-auth-v1");     // Catch: Throwable -> L36 IOException -> L43
        String r9 = r15.AFInAppEventParameterName("CF-Cache-Status");     // Catch: Throwable -> L36 IOException -> L43
        String r10 = this.afErrorLogForExcManagerOnly.AFInAppEventParameterName;     // Catch: Throwable -> L36 IOException -> L43
        if (r10 != null) goto L22;
    L30:
        AFLogger.afWarnLog("CFG: Dev key is not set, SDK is not started.");     // Catch: Throwable -> L36 IOException -> L43
        return AFd1aSDK.AFKeystoreWrapper;
    L22:
        if (r10.trim().length() == 0) goto L30;
        AFf1tSDK r11 = this.AFLogger.valueOf(r6, r7, r14, r10);     // Catch: Throwable -> L36 IOException -> L43
        if (r11.values() == false) goto L28;
        long r12 = this.getLevel.valueOf();     // Catch: Throwable -> L36 IOException -> L43
        StringBuilder r13 = new StringBuilder("CFG: using max-age fallback: ");     // Catch: Throwable -> L36 IOException -> L43
        r13.append(r12);     // Catch: Throwable -> L36 IOException -> L43
        r13.append(" seconds");     // Catch: Throwable -> L36 IOException -> L43
        AFLogger.afRDLog(r13.toString());     // Catch: Throwable -> L36 IOException -> L43
        long r16 = System.currentTimeMillis();     // Catch: Throwable -> L36 IOException -> L43
        AFb1uSDK r17 = this.AFLogger$LogLevel;     // Catch: Throwable -> L36 IOException -> L43
        r17.AFKeystoreWrapper.valueOf("af_remote_config", Base64.encodeToString(r6.AFInAppEventType.getBytes(Charset.defaultCharset()), 2));     // Catch: Throwable -> L36 IOException -> L43
        r17.AFKeystoreWrapper.AFKeystoreWrapper("af_rc_timestamp", r16);     // Catch: Throwable -> L36 IOException -> L43
        r17.AFKeystoreWrapper.AFKeystoreWrapper("af_rc_max_age", r12);     // Catch: Throwable -> L36 IOException -> L43
        r17.AFInAppEventParameterName = r6;     // Catch: Throwable -> L36 IOException -> L43
        r17.values = r16;     // Catch: Throwable -> L36 IOException -> L43
        r17.valueOf = r12;     // Catch: Throwable -> L36 IOException -> L43
        StringBuilder r18 = new StringBuilder("CFG: Config successfully updated, timeToLive: ");     // Catch: Throwable -> L36 IOException -> L43
        r18.append(r12);     // Catch: Throwable -> L36 IOException -> L43
        r18.append(" seconds");     // Catch: Throwable -> L36 IOException -> L43
        AFLogger.afDebugLog(r18.toString());     // Catch: Throwable -> L36 IOException -> L43
        AFInAppEventParameterName(r14, r8, r11.valueOf, r9, r15);     // Catch: Throwable -> L36 IOException -> L43
        return AFd1aSDK.values;
    L28:
        AFInAppEventParameterName(r14, r8, r11.valueOf, r9, r15);     // Catch: Throwable -> L36 IOException -> L43
        AFLogger.afWarnLog("CFG: fetched config is not valid (MITM?) refuse to use it.");     // Catch: Throwable -> L36 IOException -> L43
        return AFd1aSDK.AFKeystoreWrapper;
    L32:
        AFInAppEventParameterName(r14, r8, null, null, r15);     // Catch: Throwable -> L36 IOException -> L43
        StringBuilder r0 = new StringBuilder("CFG: failed to fetch remote config from CDN with status code: ");     // Catch: Throwable -> L36 IOException -> L43
        r0.append(r15.getStatusCode());     // Catch: Throwable -> L36 IOException -> L43
        AFLogger.afWarnLog(r0.toString());     // Catch: Throwable -> L36 IOException -> L43
        return AFd1aSDK.AFKeystoreWrapper;
    L34:
        AFLogger.afDebugLog("CFG: active config is valid, skipping fetch");     // Catch: Throwable -> L36 IOException -> L43
        return AFd1aSDK.valueOf;
    L5:
        if (r2.trim().length() == 0) goto L10;
        if (r1 != null) goto L9;
        AFLogger.afWarnLog("CFG: Can't create CDN token, domain or version is not provided.");
        goto L11
    L9:
        r14 = AFb1wSDK.AFInAppEventType(AFb1wSDK.values(new String[]{"appsflyersdk.com", r1, this.afErrorLog.AFKeystoreWrapper.valueOf.getPackageName()}), r2);
        goto L12
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final boolean AFInAppEventParameterName() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final long AFInAppEventType() {
        return 1500;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    @NonNull
    public final AFc1bSDK valueOf() throws Exception {
        AFd1aSDK r0 = afDebugLog();     // Catch: InterruptedIOException -> L9 Throwable -> L11
        this.afRDLog = r0;     // Catch: InterruptedIOException -> L9 Throwable -> L11
        if (r0 != AFd1aSDK.AFKeystoreWrapper) goto L8;
        return AFc1bSDK.values;
    L8:
        return AFc1bSDK.AFInAppEventType;
    L11:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("RC update config failed", e);
        this.afRDLog = AFd1aSDK.AFKeystoreWrapper;
        return AFc1bSDK.AFKeystoreWrapper;
    }
}
