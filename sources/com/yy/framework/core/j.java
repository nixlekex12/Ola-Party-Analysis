package com.yy.framework.core;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class j implements q {
    private final Map<Class<? extends b>, p<? extends b>> a;

    public j() {
        this.a = new ConcurrentHashMap();
    }

    @Override // com.yy.framework.core.q
    public <T extends b> void a(Class<T> r2, p<T> r3) {
        this.a.put(r2, r3);
    }

    @Override // com.yy.framework.core.q
    public b b(Class<? extends b> r2, m r3) {
        p<? extends b> r4 = this.a.get(r2);
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.a(r3);
    }
}
