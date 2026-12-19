package com.huawei.agconnect.core.a;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.impl.Utils;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.service.auth.AuthProvider;
import com.huawei.agconnect.core.service.auth.CredentialsProvider;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b extends AGConnectInstance {
    private static List<Service> a;
    private static final Object b = null;
    private static final Map<String, AGConnectInstance> c = null;
    private static String d;
    private final AGConnectOptions e;
    private final d f;
    private final d g;

    static {
        b = new Object();
        c = new HashMap();
    }

    public b(AGConnectOptions r4) {
        this.e = r4;
        if (a != null) goto L5;
        Log.e("AGConnectInstance", "please call `initialize()` first");
    L5:
        this.f = new d(a, r4.getContext());
        d r0 = new d(null, r4.getContext());
        this.g = r0;
        if ((r4 instanceof com.huawei.agconnect.config.impl.b) == false) goto L9;
        r0.a(((com.huawei.agconnect.config.impl.b) r4).a(), r4.getContext());
        return;
    }

    public static AGConnectInstance a() {
        String r0 = d;
        if (r0 != null) goto L6;
        r0 = "DEFAULT_INSTANCE";
    L6:
        return a(r0);
    }

    public static AGConnectInstance a(AGConnectOptions r1) {
        return a(r1, false);
    }

    private static AGConnectInstance a(AGConnectOptions r3, boolean r4) {
        Object r0 = b;
        monitor-enter(r0);
        Map<String, AGConnectInstance> r1 = c;     // Catch: Throwable -> L10
        AGConnectInstance r2 = r1.get(r3.getIdentifier());     // Catch: Throwable -> L10
        if (r2 == null) goto L7;
        if (r4 == true) goto L7;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r2;
    L7:
        r2 = new b(r3);     // Catch: Throwable -> L10
        r1.put(r3.getIdentifier(), r2);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static AGConnectInstance a(String r5) {
        Object r0 = b;
        monitor-enter(r0);
        AGConnectInstance r1 = c.get(r5);     // Catch: Throwable -> L12
        if (r1 == null) goto L7;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L7:
        if ("DEFAULT_INSTANCE".equals(r5) == false) goto L9;
        Log.w("AGC_Instance", "please call `initialize()` first");     // Catch: Throwable -> L12
        goto L10
    L9:
        Log.w("AGC_Instance", "not find instance for : " + r5);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public static synchronized void a(Context r2) {
        monitor-enter(b.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (c.size() <= 0) goto L9;
        Log.w("AGC_Instance", "Repeated invoking initialize");     // Catch: Throwable -> L12
        monitor-exit(b.class);
        return;
    L9:
        a(r2, AGConnectServicesConfig.fromContext(r2));     // Catch: Throwable -> L12
        monitor-exit(b.class);
    }

    private static synchronized void a(Context r3, AGConnectOptions r4) {
        monitor-enter(b.class);
        Context r1 = r3.getApplicationContext();     // Catch: Throwable -> L14
        if (r1 != null) goto L7;
        Log.w("AGC_Instance", "context.getApplicationContext null");     // Catch: Throwable -> L14
    L8:
        b();     // Catch: Throwable -> L14
        c();     // Catch: Throwable -> L14
        com.huawei.agconnect.config.impl.a.a(r3);     // Catch: Throwable -> L14
        if (a != null) goto L11;
        a = new c(r3).a();     // Catch: Throwable -> L14
    L11:
        a(r4, true);     // Catch: Throwable -> L14
        d = r4.getIdentifier();     // Catch: Throwable -> L14
        Log.i("AGC_Instance", "AGC SDK initialize end, default route:" + r4.getRoutePolicy().getRouteName());     // Catch: Throwable -> L14
        a.a();     // Catch: Throwable -> L14
        monitor-exit(b.class);
        return;
    L7:
        r3 = r1;
    L14:
        th = move-exception;
        throw th;
    }

    public static synchronized void a(Context r1, AGConnectOptionsBuilder r2) {
        monitor-enter(b.class);
        b(r1, r2);     // Catch: Throwable -> L7
        a(r1, r2.build(r1));     // Catch: Throwable -> L7
        monitor-exit(b.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void b() {
        JsonProcessingFactory.registerProcessor("/agcgw/url", new AnonymousClass1());
        JsonProcessingFactory.registerProcessor("/agcgw/backurl", new AnonymousClass2());
    }

    private static void b(Context r3, AGConnectOptionsBuilder r4) {
        AGConnectServicesConfig r5 = AGConnectServicesConfig.fromContext(r3);
        if (r4.getInputStream() != null) goto L15;
    L7:
        Iterator<Map.Entry<String, String>> r0 = r4.getCustomConfigMap().entrySet().iterator();
    L9:
        if (r0.hasNext() == false) goto L12;
        Map.Entry<String, String> r1 = r0.next();
        r5.setParam(r1.getKey(), r1.getValue());
        goto L9
    L12:
        if (r4.getRoutePolicy() == AGCRoutePolicy.UNKNOWN) goto L18;
        r5.setRoutePolicy(r4.getRoutePolicy());
        return;
    L18:
        return;
    L15:
        String r2 = Utils.toString(r4.getInputStream(), "UTF-8");     // Catch: IOException -> L6
        r4.getInputStream().reset();     // Catch: IOException -> L6
        r5.overlayWith(new ByteArrayInputStream(r2.getBytes(Charset.forName("UTF-8"))));     // Catch: IOException -> L6
    L6:
        Log.e("AGC_Instance", "input stream set to AGConnectServicesConfig fail");
        goto L7
    }

    private static void c() {
        JsonProcessingFactory.registerProcessor("/service/analytics/collector_url", new AnonymousClass3());
    }

    public void a(final CustomAuthProvider r3) {
        Service r4 = Service.builder(AuthProvider.class, new AnonymousClass5(this, r3)).build();
        this.g.a(Collections.singletonList(r4), this.e.getContext());
    }

    public void a(final CustomCredentialsProvider r3) {
        Service r4 = Service.builder(CredentialsProvider.class, new AnonymousClass4(this, r3)).build();
        this.g.a(Collections.singletonList(r4), this.e.getContext());
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public Context getContext() {
        return this.e.getContext();
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public String getIdentifier() {
        return this.e.getIdentifier();
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public AGConnectOptions getOptions() {
        return this.e;
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public <T> T getService(Class<? super T> r2) {
        T r0 = (T) this.g.a(this, r2);
        if (r0 == null) goto L6;
        return r0;
    L6:
        return (T) this.f.a(this, r2);
    }
}
