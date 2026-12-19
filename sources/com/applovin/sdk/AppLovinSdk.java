package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.t0;
import com.applovin.impl.ve;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class AppLovinSdk {
    public static final String VERSION = null;
    public static final int VERSION_CODE = 0;
    private static AppLovinSdk instance;
    private static final Object instanceLock = null;
    private static final Map<String, AppLovinSdk> sdkInstances = null;
    private static final Object sdkInstancesLock = null;
    private final k coreSdk;

    public interface SdkInitializationListener {
        void onSdkInitialized(AppLovinSdkConfiguration r1);
    }

    private static class a extends AppLovinSdkSettings {
        a(Context r1) {
            super(r1);
        }
    }

    static {
        VERSION = getVersion();
        VERSION_CODE = getVersionCode();
        instanceLock = new Object();
        sdkInstances = new HashMap(1);
        sdkInstancesLock = new Object();
    }

    private AppLovinSdk(k r1) {
        this.coreSdk = r1;
    }

    public static AppLovinSdk getInstance(Context r3) {
        if (r3 == null) goto L19;
        if (t0.a(r3).a("applovin.sdk.key", null) != null) goto L6;
        Object r0 = instanceLock;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L10:
        if (instance != null) goto L12;
        k r1 = new k(r3);     // Catch: Throwable -> L15
        AppLovinSdk r4 = new AppLovinSdk(r1);     // Catch: Throwable -> L15
        r1.a(r4);     // Catch: Throwable -> L15
        instance = r4;     // Catch: Throwable -> L15
    L12:
        AppLovinSdk r5 = instance;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r5;
    L6:
        return getInstance(new a(r3), r3);
    L19:
        throw new IllegalArgumentException("No context specified");
    }

    @Deprecated
    public static AppLovinSdk getInstance(AppLovinSdkSettings r3, Context r4) {
        if (r4 == null) goto L6;
        return getInstance(t0.a(r4).a("applovin.sdk.key", ""), r3, r4);
    L6:
        throw new IllegalArgumentException("No context specified");
    }

    @Deprecated
    public static AppLovinSdk getInstance(String r5, AppLovinSdkSettings r6, Context r7) {
        if (r6 == null) goto L41;
        if (r7 == null) goto L39;
        Object r0 = instanceLock;
        monitor-enter(r0);
        AppLovinSdk r1 = instance;     // Catch: Throwable -> L35
        if (r1 != null) goto L9;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L35
        Object r2 = sdkInstancesLock;
        monitor-enter(r2);
        Map<String, AppLovinSdk> r3 = sdkInstances;     // Catch: Throwable -> L32
        if (r3.containsKey(r5) == false) goto L20;
        AppLovinSdk r8 = r3.get(r5);     // Catch: Throwable -> L32
    L30:
        monitor-exit(r2);     // Catch: Throwable -> L32
        return r8;
    L20:
        if (TextUtils.isEmpty(r5) == true) goto L29;
        String r4 = File.separator;     // Catch: Throwable -> L32
        if (r5.contains(r4) == false) goto L29;
        t.h("AppLovinSdk", "\n**************************************************\nINVALID SDK KEY: " + r5 + "\n**************************************************\n");     // Catch: Throwable -> L32
        if (r3.isEmpty() == true) goto L28;
        AppLovinSdk r9 = r3.values().iterator().next();     // Catch: Throwable -> L32
        monitor-exit(r2);     // Catch: Throwable -> L32
        return r9;
    L28:
        r5 = r5.replace(r4, "");     // Catch: Throwable -> L32
    L29:
        k r10 = new k(r7);     // Catch: Throwable -> L32
        r10.a(r5, r6);     // Catch: Throwable -> L32
        AppLovinSdk r11 = new AppLovinSdk(r10);     // Catch: Throwable -> L32
        r10.a(r11);     // Catch: Throwable -> L32
        r6.attachAppLovinSdk(r10);     // Catch: Throwable -> L32
        r3.put(r5, r11);     // Catch: Throwable -> L32
        r8 = r11;
    L32:
        th = move-exception;
        throw th;
    L9:
        if (r5.equals(r1.getSdkKey()) == false) goto L13;
        AppLovinSdk r12 = instance;     // Catch: Throwable -> L35
        monitor-exit(r0);     // Catch: Throwable -> L35
        return r12;
    L35:
        th = move-exception;
        throw th;
    L39:
        throw new IllegalArgumentException("No context specified");
    L41:
        throw new IllegalArgumentException("No userSettings specified");
    }

    private static Collection<AppLovinSdk> getInstances() {
        AppLovinSdk r0 = instance;
        if (r0 != null) goto L5;
        Object r1 = sdkInstancesLock;
        monitor-enter(r1);
        Collection<AppLovinSdk> r2 = sdkInstances.values();     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return Arrays.asList(new AppLovinSdk[]{r0});
    }

    private static String getVersion() {
        return "12.5.0";
    }

    private static int getVersionCode() {
        return 12050099;
    }

    @Deprecated
    public static void initializeSdk(Context r1) {
        initializeSdk(r1, null);
    }

    @Deprecated
    public static void initializeSdk(Context r0, SdkInitializationListener r1) {
        if (r0 == null) goto L9;
        AppLovinSdk r2 = getInstance(r0);
        if (r2 == null) goto L6;
        r2.initializeSdk(r1);
        return;
    L6:
        t.h("AppLovinSdk", "Unable to initialize AppLovin SDK: SDK object not created");
        return;
    L9:
        throw new IllegalArgumentException("No context specified");
    }

    private void reinitialize(Boolean r6, Boolean r7, Boolean r8) {
        this.coreSdk.S0();
        this.coreSdk.P0();
        if (r6 == null) goto L8;
        this.coreSdk.L();
        if (t.a() == false) goto L7;
        this.coreSdk.L().d("AppLovinSdk", "Toggled 'huc' to " + r6);
    L7:
        getEventService().trackEvent("huc", CollectionUtils.map("value", r6.toString()));
    L8:
        if (r7 == null) goto L13;
        this.coreSdk.L();
        if (t.a() == false) goto L12;
        this.coreSdk.L().d("AppLovinSdk", "Toggled 'aru' to " + r7);
    L12:
        getEventService().trackEvent("aru", CollectionUtils.map("value", r7.toString()));
    L13:
        if (r8 == null) goto L19;
        this.coreSdk.L();
        if (t.a() == false) goto L17;
        this.coreSdk.L().d("AppLovinSdk", "Toggled 'dns' to " + r8);
    L17:
        getEventService().trackEvent("dns", CollectionUtils.map("value", r8.toString()));
        return;
    }

    static void reinitializeAll(Boolean r3, Boolean r4, Boolean r5) {
        Object r0 = sdkInstancesLock;
        monitor-enter(r0);
        Iterator<AppLovinSdk> r1 = getInstances().iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().reinitialize(r3, r4, r5);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public k a() {
        return this.coreSdk;
    }

    public AppLovinAdService getAdService() {
        return this.coreSdk.i();
    }

    public List<MaxMediatedNetworkInfo> getAvailableMediatedNetworks() {
        JSONArray r0 = ve.a(this.coreSdk);
        ArrayList r1 = new ArrayList(r0.length());
        int r2 = 0;
    L4:
        if (r2 >= r0.length()) goto L6;
        r1.add(new MaxMediatedNetworkInfoImpl(JsonUtils.getJSONObject(r0, r2, null)));
        r2 = r2 + 1;
        goto L4
    L6:
        return r1;
    }

    public AppLovinCmpService getCmpService() {
        return this.coreSdk.n();
    }

    public AppLovinSdkConfiguration getConfiguration() {
        return this.coreSdk.q();
    }

    public AppLovinEventService getEventService() {
        return this.coreSdk.C();
    }

    public String getMediationProvider() {
        return this.coreSdk.Q();
    }

    @Deprecated
    public AppLovinPostbackService getPostbackService() {
        return this.coreSdk.a0();
    }

    public String getSdkKey() {
        return this.coreSdk.d0();
    }

    public AppLovinSdkSettings getSettings() {
        return this.coreSdk.g0();
    }

    @Nullable
    public AppLovinTargetingData getTargetingData() {
        return this.coreSdk.j0();
    }

    @Deprecated
    public String getUserIdentifier() {
        return this.coreSdk.q0();
    }

    @Nullable
    public AppLovinUserSegment getUserSegment() {
        return this.coreSdk.r0();
    }

    public AppLovinUserService getUserService() {
        return this.coreSdk.s0();
    }

    public void initialize(AppLovinSdkInitializationConfiguration r2, @Nullable SdkInitializationListener r3) {
        this.coreSdk.a(r2, r3);
    }

    @Deprecated
    public void initializeSdk() {
    }

    @Deprecated
    public void initializeSdk(SdkInitializationListener r2) {
        this.coreSdk.a(r2);
    }

    public boolean isInitialized() {
        return this.coreSdk.y0();
    }

    @Deprecated
    public void setMediationProvider(String r2) {
        this.coreSdk.e(r2);
    }

    @Deprecated
    public void setPluginVersion(String r2) {
        this.coreSdk.f(r2);
    }

    @Deprecated
    public void setUserIdentifier(String r2) {
        this.coreSdk.g(r2);
    }

    public void showCreativeDebugger() {
        this.coreSdk.W0();
    }

    public void showMediationDebugger() {
        this.coreSdk.X0();
    }

    public void showMediationDebugger(@Nullable Map<String, List<?>> r2) {
        this.coreSdk.a(r2);
    }

    public String toString() {
        return "AppLovinSdk{sdkKey='" + getSdkKey() + "', isInitialized=" + isInitialized() + ", isFirstSession=" + this.coreSdk.z0() + '}';
    }
}
