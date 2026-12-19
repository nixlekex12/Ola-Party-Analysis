package com.yy.hiyo.mixmodule.oss.google;

import android.os.SystemClock;
import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.exception.CancelException;
import com.hiyo.grace.k0;
import com.hiyo.grace.r1;
import com.hiyo.grace.w0;
import com.hiyo.grace.x;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import net.ihago.oss.api.upload.GoogleTokenInfo;
import okio.Segment;
import org.chromium.net.CronetException;
import org.chromium.net.b0;
import org.chromium.net.d0;
import org.chromium.net.e0;
import org.chromium.net.impl.CronetExceptionImpl;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes8.dex */
class s implements w0.a {
    private final File a;
    private final String b;
    private final String c;
    private final GoogleTokenInfo d;
    private com.yy.hiyo.mixmodule.oss.b e;
    private long f;
    private long g;
    private final String h;
    private int i;
    private final long j;
    private boolean k;
    private long l;
    private com.hiyo.grace.g<String> m;
    private String n;
    private final Executor o;
    private d0 p;
    private final com.yy.hiyo.mixmodule.oss.google.a.b q;

    class a implements com.yy.hiyo.mixmodule.oss.google.a.b {
        final /* synthetic */ s a;

        a(s r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(a r0, long r1) {
            r0.c(r1);
        }

        private /* synthetic */ void c(long r4) {
            s.j(this.a).b(r4, s.o(this.a));
        }

        @Override // com.yy.hiyo.mixmodule.oss.google.a.b
        public boolean a(long r1, long r3, long r5) {
            s.h(this.a, r5);
            if (s.j(this.a) != null) goto L5;
            return false;
        L5:
            if (s.j(this.a).c(s.m(this.a)) == false) goto L8;
            s.n(this.a).a();
            return true;
        L8:
            final long r4 = s.g(this.a) + r1;
            com.yy.base.taskexecutor.u.W(new r(this, r4));
            return false;
        }
    }

    class b extends com.hiyo.grace.components.b {
        final /* synthetic */ s a;

        b(s r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
        public int retryTimes() {
            return 0;
        }
    }

    class c extends Request.a<String> {
        final /* synthetic */ s a;

        c(s r1) {
            this.a = r1;
        }
    }

    class d implements com.hiyo.grace.h<String> {
        final /* synthetic */ s a;

        d(s r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r4, Throwable r5) {
            com.yy.base.logger.m.c("GcsUploader", "upload onFailed", r5, new Object[0]);
            if ((r5 instanceof CancelException) == false) goto L9;
            com.yy.base.logger.m.l("GcsUploader", "upload onCanceled", new Object[0]);
            if (s.j(this.a) == null) goto L9;
            if (s.j(this.a).c(s.m(this.a)) == false) goto L9;
            s.j(this.a).onCancel();
            return;
        L9:
            s.r(this.a, r5);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r5, r1<String> r6) {
            String r7 = r6.i();
            if (r6.h() == false) goto L6;
            String r0 = r6.c();
        L9:
            int r8 = r6.e();
            com.yy.base.logger.m.l("GcsUploader", "upload onResponse code: %d, httpStatus: %s, msg: %s", new Object[]{Integer.valueOf(r8), r7, r0});
            if (r8 != 200) goto L12;
        L20:
            s.p(this.a);
            return;
        L12:
            if (r8 != 403) goto L19;
            if (r0 == null) goto L19;
            if (r0.contains("Access denied") == false) goto L19;
            if (r0.contains("storage.objects.delete access to") == true) goto L20;
        L19:
            s.q(this.a, new Exception("code is " + r8));
            return;
        L6:
            if (r6.d() == null) goto L8;
            r0 = r6.d().getMessage();
            goto L9
        L8:
            r0 = null;
            goto L9
        }
    }

    class e implements com.hiyo.grace.h<String> {
        final /* synthetic */ s a;

