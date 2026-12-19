package com.bykv.vk.openvk.preload.geckox.statistic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class a {
    private static final Map<Long, a> a = null;
    private final Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> b;

    static {
        a = new HashMap();
    }

    a() {
        this.b = new HashMap();
    }

    static a a(long r2) {
        Map<Long, a> r0 = a;
        monitor-enter(r0);
        a r1 = r0.get(Long.valueOf(r2));     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new a();     // Catch: Throwable -> L9
        r0.put(Long.valueOf(r2), r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    final com.bykv.vk.openvk.preload.geckox.statistic.model.a a(String r4) {
        Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> r0 = this.b;
        monitor-enter(r0);
        com.bykv.vk.openvk.preload.geckox.statistic.model.a r1 = this.b.get(r4);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new com.bykv.vk.openvk.preload.geckox.statistic.model.a();     // Catch: Throwable -> L9
        this.b.put(r4, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    final List<com.bykv.vk.openvk.preload.geckox.statistic.model.a> a() {
        Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> r0 = this.b;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.b.values());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
