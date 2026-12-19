package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.LazyInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c extends AGConnectServicesConfig {
    private final Context a;
    private final String b;
    private LazyInputStream c;
    private volatile d d;
    private final Object e;
    private AGCRoutePolicy f;
    private final Map<String, String> g;
    private volatile e h;

    public c(Context r2, String r3) {
        this.e = new Object();
        this.f = AGCRoutePolicy.UNKNOWN;
        this.g = new HashMap();
        this.a = r2;
        this.b = r3;
    }

    private static LazyInputStream a(final Context r1, final InputStream r2) {
        return new AnonymousClass1(r1, r2);
    }

    private static String a(String r3) {
        int r2 = 0;
        if (r3.length() <= 0) goto L8;
    L5:
        if (r3.charAt(r2) != '/') goto L8;
        r2 = r2 + 1;
    L8:
        return '/' + r3.substring(r2);
    }

    private void a() {
        if (this.d != null) goto L19;
        Object r0 = this.e;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L7:
        if (this.d != null) goto L13;
        LazyInputStream r1 = this.c;     // Catch: Throwable -> L16
        if (r1 == null) goto L11;
        this.d = new h(r1.loadInputStream());     // Catch: Throwable -> L16
        this.c.close();     // Catch: Throwable -> L16
        this.c = null;     // Catch: Throwable -> L16
    L12:
        this.h = new e(this.d);     // Catch: Throwable -> L16
        goto L13
    L11:
        this.d = new k(this.a, this.b);     // Catch: Throwable -> L16
    L13:
        b();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    }

    private String b(String r4) {
        Map<String, JsonProcessingFactory.JsonProcessor> r0 = JsonProcessingFactory.getProcessors();
        if (r0.containsKey(r4) == true) goto L5;
        return null;
    L5:
        JsonProcessingFactory.JsonProcessor r5 = r0.get(r4);
        if (r5 != null) goto L8;
        return null;
    L8:
        return r5.processOption(this);
    }

    private void b() {
        if (this.f == AGCRoutePolicy.UNKNOWN) goto L5;
        return;
    L5:
        if (this.d == null) goto L7;
        this.f = Utils.getRoutePolicyFromJson(this.d.a("/region", null), this.d.a("/agcgw/url", null));
        return;
    L7:
        Log.w("AGConnectServiceConfig", "get route fail , config not ready");
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public boolean getBoolean(String r2) {
        return getBoolean(r2, false);
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public boolean getBoolean(String r1, boolean r2) {
        return Boolean.parseBoolean(getString(r1, String.valueOf(r2)));
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public Context getContext() {
        return this.a;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getIdentifier() {
        return "DEFAULT_INSTANCE";
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public int getInt(String r2) {
        return getInt(r2, 0);
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public int getInt(String r2, int r3) {
        return Integer.parseInt(getString(r2, String.valueOf(r3)));
    L4:
        return r3;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getPackageName() {
        return this.b;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public AGCRoutePolicy getRoutePolicy() {
        if (this.f != null) goto L5;
        this.f = AGCRoutePolicy.UNKNOWN;
    L5:
        AGCRoutePolicy r0 = this.f;
        AGCRoutePolicy r1 = AGCRoutePolicy.UNKNOWN;
        if (r0 == r1) goto L8;
    L10:
        AGCRoutePolicy r2 = this.f;
        if (r2 != null) goto L14;
        return r1;
    L14:
        return r2;
    L8:
        if (this.d != null) goto L10;
        a();
        goto L10
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getString(String r2) {
        return getString(r2, null);
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getString(String r2, String r3) {
        if (r2 == null) goto L17;
        if (this.d != null) goto L6;
        a();
    L6:
        String r4 = a(r2);
        String r0 = this.g.get(r4);
        if (r0 == null) goto L9;
        return r0;
    L9:
        String r1 = b(r4);
        if (r1 == null) goto L12;
        return r1;
    L12:
        String r5 = this.d.a(r4, r3);
        if (e.a(r5) == true) goto L15;
        return r5;
    L15:
        return this.h.a(r5, r3);
    L17:
        throw new NullPointerException("path must not be null.");
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void overlayWith(LazyInputStream r1) {
        this.c = r1;
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void overlayWith(InputStream r2) {
        overlayWith(a(this.a, r2));
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void setParam(String r2, String r3) {
        this.g.put(Utils.fixPath(r2), r3);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void setRoutePolicy(AGCRoutePolicy r1) {
        this.f = r1;
    }
}