        e(s r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r4, Throwable r5) {
            com.yy.base.logger.m.c("GcsUploader", "resumeUpload error", r5, new Object[0]);
            if ((r5 instanceof CancelException) == false) goto L9;
            com.yy.base.logger.m.l("GcsUploader", "upload onCanceled", new Object[0]);
            if (s.j(this.a) != null) goto L7;
            return;
        L7:
            if (s.j(this.a).c(s.m(this.a)) == false) goto L12;
            s.j(this.a).onCancel();
            return;
        L12:
            return;
        L9:
            s.q(this.a, r5);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r8, r1<String> r9) {
            com.yy.base.logger.m.l("GcsUploader", "resumeUpload code: %d, res: %s", new Object[]{Integer.valueOf(r9.e()), r9.c()});
            Map<String, List<String>> r10 = r9.j().d();
            com.yy.base.logger.m.l("GcsUploader", "mCurUploadSize " + s.g(this.a), new Object[0]);
            String r11 = r10.get("range").get(0);     // Catch: Exception -> L8
            if (p1.G(r11) == false) goto L6;
            s.h(this.a, Long.parseLong(r11.split("-")[1]));     // Catch: Exception -> L8
            s.i(this.a, 1);     // Catch: Exception -> L8
        L17:
        L9:
            com.yy.base.logger.m.l("GcsUploader", "reset mCurUploadSize " + s.g(this.a), new Object[0]);
            if (s.g(this.a) != 0) goto L12;
        L15:
            s.r(this.a, new Exception("resume upload range not find"));
            return;
        L12:
            if (s.g(this.a) >= s.o(this.a)) goto L15;
            s r12 = this.a;
            s.k(r12, s.s(r12), s.t(this.a));
            return;
        L6:
            s.h(this.a, 0);     // Catch: Exception -> L8
        L8:
            s.h(this.a, 0);
            goto L9
        }
    }

    class f extends Request.a<String> {
        final /* synthetic */ s a;

        f(s r1) {
            this.a = r1;
        }
    }

    class g extends d0.b {
        final /* synthetic */ WritableByteChannel a;
        final /* synthetic */ ByteArrayOutputStream b;
        final /* synthetic */ s c;

        g(s r1, WritableByteChannel r2, ByteArrayOutputStream r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // org.chromium.net.d0.b
        public void a(d0 r3, e0 r4) {
            super.a(r3, r4);
            com.yy.base.logger.m.l("GcsUploader", "upload onCanceled", new Object[0]);
            if (s.j(this.c) != null) goto L5;
        L7:
            s.r(this.c, new CronetExceptionImpl("cancel", new Exception("cancel")));
            return;
        L5:
            if (s.j(this.c).c(s.m(this.c)) == false) goto L7;
            s.j(this.c).onCancel();
        }

        @Override // org.chromium.net.d0.b
        public void b(d0 r2, e0 r3, CronetException r4) {
            com.yy.base.logger.m.l("GcsUploader", "upload onFailed e " + r4, new Object[0]);
            s.r(this.c, r4);
        }

        @Override // org.chromium.net.d0.b
        public void c(d0 r1, e0 r2, ByteBuffer r3) throws Exception {
            r3.flip();
            this.a.write(r3);
            r3.clear();
            r1.e(r3);
        }

        @Override // org.chromium.net.d0.b
        public void d(d0 r1, e0 r2, String r3) throws Exception {
            com.yy.base.logger.m.l("GcsUploader", "upload onRedirectReceived", new Object[0]);
        }

        @Override // org.chromium.net.d0.b
        public void e(d0 r3, e0 r4) throws Exception {
            com.yy.base.logger.m.l("GcsUploader", "upload onResponseStarted", new Object[0]);
            r3.e(ByteBuffer.allocateDirect(Segment.SIZE));
        }

        @Override // org.chromium.net.d0.b
        public void f(d0 r4, e0 r5) {
            String r6 = p1.a(this.b.toByteArray()) + "";
            com.yy.base.logger.m.l("GcsUploader", "upload onSucceeded String " + r6 + " uploadfile code " + r5.c(), new Object[0]);
            int r7 = r5.c();
            if (r7 != 200) goto L5;
        L12:
            s.p(this.c);
            return;
        L5:
            if (r7 == 403) goto L7;
        L11:
            String r8 = "code is " + r7;
            s.q(this.c, new CronetExceptionImpl(r8, new Exception(r8)));
            return;
        L7:
            if (r6.contains("Access denied") == false) goto L11;
            if (r6.contains("storage.objects.delete access to") == false) goto L11;
            goto L11
        }
    }

    class h extends d0.b {
        final /* synthetic */ WritableByteChannel a;
        final /* synthetic */ ByteArrayOutputStream b;
        final /* synthetic */ s c;

