package com.huawei.agconnect;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.core.a.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AGConnectInstance {
    public AGConnectInstance() {
    }

    public static AGConnectInstance buildInstance(AGConnectOptions r0) {
        return b.a(r0);
    }

    public static AGConnectInstance getInstance() {
        return b.a();
    }

    public static AGConnectInstance getInstance(String r0) {
        return b.a(r0);
    }

    public static synchronized void initialize(Context r3) {
        monitor-enter(AGConnectInstance.class);
        Log.i("AGConnectInstance", "AGConnectInstance#initialize");     // Catch: Throwable -> L7
        b.a(r3);     // Catch: Throwable -> L7
        monitor-exit(AGConnectInstance.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void initialize(Context r3, AGConnectOptionsBuilder r4) {
        monitor-enter(AGConnectInstance.class);
        Log.i("AGConnectInstance", "AGConnectInstance#initialize with options");     // Catch: Throwable -> L7
        b.a(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(AGConnectInstance.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public abstract Context getContext();

    public abstract String getIdentifier();

    public abstract AGConnectOptions getOptions();

    public abstract <T> T getService(Class<? super T> r1);
}
