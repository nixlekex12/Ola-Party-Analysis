package com.appsflyer.internal;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AFd1gSDK extends AFd1jSDK<String> {
    private static final AFd1tSDK[] onInstallConversionDataLoadedNative = null;
    private final AFc1tSDK AFLogger$LogLevel;
    private final AFc1cSDK AFVersionDeclaration;
    protected final AFb1fSDK afErrorLogForExcManagerOnly;
    public final AFa1qSDK afInfoLog;
    private final AFc1ySDK afWarnLog;

    @NonNull
    private final AFb1dSDK getLevel;

    static {
        onInstallConversionDataLoadedNative = new AFd1tSDK[]{AFd1tSDK.AFLogger, AFd1tSDK.AFKeystoreWrapper, AFd1tSDK.onInstallConversionFailureNative, AFd1tSDK.afErrorLog};
    }

    public AFd1gSDK(@NonNull AFa1qSDK r2, @NonNull AFb1bSDK r3) {
        this(r2, r3, null);
    }

    public AFd1gSDK(@NonNull AFa1qSDK r5, @NonNull AFb1bSDK r6, String r7) {
        int r3 = 0;
        super(r5.AFInAppEventType(), new AFd1tSDK[]{AFd1tSDK.valueOf}, r6, r7);
        this.afInfoLog = r5;
        this.AFVersionDeclaration = r6.onAppOpenAttributionNative();
        this.afErrorLogForExcManagerOnly = r6.afErrorLog();
        this.AFLogger$LogLevel = r6.AFLogger();
        this.afWarnLog = r6.init();
        this.getLevel = r6.AFInAppEventParameterName();
        AFd1tSDK[] r8 = onInstallConversionDataLoadedNative;
        int r9 = r8.length;
    L3:
        if (r3 >= r9) goto L7;
        if (this.valueOf == r8[r3]) goto L18;
        r3 = r3 + 1;
        goto L3
    L18:
        return;
    L7:
        int r10 = this.afInfoLog.afInfoLog;
        AFd1tSDK r11 = this.valueOf;
        if (r10 > 0) goto L13;
        AFd1tSDK r12 = AFd1tSDK.values;
        if (r11 == r12) goto L17;
        this.AFInAppEventType.add(r12);
        return;
    L17:
        return;
    L13:
        this.values.add(AFd1tSDK.values);
    }

    @NonNull
    private static Map<String, Object> values(AFa1qSDK r2) {
        Map<String, Object> r0 = (Map) r2.valueOf().get("meta");
        if (r0 != null) goto L6;
        HashMap r1 = new HashMap();
        r2.valueOf().put("meta", r1);
        return r1;
    L6:
        return r0;
    }

    @CallSuper
    protected void AFInAppEventParameterName(AFa1qSDK r8) {
        boolean r2 = true;
        if (r8.afInfoLog() == false) goto L13;
        r8.AFInAppEventType(new AFb1cSDK.AFa1wSDK(r8.valueOf(), this.afDebugLog.values.valueOf));
        AFe1pSDK r1 = this.afDebugLog;
        r8.AFInAppEventType((Map) ((Class) AFb1oSDK.valueOf(87 - TextUtils.indexOf("", '0', 0), TextUtils.indexOf("", '0', 0) + 37, (char) KeyEvent.keyCodeFromString(""))).getDeclaredConstructor(new Class[]{Map.class, Context.class}).newInstance(new Object[]{r8.valueOf(), r1.values.valueOf}));
    L7:
        th = move-exception;
        Throwable r0 = th.getCause();
        if (r0 == null) goto L11;
        throw r0;
    L11:
        throw th;
    L13:
        if (r8.afErrorLog() == false) goto L15;
        r8.AFInAppEventType(this.afDebugLog.values());
    L15:
        Set<AFd1tSDK> r3 = this.AFInAppEventType;
        if (r3.contains(AFd1tSDK.getLevel) == false) goto L18;
    L21:
        boolean r4 = true;
    L23:
        if (afRDLog() == false) goto L56;
        if (r4 == false) goto L56;
        r8.AFKeystoreWrapper(this.afErrorLogForExcManagerOnly.AFKeystoreWrapper("appsFlyerCount", 0));
    L56:
    L32:
        th = move-exception;
        AFLogger.afErrorLog("QUEUE: failed to update the event, is missing DevKey? Error: ".concat(String.valueOf(th)), th);
    L35:
        if (r8.afRDLog() == false) goto L53;
        Map<String, Object> r5 = values(r8);
        AFc1cSDK r6 = this.AFVersionDeclaration;
        String r7 = r6.AFInAppEventParameterName();
        String r9 = r6.valueOf();
        if (AFc1cSDK.AFKeystoreWrapper() == false) goto L39;
        AFd1zSDK r10 = AFd1zSDK.values;
    L40:
        AFc1aSDK r11 = new AFc1aSDK(r7, r9, r10);
        JSONObject r12 = new JSONObject();
        r12.put("name", r11.values);
        AFd1zSDK r13 = r11.AFKeystoreWrapper;
        if (r13 == AFd1zSDK.values) goto L43;
        r12.put("method", r13.AFInAppEventType);
    L43:
        String r14 = r11.AFInAppEventType;
        if (r14 != null) goto L46;
    L49:
        if (r2 == true) goto L51;
        r12.put("prefix", r11.AFInAppEventType);
    L51:
        r5.put("host", r12);
        goto L53
    L46:
        if (kotlin.text.h.C(r14) == true) goto L49;
        r2 = false;
        goto L49
    L39:
        r10 = AFd1zSDK.valueOf;
    L53:
        if (this.getLevel.AFInAppEventType("AF_PREINSTALL_DISABLED") == false) goto L60;
        values(r8).put("preinstall_disabled", Boolean.TRUE);
        return;
    L60:
        return;
    L27:
        if (r8.valueOf().containsKey("appsflyerKey") == false) goto L35;
        if (r8.afInfoLog() == false) goto L35;
        new AFb1wSDK();     // Catch: Throwable -> L32
        r8.values("af_v", AFb1wSDK.AFInAppEventParameterName(r8.valueOf()));     // Catch: Throwable -> L32
        new AFb1wSDK();     // Catch: Throwable -> L32
        r8.values("af_v2", AFb1wSDK.AFInAppEventType(r8.valueOf()));     // Catch: Throwable -> L32
        goto L35
    L18:
        if (r3.contains(AFd1tSDK.values) == true) goto L21;
        r4 = false;
        goto L23
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected boolean afDebugLog() {
        return true;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    @Nullable
    protected final AppsFlyerRequestListener afErrorLog() {
        return this.afInfoLog.valueOf;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final AFc1rSDK<String> valueOf(String r18) {
        String r6 = "";
        AFInAppEventParameterName(this.afInfoLog);
        if (this.afInfoLog.valueOf().containsKey("meta") == false) goto L11;
        double r8 = 1.0d;
        r8 = this.AFLogger$LogLevel.valueOf().AFKeystoreWrapper.valueOf.values;     // Catch: NullPointerException -> L7
    L9:
        if (AFa1qSDK.values(r8) == false) goto L11;
        this.afInfoLog.valueOf().remove("meta");
    L11:
        AFa1qSDK r0 = this.afInfoLog;
        String r7 = r0.afErrorLog;
        Map<String, Object> r9 = r0.valueOf();
        String r10 = null;
        String r11 = new JSONObject(r9).toString();     // Catch: Throwable -> L21 NullPointerException -> L23
    L61:
        if (r11 == null) goto L16;
        String r1 = r11.replaceAll("\\p{C}", "*Non-printing character*");     // Catch: Throwable -> L17 NullPointerException -> L19
    L45:
        if (r11 == null) goto L49;
        r6 = r11;
    L49:
        if (r1.equals(r6) == true) goto L51;
        AFLogger.afWarnLog("Payload contains non-printing characters");
    L52:
        StringBuilder r2 = new StringBuilder();
        r2.append(this);
        r2.append(": preparing data: ");
        r2.append(r1);
        AFc1qSDK.AFInAppEventParameterName(r2.toString());
        this.afErrorLog.AFInAppEventType(r7, r1);
        return this.afRDLog.valueOf(this.afInfoLog, r18, this.afWarnLog);
    L51:
        r1 = r6;
        goto L52
    L16:
        throw new NullPointerException("JSON toString of eventParams map returns null");     // Catch: Throwable -> L17 NullPointerException -> L19
    L19:
        e = e;
    L25:
        AFLogger.afErrorLog("JSONObject return null String object. Trying to create AFJsonObject.", e, true);
        String r12 = (String) ((Class) AFa1vSDK.AFInAppEventType((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 36, 73 - TextUtils.indexOf("", '0', 0, 0), (char) (ViewConfiguration.getEdgeSlop() >> 16))).getMethod("AFInAppEventParameterName", new Class[]{Map.class}).invoke(null, new Object[]{r9});     // Catch: Throwable -> L35
        if (r12 == null) goto L30;
        r1 = r12.replaceAll("\\p{C}", "*Non-printing character*");     // Catch: Throwable -> L31 NullPointerException -> L33
        r11 = r12;
        goto L45
    L30:
        throw new NullPointerException("JSON toString of eventParams map returns null");     // Catch: Throwable -> L31 NullPointerException -> L33
    L33:
        e = e;
        r11 = r12;
    L43:
        AFLogger.afErrorLog("AFJsonObject return null String object.", e, true);
    L44:
        r1 = "";
    L31:
        th = th;
        r11 = r12;
    L41:
        AFLogger.afErrorLog("Unexpected error", th, true);
    L35:
        th = move-exception;
        Throwable r3 = th.getCause();     // Catch: Throwable -> L40 NullPointerException -> L42
        if (r3 == null) goto L39;
        throw r3;     // Catch: Throwable -> L40 NullPointerException -> L42
    L39:
        throw th;     // Catch: Throwable -> L40 NullPointerException -> L42
    L42:
        e = e;
    L40:
        th = th;
    L17:
        th = th;
        r10 = r11;
    L22:
        AFLogger.afErrorLog("Unexpected error", th, true);
        r1 = "";
        r11 = r10;
    L23:
        e = e;
        r11 = null;
    L21:
        th = th;
        goto L22
    }
}
