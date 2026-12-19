package com.yy.gslbsdk.statistic;

import com.yy.gslbsdk.cache.DataCacheMgr;
import com.yy.gslbsdk.util.g;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public a() {
        this.a = g.a(com.yy.gslbsdk.util.c.b);
        this.b = g.a(DataCacheMgr.INSTANCE.getIdentity(com.yy.gslbsdk.util.c.a));
        this.c = g.a(com.yy.gslbsdk.util.c.e);
        this.d = g.a(com.yy.gslbsdk.util.c.f);
        this.e = g.a("3.5.2-duowan-abroad");
        this.f = "andr";
        this.g = g.a(com.yy.gslbsdk.util.c.c);
    }

    public Map<String, String> a() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("appId", this.a);
        r0.put("gslbId", this.b);
        r0.put("countryCode", this.c);
        r0.put("regionCode", this.d);
        r0.put("sdkVersion", this.e);
        r0.put("platform", this.f);
        r0.put("devId", this.g);
        return r0;
    }
}
