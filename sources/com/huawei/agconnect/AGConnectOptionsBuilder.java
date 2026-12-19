package com.huawei.agconnect;

import android.content.Context;
import com.huawei.agconnect.config.impl.b;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.service.auth.AuthProvider;
import com.huawei.agconnect.core.service.auth.CredentialsProvider;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class AGConnectOptionsBuilder {
    private final Map<String, String> customConfigMap;
    private final List<Service> customServices;
    private InputStream inputStream;
    private String packageName;
    private AGCRoutePolicy routePolicy;

    public AGConnectOptionsBuilder() {
        this.routePolicy = AGCRoutePolicy.UNKNOWN;
        this.customConfigMap = new HashMap();
        this.customServices = new ArrayList();
    }

    public AGConnectOptions build(Context r10) {
        return new b(r10, this.packageName, this.routePolicy, this.inputStream, this.customConfigMap, this.customServices, null);
    }

    public AGConnectOptions build(Context r10, String r11) {
        return new b(r10, this.packageName, this.routePolicy, this.inputStream, this.customConfigMap, this.customServices, r11);
    }

    public Map<String, String> getCustomConfigMap() {
        return new HashMap(this.customConfigMap);
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public AGCRoutePolicy getRoutePolicy() {
        return this.routePolicy;
    }

    public AGConnectOptionsBuilder setApiKey(String r3) {
        this.customConfigMap.put("/client/api_key", r3);
        return this;
    }

    public AGConnectOptionsBuilder setAppId(String r3) {
        this.customConfigMap.put("/client/app_id", r3);
        return this;
    }

    public AGConnectOptionsBuilder setCPId(String r3) {
        this.customConfigMap.put("/client/cp_id", r3);
        return this;
    }

    public AGConnectOptionsBuilder setClientId(String r3) {
        this.customConfigMap.put("/client/client_id", r3);
        return this;
    }

    public AGConnectOptionsBuilder setClientSecret(String r3) {
        this.customConfigMap.put("/client/client_secret", r3);
        return this;
    }

    public AGConnectOptionsBuilder setCustomAuthProvider(final CustomAuthProvider r3) {
        if (r3 == null) goto L4;
        Service r4 = Service.builder(AuthProvider.class, new AnonymousClass2(this, r3)).build();
        this.customServices.add(r4);
    L4:
        return this;
    }

    public AGConnectOptionsBuilder setCustomCredentialProvider(final CustomCredentialsProvider r3) {
        if (r3 == null) goto L4;
        Service r4 = Service.builder(CredentialsProvider.class, new AnonymousClass1(this, r3)).build();
        this.customServices.add(r4);
    L4:
        return this;
    }

    public AGConnectOptionsBuilder setCustomValue(String r2, String r3) {
        this.customConfigMap.put(r2, r3);
        return this;
    }

    public AGConnectOptionsBuilder setInputStream(InputStream r1) {
        this.inputStream = r1;
        return this;
    }

    public AGConnectOptionsBuilder setPackageName(String r1) {
        this.packageName = r1;
        return this;
    }

    public AGConnectOptionsBuilder setProductId(String r3) {
        this.customConfigMap.put("/client/product_id", r3);
        return this;
    }

    public AGConnectOptionsBuilder setRoutePolicy(AGCRoutePolicy r1) {
        this.routePolicy = r1;
        return this;
    }
}
