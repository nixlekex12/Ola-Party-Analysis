package com.tradplus.ads.base.network;

import android.text.TextUtils;
import com.tradplus.ads.base.network.response.UserDataInfo;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class TTDUtilManager {
    private static TTDUtilManager instance;
    private UserDataInfo userDataInfo;

    public TTDUtilManager() {
    }

    public static TTDUtilManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TTDUtilManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TTDUtilManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TTDUtilManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public String getTTDToken() {
        UserDataInfo r0 = this.userDataInfo;
        if (r0 != null) goto L5;
    L21:
        Class<?> r1 = Class.forName("com.data.uid2.adapter.TTDUID2Manager");     // Catch: Throwable -> L17
        Object r2 = r1.getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L17
        Method[] r3 = r1.getDeclaredMethods();     // Catch: Throwable -> L17
        int r4 = r3.length;     // Catch: Throwable -> L17
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L19;
        Method r6 = r3[r5];     // Catch: Throwable -> L17
        r6.setAccessible(true);     // Catch: Throwable -> L17
        if ("getAdvertisingToken".equals(r6.getName()) == true) goto L12;
        r5 = r5 + 1;
        goto L9
    L12:
        Object r7 = r6.invoke(r2, new Object[0]);     // Catch: Throwable -> L17
        if ((r7 instanceof String) == false) goto L19;
        return (String) r7;
    L19:
        return "";
    L17:
        th = move-exception;
        th.printStackTrace();
        goto L19
    L5:
        if (TextUtils.isEmpty(r0.getAdvertisingToken()) == true) goto L21;
        return this.userDataInfo.getAdvertisingToken();
    }

    public void setUserDataInfo(UserDataInfo r1) {
        this.userDataInfo = r1;
    }
}
