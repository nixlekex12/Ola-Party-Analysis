package com.yy.hiidostatis.message.monitor;

import com.yy.hiidostatis.message.c;
import com.yy.hiidostatis.provider.b;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class a implements c {
    private final ConcurrentHashMap<String, C1025a> a;
    private b b;
    private int c;

    /* JADX INFO: renamed from: com.yy.hiidostatis.message.monitor.a$a, reason: collision with other inner class name */
    private static class C1025a {
        private String a;
        private String b;
        private AtomicLong c;
        private AtomicInteger d;

        C1025a(String r3) {
            this.a = r3;
            this.b = r3 + "_auid";
            this.c = new AtomicLong(com.yy.hiidostatis.message.utils.a.g().c(this.b));
            this.d = new AtomicInteger();
        }

        long a() {
            return this.c.get();
        }

        String b() {
            return this.b;
        }

        long c() {
            return this.c.incrementAndGet();
        }

        int d() {
            return this.d.incrementAndGet();
        }
    }

    public a(b r4) {
        this.b = r4;
        this.a = new ConcurrentHashMap();
        this.c = com.yy.hiidostatis.message.utils.a.g().b("hiido_process_id", 1);
        com.yy.hiidostatis.message.utils.a.g().e("hiido_process_id", this.c + 1);
    }

    private C1025a d(String r4) {
        C1025a r0 = this.a.get(r4);
        if (r0 != null) goto L14;
        ConcurrentHashMap<String, C1025a> r1 = this.a;
        monitor-enter(r1);
        r0 = this.a.get(r4);     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new C1025a(r4);     // Catch: Throwable -> L11
        this.a.put(r4, r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        return r0;
    }

    private synchronized void e(C1025a r5) {
        monitor-enter(this);
        com.yy.hiidostatis.message.utils.a.g().f(r5.b(), r5.a());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiidostatis.message.c
    public int a(String r1) {
        return d(r1).d();
    }

    @Override // com.yy.hiidostatis.message.c
    public int b() {
        return this.c;
    }

    @Override // com.yy.hiidostatis.message.c
    public long c(String r3) {
        C1025a r4 = d(r3);
        long r0 = r4.c();
        e(r4);
        return r0;
    }

    @Override // com.yy.hiidostatis.message.c
    public void commit() {
        com.yy.hiidostatis.message.utils.a.g().a();
    }
}
