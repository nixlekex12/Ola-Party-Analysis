package com.huawei.hms.activity.internal;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ForegroundBusResponseMgr {
    private static final ForegroundBusResponseMgr INSTANCE = null;
    private final Map<String, BusResponseCallback> callbackMap;

    static {
        INSTANCE = new ForegroundBusResponseMgr();
    }

    public ForegroundBusResponseMgr() {
        this.callbackMap = new HashMap();
    }

    public static ForegroundBusResponseMgr getInstance() {
        return INSTANCE;
    }

    public BusResponseCallback get(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        Map<String, BusResponseCallback> r0 = this.callbackMap;
        monitor-enter(r0);
        BusResponseCallback r4 = this.callbackMap.get(r3);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r4;
    L11:
        th = move-exception;
        throw th;
    }

    public void registerObserver(String r3, BusResponseCallback r4) {
        if (TextUtils.isEmpty(r3) == true) goto L16;
        if (r4 == null) goto L19;
        Map<String, BusResponseCallback> r0 = this.callbackMap;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (this.callbackMap.containsKey(r3) == true) goto L11;
        this.callbackMap.put(r3, r4);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L19:
        return;
    }

    public void unRegisterObserver(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        Map<String, BusResponseCallback> r0 = this.callbackMap;
        monitor-enter(r0);
        this.callbackMap.remove(r3);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
