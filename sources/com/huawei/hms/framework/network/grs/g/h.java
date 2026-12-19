package com.huawei.hms.framework.network.grs.g;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    private final ExecutorService a;
    private final Map<String, com.huawei.hms.framework.network.grs.g.k.b> b;
    private final Object c;
    private com.huawei.hms.framework.network.grs.e.a d;

    class a implements Callable<d> {
        final /* synthetic */ com.huawei.hms.framework.network.grs.g.k.c a;
        final /* synthetic */ String b;
        final /* synthetic */ com.huawei.hms.framework.network.grs.e.c c;
        final /* synthetic */ h d;

        a(h r1, com.huawei.hms.framework.network.grs.g.k.c r2, String r3, com.huawei.hms.framework.network.grs.e.c r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d call() {
            return new c(this.a, h.b(this.d)).a(h.a(this.d), this.b, this.c);
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ d call() {
            return call();
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.huawei.hms.framework.network.grs.g.k.c a;
        final /* synthetic */ String b;
        final /* synthetic */ com.huawei.hms.framework.network.grs.e.c c;
        final /* synthetic */ com.huawei.hms.framework.network.grs.b d;
        final /* synthetic */ h e;

        b(h r1, com.huawei.hms.framework.network.grs.g.k.c r2, String r3, com.huawei.hms.framework.network.grs.e.c r4, com.huawei.hms.framework.network.grs.b r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            h r0 = this.e;
            h.a(r0, r0.a(this.a, this.b, this.c), this.d);
        }
    }

    public h() {
        this.a = ExecutorsUtils.newCachedThreadPool("GRS_RequestController-Task");
        this.b = new ConcurrentHashMap(16);
        this.c = new Object();
    }

    static /* synthetic */ ExecutorService a(h r0) {
        return r0.a;
    }

    private void a(d r3, com.huawei.hms.framework.network.grs.b r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r3 != null) goto L6;
        Logger.v("RequestController", "GrsResponse is null");
        r4.a();
        return;
    L6:
        Logger.v("RequestController", "GrsResponse is not null");
        r4.a(r3);
    }

    static /* synthetic */ void a(h r0, d r1, com.huawei.hms.framework.network.grs.b r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ com.huawei.hms.framework.network.grs.e.a b(h r0) {
        return r0.d;
    }

    public d a(com.huawei.hms.framework.network.grs.g.k.c r7, String r8, com.huawei.hms.framework.network.grs.e.c r9) {
        Logger.d("RequestController", "request to server with service name is: " + r8);
        String r0 = r7.b().getGrsParasKey(true, true, r7.a());
        Logger.v("RequestController", "request spUrlKey: " + r0);
        Object r1 = this.c;
        monitor-enter(r1);
    L32:
        th = move-exception;
        throw th;
    L5:
        if (NetworkUtil.isNetworkAvailable(r7.a()) == true) goto L8;
        monitor-exit(r1);     // Catch: Throwable -> L32
        return null;
    L8:
        com.huawei.hms.framework.network.grs.h.d.a r2 = com.huawei.hms.framework.network.grs.h.d.a(r0);     // Catch: Throwable -> L32
        com.huawei.hms.framework.network.grs.g.k.b r4 = this.b.get(r0);     // Catch: Throwable -> L32
        if (r4 != null) goto L11;
    L14:
        if (r2 != null) goto L16;
    L20:
        Logger.d("RequestController", "hitGrsRequestBean == null or request block is released.");     // Catch: Throwable -> L32
        Future<d> r10 = this.a.submit(new a(this, r7, r8, r9));     // Catch: Throwable -> L32
        this.b.put(r0, new com.huawei.hms.framework.network.grs.g.k.b(r10));     // Catch: Throwable -> L32
    L21:
        monitor-exit(r1);     // Catch: Throwable -> L32
        return r10.get();
    L24:
        e = e;
        String r11 = "RequestController";
        String r12 = "when check result, find InterruptedException, check others";
    L30:
        Logger.w(r11, r12, e);
        return null;
    L28:
        e = e;
        r11 = "RequestController";
        r12 = "when check result, find CancellationException, check others";
    L26:
        e = e;
        r11 = "RequestController";
        r12 = "when check result, find ExecutionException, check others";
        goto L30
    L16:
        if (r2.a() == false) goto L20;
        monitor-exit(r1);     // Catch: Throwable -> L32
        return null;
    L11:
        if (r4.b() == false) goto L14;
        r10 = r4.a();     // Catch: Throwable -> L32
        goto L21
    }

    public void a(com.huawei.hms.framework.network.grs.e.a r1) {
        this.d = r1;
    }

    public void a(com.huawei.hms.framework.network.grs.g.k.c r9, com.huawei.hms.framework.network.grs.b r10, String r11, com.huawei.hms.framework.network.grs.e.c r12) {
        this.a.execute(new b(this, r9, r11, r12, r10));
    }

    public void a(String r3) {
        Object r0 = this.c;
        monitor-enter(r0);
        this.b.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
