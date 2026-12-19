package com.yy.mobile.http;

import android.os.Handler;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a<T> implements Request<T> {
    protected o a;
    protected com.yy.mobile.http.c b;
    protected Object c;
    protected int d;
    protected String f;
    protected String g;
    protected Integer h;
    protected v i;
    protected w<T> j;
    protected boolean k;
    protected AtomicBoolean l;
    protected boolean m;
    protected a0 n;
    protected com.yy.mobile.http.c.a o;
    protected z p;
    protected y q;
    protected s r;
    protected f s;
    protected Map<String, String> t;
    protected Map<String, Object> u;
    protected d v;
    protected Request.Priority w;
    protected int x;
    public x y;

    /* JADX INFO: renamed from: com.yy.mobile.http.a$a, reason: collision with other inner class name */
    protected class RunnableC2674a implements Runnable {
        private final Request a;
        private final String b;
        private final f c;
        final /* synthetic */ a d;

        public RunnableC2674a(a r1, Request r2, f r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.finish(this.b);
            f r0 = this.c;
            if (r0 == null) goto L6;
            r0.onCancel();
            return;
        }
    }

    protected class b implements Runnable {
        private final Request a;
        private final r b;
        private final s c;
        final /* synthetic */ a d;

        public b(a r1, Request r2, s r3, r r4) {
            this.d = r1;
            this.a = r2;
            this.c = r3;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isCanceled() == false) goto L6;
            this.a.finish("Canceled in delivery runnable");
            return;
        L6:
            s r0 = this.c;
            if (r0 == null) goto L10;
            r0.a(this.b);
            return;
        }
    }

    protected class c implements Runnable {
        private final Request a;
        private final w b;
        private final Runnable c;
        final /* synthetic */ a d;

        public c(a r1, Request r2, w r3, Runnable r4) {
            this.d = r1;
            this.a = r2;
            this.c = r4;
            this.b = r3;
        }

        private void a(long r4) {
            if (r4 > 100) goto L5;
            return;
        L5:
            if (this.d.L().a() == true) goto L7;
            return;
        L7:
            if (n.e() == false) goto L12;
            n.a("OnResponse execute slow,time used %d,url=%s", new Object[]{Long.valueOf(r4), this.d.getUrl()});
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isCanceled() == false) goto L7;
            this.a.finish("canceled-at-delivery");
            return;
        L7:
            if (this.b.b() == false) goto L15;
            if (this.a.O() == null) goto L21;
            long r3 = System.currentTimeMillis();     // Catch: Exception -> L12
            this.a.O().onResponse(this.b.a);     // Catch: Exception -> L12
            a(System.currentTimeMillis() - r3);     // Catch: Exception -> L12
        L12:
            e = move-exception;
            n.b("SuccessListener response error.", new Object[]{e});
        L21:
            if (this.b.d == false) goto L23;
            n.f("intermediate-response", new Object[0]);
        L24:
            Runnable r0 = this.c;
            if (r0 == null) goto L32;
            r0.run();
            return;
        L32:
            return;
        L23:
            this.a.finish("done");
            goto L24
        L15:
            if (this.a.P() == null) goto L21;
            this.a.P().a(this.b.c);     // Catch: Exception -> L18
        L18:
            e = move-exception;
            n.b("ErrorListener response error.", new Object[]{e});
            goto L21
        }
    }

    public a(com.yy.mobile.http.c r7, String r8, z r9, y r10) {
        this(r7, r8, r9, r10, null);
    }

    public a(com.yy.mobile.http.c r3, String r4, z r5, y r6, s r7) {
        this.k = true;
        this.l = new AtomicBoolean(false);
        this.m = false;
        this.o = null;
        this.v = new h();
        this.w = Request.Priority.NORMAL;
        this.x = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.a = new BaseNetwork();
        this.d = 0;
        this.b = r3;
        this.f = com.yy.mobile.http.httpsparser.a.b(r4);
        this.p = r5;
        this.q = r6;
        this.r = r7;
        this.n = new k();
        this.t = new ConcurrentHashMap();
        this.u = new ConcurrentHashMap();
    }

    @Override // com.yy.mobile.http.Request
    public Map<String, Object> I() {
        return this.u;
    }

    @Override // com.yy.mobile.http.Request
    public void J(RequestError r1) {
        this.j = w.a(r1);
        V();
    }

    @Override // com.yy.mobile.http.Request
    public s K() {
        return this.r;
    }

    @Override // com.yy.mobile.http.Request
    public v L() {
        return this.i;
    }

    @Override // com.yy.mobile.http.Request
    public void M(r r4) {
        if (this.i != null) goto L5;
        return;
    L5:
        if (n.e() == false) goto L7;
        n.a("On progress " + r4, new Object[0]);
    L7:
        Handler r0 = this.i.getHandler();
        if (r0 != null) goto L10;
        new b(this, this, this.r, r4).run();
        return;
    L10:
        r0.post(new b(this, this, this.r, r4));
    }

    @Override // com.yy.mobile.http.Request
    public com.yy.mobile.http.c N() {
        return this.b;
    }

    @Override // com.yy.mobile.http.Request
    public z O() {
        return this.p;
    }

    @Override // com.yy.mobile.http.Request
    public y P() {
        return this.q;
    }

    @Override // com.yy.mobile.http.Request
    public String Q() {
        return this.g;
    }

    @Override // com.yy.mobile.http.Request
    public com.yy.mobile.http.c.a R() {
        return this.o;
    }

    @Override // com.yy.mobile.http.Request
    public a0 S() {
        return this.n;
    }

    @Override // com.yy.mobile.http.Request
    public o T() {
        return this.a;
    }

    @Override // com.yy.mobile.http.Request
    public void U(com.yy.mobile.http.c.a r1) {
        this.o = r1;
    }

    @Override // com.yy.mobile.http.Request
    public void V() {
        l(null);
    }

    public int c(Request<T> r3) {
        Request.Priority r0 = getPriority();
        Request.Priority r1 = r3.getPriority();
        if (r0 != r1) goto L6;
        return getSequence() - r3.getSequence();
    L6:
        return r1.ordinal() - r0.ordinal();
    }

    @Override // com.yy.mobile.http.Request
    public void cancel() {
        com.yy.base.logger.m.l("BaseRequest", "cancel request %s", new Object[]{this.f});
        o r1 = this.a;
        if (r1 == null) goto L5;
        r1.cancel();
    L5:
        this.l.set(true);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return c((Request) r1);
    }

    public void d(f r1) {
        this.s = r1;
    }

    public void e(y r1) {
        this.q = r1;
    }

    public void f(s r1) {
        this.r = r1;
    }

    @Override // com.yy.mobile.http.Request
    public void finish(String r1) {
        v r2 = this.i;
        if (r2 == null) goto L6;
        r2.f(this);
        return;
    }

    public void g(a0 r1) {
        this.n = r1;
    }

    @Override // com.yy.mobile.http.Request
    public Map<String, String> getHeaders() {
        return this.t;
    }

    @Override // com.yy.mobile.http.Request
    public String getKey() {
        return getUrl();
    }

    @Override // com.yy.mobile.http.Request
    public Request.Priority getPriority() {
        return this.w;
    }

    @Override // com.yy.mobile.http.Request
    public w<T> getResponse() {
        return this.j;
    }

    @Override // com.yy.mobile.http.Request
    public int getSequence() {
        return this.h.intValue();
    }

    @Override // com.yy.mobile.http.Request
    public Object getTag() {
        return this.c;
    }

    @Override // com.yy.mobile.http.Request
    public int getTimeoutMs() {
        return this.n.b();
    }

    @Override // com.yy.mobile.http.Request
    public String getUrl() {
        return this.f;
    }

    public void h(boolean r1) {
        this.k = r1;
    }

    @Override // com.yy.mobile.http.Request
    public boolean hasHadResponseDelivered() {
        return this.m;
    }

    public void i(z r1) {
        this.p = r1;
    }

    @Override // com.yy.mobile.http.Request
    public boolean isCanceled() {
        return this.l.get();
    }

    @Override // com.yy.mobile.http.Request
    public void j(int r1) {
        this.h = Integer.valueOf(r1);
    }

    @Override // com.yy.mobile.http.Request
    public void k(String r4) {
        v r0 = this.i;
        if (r0 == null) goto L9;
        Handler r1 = r0.getHandler();
        if (r1 != null) goto L7;
        new RunnableC2674a(this, this, this.s, r4).run();
        return;
    L7:
        r1.post(new RunnableC2674a(this, this, this.s, r4));
        return;
    }

    @Override // com.yy.mobile.http.Request
    public void l(Runnable r5) {
        v r0 = this.i;
        if (r0 == null) goto L9;
        Handler r1 = r0.getHandler();
        if (r1 != null) goto L7;
        new c(this, this, getResponse(), r5).run();
        return;
    L7:
        n.f("Deliver (success=%b) response for request url=%s", new Object[]{Boolean.valueOf(getResponse().b()), getUrl()});
        r1.post(new c(this, this, getResponse(), r5));
        return;
    }

    @Override // com.yy.mobile.http.Request
    public void markDelivered() {
        this.m = true;
    }

    @Override // com.yy.mobile.http.Request
    public void n(v r1) {
        this.i = r1;
    }

    public void o(Object r1) {
        this.c = r1;
    }

    @Override // com.yy.mobile.http.Request
    public void setUrl(String r1) {
        this.f = r1;
    }

    @Override // com.yy.mobile.http.Request
    public boolean shouldCache() {
        return this.k;
    }

    public String toString() {
        return getClass().getName() + "mUrl='" + this.f + "'}";
    }
}
