package com.yy.hiyo.mixmodule.oss.ali;

import android.os.SystemClock;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.mixmodule.c0;
import net.ihago.oss.api.upload.AliTokenInfo;

/* JADX INFO: loaded from: classes8.dex */
public class j implements com.yy.hiyo.mixmodule.oss.d {
    private volatile OSSClient a;
    private AliTokenInfo b;
    private final com.yy.hiyo.mixmodule.oss.a<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> c;

    class a implements com.yy.appbase.service.oos.c {
        final /* synthetic */ com.yy.appbase.service.oos.b a;
        final /* synthetic */ String b;
        final /* synthetic */ j c;

        a(j r1, com.yy.appbase.service.oos.b r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.oos.c
        public void a(UploadObjectRequest r8, long r9, long r11) {
            j.d(this.c, this.a, r8, r9, r11);
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            j.f(this.c, this.a, r3, r4, r5);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r3) {
            j.e(this.c, this.a, r3);
            com.yy.appbase.service.oos.b r4 = this.a;
            if (r4 == null) goto L5;
            boolean r5 = r4.c();
        L6:
            if (r5 == false) goto L9;
            q.b(this.b);
            return;
        L9:
            return;
        L5:
            r5 = true;
            goto L6
        }
    }

    class b implements com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> {
        final /* synthetic */ UploadObjectRequest a;
        final /* synthetic */ com.yy.appbase.service.oos.b b;
        final /* synthetic */ j c;

        b(j r1, UploadObjectRequest r2, com.yy.appbase.service.oos.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(com.yy.hiyo.mixmodule.oss.ali.a.C2103a r4) {
            j.g(this.c, this.a, r4, this.b);
        }

        @Override // com.yy.hiyo.mixmodule.oss.c
        public void onFail(int r4, String r5) {
            com.yy.base.logger.m.d("AliUploadService", "fetchStsToken error code: %d, errMes: %s", new Object[]{Integer.valueOf(r4), r5});
            com.yy.appbase.service.oos.b r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(this.a, r4, new RuntimeException(r5));
            return;
        }

        @Override // com.yy.hiyo.mixmodule.oss.c
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.mixmodule.oss.ali.a.C2103a r1) {
            a(r1);
        }
    }

    class c implements com.yy.hiyo.mixmodule.oss.b {
        final /* synthetic */ UploadObjectRequest a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.hiyo.mixmodule.oss.ali.a.C2103a c;
        final /* synthetic */ com.yy.appbase.service.oos.b d;
        final /* synthetic */ j e;