        h(s r1, WritableByteChannel r2, ByteArrayOutputStream r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // org.chromium.net.d0.b
        public void a(d0 r2, e0 r3) {
            super.a(r2, r3);
            com.yy.base.logger.m.l("GcsUploader", "upload onCanceled", new Object[0]);
            if (s.j(this.c) != null) goto L5;
            return;
        L5:
            if (s.j(this.c).c(s.m(this.c)) == false) goto L9;
            s.j(this.c).onCancel();
            return;
        }

        @Override // org.chromium.net.d0.b
        public void b(d0 r1, e0 r2, CronetException r3) {
            s.q(this.c, r3);
        }

        @Override // org.chromium.net.d0.b
        public void c(d0 r1, e0 r2, ByteBuffer r3) throws Exception {
            r3.flip();
            this.a.write(r3);
            r3.clear();
            r1.e(r3);
        }

        @Override // org.chromium.net.d0.b
        public void d(d0 r1, e0 r2, String r3) throws Exception {
        }

        @Override // org.chromium.net.d0.b
        public void e(d0 r8, e0 r9) throws Exception {
            com.yy.base.logger.m.l("GcsUploader", "upload onResponseStarted", new Object[0]);
            Map<String, List<String>> r10 = r9.a();
            com.yy.base.logger.m.d("GcsUploader", "mCurUploadSize " + s.g(this.c), new Object[0]);
            String r11 = r10.get("range").get(0);     // Catch: Exception -> L8
            if (p1.G(r11) == false) goto L6;
            s.h(this.c, Long.parseLong(r11.split("-")[1]));     // Catch: Exception -> L8
            s.i(this.c, 1);     // Catch: Exception -> L8
        L18:
        L9:
            com.yy.base.logger.m.d("GcsUploader", "reset mCurUploadSize " + s.g(this.c), new Object[0]);
            if (s.g(this.c) != 0) goto L12;
        L15:
            s.r(this.c, new CronetExceptionImpl("resume upload range not find", new Exception("resume upload range not find")));
        L16:
            r8.e(ByteBuffer.allocateDirect(Segment.SIZE));
            return;
        L12:
            if (s.g(this.c) >= s.o(this.c)) goto L15;
            s r12 = this.c;
            s.l(r12, s.s(r12), s.t(this.c));
            goto L16
        L6:
            s.h(this.c, 0);     // Catch: Exception -> L8
        L8:
            s.h(this.c, 0);
            goto L9
        }

        @Override // org.chromium.net.d0.b
        public void f(d0 r2, e0 r3) {
            com.yy.base.logger.m.l("GcsUploader", "upload onSucceeded String " + p1.a(this.b.toByteArray()) + " code " + r3.c(), new Object[0]);
        }
    }

    s(String r2, GoogleTokenInfo r3, String r4, String r5, long r6) {
        this.o = new com.yy.hiyo.mixmodule.oss.google.d();
        this.q = new a(this);
        this.h = r2;
        this.a = new File(r2);
        this.d = r3;
        this.b = r4;
        this.c = r5;
        this.j = r6;
    }

    private /* synthetic */ FileChannel A() throws IOException {
        return new FileInputStream(this.a).getChannel();
    }

    private /* synthetic */ void B() {
        this.e.b(this.g, this.f);
    }

    private /* synthetic */ void C(int r3, Throwable r4) {
        this.e.a(r3, new Exception(r4));
    }

    private /* synthetic */ void D(String r2) {
        this.e.onSuccess(r2);
    }

    private void E(final Throwable r13) {
        final int r0 = com.yy.base.utils.network.g.s(r13);
        com.yy.base.logger.m.d("GcsUploader", "final upload error code: " + r0, new Object[0]);
        if (this.e == null) goto L5;
        com.yy.base.taskexecutor.u.W(new o(this, r0, r13));
    L5:
        long r8 = SystemClock.uptimeMillis() - this.j;
        if (r13 == null) goto L8;
        String r14 = r13.toString();
    L9:
        com.yy.hiyo.mixmodule.oss.stat.b.a(r0, r14, this.h, r8, this.f, this.b, r8, this.k, y());
        return;
    L8:
        r14 = "null";
        goto L9
    }

