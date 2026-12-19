package com.huawei.agconnect.config.impl;

import android.content.Context;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.core.Service;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b implements AGConnectOptions {
    private final String a;
    private final Context b;
    private final String c;
    private final AGCRoutePolicy d;
    private final d e;
    private final e f;
    private final Map<String, String> g;
    private final List<Service> h;
    private final Map<String, String> i;

    public b(Context r2, String r3, AGCRoutePolicy r4, InputStream r5, Map<String, String> r6, List<Service> r7, String r8) {
        this.i = new HashMap();
        if (r2.getApplicationContext() == null) goto L5;
        r2 = r2.getApplicationContext();
    L5:
        this.b = r2;
        if (r3 != null) goto L8;
        r3 = r2.getPackageName();
    L8:
        this.c = r3;
        if (r5 == null) goto L11;
        this.e = new h(r5, r3);
        Utils.closeQuietly(r5);
    L12:
        this.f = new e(this.e);
        AGCRoutePolicy r9 = AGCRoutePolicy.UNKNOWN;
        if (r4 != r9) goto L15;
    L19:
        if (r4 == null) goto L21;
        if (r4 == r9) goto L21;
    L22:
        this.d = r4;
        this.g = Utils.fixKeyPathMap(r6);
        this.h = r7;
        if (r8 != null) goto L26;
        r8 = b();
    L26:
        this.a = r8;
        return;
    L21:
        r4 = Utils.getRoutePolicyFromJson(this.e.a("/region", null), this.e.a("/agcgw/url", null));
        goto L22
    L15:
        if ("1.0".equals(this.e.a("/configuration_version", null)) == false) goto L19;
        throw new RuntimeException("The file version does not match,please download the latest agconnect-services.json from the AGC website.");
    L11:
        this.e = new k(r2, r3);
        goto L12
    }

    private String a(String r4) {
        Map<String, JsonProcessingFactory.JsonProcessor> r0 = JsonProcessingFactory.getProcessors();
        if (r0.containsKey(r4) == true) goto L6;
        return null;
    L6:
        if (this.i.containsKey(r4) == true) goto L8;
        JsonProcessingFactory.JsonProcessor r1 = r0.get(r4);
        if (r1 != null) goto L12;
        return null;
    L12:
        String r2 = r1.processOption(this);
        this.i.put(r4, r2);
        return r2;
    L8:
        return this.i.get(r4);
    }

    private String b() {
        return String.valueOf(("{packageName='" + this.c + "', routePolicy=" + this.d + ", reader=" + this.e.toString().hashCode() + ", customConfigMap=" + new JSONObject(this.g).toString().hashCode() + '}').hashCode());
    }

    public List<Service> a() {
        return this.h;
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
        return this.b;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getIdentifier() {
        return this.a;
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
        return this.c;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public AGCRoutePolicy getRoutePolicy() {
        AGCRoutePolicy r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return AGCRoutePolicy.UNKNOWN;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getString(String r2) {
        return getString(r2, null);
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public String getString(String r2, String r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        String r4 = Utils.fixPath(r2);
        String r0 = this.g.get(r4);
        if (r0 == null) goto L7;
        return r0;
    L7:
        String r1 = a(r4);
        if (r1 == null) goto L10;
        return r1;
    L10:
        String r5 = this.e.a(r4, r3);
        if (e.a(r5) == true) goto L13;
        return r5;
    L13:
        return this.f.a(r5, r3);
    }
}
