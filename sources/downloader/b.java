package downloader;

import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static volatile b e;
    private static volatile downloader.client.a f;
    private downloader.client.c a;
    private List<downloader.c> b;
    private downloader.client.b c;
    private final j d;

    class a implements downloader.client.b {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // downloader.client.b
        public void a(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            downloader.c r4 = this.a.s(r3.i(RemoteMessageConst.Notification.URL));
            if (r4 == null) goto L8;
            b.c(this.a, r4);
            return;
        }

        @Override // downloader.client.b
        public void b(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3, int r4, String r5) {
            if (r3 != null) goto L4;
            return;
        L4:
            downloader.c r6 = this.a.s(r3.i(RemoteMessageConst.Notification.URL));
            if (r6 == null) goto L8;
            b.e(this.a, r6, r4, r5);
            return;
        }

        @Override // downloader.client.b
        public downloader.client.a c() {
            return b.i();
        }

        @Override // downloader.client.b
        public void d(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3) {
            downloader.c r4 = this.a.s(r3.i(RemoteMessageConst.Notification.URL));
            if (r4 == null) goto L6;
            b.h(this.a, r4);
            return;
        }

        @Override // downloader.client.b
        public void e(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            downloader.c r4 = this.a.s(r3.i(RemoteMessageConst.Notification.URL));
            if (r4 == null) goto L8;
            b.g(this.a, r4);
            return;
        }

        @Override // downloader.client.b
        public void f(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r9, long r10, long r12, @Nullable byte[] r14) {
            if (r9 != null) goto L4;
            return;
        L4:
            downloader.c r2 = this.a.s(r9.i(RemoteMessageConst.Notification.URL));
            if (r2 == null) goto L8;
            b.f(this.a, r2, r10, r12, r14);
            return;
        }
    }

    /* JADX INFO: renamed from: downloader.b$b, reason: collision with other inner class name */
    class RunnableC2739b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ downloader.c b;
        final /* synthetic */ b c;

        /* JADX INFO: renamed from: downloader.b$b$a */
        class a implements Runnable {
            final /* synthetic */ RunnableC2739b a;

            a(RunnableC2739b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                List r0 = b.k(this.a.c);
                monitor-enter(r0);
            L30:
                th = move-exception;
                throw th;
            L5:
                if (b.k(this.a.c).contains(this.a.b) == true) goto L7;
                RunnableC2739b r1 = this.a;     // Catch: Throwable -> L30
                downloader.c r2 = r1.c.s(r1.b.h());     // Catch: Throwable -> L30
                if (r2 != null) goto L14;
            L23:
                b.k(this.a.c).add(this.a.b);     // Catch: Throwable -> L30
                monitor-exit(r0);     // Catch: Throwable -> L30
                if (g.f == false) goto L28;
                m.l("DownloadClient", "downloader run submit %s ", new Object[]{this.a.a});
            L28:
                b.b(this.a.c).k(this.a.b.f());
                return;
            L14:
                if (p1.k(r2.d(), this.a.b.d()) == false) goto L23;
                if (this.a.b.b() == null) goto L19;
                this.a.b.b().d(this.a.b, 3, p1.o("the download task with the same url[%s] and file path[%s] had been added to queue, do not need to submit task again, and this task will force to end", new Object[]{this.a.b.h(), this.a.b.d()}));     // Catch: Throwable -> L30
            L19:
                if (this.a.b.e() <= r2.e()) goto L21;
                b.b(this.a.c).l(r2.f(), this.a.b.f());     // Catch: Throwable -> L30
                b.k(this.a.c).remove(r2);     // Catch: Throwable -> L30
                b.k(this.a.c).add(this.a.b);     // Catch: Throwable -> L30
            L21:
                monitor-exit(r0);     // Catch: Throwable -> L30
                return;
            L7:
                if (this.a.b.b() == null) goto L9;
                this.a.b.b().d(this.a.b, 3, p1.o("the same download task[%s] had been added to queue, do not need to submit task again, and this task will force to end", new Object[]{this.a.b}));     // Catch: Throwable -> L30
            L9:
                monitor-exit(r0);     // Catch: Throwable -> L30
            }
        }

        RunnableC2739b(b r1, String r2, downloader.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.f == false) goto L5;
            m.l("DownloadClient", "downloader run %s ", new Object[]{this.a});
        L5:
            b.j(this.c, this.a);
            u.X(new a(this), 0);
        }
    }

    class c implements Runnable {
        final /* synthetic */ downloader.c a;
        final /* synthetic */ b b;

        c(b r1, downloader.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.l(this.b, this.a.h());
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ b b;

        d(b r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.l(this.b, this.a);
        }
    }

    class e implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ b b;

        e(b r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            List r0 = b.k(this.b);
            monitor-enter(r0);
        L28:
            th = move-exception;
            throw th;
        L5:
            if (b.k(this.b).size() > 0) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L28
            return;
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L28
            ArrayList r1 = new ArrayList(1);
            List r2 = b.k(this.b);
            monitor-enter(r2);
            Iterator r3 = b.k(this.b).iterator();     // Catch: Throwable -> L25
        L13:
            if (r3.hasNext() == false) goto L19;
            downloader.c r4 = (downloader.c) r3.next();     // Catch: Throwable -> L25
            com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r5 = r4.f();     // Catch: Throwable -> L25
            if (r5 == null) goto L13;
            if (r5.e("dgroup") != this.a) goto L13;
            r1.add(r4);     // Catch: Throwable -> L25
            goto L13
        L19:
            monitor-exit(r2);     // Catch: Throwable -> L25
            Iterator r6 = r1.iterator();
        L22:
            if (r6.hasNext() == false) goto L24;
            downloader.c r7 = (downloader.c) r6.next();
            b.d(this.b, r7);
            goto L22
        L24:
            return;
        L25:
            th = move-exception;
            throw th;
        }
    }

    class f implements Runnable {
        final /* synthetic */ downloader.c a;
        final /* synthetic */ b b;

        f(b r1, downloader.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.d(this.b, this.a);
        }
    }

    private b() {
        this.b = new ArrayList();
        this.d = u.k();
        com.yy.mobile.http.u.c().a(g.b, "yyhigo" + File.separator + "mainprocess/http");
        m();
    }

    private void A(downloader.c r2) {
        if (r2 == null) goto L7;
        downloader.e r0 = r2.b();
        if (r0 == null) goto L8;
        r0.b(r2);
        return;
    L8:
        return;
    }

    public static void E(downloader.client.a r0) {
        f = r0;
    }

    public static /* synthetic */ void a(b r0, String r1) {
        r0.v(r1);
    }

    static /* synthetic */ downloader.client.c b(b r0) {
        return r0.t();
    }

    static /* synthetic */ void c(b r0, downloader.c r1) {
        r0.w(r1);
    }

    static /* synthetic */ void d(b r0, downloader.c r1) {
        r0.o(r1);
    }

    static /* synthetic */ void e(b r0, downloader.c r1, int r2, String r3) {
        r0.y(r1, r2, r3);
    }

    static /* synthetic */ void f(b r0, downloader.c r1, long r2, long r4, byte[] r6) {
        r0.z(r1, r2, r4, r6);
    }

    static /* synthetic */ void g(b r0, downloader.c r1) {
        r0.A(r1);
    }

    static /* synthetic */ void h(b r0, downloader.c r1) {
        r0.x(r1);
    }

    static /* synthetic */ downloader.client.a i() {
        return f;
    }

    static /* synthetic */ boolean j(b r0, String r1) {
        return r0.q(r1);
    }

    static /* synthetic */ List k(b r0) {
        return r0.b;
    }

    static /* synthetic */ void l(b r0, String r1) {
        r0.p(r1);
    }

    private void m() {
        this.c = new a(this);
    }

    private void n(downloader.c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        List<downloader.c> r0 = this.b;
        monitor-enter(r0);
        this.b.remove(r3);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void o(downloader.c r3) {
        if (r3 == null) goto L8;
        downloader.client.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.g(r3.f());
    L6:
        n(r3);
        return;
    }

    private void p(final String r5) {
        this.d.execute(new downloader.a(this, r5), 0);
    }

    private boolean q(String r6) {
        if (p1.E(r6) == false) goto L5;
        return false;
    L5:
        File r0 = new File(r6);
        if (r0.exists() == false) goto L12;
        if (r0.isDirectory() == false) goto L12;
        return true;
    L12:
        if (r0.mkdirs() == true) goto L15;
        m.d("DownloadClient", "ensureDownloadPath error:" + r6, new Object[0]);
    L15:
        if (r0.exists() == true) goto L17;
        return false;
    L17:
        if (r0.isDirectory() == false) goto L21;
        return true;
    L21:
        return false;
    }

    private void r(Runnable r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (u.O() == false) goto L6;
        r2.run();
        return;
    L6:
        u.W(r2);
    }

    private downloader.client.c t() {
        if (this.a != null) goto L6;
        downloader.client.c r0 = new downloader.client.c();
        this.a = r0;
        r0.j(this.c);
    L6:
        return this.a;
    }

    public static b u() {
        if (e != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        e = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    private /* synthetic */ void v(String r2) {
        u.W(new f(this, s(r2)));
    }

    private void w(downloader.c r2) {
        if (r2 == null) goto L8;
        downloader.e r0 = r2.b();
        if (r0 == null) goto L6;
        r0.f(r2);
    L6:
        n(r2);
        return;
    }

    private void x(downloader.c r2) {
        if (r2 == null) goto L7;
        downloader.e r0 = r2.b();
        if (r0 == null) goto L8;
        r0.e(r2);
        return;
    L8:
        return;
    }

    private void y(downloader.c r2, int r3, String r4) {
        if (r2 == null) goto L8;
        downloader.e r0 = r2.b();
        if (r0 == null) goto L6;
        r0.d(r2, r3, r4);
    L6:
        n(r2);
        return;
    }

    private void z(downloader.c r8, long r9, long r11, @Nullable byte[] r13) {
        if (r8 == null) goto L7;
        downloader.e r0 = r8.b();
        if (r0 == null) goto L8;
        r0.a(r8, r9, r11, r13);
        return;
    L8:
        return;
    }

    public void B(int r2) {
        if (r2 > 0) goto L4;
        return;
    L4:
        u.W(new e(this, r2));
    }

    public void C(downloader.c r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        r(new c(this, r2));
    }

    public void D(String r2) {
        if (p1.E(r2) == false) goto L5;
        return;
    L5:
        u.W(new d(this, r2));
    }

    void F(downloader.c r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (g.f == false) goto L8;
        m.l("DownloadClient", "downloader: %s", new Object[]{r6.h()});
    L8:
        if (com.yy.base.utils.g.e() == false) goto L10;
        com.yy.base.logger.perf.a.a("Downloader_" + r6.h(), new Object[0]);
    L10:
        com.yy.base.monitor.c.a.c(5, 0, r6.h(), null).f();
        this.d.execute(new RunnableC2739b(this, r6.c(), r6), 0);
    }

    public void G(long r1) {
    }

    public downloader.c s(String r5) {
        List<downloader.c> r0 = this.b;
        monitor-enter(r0);
        Iterator<downloader.c> r1 = this.b.iterator();     // Catch: Throwable -> L13
    L6:
        if (r1.hasNext() == false) goto L10;
        downloader.c r2 = r1.next();     // Catch: Throwable -> L13
        if (p1.k(r2.h(), r5) == false) goto L6;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r2;
    L10:
        r2 = null;
    L13:
        th = move-exception;
        throw th;
    }
}