    private void F() {
        final String r1 = "https://" + this.d.cdn_access_domain + "/" + this.d.blob_prefix + this.b;
        if (this.e == null) goto L5;
        com.yy.base.taskexecutor.u.W(new p(this, r1));
    L5:
        long r13 = SystemClock.uptimeMillis() - this.j;
        com.yy.hiyo.mixmodule.oss.stat.b.a(0, "", this.h, r13, this.f, this.b, r13, this.k, y());
    }

    private void G() {
        if (this.n != null) goto L5;
        this.n = "application/octet-stream";
    L5:
        com.yy.base.okhttp.g.r().S(new f(this).url(z()).group(BizScenc.UPLOAD).connectTimeout(l.a() * 1000).method(RequestMethod.PUT, com.hiyo.grace.d.a.d(k0.e.b(this.n), "".getBytes(StandardCharsets.UTF_8), 0, 0)).addHeader("Content-Range", "bytes */" + this.f).build()).enqueue(new e(this));
    }

    private void H() {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();     // Catch: Exception -> L4
        org.chromium.net.h r1 = com.yy.base.okhttp.g.y(com.yy.base.okhttp.g.r()).h(z(), new h(this, Channels.newChannel(r0), r0), this.o).i(4).m(b0.a("".getBytes(kotlin.text.b.b)), this.o).e("Content-Type", "application/octet-stream").e("Content-Range", "bytes */" + this.f).h("PUT").f();     // Catch: Exception -> L4
        this.p = r1;     // Catch: Exception -> L4
        r1.f();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("GcsUploader", "resumeUpload error", e, new Object[0]);
    }

    private void I(Throwable r3) {
        int r0 = this.i;
        if (r0 > 2) goto L5;
        this.i = r0 + 1;
        J(this.e);
        return;
    L5:
        E(r3);
    }

    private void K() {
    L7:
        e = move-exception;
        if (com.yy.base.g.f == true) goto L22;
        com.yy.base.logger.m.c("GcsUploader", "uploadAsync error", e, new Object[0]);
    L11:
        String r4 = w();
        String r5 = v();
        com.yy.base.logger.m.l("GcsUploader", "start upload currentUpload: %d, contentRange: %s, contentLength: %s", new Object[]{Long.valueOf(this.g), r4, r5});
        if (this.g <= 0) goto L17;
        this.k = true;
        if (u() == false) goto L16;
        G();
        return;
    L16:
        H();
        return;
    L17:
        this.k = false;
        if (u() == false) goto L20;
        L(r5, r4);
        return;
    L20:
        M(r5, r4);
        return;
    L22:
        throw e;
    L4:
        if (this.f > 0) goto L11;
        this.f = this.a.length();     // Catch: Exception -> L7
        goto L11
    }

    private void L(String r7, String r8) {
        this.l = this.g;
        this.n = "application/octet-stream";
        long r0 = l.a() * 1000;
        Request.a<String> r9 = new c(this).url(z()).group(BizScenc.UPLOAD).readTimeout(r0).connectTimeout(r0).writeTimeout(r0).retryStrategy(new b(this)).addHeader("Content-Length", r7);
        Iterator<Map.Entry<String, String>> r1 = this.d.header.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Map.Entry<String, String> r2 = r1.next();
        String r3 = r2.getKey();
        String r4 = r2.getValue();
        r9.addHeader(r3, r4);
        if (p1.k(r3, "Content-Type") == false) goto L4;
        this.n = r4;
        goto L4
    L8:
        r9.put(new x(this.a, this.l, k0.e.b(this.n)));
        if (this.l <= 0) goto L11;
        r9.addHeader("Content-Range", r8);
    L11:
        com.hiyo.grace.g<String> r10 = com.yy.base.okhttp.g.r().S(r9.build());
        this.m = r10;
        r10.enqueue(new d(this));
    }

