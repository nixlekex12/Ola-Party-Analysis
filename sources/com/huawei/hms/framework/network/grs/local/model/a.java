package com.huawei.hms.framework.network.grs.local.model;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private String a;
    private final Map<String, c> b;

    public a() {
        this.b = new ConcurrentHashMap(16);
    }

    public c a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        Logger.w("ApplicationBean", "In getServing(String serviceName), the serviceName is Empty or null");
        return null;
    L7:
        return this.b.get(r2);
    }

    public void a() {
        Map<String, c> r0 = this.b;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public void a(long r1) {
    }

    public void a(String r2, c r3) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        if (r3 == null) goto L8;
        this.b.put(r2, r3);
        return;
    L8:
        return;
    }

    public String b() {
        return this.a;
    }

    public void b(String r1) {
        this.a = r1;
    }
}
