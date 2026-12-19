package com.bykv.vk.openvk.preload.geckox.e;

import com.bykv.vk.openvk.preload.b.d;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final Map<Class<? extends d<?, ?>>, com.bykv.vk.openvk.preload.b.b.b> a;

    public b() {
        this.a = new HashMap();
    }

    public final com.bykv.vk.openvk.preload.b.b.a a(Class<? extends d<?, ?>> r3) {
        Map<Class<? extends d<?, ?>>, com.bykv.vk.openvk.preload.b.b.b> r0 = this.a;
        monitor-enter(r0);
        com.bykv.vk.openvk.preload.b.b.b r4 = this.a.get(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final void a(Class<? extends d<?, ?>> r4, com.bykv.vk.openvk.preload.b.b.a r5) {
        Map<Class<? extends d<?, ?>>, com.bykv.vk.openvk.preload.b.b.b> r0 = this.a;
        monitor-enter(r0);
        com.bykv.vk.openvk.preload.b.b.b r1 = this.a.get(r4);     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        r1 = new com.bykv.vk.openvk.preload.b.b.b(new com.bykv.vk.openvk.preload.b.b.a[0]);     // Catch: Throwable -> L10
        this.a.put(r4, r1);     // Catch: Throwable -> L10
    L7:
        r1.a(r5);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
