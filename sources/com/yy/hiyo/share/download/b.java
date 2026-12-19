package com.yy.hiyo.share.download;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private Map<com.yy.hiyo.share.download.a, com.yy.hiyo.share.download.task.a> a;
    private com.yy.hiyo.share.download.task.b b;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.share.download.request.a b;
        final /* synthetic */ b c;

        /* JADX INFO: renamed from: com.yy.hiyo.share.download.b$a$a, reason: collision with other inner class name */
        class RunnableC2320a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2320a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.l("DownloadManager", "file exist, %s", new Object[]{this.a.b.b()});
                com.yy.hiyo.share.base.b r0 = this.a.b.a();
                if (r0 == null) goto L6;
                r0.onSuccess(this.a.b.d(), this.a.a);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.share.download.b$a$b, reason: collision with other inner class name */
        class RunnableC2321b implements Runnable {
            final /* synthetic */ a a;

            RunnableC2321b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.share.download.a r0 = this.a.b.b();
                com.yy.hiyo.share.download.task.a r1 = (com.yy.hiyo.share.download.task.a) b.a(this.a.c).get(r0);
                if (r1 != null) goto L5;
                r1 = new com.yy.hiyo.share.download.task.a(r0);
                r1.p(b.b(this.a.c));
                r1.h();
                b.a(this.a.c).put(r0, r1);
            L5:
                r1.f(this.a.b.a());
            }
        }

        a(b r1, String r2, com.yy.hiyo.share.download.request.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w1.l0(this.a) == false) goto L5;
            Runnable r0 = new RunnableC2320a(this);
        L6:
            com.yy.hiyo.share.base.common.a.a(r0);
            return;
        L5:
            r0 = new RunnableC2321b(this);
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.share.download.b$b, reason: collision with other inner class name */
    class C2322b implements com.yy.hiyo.share.download.task.b {
        final /* synthetic */ b a;

        C2322b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.download.task.b
        public void a(com.yy.hiyo.share.download.task.a r1) {
        }

        @Override // com.yy.hiyo.share.download.task.b
        public void b(com.yy.hiyo.share.download.task.a r2) {
            com.yy.hiyo.share.download.a r3 = r2.i();
            b.a(this.a).remove(r3);
        }
    }

    private static class c {
        private static b a;

        static {
            a = new b(null);
        }

        static /* synthetic */ b a() {
            return a;
        }
    }

    private b() {
        this.a = new HashMap();
    }

    /* synthetic */ b(a r1) {
        this();
    }

    static /* synthetic */ Map a(b r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.share.download.task.b b(b r0) {
        return r0.f();
    }

    private boolean c(com.yy.hiyo.share.download.request.a r2) {
        if (r2 != null) goto L4;
    L8:
        return false;
    L4:
        if (r.e(r2.d()) == true) goto L8;
        if (r.e(r2.c()) == true) goto L8;
        return true;
    }

    public static b e() {
        return c.a();
    }

    private com.yy.hiyo.share.download.task.b f() {
        if (this.b != null) goto L6;
        this.b = new C2322b(this);
    L6:
        return this.b;
    }

    public void d(com.yy.hiyo.share.download.request.a r3) {
        if (c(r3) == true) goto L6;
        m.d("DownloadManager", "download request incomplete", new Object[0]);
        return;
    L6:
        u.q(new a(this, r3.c(), r3));
    }
}