        c(j r1, UploadObjectRequest r2, String r3, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r4, com.yy.appbase.service.oos.b r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void a(int r4, Exception r5) {
            AliTokenInfo r0 = j.j(this.e, this.c);
            if (r0 == null) goto L5;
            j.k(this.e, this.a, this.c, r0, this.d);
            return;
        L5:
            j.f(this.e, this.d, this.a, r4, r5);
            j.i(this.e, this.a, 0, r4, r5);
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void b(long r8, long r10) {
            j.d(this.e, this.d, this.a, r8, r10);
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public boolean c(String r1) {
            return false;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void onCancel() {
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void onSuccess(String r4) {
            this.a.mUrl = r4;
            com.yy.base.logger.m.l("AliUploadService", "upload success key:%s domain:%s!", new Object[]{this.b, this.c.a.cdn_access_domain});
            j.e(this.e, this.d, this.a);
            j.h(this.e, this.a, 0);
        }
    }

    class d implements com.yy.hiyo.mixmodule.oss.b {
        final /* synthetic */ UploadObjectRequest a;
        final /* synthetic */ com.yy.appbase.service.oos.b b;
        final /* synthetic */ AliTokenInfo c;
        final /* synthetic */ com.yy.hiyo.mixmodule.oss.ali.a.C2103a d;
        final /* synthetic */ j e;

        d(j r1, UploadObjectRequest r2, com.yy.appbase.service.oos.b r3, AliTokenInfo r4, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void a(int r5, Exception r6) {
            j.f(this.e, this.b, this.a, r5, r6);
            j r0 = this.e;
            UploadObjectRequest r1 = this.a;
            if (this.c != this.d.b) goto L5;
            int r2 = 2;
        L6:
            j.i(r0, r1, r2, r5, r6);
            return;
        L5:
            r2 = 3;
            goto L6
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void b(long r8, long r10) {
            j.d(this.e, this.b, this.a, r8, r10);
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public boolean c(String r1) {
            return false;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void onCancel() {
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void onSuccess(String r4) {
            UploadObjectRequest r0 = this.a;
            r0.mUrl = r4;
            j.e(this.e, this.b, r0);
            j r5 = this.e;
            UploadObjectRequest r1 = this.a;
            if (this.c != this.d.b) goto L5;
            int r2 = 2;
        L6:
            j.h(r5, r1, r2);
            return;
        L5:
            r2 = 3;
            goto L6
        }
    }

    private static class e {
        private static final j a = null;

        static {
            a = new j(null);
        }

        static /* synthetic */ j a() {
            return a;
        }
    }

    private j() {
        this.c = com.yy.hiyo.mixmodule.oss.ali.a.a();
    }

    /* synthetic */ j(a r1) {
        this();
    }

    public static /* synthetic */ void b(j r0, UploadObjectRequest r1, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r2, com.yy.appbase.service.oos.b r3) {
        r0.r(r1, r2, r3);
    }

    public static /* synthetic */ void c(j r0, AliTokenInfo r1, UploadObjectRequest r2, com.yy.appbase.service.oos.b r3, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r4) {
        r0.s(r1, r2, r3, r4);
    }

    static /* synthetic */ void d(j r0, com.yy.appbase.service.oos.b r1, UploadObjectRequest r2, long r3, long r5) {
        r0.u(r1, r2, r3, r5);
    }

    static /* synthetic */ void e(j r0, com.yy.appbase.service.oos.b r1, UploadObjectRequest r2) {
        r0.v(r1, r2);
    }

    static /* synthetic */ void f(j r0, com.yy.appbase.service.oos.b r1, UploadObjectRequest r2, int r3, Exception r4) {
        r0.t(r1, r2, r3, r4);
    }

    static /* synthetic */ void g(j r0, UploadObjectRequest r1, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r2, com.yy.appbase.service.oos.b r3) {
        r0.l(r1, r2, r3);
    }

    static /* synthetic */ void h(j r0, UploadObjectRequest r1, int r2) {
        r0.y(r1, r2);
    }

    static /* synthetic */ void i(j r0, UploadObjectRequest r1, int r2, int r3, Exception r4) {
        r0.x(r1, r2, r3, r4);
    }

    static /* synthetic */ AliTokenInfo j(j r0, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r1) {
        return r0.q(r1);
    }

    static /* synthetic */ void k(j r0, UploadObjectRequest r1, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r2, AliTokenInfo r3, com.yy.appbase.service.oos.b r4) {
        r0.w(r1, r2, r3, r4);
    }

    private void l(final UploadObjectRequest r2, final com.yy.hiyo.mixmodule.oss.ali.a.C2103a r3, final com.yy.appbase.service.oos.b r4) {
        if (com.yy.base.g.f == false) goto L5;
        AliTokenInfo r0 = r3.a;
    L5:
        u.q(new h(this, r2, r3, r4));
    }

    private OSSClient m(AliTokenInfo r6) {
        if (this.a == null) goto L9;
        if (r6 == null) goto L8;
        if (q.c(r6, this.b) == false) goto L9;
    L8:
        return this.a;
    L9:
        String r0 = r6.endpoint;
        OSSStsTokenCredentialProvider r1 = new OSSStsTokenCredentialProvider(r6.access_key_id, r6.access_key_secret, r6.security_token);
        this.a = new OSSClient(com.yy.base.g.b, r0, r1);
        this.b = r6;
        return this.a;
    }

    private void o(UploadObjectRequest r3, com.yy.appbase.service.oos.b r4) {
        this.c.a(new b(this, r3, r4), r3.getObjectKey());
    }

    public static j p() {
        return e.a();
    }

    private AliTokenInfo q(com.yy.hiyo.mixmodule.oss.ali.a.C2103a r6) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L19;
        AliTokenInfo r0 = r6.b;
        String r2 = "";
        if (r0 != null) goto L7;
    L14:
        StringBuilder r1 = new StringBuilder();
        r1.append("use main token back token ");
        r1.append(r6.b);
        r1.append(" mainToken endpoint ");
        AliTokenInfo r4 = r6.a;
        if (r4 == null) goto L17;
        r2 = r4.endpoint;
    L17:
        r1.append(r2);
        com.yy.base.logger.m.l("AliUploadService", r1.toString(), new Object[0]);
        return r6.a;
    L7:
        if (p1.E(r0.endpoint) == true) goto L14;
        StringBuilder r3 = new StringBuilder();
        r3.append("use back token endpoint ");
        AliTokenInfo r5 = r6.b;
        if (r5 == null) goto L12;
        r2 = r5.endpoint;
    L12:
        r3.append(r2);
        com.yy.base.logger.m.l("AliUploadService", r3.toString(), new Object[0]);
        return r6.b;
    L19:
        return null;
    }

    private /* synthetic */ void r(UploadObjectRequest r13, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r14, com.yy.appbase.service.oos.b r15) {
        String r2 = r13.getUploadFilePath();
        String r9 = r13.getObjectKey();
        o.o(m(r14.a), r14.a, r2, r9, r13.getUploadData(), new c(this, r13, r9, r14, r15));
    }

    private /* synthetic */ void s(AliTokenInfo r13, UploadObjectRequest r14, com.yy.appbase.service.oos.b r15, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r16) {
        o.o(m(r13), r13, r14.getUploadFilePath(), r14.getObjectKey(), r14.getUploadData(), new d(this, r14, r15, r13, r16));
    }

    private void t(com.yy.appbase.service.oos.b r1, UploadObjectRequest r2, int r3, Exception r4) {
        if (r1 == null) goto L5;
        r1.b(r2, r3, r4);
        return;
    }

    private void u(com.yy.appbase.service.oos.b r8, UploadObjectRequest r9, long r10, long r12) {
        if ((r8 instanceof com.yy.appbase.service.oos.c) == false) goto L6;
        ((com.yy.appbase.service.oos.c) r8).a(r9, r10, r12);
        return;
    }

    private void v(com.yy.appbase.service.oos.b r1, UploadObjectRequest r2) {
        if (r1 == null) goto L5;
        r1.d(r2);
        return;
    }

    private void w(final UploadObjectRequest r8, final com.yy.hiyo.mixmodule.oss.ali.a.C2103a r9, final AliTokenInfo r10, final com.yy.appbase.service.oos.b r11) {
        u.q(new i(this, r10, r8, r11, r9));
    }

    private void x(UploadObjectRequest r17, int r18, int r19, Exception r20) {
        long r1 = SystemClock.uptimeMillis() - r17.statStartTime;
        String r3 = "";
        if (r20 == null) goto L5;
        String r6 = r20.getMessage();
    L6:
        com.yy.hiyo.mixmodule.oss.stat.a.a(r19, r6, r18, r17.getUploadFilePath(), r1, r17.mFileSize, r17.getObjectKey(), r1);
        if (r20 == null) goto L9;
        r3 = r20.toString();
    L9:
        c0.c(false, r3, r1);
        return;
    L5:
        r6 = "";
        goto L6
    }

    private void y(UploadObjectRequest r17, int r18) {
        long r1 = SystemClock.uptimeMillis() - r17.statStartTime;
        com.yy.hiyo.mixmodule.oss.stat.a.a(0, "", r18, r17.getUploadFilePath(), r1, r17.mFileSize, r17.getObjectKey(), r1);
        c0.c(true, null, r1);
    }

    private void z(UploadObjectRequest r4, AliTokenInfo r5, com.yy.appbase.service.oos.b r6) {
        com.yy.base.logger.m.l("AliUploadService", "uploadNonLogin %s", new Object[]{r4});
        com.yy.hiyo.mixmodule.oss.ali.a.C2103a r0 = new com.yy.hiyo.mixmodule.oss.ali.a.C2103a();
        r0.a = r5;
        r0.b = r5;
        l(r4, r0, r6);
    }

    @Override // com.yy.hiyo.mixmodule.oss.d
    public void a(UploadObjectRequest r3, com.yy.appbase.service.oos.b r4) {
        AliTokenInfo r0 = r3.token;
        if (r0 == null) goto L6;
        z(r3, r0, r4);
        return;
    L6:
        o(r3, new a(this, r4, r3.getUploadFilePath()));
    }

    public void n(String r1) {
    }
}