    private void M(String r6, String r7) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();     // Catch: Exception -> L11
        WritableByteChannel r1 = Channels.newChannel(r0);     // Catch: Exception -> L11
        d0.a r8 = com.yy.base.okhttp.g.y(com.yy.base.okhttp.g.r()).h(z(), new g(this, r1, r0), this.o).m(x(), this.o).e("Content-Length", r6);     // Catch: Exception -> L11
        if (this.g <= 0) goto L5;
        r8 = r8.a("Content-Range", r7);     // Catch: Exception -> L11
    L5:
        Iterator<Map.Entry<String, String>> r9 = this.d.header.entrySet().iterator();     // Catch: Exception -> L11
    L7:
        if (r9.hasNext() == false) goto L9;
        Map.Entry<String, String> r2 = r9.next();     // Catch: Exception -> L11
        r8.a(r2.getKey(), r2.getValue());     // Catch: Exception -> L11
        goto L7
    L9:
        d0 r10 = r8.d(4).c("PUT").b();     // Catch: Exception -> L11
        this.p = r10;     // Catch: Exception -> L11
        r10.f();     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("GcsUploader", "uploadFile error", e, new Object[0]);
    }

    public static /* synthetic */ void b(s r0) {
        r0.K();
    }

    public static /* synthetic */ void c(s r0) {
        r0.B();
    }

    public static /* synthetic */ void d(s r0, String r1) {
        r0.D(r1);
    }

    public static /* synthetic */ FileChannel e(s r0) {
        return r0.A();
    }

    public static /* synthetic */ void f(s r0, int r1, Throwable r2) {
        r0.C(r1, r2);
    }

    static /* synthetic */ long g(s r2) {
        return r2.g;
    }

    static /* synthetic */ long h(s r0, long r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ long i(s r2, long r3) {
        long r0 = r2.g + r3;
        r2.g = r0;
        return r0;
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.oss.b j(s r0) {
        return r0.e;
    }

    static /* synthetic */ void k(s r0, String r1, String r2) {
        r0.L(r1, r2);
    }

    static /* synthetic */ void l(s r0, String r1, String r2) {
        r0.M(r1, r2);
    }

    static /* synthetic */ String m(s r0) {
        return r0.b;
    }

    static /* synthetic */ d0 n(s r0) {
        return r0.p;
    }

    static /* synthetic */ long o(s r2) {
        return r2.f;
    }

    static /* synthetic */ void p(s r0) {
        r0.F();
    }

    static /* synthetic */ void q(s r0, Throwable r1) {
        r0.E(r1);
    }

    static /* synthetic */ void r(s r0, Throwable r1) {
        r0.I(r1);
    }

    static /* synthetic */ String s(s r0) {
        return r0.v();
    }

    static /* synthetic */ String t(s r0) {
        return r0.w();
    }

    private static boolean u() {
        return d1.g("gcs_upload_use_grace", true);
    }

    private String v() {
        return String.valueOf(this.f - this.g);
    }

    private String w() {
        Object[] r0 = new Object[3];
        long r1 = this.g;
        if (r1 > 0) goto L6;
        r1 = 0;
    L6:
        r0[0] = Long.valueOf(r1);
        r0[1] = Long.valueOf(this.f - 1);
        r0[2] = Long.valueOf(this.f);
        return String.format("bytes %s-%s/%s", r0);
    }

    private z x() {
        return new com.yy.hiyo.mixmodule.oss.google.a(new q(this), this.q, this.g);
    }

    private static String y() {
        if (u() == false) goto L6;
        return "2";
    L6:
        return "1";
    }

    private String z() {
        return this.c;
    }

    void J(com.yy.hiyo.mixmodule.oss.b r6) {
        this.e = r6;
        if (r6.c(this.b) == false) goto L9;
        com.hiyo.grace.g<String> r7 = this.m;
        if (r7 == null) goto L7;
        r7.cancel();
        return;
    L7:
        this.e.onCancel();
        return;
    L9:
        Runnable r8 = new n(this);
        long r2 = 0;
        if (this.g <= 0) goto L12;
        r2 = 200;
    L12:
        com.yy.base.taskexecutor.u.r(r8, r2);
    }

    @Override // com.hiyo.grace.w0.a
    public void a(int r1, long r2, long r4) {
        this.g = this.l + r2;
        com.yy.hiyo.mixmodule.oss.b r3 = this.e;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.c(this.b) == false) goto L10;
        com.yy.base.logger.m.w("GcsUploader", "onProgress, upload cancel", new Object[0]);
        com.hiyo.grace.g<String> r5 = this.m;
        if (r5 == null) goto L12;
        r5.cancel();
        return;
    L12:
        return;
    L10:
        com.yy.base.taskexecutor.u.W(new m(this));
    }
}
