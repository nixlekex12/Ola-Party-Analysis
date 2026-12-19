package com.yy.hiyo.mixmodule.oss.preuploadmanager;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.appbase.service.z;
import com.yy.base.image.compress.Luban;
import com.yy.base.imageloader.o;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class e implements z {
    private ConcurrentHashMap<String, b> a;
    private com.yy.hiyo.mixmodule.oss.preuploadmanager.a b;

    class a implements com.yy.base.image.compress.h {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.service.oos.b b;
        final /* synthetic */ String c;
        final /* synthetic */ e d;

        a(e r1, String r2, com.yy.appbase.service.oos.b r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.base.image.compress.h
        public void a(File r4) {
            ((y) ServiceManagerProxy.c().U(y.class)).bf(this.a, r4.getAbsolutePath(), this.b);
        }

        @Override // com.yy.base.image.compress.h
        public void b(CopyOnWriteArrayList<com.yy.base.image.compress.a> r1) {
        }

        @Override // com.yy.base.image.compress.h
        public void onError(Throwable r4) {
            ((y) ServiceManagerProxy.c().U(y.class)).bf(this.a, this.c, this.b);
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
        }
    }

    private static class b implements com.yy.appbase.service.oos.c {
        private com.yy.hiyo.mixmodule.oss.preuploadmanager.a a;
        private ConcurrentHashMap<String, b> b;
        private String c;
        private int d;
        private UploadObjectRequest e;
        private int f;
        private Exception g;
        private com.yy.appbase.service.oos.b h;
        private String i;
        private boolean j;
        private boolean k;

        private b(ConcurrentHashMap<String, b> r2, String r3, com.yy.hiyo.mixmodule.oss.preuploadmanager.a r4, String r5, boolean r6) {
            this.d = 1;
            this.j = true;
            this.i = r5;
            this.k = r6;
            this.b = r2;
            this.a = r4;
            this.c = r3;
        }

        /* synthetic */ b(ConcurrentHashMap r1, String r2, com.yy.hiyo.mixmodule.oss.preuploadmanager.a r3, String r4, boolean r5, a r6) {
            this(r1, r2, r3, r4, r5);
        }

        public static /* synthetic */ void e(b r0, UploadObjectRequest r1) {
            r0.p(r1);
        }

        public static /* synthetic */ void f(b r0, UploadObjectRequest r1) {
            r0.q(r1);
        }

        public static /* synthetic */ void g(b r0, UploadObjectRequest r1, int r2, Exception r3) {
            r0.o(r1, r2, r3);
        }

        public static /* synthetic */ void h(b r0, UploadObjectRequest r1, int r2, Exception r3) {
            r0.n(r1, r2, r3);
        }

        static /* synthetic */ boolean i(b r0) {
            return r0.j;
        }

        static /* synthetic */ boolean j(b r0, boolean r1) {
            r0.j = r1;
            return r1;
        }

        static /* synthetic */ String k(b r0) {
            return r0.i;
        }

        static /* synthetic */ boolean l(b r0) {
            return r0.k;
        }

        private /* synthetic */ void n(UploadObjectRequest r3, int r4, Exception r5) {
            StashStatus r0 = new StashStatus();
            r0.mStatus = 2;
            r0.mUploadObjectRequest = r3;
            r0.mErrorCode = r4;
            r0.mException = r5;
            this.a.c(this.c, r0);
        }

        private /* synthetic */ void o(UploadObjectRequest r2, int r3, Exception r4) {
            this.d = 2;
            this.e = r2;
            this.f = r3;
            this.g = r4;
            r();
        }

        private /* synthetic */ void p(UploadObjectRequest r3) {
            StashStatus r0 = new StashStatus();
            r0.mStatus = 0;
            r0.mUploadObjectRequest = r3;
            this.a.c(this.c, r0);
        }

        private /* synthetic */ void q(UploadObjectRequest r2) {
            this.d = 0;
            this.e = r2;
            s();
        }

        private void r() {
            this.b.remove(this.c);
            com.yy.appbase.service.oos.b r0 = this.h;
            if (r0 == null) goto L6;
            r0.b(this.e, this.f, this.g);
            return;
        }

        private void s() {
            this.b.remove(this.c);
            com.yy.appbase.service.oos.b r0 = this.h;
            if (r0 == null) goto L6;
            r0.d(this.e);
            return;
        }

        @Override // com.yy.appbase.service.oos.c
        public void a(UploadObjectRequest r9, long r10, long r12) {
            com.yy.appbase.service.oos.b r0 = this.h;
            if (r0 != null) goto L5;
            return;
        L5:
            if ((r0 instanceof com.yy.appbase.service.oos.c) == false) goto L9;
            ((com.yy.appbase.service.oos.c) r0).a(r9, r10, r12);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(final UploadObjectRequest r3, final int r4, final Exception r5) {
            u.t(new h(this, r3, r4, r5), new i(this, r3, r4, r5));
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(final UploadObjectRequest r3) {
            u.t(new f(this, r3), new g(this, r3));
        }

        void m(com.yy.appbase.service.oos.b r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            this.h = r3;
            m.l("PreUpload", "status " + this.d, new Object[0]);
            int r4 = this.d;
            if (r4 != 0) goto L8;
            s();
            return;
        L8:
            if (r4 != 2) goto L12;
            r();
            return;
        }
    }

    public e() {
        this.a = new ConcurrentHashMap();
        this.b = new com.yy.hiyo.mixmodule.oss.preuploadmanager.a();
    }

    public static /* synthetic */ void b(e r0, StashStatus r1, com.yy.appbase.service.oos.b r2, String r3) {
        r0.n(r1, r2, r3);
    }

    public static /* synthetic */ void c(e r0, String r1, com.yy.appbase.service.oos.b r2) {
        r0.p(r1, r2);
    }

    public static /* synthetic */ void d(e r0, String r1) {
        r0.l(r1);
    }

    private void e(final String r5, final com.yy.appbase.service.oos.b r6) {
        final StashStatus r0 = this.b.a(r5);
        m.l("PreUploader", "asyncStashCallback key = " + r5 + " " + r0 + " callBack = " + r6, new Object[0]);
        if (r0 == null) goto L7;
        if (r6 == null) goto L8;
        this.b.d(r5);
        u.W(new d(this, r0, r6, r5));
        return;
    L8:
        return;
    }

    private void f(String r5, String r6, com.yy.appbase.service.oos.b r7) {
        String r0 = i();
        m.l("PreUploader", "pre upload compress target path = " + r0 + " key = " + r5, new Object[0]);
        Luban.q(com.yy.base.g.b).p(r6).s(r0).r(new a(this, r5, r7, r6)).m();
    }

    private boolean h() {
        boolean r0 = com.yy.base.utils.network.g.Q(com.yy.base.g.b);
        m.l("PreUploader", "pre upload ab  isWifi " + r0, new Object[0]);
        if (d1.g("key_video_pre_upload", true) == false) goto L7;
        if (r0 == false) goto L8;
        return true;
    L8:
        return false;
    L7:
        return false;
    }

    private String i() {
        StringBuilder r1 = new StringBuilder();
        r1.append(w1.d0());
        String r2 = File.separator;
        r1.append(r2);
        r1.append(com.yy.appbase.account.b.n());
        r1.append(r2);
        r1.append("image");
        File r0 = new File(r1.toString());
        if (r0.exists() == true) goto L6;
        r0.mkdirs();
    L6:
        return r0.getAbsolutePath();
    }

    private /* synthetic */ void l(String r4) {
        StashStatus r0 = this.b.d(r4);
        this.a.remove(r4);
        y r1 = (y) ServiceManagerProxy.c().U(y.class);
        if (r0 == null) goto L5;
        String r2 = r0.mUploadObjectRequest.getUploadFilePath();
    L6:
        r1.bp(r4, r2);
        return;
    L5:
        r2 = "";
        goto L6
    }

    private /* synthetic */ void n(StashStatus r3, com.yy.appbase.service.oos.b r4, String r5) {
        int r0 = r3.mStatus;
        if (r0 != 0) goto L6;
        r4.d(r3.mUploadObjectRequest);
        return;
    L6:
        if (r0 != 2) goto L10;
        Va(r5, r3.mUploadObjectRequest.getUploadFilePath(), true);
        Rc(r5, r4);
        return;
    }

    private /* synthetic */ void p(String r1, com.yy.appbase.service.oos.b r2) {
        e(r1, r2);
    }

    private void q(String r2, String r3, com.yy.appbase.service.oos.b r4, boolean r5) {
        if (r5 == true) goto L4;
    L8:
        ((y) ServiceManagerProxy.c().U(y.class)).bf(r2, r3, r4);
        return;
    L4:
        if (o.o(r3) == false) goto L6;
    L7:
        f(r2, r3, r4);
        return;
    L6:
        if (o.q(r3) == false) goto L8;
        goto L7
    }

    @Override // com.yy.appbase.service.z
    public void Rc(final String r6, final com.yy.appbase.service.oos.b r7) {
        b r0 = this.a.get(r6);
        m.l("PreUploader", "injectIUploadObjectCallBack = " + r0 + " callBack = " + r7, new Object[0]);
        if (r0 != null) goto L5;
        m.l("PreUploader", "inject callback null key " + r6, new Object[0]);
        u.q(new c(this, r6, r7));
        return;
    L5:
        if (b.i(r0) == false) goto L7;
        m.l("PreUploader", "inject callback key " + r6 + " enPreUpload true", new Object[0]);
        r0.m(r7);
        return;
    L7:
        m.l("PreUploader", "inject callback key " + r6 + " enPreUpload false", new Object[0]);
        this.a.remove(r6);
        q(r6, b.k(r0), r7, b.l(r0));
    }

    @Override // com.yy.appbase.service.z
    public void Va(String r13, String r14, boolean r15) {
        StashStatus r0 = this.b.a(r13);
        boolean r1 = !this.a.containsKey(r13);
        m.l("PreUploader", "isExist Status = " + r0 + " isNotContainKey = " + r1 + " key " + r13, new Object[0]);
        if (this.b.a(r13) != null) goto L9;
        if (r1 == false) goto L10;
        b r2 = new b(this.a, r13, this.b, r14, r15, null);
        this.a.put(r13, r2);
        boolean r3 = h();
        b.j(r2, r3);
        m.l("PreUploader", "start upload key " + r13 + " filepath " + r14 + " enPreUpload " + r3, new Object[0]);
        if (r3 == false) goto L11;
        q(r13, r14, r2, r15);
        return;
    L11:
        return;
    L10:
        return;
    }

    @Override // com.yy.appbase.service.z
    public void gO(final String r4) {
        m.l("PreUploader", "abandonPreUpload key " + r4, new Object[0]);
        u.q(new com.yy.hiyo.mixmodule.oss.preuploadmanager.b(this, r4));
    }
}
