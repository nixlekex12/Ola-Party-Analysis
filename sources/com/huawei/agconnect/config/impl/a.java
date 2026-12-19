package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.AGConnectApp;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a extends AGConnectApp {
    private static final Map<String, AGConnectApp> a = null;
    private static final Object b = null;
    private static String c;
    private AGConnectServicesConfig d;

    static {
        a = new HashMap();
        b = new Object();
    }

    private a(Context r1, String r2) {
        this.d = AGConnectServicesConfig.fromContext(r1, r2);
    }

    public static AGConnectApp a() {
        return a(c);
    }

    public static AGConnectApp a(Context r1) {
        Context r0 = r1.getApplicationContext();
        if (r0 == null) goto L6;
        r1 = r0;
    L6:
        String r2 = r1.getPackageName();
        c = r2;
        return a(r1, r2);
    }

    public static AGConnectApp a(Context r4, String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L15;
        Object r0 = b;
        monitor-enter(r0);
        Map<String, AGConnectApp> r1 = a;     // Catch: Throwable -> L11
        AGConnectApp r2 = r1.get(r5);     // Catch: Throwable -> L11
        if (r2 != null) goto L9;
        r1.put(r5, new a(r4, r5));     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L15:
        throw new IllegalArgumentException("packageName can not be empty");
    }

    public static AGConnectApp a(String r2) {
        Object r0 = b;
        monitor-enter(r0);
        AGConnectApp r3 = a.get(r2);     // Catch: Throwable -> L10
        if (r3 == null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r3;
    L9:
        throw new IllegalStateException("you should call AGConnectApp.initialize first");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setApiKey(String r3) {
        this.d.setParam("/client/api_key", r3);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setAppId(String r3) {
        this.d.setParam("/client/app_id", r3);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setClientId(String r3) {
        this.d.setParam("/client/client_id", r3);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setClientSecret(String r3) {
        this.d.setParam("/client/client_secret", r3);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setCpId(String r3) {
        this.d.setParam("/client/cp_id", r3);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setCustomAuthProvider(CustomAuthProvider r2) {
        ((com.huawei.agconnect.core.a.b) AGConnectInstance.getInstance()).a(r2);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setCustomCredentialsProvider(CustomCredentialsProvider r2) {
        ((com.huawei.agconnect.core.a.b) AGConnectInstance.getInstance()).a(r2);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setParam(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        this.d.setParam(r2, r3);
        return;
    L7:
        throw new IllegalArgumentException("path can not be empty");
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setProductId(String r3) {
        this.d.setParam("/client/product_id", r3);
    }
}
