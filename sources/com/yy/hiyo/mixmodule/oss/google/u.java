package com.yy.hiyo.mixmodule.oss.google;

import com.yy.appbase.service.oos.UploadObjectRequest;
import java.util.ArrayList;
import java.util.List;
import net.ihago.oss.api.upload.GoogleTokenInfo;

/* JADX INFO: loaded from: classes8.dex */
public class u implements com.yy.hiyo.mixmodule.oss.d {
    private final List<String> a;

    class a implements com.yy.hiyo.mixmodule.oss.c<GoogleTokenInfo> {
        final /* synthetic */ UploadObjectRequest a;
        final /* synthetic */ com.yy.appbase.service.oos.b b;
        final /* synthetic */ u c;

        a(u r1, UploadObjectRequest r2, com.yy.appbase.service.oos.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(GoogleTokenInfo r4) {
            u.b(this.c, this.a, r4, this.b);
        }

        @Override // com.yy.hiyo.mixmodule.oss.c
        public void onFail(int r4, String r5) {
            com.yy.appbase.service.oos.b r0 = this.b;
            if (r0 == null) goto L5;
            r0.b(this.a, r4, new RuntimeException(r5));
        L5:
            List r6 = u.c(this.c);
            monitor-enter(r6);
            u.c(this.c).remove(this.a.getObjectKey());     // Catch: Throwable -> L10
            monitor-exit(r6);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.hiyo.mixmodule.oss.c
        public /* bridge */ /* synthetic */ void onSuccess(GoogleTokenInfo r1) {
            a(r1);
        }
    }

    class b implements v {
        final /* synthetic */ UploadObjectRequest a;
        final /* synthetic */ GoogleTokenInfo b;
        final /* synthetic */ com.yy.appbase.service.oos.b c;
        final /* synthetic */ u d;

        b(u r1, UploadObjectRequest r2, GoogleTokenInfo r3, com.yy.appbase.service.oos.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.mixmodule.oss.google.v
        public void a(int r3, Exception r4) {
            com.yy.appbase.service.oos.b r0 = this.c;
            if (r0 == null) goto L5;
            r0.b(this.a, r3, r4);
        L5:
            List r5 = u.c(this.d);
            monitor-enter(r5);
            u.c(this.d).remove(this.a.getObjectKey());     // Catch: Throwable -> L10
            monitor-exit(r5);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.hiyo.mixmodule.oss.google.v
        public void onSuccess(String r5) {
            u.d(this.d, this.a, this.b, this.c, r5);
        }
    }

    class c implements com.yy.hiyo.mixmodule.oss.b {
        final /* synthetic */ UploadObjectRequest a;
        final /* synthetic */ GoogleTokenInfo b;
        final /* synthetic */ com.yy.appbase.service.oos.b c;
        final /* synthetic */ u d;

        c(u r1, UploadObjectRequest r2, GoogleTokenInfo r3, com.yy.appbase.service.oos.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void a(int r3, Exception r4) {
            com.yy.appbase.service.oos.b r0 = this.c;
            if (r0 == null) goto L5;
            r0.b(this.a, r3, r4);
        L5:
            List r5 = u.c(this.d);
            monitor-enter(r5);
            u.c(this.d).remove(this.a.getObjectKey());     // Catch: Throwable -> L10
            monitor-exit(r5);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void b(long r9, long r11) {
            com.yy.appbase.service.oos.b r0 = this.c;
            if ((r0 instanceof com.yy.appbase.service.oos.c) == false) goto L6;
            ((com.yy.appbase.service.oos.c) r0).a(this.a, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public boolean c(String r4) {
            boolean r5 = u.c(this.d).contains(r4);
            com.yy.base.logger.m.l("GoogleCs", " isCancel " + r5, new Object[0]);
            return r5;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void onCancel() {
            List r0 = u.c(this.d);
            monitor-enter(r0);
            u.c(this.d).remove(this.a.getObjectKey());     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.hiyo.mixmodule.oss.b
        public void onSuccess(String r6) {
            com.yy.base.logger.m.l("GoogleCs", "upload success key:%s domain:%s!", new Object[]{this.a.getObjectKey(), this.b.cdn_access_domain});
            com.yy.appbase.service.oos.b r0 = this.c;
            if (r0 == null) goto L5;
            UploadObjectRequest r1 = this.a;
            r1.mUrl = r6;
            r0.d(r1);
        L5:
            List r7 = u.c(this.d);
            monitor-enter(r7);
            u.c(this.d).remove(this.a.getObjectKey());     // Catch: Throwable -> L10
            monitor-exit(r7);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    private static class d {
        private static final u a = null;

        static {
            a = new u();
        }

        static /* synthetic */ u a() {
            return a;
        }
    }

    public u() {
        this.a = new ArrayList(4);
    }

    static /* synthetic */ void b(u r0, UploadObjectRequest r1, GoogleTokenInfo r2, com.yy.appbase.service.oos.b r3) {
        r0.g(r1, r2, r3);
    }

    static /* synthetic */ List c(u r0) {
        return r0.a;
    }

    static /* synthetic */ void d(u r0, UploadObjectRequest r1, GoogleTokenInfo r2, com.yy.appbase.service.oos.b r3, String r4) {
        r0.h(r1, r2, r3, r4);
    }

    private void f(UploadObjectRequest r2, com.yy.appbase.service.oos.b r3) {
        t.a(new a(this, r2, r3), r2.getObjectKey());
    }

    private void g(UploadObjectRequest r4, GoogleTokenInfo r5, com.yy.appbase.service.oos.b r6) {
        new h(r5.signed_url, new b(this, r4, r5, r6), r5).i();
    }

    private void h(UploadObjectRequest r9, GoogleTokenInfo r10, com.yy.appbase.service.oos.b r11, String r12) {
        new s(r9.getUploadFilePath(), r10, r9.getObjectKey(), r12, r9.statStartTime).J(new c(this, r9, r10, r11));
    }

    public static u i() {
        return d.a();
    }

    @Override // com.yy.hiyo.mixmodule.oss.d
    public void a(UploadObjectRequest r1, com.yy.appbase.service.oos.b r2) {
        f(r1, r2);
    }

    public void e(String r3) {
        List<String> r0 = this.a;
        monitor-enter(r0);
        this.a.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
