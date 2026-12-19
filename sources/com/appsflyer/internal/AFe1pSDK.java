package com.appsflyer.internal;

import android.content.Context;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1pSDK {
    public volatile String AFInAppEventParameterName;
    public volatile boolean AFInAppEventType;
    Map<String, Object> AFKeystoreWrapper;
    private boolean afErrorLog;

    @NonNull
    private final AFe1wSDK afRDLog;

    @Nullable
    public volatile String valueOf;

    @NonNull
    public final AFc1ySDK values;

    public AFe1pSDK(@NonNull AFc1ySDK r1, @NonNull AFe1wSDK r2) {
        this.values = r1;
        this.afRDLog = r2;
    }

    private boolean AFInAppEventParameterName() {
        Map<String, Object> r0 = this.AFKeystoreWrapper;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean values(Context r4) {
        if (AppsFlyerProperties.getInstance().getBoolean("collectAndroidIdForceByUser", false) == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L14;
        AFa1dSDK.AFInAppEventType();
        if (AFa1dSDK.AFKeystoreWrapper(r4) == false) goto L14;
        return false;
    L14:
        return true;
    L5:
        if (AppsFlyerProperties.getInstance().getBoolean("collectIMEIForceByUser", false) == true) goto L8;
        r0 = false;
        goto L9
    }

    @Nullable
    public final String AFInAppEventType(AFb1fSDK r10) {
        boolean r1 = AppsFlyerProperties.getInstance().getBoolean("collectIMEI", false);
        String r5 = r10.AFInAppEventParameterName("imeiCached", null);
        if (r1 == false) goto L30;
        if (AFb1tSDK.valueOf(this.valueOf) == false) goto L30;
        Context r2 = this.values.valueOf;
        if (r2 != null) goto L9;
    L32:
        String r3 = null;
    L34:
        if (AFb1tSDK.valueOf(r3) == true) goto L37;
        r10.valueOf("imeiCached", r3);
        return r3;
    L37:
        AFLogger.afInfoLog("IMEI was not collected.");
        return null;
    L9:
        if (values(r2) == false) goto L32;
        TelephonyManager r4 = (TelephonyManager) r2.getSystemService("phone");     // Catch: Exception -> L17 InvocationTargetException -> L22
        r3 = (String) r4.getClass().getMethod("getDeviceId", new Class[0]).invoke(r4, new Object[0]);     // Catch: Exception -> L17 InvocationTargetException -> L22
        if (r3 != null) goto L34;
        if (r5 == null) goto L16;
        AFLogger.afDebugLog("use cached IMEI: ".concat(r5));     // Catch: Exception -> L17 InvocationTargetException -> L22
    L28:
        r3 = r5;
        goto L34
    L16:
        r5 = null;
    L22:
        e = e;
        if (r5 == null) goto L25;
        AFLogger.afDebugLog("use cached IMEI: ".concat(r5));
    L26:
        StringBuilder r0 = new StringBuilder("WARNING: Can't collect IMEI because of missing permissions: ");
    L27:
        r0.append(e.getMessage());
        AFLogger.afErrorLog(r0.toString(), e);
        goto L28
    L25:
        r5 = null;
    L17:
        e = e;
        if (r5 == null) goto L20;
        AFLogger.afDebugLog("use cached IMEI: ".concat(r5));
    L21:
        r0 = new StringBuilder("WARNING: Can't collect IMEI: other reason: ");
        goto L27
    L20:
        r5 = null;
    L30:
        if (this.valueOf == null) goto L32;
        r3 = this.valueOf;
        goto L34
    }

    public final boolean AFInAppEventType() {
        if (this.afErrorLog == true) goto L5;
        return false;
    L5:
        if (AFInAppEventParameterName() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean AFKeystoreWrapper() {
        Class.forName("com.appsflyer.lvl.AppsFlyerLVL");     // Catch: ClassNotFoundException -> L18
        final long r2 = System.currentTimeMillis();     // Catch: ClassNotFoundException -> L18
        AFe1wSDK r4 = this.afRDLog;     // Catch: ClassNotFoundException -> L18
        Context r5 = this.values.valueOf;     // Catch: ClassNotFoundException -> L18
        AFe1wSDK.AFa1xSDK r6 = new AnonymousClass4(this, r2);     // Catch: ClassNotFoundException -> L18
        Class<?> r0 = Class.forName("com.appsflyer.lvl.AppsFlyerLVL");     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L14
        Class<?> r8 = Class.forName("com.appsflyer.lvl.AppsFlyerLVL$resultListener");     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L14
        Method r1 = r0.getMethod("checkLicense", new Class[]{Long.TYPE, Context.class, r8});     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L14
        AFe1wSDK.AnonymousClass4 r9 = new AFe1wSDK.AnonymousClass4(r4, r6);     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L14
        r1.invoke(null, new Object[]{Long.valueOf(r2), r5, Proxy.newProxyInstance(r8.getClassLoader(), new Class[]{r8}, r9)});     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L14
    L16:
        this.afErrorLog = true;     // Catch: ClassNotFoundException -> L18
    L20:
        return this.afErrorLog;
    L7:
        e = e;
        Class<?> r3 = e.getClass();     // Catch: ClassNotFoundException -> L18
    L9:
        r6.valueOf(r3.getSimpleName(), e);     // Catch: ClassNotFoundException -> L18
    L14:
        e = e;
        r3 = e.getClass();     // Catch: ClassNotFoundException -> L18
    L10:
        e = e;
        r3 = e.getClass();     // Catch: ClassNotFoundException -> L18
    L12:
        e = e;
        r3 = e.getClass();     // Catch: ClassNotFoundException -> L18
    L18:
        this.afErrorLog = false;
        goto L20
    }

    public final boolean valueOf() {
        return this.AFInAppEventType;
    }

    @NonNull
    public final Map<String, Object> values() {
        HashMap r0 = new HashMap();
        if (AFInAppEventParameterName() == false) goto L6;
    L4:
        r0.put("lvl", this.AFKeystoreWrapper);
    L8:
        return r0;
    L6:
        if (this.afErrorLog == false) goto L8;
        HashMap r1 = new HashMap();
        this.AFKeystoreWrapper = r1;
        r1.put("error", "operation timed out.");
        goto L4
    }
}
