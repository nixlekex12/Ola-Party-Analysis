package downloader.client;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.mobile.http.RequestError;
import com.yy.mobile.http.r;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static final boolean e = false;
    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c a;
    private downloader.client.b b;
    private final LinkedList<com.yy.mobile.backgroundprocess.services.downloadcenter.service.b> c;
    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.b d;

    class a implements com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c.j {
        final /* synthetic */ c a;

        /* JADX INFO: renamed from: downloader.client.c$a$a, reason: collision with other inner class name */
        class RunnableC2741a implements Runnable {
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
            final /* synthetic */ a b;

            RunnableC2741a(a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.b(this.b.a, this.a.i("path"), this.a.i("filename"));
            }
        }

        class b implements Runnable {
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
            final /* synthetic */ Exception b;
            final /* synthetic */ a c;

            b(a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, Exception r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.o("state", 4);
                Exception r0 = this.b;
                if ((r0 instanceof RequestError) == false) goto L5;
                RequestError r1 = (RequestError) r0;
                this.a.o("httpcode", r1.httpCode());
                this.a.o("errno", r1.code());
            L5:
                int r2 = this.a.e("state");
                this.a.o("state", 4);
                com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3 = this.a;
                Exception r4 = this.b;
                if (r4 == null) goto L8;
                String r5 = r4.toString();
            L9:
                r3.q("errorinfo", r5);
                Iterator r6 = c.a(this.c.a).iterator();
            L11:
                if (r6.hasNext() == false) goto L14;
                if (((com.yy.mobile.backgroundprocess.services.downloadcenter.service.b) r6.next()).c(this.a, r2) == false) goto L11;
                return;
            L14:
                return;
            L8:
                r5 = "";
                goto L9
            }
        }

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c.j
        public void a(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3, Exception r4) {
            if (r3 != null) goto L4;
            return;
        L4:
            u.t(new RunnableC2741a(this, r3), new b(this, r3, r4));
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c.j
        public void b(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r9, r r10) {
            if (r9 != null) goto L4;
            return;
        L4:
            long r0 = r10.c();
            long r2 = r10.b();
            byte[] r11 = r10.a();
            long r5 = r9.g("cursize");
            r9.p("size", r0);
            r9.p("cursize", r2);
            r9.l("bytes", r11);
            Iterator r12 = c.a(this.a).iterator();
        L6:
            if (r12.hasNext() == false) goto L9;
            if (((com.yy.mobile.backgroundprocess.services.downloadcenter.service.b) r12.next()).a(r9, r5) == false) goto L6;
            return;
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c.j
        public void c(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            int r1 = r4.e("state");
            r4.o("state", 5);
            Iterator r0 = c.a(this.a).iterator();
        L6:
            if (r0.hasNext() == false) goto L9;
            if (((com.yy.mobile.backgroundprocess.services.downloadcenter.service.b) r0.next()).c(r4, r1) == false) goto L6;
            return;
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c.j
        public void d(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1) {
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c.j
        public void e(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r5, boolean r6) {
            if (r5 != null) goto L4;
            return;
        L4:
            r5.o("crtimes", r5.f("crtimes", 0) + 1);
            if (r6 == false) goto L8;
            b(r5, new r(0, r5.g("size")));
        L8:
            if (c.c() == false) goto L11;
            m.o();
            return;
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c.j
        public void f(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4) {
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.e("state") != 3) goto L7;
            return;
        L7:
            int r1 = r4.e("state");
            r4.o("state", 3);
            Iterator r0 = c.a(this.a).iterator();
        L9:
            if (r0.hasNext() == false) goto L12;
            if (((com.yy.mobile.backgroundprocess.services.downloadcenter.service.b) r0.next()).c(r4, r1) == false) goto L9;
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
        final /* synthetic */ c b;

        b(c r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = this.a.h().get("hasnotifycreate");
            if (r0 != null) goto L5;
        L6:
            this.a.h().put("hasnotifycreate", Boolean.TRUE);
            if (c.d(this.b) == null) goto L11;
            c.d(this.b).d(this.a);
            return;
        L11:
            return;
        L5:
            if (((Boolean) r0).booleanValue() == false) goto L6;
        }
    }

    /* JADX INFO: renamed from: downloader.client.c$c, reason: collision with other inner class name */
    class C2742c implements com.yy.mobile.backgroundprocess.services.downloadcenter.service.b {
        final /* synthetic */ c a;

        C2742c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.b
        public boolean a(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r8, long r9) {
            long r2 = r8.g("size");
            long r4 = r8.g("cursize");
            byte[] r6 = r8.a("bytes");
            if (c.c() == false) goto L6;
            m.o();
        L6:
            if (c.d(this.a) == null) goto L10;
            c.d(this.a).f(r8, r2, r4, r6);
            return false;
        L10:
            return false;
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.b
        public boolean b() {
            return false;
        }

        @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.b
        public boolean c(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r13, int r14) {
            int r15 = r13.e("state");
            if (r15 != 3) goto L16;
            if (c.c() == false) goto L7;
            m.o();
        L7:
            Object r16 = r13.h().get("downloadStartTime");
            if (r16 != null) goto L10;
        L11:
            r13.h().put("downloadStartTime", Long.valueOf(System.currentTimeMillis()));
        L13:
            if (c.d(this.a) == null) goto L57;
            c.d(this.a).e(r13);
        L57:
            return false;
        L10:
            if (((Long) r16).longValue() > 0) goto L13;
        L16:
            if (r15 != 4) goto L37;
            if (c.c() == false) goto L30;
            Object r17 = r13.h().get("downloadStartTime");
            if (r17 == null) goto L24;
            Long r18 = (Long) r17;
            if (r18.longValue() <= 0) goto L24;
            long r10 = r18.longValue();
        L26:
            if (r10 <= 0) goto L28;
            m.l("LocalDownloadClient", "task:%s, error:%s, consumeTime:%s!", new Object[]{r13.i(RemoteMessageConst.Notification.URL), r13.i("errorinfo"), String.valueOf(System.currentTimeMillis() - r10)});
            goto L30
        L28:
            m.l("LocalDownloadClient", "task:%s, error:%s!", new Object[]{r13.i(RemoteMessageConst.Notification.URL), r13.i("errorinfo")});
        L24:
            r10 = 0;
        L30:
            if (c.d(this.a) == null) goto L57;
            c.d(this.a).b(r13, 2, r13.i("errorinfo"));
            downloader.client.a r19 = c.d(this.a).c();
            if (r19 == null) goto L57;
            if (r19.c() == false) goto L57;
            r19.b(r13, r19.getUid(), false);
            goto L57
        L37:
            if (r15 != 5) goto L57;
            if (c.c() == false) goto L51;
            Object r110 = r13.h().get("downloadStartTime");
            if (r110 == null) goto L45;
            Long r111 = (Long) r110;
            if (r111.longValue() <= 0) goto L45;
            long r0 = r111.longValue();
        L47:
            if (r0 <= 0) goto L49;
            m.l("LocalDownloadClient", "task:%s, success, consumeTime:%s!", new Object[]{r13.i(RemoteMessageConst.Notification.URL), String.valueOf(System.currentTimeMillis() - r0)});
            goto L51
        L49:
            m.l("LocalDownloadClient", "task:%s, success!", new Object[]{r13.i(RemoteMessageConst.Notification.URL)});
        L45:
            r0 = 0;
        L51:
            if (c.d(this.a) == null) goto L57;
            c.d(this.a).a(r13);
            downloader.client.a r112 = c.d(this.a).c();
            if (r112 == null) goto L57;
            if (r112.c() == false) goto L57;
            r112.a(r13, r112.getUid(), false);
            goto L57
        }
    }

    static {
        e = g.f;
    }

    public c() {
        LinkedList<com.yy.mobile.backgroundprocess.services.downloadcenter.service.b> r0 = new LinkedList();
        this.c = r0;
        e();
        Iterator<com.yy.mobile.backgroundprocess.services.downloadcenter.service.b> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        if (r1.next().b() == false) goto L4;
        return;
    }

    static /* synthetic */ LinkedList a(c r0) {
        return r0.c;
    }

    static /* synthetic */ boolean b(c r0, String r1, String r2) {
        return r0.f(r1, r2);
    }

    static /* synthetic */ boolean c() {
        return e;
    }

    static /* synthetic */ downloader.client.b d(c r0) {
        return r0.b;
    }

    private void e() {
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.b r0 = h();
        this.c.add(new com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.plugin.b(null, null, r0));
        this.c.add(r0);
    }

    private boolean f(String r2, String r3) {
        if (p1.E(r2) == false) goto L5;
        return false;
    L5:
        if (p1.E(r3) == true) goto L18;
        File r4 = new File(new File(r2), r3);
        if (r4.exists() == true) goto L10;
        return true;
    L10:
        if (r4.isFile() == true) goto L12;
        return true;
    L12:
        return r4.delete();
    L18:
        return false;
    }

    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.b h() {
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.b r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        C2742c r1 = new C2742c(this);
        this.d = r1;
        return r1;
    }

    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c i() {
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c r1 = new com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c(new a(this));
        this.a = r1;
        return r1;
    }

    public void g(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3) {
        i().y(r3);
        if (r3 == null) goto L6;
        r3.o("state", 1);
        return;
    }

    public void j(downloader.client.b r1) {
        this.b = r1;
    }

    public void k(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.W(new b(this, r2));
        i().R(r2);
    }

    public void l(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L8;
        i().U(r2, r3);
        return;
    L8:
        return;
    }
}
