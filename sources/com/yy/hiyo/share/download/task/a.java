package com.yy.hiyo.share.download.task;

import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.r1;
import com.yy.appbase.http.HttpUtil;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private com.yy.hiyo.share.download.a a;
    private String b;
    private List<com.yy.hiyo.share.base.b> c;
    private com.yy.hiyo.share.download.task.b d;

    /* JADX INFO: renamed from: com.yy.hiyo.share.download.task.a$a, reason: collision with other inner class name */
    class C2324a implements h<File> {
        final /* synthetic */ a a;

        C2324a(a r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(g<File> r4, Throwable r5) {
            m.d("DownloadTask", "download error, %s", new Object[]{a.a(this.a)});
            com.yy.base.featurelog.d.a("FTQuicFileDownload", "share download task error e = " + r5, new Object[0]);
            a.c(this.a);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(g<File> r3, r1<File> r4) {
            m.l("DownloadTask", "download success, %s", new Object[]{a.a(this.a)});
            com.yy.base.featurelog.d.a("FTQuicFileDownload", "share download task success, downloadInfo = " + a.a(this.a), new Object[0]);
            a.b(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = a.d(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.share.base.b) r0.next()).onFail(a.a(this.a).b());
            goto L4
        L6:
            this.a.n();
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.share.download.task.a$c$a, reason: collision with other inner class name */
        class RunnableC2325a implements Runnable {
            final /* synthetic */ c a;

            RunnableC2325a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator r0 = a.d(this.a.a).iterator();
            L4:
                if (r0.hasNext() == false) goto L6;
                ((com.yy.hiyo.share.base.b) r0.next()).onFail(a.a(this.a.a).b());
                goto L4
            L6:
                this.a.a.n();
            }
        }

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            w1.x0(a.e(this.a));
            u.W(new RunnableC2325a(this));
        }
    }

    class d implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.share.download.task.a$d$a, reason: collision with other inner class name */
        class RunnableC2326a implements Runnable {
            final /* synthetic */ d a;

            RunnableC2326a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator r0 = a.d(this.a.a).iterator();
            L4:
                if (r0.hasNext() == false) goto L6;
                ((com.yy.hiyo.share.base.b) r0.next()).onSuccess(a.a(this.a.a).b(), a.a(this.a.a).a());
                goto L4
            L6:
                this.a.a.n();
            }
        }

        class b implements Runnable {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator r0 = a.d(this.a.a).iterator();
            L4:
                if (r0.hasNext() == false) goto L6;
                ((com.yy.hiyo.share.base.b) r0.next()).onFail(a.a(this.a.a).b());
                goto L4
            L6:
                this.a.a.n();
            }
        }

        d(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w1.l0(a.e(this.a)) == false) goto L5;
            w1.y0(a.e(this.a), a.a(this.a).a());
            Runnable r0 = new RunnableC2326a(this);
        L6:
            u.W(r0);
            return;
        L5:
            r0 = new b(this);
            goto L6
        }
    }

    public a(com.yy.hiyo.share.download.a r2) {
        this.c = new ArrayList();
        this.a = r2;
        j();
    }

    static /* synthetic */ com.yy.hiyo.share.download.a a(a r0) {
        return r0.a;
    }

    static /* synthetic */ void b(a r0) {
        r0.m();
    }

    static /* synthetic */ void c(a r0) {
        r0.k();
    }

    static /* synthetic */ List d(a r0) {
        return r0.c;
    }

    static /* synthetic */ String e(a r0) {
        return r0.b;
    }

    private boolean g() {
        com.yy.hiyo.share.download.a r0 = this.a;
        if (r0 != null) goto L5;
    L11:
        return false;
    L5:
        if (r.e(r0.b()) == true) goto L11;
        if (r.e(this.a.a()) == true) goto L11;
        if (r.e(this.b) == true) goto L11;
        return true;
    }

    private void k() {
        u.q(new c(this));
    }

    private void l() {
        u.W(new b(this));
    }

    private void m() {
        u.q(new d(this));
    }

    public void f(com.yy.hiyo.share.base.b r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.c.add(r2);
    }

    public void h() {
        m.l("DownloadTask", "download start, %s", new Object[]{this.a});
        o();
        if (g() == false) goto L5;
        HttpUtil.downloadFile(this.a.b(), this.b, new C2324a(this));
        return;
    L5:
        m.d("DownloadTask", "download error, download info incomplete", new Object[0]);
        l();
    }

    public com.yy.hiyo.share.download.a i() {
        return this.a;
    }

    public void j() {
        if (this.a == null) goto L8;
        File r0 = new File(this.a.a()).getParentFile();
        if (r0 == null) goto L9;
        this.b = new File(r0, p1.o("%s_%d", new Object[]{n0.g(this.a.b()), Long.valueOf(System.currentTimeMillis())})).getAbsolutePath();
        return;
    L9:
        return;
    }

    public void n() {
        this.c.clear();
        com.yy.hiyo.share.download.task.b r0 = this.d;
        if (r0 == null) goto L6;
        r0.b(this);
        return;
    }

    public void o() {
        com.yy.hiyo.share.download.task.b r0 = this.d;
        if (r0 == null) goto L6;
        r0.a(this);
        return;
    }

    public void p(com.yy.hiyo.share.download.task.b r1) {
        this.d = r1;
    }
}
