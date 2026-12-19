package com.yy.hiyo.mixmodule.oss.google;

import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.k0;
import com.hiyo.grace.r1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import net.ihago.oss.api.upload.GoogleTokenInfo;
import org.chromium.net.CronetException;
import org.chromium.net.d0;
import org.chromium.net.e0;

/* JADX INFO: loaded from: classes8.dex */
public class h {
    private final String a;
    private int b;
    private final Executor c;
    private final v d;
    private final GoogleTokenInfo e;
    private final d0.b f;

    class a extends d0.b {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        public static /* synthetic */ void g(a r0) {
            r0.l();
        }

        public static /* synthetic */ void h(a r0, CronetException r1) {
            r0.j(r1);
        }

        public static /* synthetic */ void i(a r0, String r1) {
            r0.k(r1);
        }

        private /* synthetic */ void j(CronetException r3) {
            h.f(this.a).a(com.yy.base.utils.network.g.s(r3), r3);
        }

        private /* synthetic */ void k(String r2) {
            h.f(this.a).onSuccess(r2);
        }

        private /* synthetic */ void l() {
            h.f(this.a).a(-300, new RuntimeException("location not exist!"));
        }

        @Override // org.chromium.net.d0.b
        public void b(d0 r1, e0 r2, final CronetException r3) {
            if (h.c(this.a) > 1) goto L7;
            h.d(this.a);
            h.e(this.a);
            return;
        L7:
            if (h.f(this.a) == null) goto L10;
            com.yy.base.taskexecutor.u.W(new g(this, r3));
            return;
        }

        @Override // org.chromium.net.d0.b
        public void c(d0 r1, e0 r2, ByteBuffer r3) throws Exception {
        }

        @Override // org.chromium.net.d0.b
        public void d(d0 r1, e0 r2, String r3) throws Exception {
        }

        @Override // org.chromium.net.d0.b
        public void e(d0 r1, e0 r2) throws Exception {
            List<String> r3 = r2.a().get("location");
            if (r3 == null) goto L5;
            final String r4 = r3.get(0);
        L7:
            if (p1.G(r4) == false) goto L10;
            com.yy.base.taskexecutor.u.W(new e(this, r4));
            return;
        L10:
            if (com.yy.base.g.f == true) goto L14;
            com.yy.base.taskexecutor.u.W(new f(this));
            return;
        L14:
            throw new RuntimeException("location not exist!");
        L5:
            r4 = "";
            goto L7
        }

        @Override // org.chromium.net.d0.b
        public void f(d0 r1, e0 r2) {
        }
    }

    class b extends Request.a<String> {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }
    }

    class c implements com.hiyo.grace.h<String> {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(c r0, Throwable r1) {
            r0.f(r1);
        }

        public static /* synthetic */ void d(c r0, String r1) {
            r0.g(r1);
        }

        public static /* synthetic */ void e(c r0) {
            r0.h();
        }

        private /* synthetic */ void f(Throwable r4) {
            h.f(this.a).a(com.yy.base.utils.network.g.s(r4), new Exception(r4));
        }

        private /* synthetic */ void g(String r2) {
            h.f(this.a).onSuccess(r2);
        }

        private /* synthetic */ void h() {
            h.f(this.a).a(-300, new RuntimeException("location not exist!"));
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r3, final Throwable r4) {
            com.yy.base.logger.m.c("GcsLocationUrl", "request location error", r4, new Object[0]);
            if (h.f(this.a) == null) goto L6;
            com.yy.base.taskexecutor.u.W(new i(this, r4));
            return;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r1, r1<String> r2) {
            List<String> r3 = r2.j().d().get("location");
            if (r3 == null) goto L5;
            final String r4 = r3.get(0);
        L7:
            if (h.f(this.a) != null) goto L9;
            return;
        L9:
            if (p1.G(r4) == false) goto L12;
            com.yy.base.taskexecutor.u.W(new j(this, r4));
            return;
        L12:
            if (com.yy.base.g.f == true) goto L15;
            com.yy.base.taskexecutor.u.W(new k(this));
            return;
        L15:
            throw new RuntimeException("location not exist!");
        L5:
            r4 = "";
            goto L7
        }
    }

    public h(String r2, v r3, GoogleTokenInfo r4) {
        this.c = new d();
        this.f = new a(this);
        this.a = r2;
        this.d = r3;
        this.e = r4;
    }

    public static /* synthetic */ void a(h r0) {
        r0.h();
    }

    public static /* synthetic */ void b(h r0) {
        r0.g();
    }

    static /* synthetic */ int c(h r0) {
        return r0.b;
    }

    static /* synthetic */ int d(h r2) {
        int r0 = r2.b;
        r2.b = r0 + 1;
        return r0;
    }

    static /* synthetic */ void e(h r0) {
        r0.g();
    }

    static /* synthetic */ v f(h r0) {
        return r0.d;
    }

    private void g() {
        long r0 = l.a() * 1000;
        Request.a<String> r1 = new b(this).url(this.a).group(BizScenc.UPLOAD).readTimeout(r0).connectTimeout(r0).writeTimeout(r0);
        Iterator<Map.Entry<String, String>> r2 = this.e.header.entrySet().iterator();
        String r3 = "application/octet-stream";
    L4:
        if (r2.hasNext() == false) goto L8;
        Map.Entry<String, String> r4 = r2.next();
        String r5 = r4.getKey();
        String r6 = r4.getValue();
        r1.addHeader(r5, r6);
        if (p1.k(r5, "Content-Type") == false) goto L4;
        r3 = r6;
        goto L4
    L8:
        r1.method(RequestMethod.POST, com.hiyo.grace.d.a.d(k0.e.b(r3), "".getBytes(StandardCharsets.UTF_8), 0, 0));
        com.yy.base.okhttp.g.r().S(r1.build()).enqueue(new c(this));
    }

    private void h() {
        org.chromium.net.h.a r0 = com.yy.base.okhttp.g.y(com.yy.base.okhttp.g.r()).h(this.a, this.f, this.c).i(4).h("POST");     // Catch: Exception -> L8
        Iterator<Map.Entry<String, String>> r1 = this.e.header.entrySet().iterator();     // Catch: Exception -> L8
    L4:
        if (r1.hasNext() == false) goto L6;
        Map.Entry<String, String> r2 = r1.next();     // Catch: Exception -> L8
        r0.a(r2.getKey(), r2.getValue());     // Catch: Exception -> L8
        goto L4
    L6:
        r0.b().f();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("GcsLocationUrl", "asyncRequestLocation error", e, new Object[0]);
    }

    public void i() {
        if (d1.g("gcs_upload_use_grace", true) == false) goto L5;
        Runnable r0 = new com.yy.hiyo.mixmodule.oss.google.b(this);
    L6:
        com.yy.base.taskexecutor.u.q(r0);
        return;
    L5:
        r0 = new com.yy.hiyo.mixmodule.oss.google.c(this);
        goto L6
    }
}
