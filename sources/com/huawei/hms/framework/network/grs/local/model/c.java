package com.huawei.hms.framework.network.grs.local.model;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private String a;
    private final Map<String, d> b;
    private List<b> c;

    public c() {
        this.b = new ConcurrentHashMap(16);
        this.c = new ArrayList(16);
    }

    public d a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        Logger.w("Service", "In servings.getServing(String groupId), the groupId is Empty or null");
        return null;
    L7:
        return this.b.get(r2);
    }

    public List<b> a() {
        return this.c;
    }

    public void a(String r2, d r3) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        if (r3 == null) goto L8;
        this.b.put(r2, r3);
        return;
    L8:
        return;
    }

    public void a(List<b> r1) {
        this.c = r1;
    }

    public String b() {
        return this.a;
    }

    public void b(String r1) {
    }

    public void c(String r1) {
        this.a = r1;
    }
}
