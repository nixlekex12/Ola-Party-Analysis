package com.yy.hago.cronet;

import android.text.TextUtils;
import com.yy.hago.urlconnection.CancelException;
import com.yy.hago.urlconnection.UnknownException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.CronetException;
import org.chromium.net.x;

/* JADX INFO: loaded from: classes5.dex */
public class e implements a {
    private final n a;
    private com.yy.hago.urlconnection.e b;
    private final AtomicBoolean c;
    private final AtomicBoolean d;
    private x.a f;
    private final d g;
    private final g h;

    public e(n r3, d r4) {
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.a = r3;
        this.g = r4;
        this.h = r4.x();
        q r5 = r4.A();
        if (r5 == null) goto L6;
        this.f = r5.a(this);
        return;
    }

    private void b(com.yy.hago.urlconnection.e r1, n r2) throws IOException {
        r1.B(r2.a());
    }

    private void c() throws IOException {
        com.yy.hago.urlconnection.e r0 = new com.yy.hago.urlconnection.e(this.a.h(), this.g.w(), this.f);
        this.b = r0;
        r0.setInstanceFollowRedirects(this.a.d());
        n r1 = g();
        Iterator<Map.Entry<String, List<String>>> r2 = r1.c().h().entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L14;
        Map.Entry<String, List<String>> r3 = r2.next();
        String r4 = r3.getKey();
        if (r4 == null) goto L4;
        if ("Accept-Encoding".equalsIgnoreCase(r4) == true) goto L4;
        Iterator<String> r5 = r3.getValue().iterator();
    L12:
        if (r5.hasNext() == false) goto L4;
        String r6 = r5.next();
        this.b.setRequestProperty(r3.getKey(), r6);
        goto L12
    L14:
        int r7 = r1.h;
        if (this.g.C() == true) goto L18;
        if (r7 > 0) goto L18;
        r7 = this.g.t();
    L18:
        if (r7 <= 0) goto L20;
        this.b.setConnectTimeout(r7);
    L20:
        int r8 = r1.i;
        if (r8 > 0) goto L23;
        r8 = this.g.F();
    L23:
        if (r8 <= 0) goto L25;
        this.b.setReadTimeout(r8);
    L25:
        com.yy.hago.urlconnection.e r9 = this.b;
        if (r1.g == true) goto L28;
    L30:
        boolean r10 = false;
    L31:
        r9.setUseCaches(r10);
        this.b.setDoInput(true);
        h(this.b, this.a);
        return;
    L28:
        if (this.g.B() == false) goto L30;
        r10 = true;
        goto L31
    }

    private n g() {
        n r0 = this.a;
        List<j> r1 = this.g.y();
        if (r1 == null) goto L8;
        Iterator<j> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r0 = r2.next().a(r0);
    L8:
        return r0;
    }

    private void h(com.yy.hago.urlconnection.e r12, n r13) throws IOException {
        String r0 = r13.e();
        r0.hashCode();
        byte r10 = -1;
        switch(r0.hashCode()) {
            case -531492226: goto L34;
            case 70454: goto L30;
            case 79599: goto L26;
            case 2213344: goto L22;
            case 2461856: goto L18;
            case 75900968: goto L14;
            case 80083237: goto L10;
            case 2012838315: goto L6;
            default: goto L37;
        };
    L37:
        switch(r10) {
            case 0: goto L48;
            case 1: goto L47;
            case 2: goto L46;
            case 3: goto L45;
            case 4: goto L43;
            case 5: goto L42;
            case 6: goto L41;
            case 7: goto L40;
            default: goto L39;
        };
    L40:
        r12.setRequestMethod("DELETE");
        return;
    L41:
        r12.setRequestMethod("TRACE");
        return;
    L42:
        r12.setRequestMethod("PATCH");
    L44:
        b(r12, r13);
        return;
    L43:
        r12.setRequestMethod("POST");
        goto L44
    L45:
        r12.setRequestMethod("HEAD");
        return;
    L46:
        r12.setRequestMethod("PUT");
        goto L44
    L47:
        r12.setRequestMethod("GET");
        return;
    L48:
        r12.setRequestMethod("OPTIONS");
        return;
    L39:
        throw new UnknownException("unknown request method");
    L6:
        if (r0.equals("DELETE") == false) goto L37;
        r10 = 7;
        goto L37
    L10:
        if (r0.equals("TRACE") == false) goto L37;
        r10 = 6;
        goto L37
    L14:
        if (r0.equals("PATCH") == false) goto L37;
        r10 = 5;
        goto L37
    L18:
        if (r0.equals("POST") == false) goto L37;
        r10 = 4;
        goto L37
    L22:
        if (r0.equals("HEAD") == false) goto L37;
        r10 = 3;
        goto L37
    L26:
        if (r0.equals("PUT") == false) goto L37;
        r10 = 2;
        goto L37
    L30:
        if (r0.equals("GET") == false) goto L37;
        r10 = 1;
        goto L37
    L34:
        if (r0.equals("OPTIONS") == false) goto L37;
        r10 = 0;
        goto L37
    }

    @Override // com.yy.hago.cronet.a
    public void cancel() {
        this.d.set(true);
        com.yy.hago.urlconnection.e r0 = this.b;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    @Override // com.yy.hago.cronet.a
    public void d(b r4) {
        if (this.c.compareAndSet(false, true) == true) goto L6;
        if (r4 == null) goto L6;
        r4.b(this, new UnknownException("already executed"));
    L6:
        f().c(new c(r4, this));
    }

    r e() throws IOException {
        c();     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
        if (isCanceled() == true) goto L20;
        this.b.connect();     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
        int r3 = this.b.getResponseCode();     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
        String r4 = this.b.getResponseMessage();     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
        if (isCanceled() == true) goto L18;
        if (r3 == (-1)) goto L16;
        String r1 = this.b.getContentType();     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
        if (TextUtils.isEmpty(r1) == false) goto L12;
        k r2 = null;
    L14:
        return new r(r3, r4, this.b.getContentLength(), this.b.getInputStream(), this.b.getHeaderFields(), r2, this.b.w(), this.b.E(), this.b.A());
    L12:
        r2 = k.b(r1);     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
        goto L14
    L16:
        throw new UnknownException("could not retrieve response code from HttpConnection");     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
    L18:
        throw new CancelException("canceled");     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
    L20:
        throw new CancelException("already cancel");     // Catch: Throwable -> L21 SocketTimeoutException -> L24 CronetException -> L26
    L28:
        th = move-exception;
        if (0 != 0) goto L31;
        this.b.disconnect();
    L31:
        throw th;
    L26:
        e = move-exception;
        throw e;     // Catch: Throwable -> L28
    L24:
        e = move-exception;
        throw e;     // Catch: Throwable -> L28
    L21:
        th = move-exception;
        throw new UnknownException(th.getLocalizedMessage(), th);     // Catch: Throwable -> L28
    }

    @Override // com.yy.hago.cronet.a
    public r execute() throws IOException {
        if (this.c.compareAndSet(false, true) == false) goto L11;
        f().d(this);     // Catch: Throwable -> L7
        r r0 = e();     // Catch: Throwable -> L7
        f().g(this);
        return r0;
    L7:
        th = move-exception;
        f().g(this);
        throw th;
    L11:
        throw new UnknownException("already executed");
    }

    public g f() {
        return this.h;
    }

    public boolean isCanceled() {
        return this.d.get();
    }

    @Override // com.yy.hago.cronet.a
    public n request() {
        return this.a;
    }
}
