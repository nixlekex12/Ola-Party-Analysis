package com.huawei.agconnect.config;

import android.content.Context;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.config.impl.c;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class AGConnectServicesConfig implements AGConnectOptions {
    private static final Map<String, AGConnectServicesConfig> INSTANCES = null;
    private static final Object INSTANCES_LOCK = null;

    static {
        INSTANCES = new HashMap();
        INSTANCES_LOCK = new Object();
    }

    public AGConnectServicesConfig() {
    }

    public static AGConnectServicesConfig fromContext(Context r1) {
        Context r0 = r1.getApplicationContext();
        if (r0 == null) goto L7;
        r1 = r0;
    L7:
        return fromContext(r1, r1.getPackageName());
    }

    public static AGConnectServicesConfig fromContext(Context r3, String r4) {
        Object r0 = INSTANCES_LOCK;
        monitor-enter(r0);
        Map<String, AGConnectServicesConfig> r1 = INSTANCES;     // Catch: Throwable -> L9
        AGConnectServicesConfig r2 = r1.get(r4);     // Catch: Throwable -> L9
        if (r2 != null) goto L7;
        r2 = new c(r3, r4);     // Catch: Throwable -> L9
        r1.put(r4, r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r2;
    L9:
        th = move-exception;
        throw th;
    }

    public abstract void overlayWith(LazyInputStream r1);

    public abstract void overlayWith(InputStream r1);

    public abstract void setParam(String r1, String r2);

    public abstract void setRoutePolicy(AGCRoutePolicy r1);
}
