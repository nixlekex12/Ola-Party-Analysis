package com.appsflyer.internal;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1iSDK extends AFd1wSDK<Map<String, Object>> {
    private static final int afErrorLog = 0;
    private final Context AFLogger;
    private final Uri afDebugLog;
    private final List<String> afErrorLogForExcManagerOnly;
    private Map<String, Object> afInfoLog;
    private final Map<String, Object> afRDLog;

    static {
        afErrorLog = (int) TimeUnit.SECONDS.toMillis(2);
    }

    public AFd1iSDK(@NonNull Context r5, @NonNull Map<String, Object> r6, @NonNull Uri r7, @NonNull List<String> r8) {
        super(AFd1tSDK.afRDLog, new AFd1tSDK[]{AFd1tSDK.valueOf}, "ResolveEsp");
        this.AFLogger = r5;
        this.afRDLog = r6;
        this.afDebugLog = r7;
        this.afErrorLogForExcManagerOnly = r8;
    }

    private static Map<String, Object> AFInAppEventParameterName(Uri r4) {
        HashMap r0 = new HashMap();
        StringBuilder r1 = new StringBuilder("ESP deeplink resolving is started: ");     // Catch: Throwable -> L10
        r1.append(r4.toString());     // Catch: Throwable -> L10
        AFLogger.afDebugLog(r1.toString());     // Catch: Throwable -> L10
        HttpURLConnection r5 = (HttpURLConnection) new URL(r4.toString()).openConnection();     // Catch: Throwable -> L10
        r5.setInstanceFollowRedirects(false);     // Catch: Throwable -> L10
        int r2 = afErrorLog;     // Catch: Throwable -> L10
        r5.setReadTimeout(r2);     // Catch: Throwable -> L10
        r5.setConnectTimeout(r2);     // Catch: Throwable -> L10
        r5.setRequestProperty("User-agent", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/M4B30Z)");     // Catch: Throwable -> L10
        r5.setRequestProperty("af-esp", "6.11.2");     // Catch: Throwable -> L10
        int r3 = r5.getResponseCode();     // Catch: Throwable -> L10
        r0.put("status", Integer.valueOf(r3));     // Catch: Throwable -> L10
        if (300 <= r3) goto L6;
    L8:
        r5.disconnect();     // Catch: Throwable -> L10
        AFLogger.afDebugLog("ESP deeplink resolving is finished");     // Catch: Throwable -> L10
    L12:
        return r0;
    L6:
        if (r3 > 305) goto L8;
        r0.put("res", r5.getHeaderField("Location"));     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r0.put("error", th.getLocalizedMessage());
        AFLogger.afErrorLog(th.getMessage(), th);
        goto L12
    }

    private boolean AFKeystoreWrapper(String r4) {
        if (r4.contains("af_tranid=") == false) goto L5;
        return false;
    L5:
        StringBuilder r0 = new StringBuilder("Validate if link ");
        r0.append(r4);
        r0.append(" belongs to ESP domains: ");
        r0.append(this.afErrorLogForExcManagerOnly);
        AFLogger.afRDLog(r0.toString());
        return this.afErrorLogForExcManagerOnly.contains(new URL(r4).getHost());
    L8:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("MalformedURLException ESP link", e);
        return false;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final boolean AFInAppEventParameterName() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final long AFInAppEventType() {
        return 60000;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    @NonNull
    public final AFc1bSDK valueOf() throws Exception {
        if (AFKeystoreWrapper(this.afDebugLog.toString()) == true) goto L7;
        AFa1dSDK.AFInAppEventType().AFKeystoreWrapper(this.AFLogger, this.afRDLog, this.afDebugLog);
    L6:
        return AFc1bSDK.AFInAppEventType;
    L7:
        long r0 = System.currentTimeMillis();
        String r2 = this.afDebugLog.toString();
        ArrayList r3 = new ArrayList();
        int r4 = 0;
        Integer r5 = null;
        String r6 = null;
    L9:
        if (r4 >= 5) goto L19;
        Map<String, Object> r7 = AFInAppEventParameterName(Uri.parse(r2));
        String r8 = (String) r7.get("res");
        Integer r9 = (Integer) r7.get("status");
        String r10 = (String) r7.get("error");
        if (r8 == null) goto L18;
        if (AFKeystoreWrapper(r8) == false) goto L18;
        if (r4 >= 4) goto L17;
        r3.add(r8);
    L17:
        r4 = r4 + 1;
        r6 = r10;
        r2 = r8;
        r5 = r9;
    L18:
        r6 = r10;
        r2 = r8;
        r5 = r9;
    L19:
        HashMap r11 = new HashMap();
        if (r2 == null) goto L22;
        String r12 = r2;
    L23:
        r11.put("res", r12);
        if (r5 == null) goto L26;
        int r13 = r5.intValue();
    L27:
        r11.put("status", Integer.valueOf(r13));
        if (r6 == null) goto L31;
        r11.put("error", r6);
    L31:
        if (r3.isEmpty() == true) goto L33;
        r11.put("redirects", r3);
    L33:
        r11.put("latency", Long.valueOf(System.currentTimeMillis() - r0));
        Map<String, Object> r1 = this.afRDLog;
        monitor-enter(r1);
        this.afRDLog.put("af_deeplink_r", r11);     // Catch: Throwable -> L42
        this.afRDLog.put("af_deeplink", this.afDebugLog.toString());     // Catch: Throwable -> L42
        monitor-exit(r1);     // Catch: Throwable -> L42
        AFa1dSDK r14 = AFa1dSDK.AFInAppEventType();
        Context r15 = this.AFLogger;
        Map<String, Object> r16 = this.afRDLog;
        if (r2 == null) goto L40;
        Uri r17 = Uri.parse(r2);
    L41:
        r14.AFKeystoreWrapper(r15, r16, r17);
        this.afInfoLog = r11;
        goto L6
    L40:
        r17 = this.afDebugLog;
    L42:
        th = move-exception;
        throw th;
    L26:
        r13 = -1;
        goto L27
    L22:
        r12 = "";
        goto L23
    }
}
