package com.huawei.hms.framework.network.grs.g.k;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private final GrsBaseInfo a;
    private final Context b;
    private final Set<String> c;

    public c(GrsBaseInfo r2, Context r3) {
        this.c = new HashSet();
        this.a = r2;
        this.b = r3;
    }

    private String e() {
        Set<String> r0 = com.huawei.hms.framework.network.grs.f.b.a(this.b.getPackageName(), this.a).b();
        if (r0.isEmpty() == false) goto L5;
        return "";
    L5:
        JSONObject r1 = new JSONObject();
        JSONArray r3 = new JSONArray();
        Iterator<String> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L13;
        r3.put(r2.next());
        goto L7
    L13:
        r1.put("services", r3);     // Catch: JSONException -> L12
        Logger.i("GrsRequestInfo", "post service list is:%s", new Object[]{r1.toString()});
        return r1.toString();
    L12:
        return "";
    }

    private String f() {
        Logger.v("GrsRequestInfo", "getGeoipService enter");
        JSONObject r1 = new JSONObject();
        JSONArray r2 = new JSONArray();
        Iterator<String> r3 = this.c.iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        r2.put(r3.next());
        goto L4
    L11:
        r1.put("services", r2);     // Catch: JSONException -> L9
        Logger.v("GrsRequestInfo", "post query service list is:%s", new Object[]{r1.toString()});
        return r1.toString();
    L9:
        return "";
    }

    public Context a() {
        return this.b;
    }

    public void a(String r2) {
        this.c.add(r2);
    }

    public GrsBaseInfo b() {
        return this.a;
    }

    public String c() {
        if (this.c.size() != 0) goto L7;
        return e();
    L7:
        return f();
    }

    public Set<String> d() {
        return this.c;
    }
}
