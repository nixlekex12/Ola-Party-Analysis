package com.yy.hago.urlconnection;

import android.annotation.SuppressLint;
import android.util.Pair;
import com.yy.hago.cronet.k;
import com.yy.hago.cronet.l;
import com.yy.hago.cronet.m;
import com.yy.hago.cronet.o;
import com.yy.hago.cronet.p;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Buffer;
import org.chromium.net.CronetException;
import org.chromium.net.d0;
import org.chromium.net.e0;
import org.chromium.net.x;

/* JADX INFO: loaded from: classes5.dex */
public class e extends HttpURLConnection {
    private static final String u = null;
    private final org.chromium.net.d a;
    private final h b;
    private d0 c;
    private final List<Pair<String, String>> d;
    private boolean e;
    private int f;
    private boolean g;
    private int h;
    private final f i;
    private g j;
    private e0 k;
    private CronetException l;
    private boolean m;
    private int n;
    private boolean o;
    private List<Map.Entry<String, String>> p;
    private Map<String, List<String>> q;
    private final x.a r;
    private int s;
    private o t;

    class a extends x.a {
        private final AtomicBoolean b;
        final /* synthetic */ x.a c;
        final /* synthetic */ e d;

        a(e r1, Executor r2, x.a r3) {
            this.d = r1;
            this.c = r3;
            super(r2);
            this.b = new AtomicBoolean(false);
        }

        @Override // org.chromium.net.x.a
        public void b(x r12) {
            if (this.b.compareAndSet(false, true) == false) goto L10;
            x.a r0 = this.c;
            String r2 = r12.g();
            Collection<Object> r3 = r12.a();
            x.b r4 = r12.d();
            int r5 = r12.c();
            e0 r6 = r12.e();
            if (r12.b() != null) goto L7;
            CronetException r1 = e.a(this.d);
        L8:
            r0.b(new p(r2, r3, r4, r5, r6, r1, r12.f(), e.c(this.d)));
            return;
        L7:
            r1 = r12.b();
            goto L8
        }
    }

    private class b extends d0.b {
        final /* synthetic */ e a;

        public b(e r1) {
            this.a = r1;
        }

        private void g(CronetException r2) {
            e.b(this.a, r2);
            if (e.f(this.a) == null) goto L6;
            e.f(this.a).c(r2);
        L6:
            if (e.g(this.a) == null) goto L8;
            e.g(this.a).g(r2);
        L8:
            e.i(this.a, true);
            e.j(this.a).c();
        }

        @Override // org.chromium.net.d0.b
        public void a(d0 r1, e0 r2) {
            e.h(this.a, r2);
            g(new CancelException("cancel called"));
        }

        @Override // org.chromium.net.d0.b
        public void b(d0 r1, e0 r2, CronetException r3) {
            if (r3 == null) goto L6;
            e.h(this.a, r2);
            g(r3);
            return;
        L6:
            throw new IllegalStateException("Exception cannot be null in onFailed.");
        }

        @Override // org.chromium.net.d0.b
        public void c(d0 r1, e0 r2, ByteBuffer r3) {
            e.h(this.a, r2);
            e.j(this.a).c();
        }

        @Override // org.chromium.net.d0.b
        public void d(d0 r2, e0 r3, String r4) {
            e.k(this.a, true);
            e.e(this.a);
            URL r5 = new URL(r4);     // Catch: MalformedURLException -> L13
            boolean r6 = r5.getProtocol().equals(e.l(this.a).getProtocol());     // Catch: MalformedURLException -> L13
            if (e.m(this.a) == false) goto L7;
            e.n(this.a, r5);     // Catch: MalformedURLException -> L13
        L7:
            if (e.o(this.a) == false) goto L11;
            if (r6 == false) goto L11;
            e.d(this.a).c();     // Catch: MalformedURLException -> L13
            return;
        L11:
            e.h(this.a, r3);
            e.d(this.a).a();
            g(null);
        }

        @Override // org.chromium.net.d0.b
        public void e(d0 r1, e0 r2) {
            e.h(this.a, r2);
            e.i(this.a, true);
            e.j(this.a).c();
        }

        @Override // org.chromium.net.d0.b
        public void f(d0 r1, e0 r2) {
            e.h(this.a, r2);
            g(null);
        }
    }

    static {
        u = e.class.getSimpleName();
    }

    public e(URL r1, org.chromium.net.d r2, x.a r3) {
        super(r1);
        this.a = r2;
        if (r3 == null) goto L5;
        a r4 = new a(this, r3.a(), r3);
    L6:
        this.r = r4;
        this.b = new h();
        this.i = new f(this);
        this.d = new ArrayList();
        return;
    L5:
        r4 = null;
        goto L6
    }

    private final void C(String r2, String r3, boolean r4) {
        if (((HttpURLConnection) this).connected == true) goto L13;
        int r0 = r(r2);
        if (r0 < 0) goto L10;
        if (r4 == false) goto L9;
        this.d.remove(r0);
        goto L10
    L9:
        throw new UnsupportedOperationException("Cannot add multiple headers of the same key, " + r2 + ". crbug.com/432719.");
    L10:
        this.d.add(Pair.create(r2, r3));
        return;
    L13:
        throw new IllegalStateException("Cannot modify request property after connection is made.");
    }

    private void D() throws IOException {
        if (((HttpURLConnection) this).connected == false) goto L5;
        return;
    L5:
        org.chromium.net.h.a r0 = (org.chromium.net.h.a) this.a.e(getURL().toString(), new b(this), this.b);
        if (((HttpURLConnection) this).doOutput == true) goto L8;
    L24:
        Iterator<Pair<String, String>> r1 = this.d.iterator();
    L26:
        if (r1.hasNext() == false) goto L29;
        Pair<String, String> r2 = r1.next();
        r0.e((String) r2.first, (String) r2.second);
        goto L26
    L29:
        if (getUseCaches() == true) goto L31;
        r0.g();
    L31:
        r0.h(((HttpURLConnection) this).method);
        if (this.e == false) goto L35;
        r0.k(this.f);
    L35:
        if (this.g == false) goto L37;
        r0.l(this.h);
    L37:
        r0.j(this.r);
        org.chromium.net.h r3 = r0.f();
        this.c = r3;
        r3.f();
        ((HttpURLConnection) this).connected = true;
        return;
    L8:
        if (((HttpURLConnection) this).method.equals("GET") == false) goto L10;
        ((HttpURLConnection) this).method = "POST";
    L10:
        g r4 = this.j;
        if (r4 == null) goto L19;
        r0.m(r4.d(), this.b);
        if (getRequestProperty("Content-Length") == null) goto L15;
    L17:
        this.j.e();
    L22:
        if (getRequestProperty("Content-Type") != null) goto L24;
        addRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        goto L24
    L15:
        if (z() == true) goto L17;
        addRequestProperty("Content-Length", Long.toString(this.j.d().a()));
        goto L17
    L19:
        if (getRequestProperty("Content-Length") != null) goto L22;
        addRequestProperty("Content-Length", "0");
        goto L22
    }

    static /* synthetic */ CronetException a(e r0) {
        return r0.l;
    }

    static /* synthetic */ CronetException b(e r0, CronetException r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ int c(e r0) {
        return r0.n;
    }

    static /* synthetic */ d0 d(e r0) {
        return r0.c;
    }

    static /* synthetic */ int e(e r2) {
        int r0 = r2.n;
        r2.n = r0 + 1;
        return r0;
    }

    static /* synthetic */ f f(e r0) {
        return r0.i;
    }

    static /* synthetic */ g g(e r0) {
        return r0.j;
    }

    static /* synthetic */ e0 h(e r0, e0 r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ boolean i(e r0, boolean r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ h j(e r0) {
        return r0.b;
    }

    static /* synthetic */ boolean k(e r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ URL l(e r0) {
        return ((HttpURLConnection) r0).url;
    }

    static /* synthetic */ boolean m(e r0) {
        return ((HttpURLConnection) r0).instanceFollowRedirects;
    }

    static /* synthetic */ URL n(e r0, URL r1) {
        ((HttpURLConnection) r0).url = r1;
        return r1;
    }

    static /* synthetic */ boolean o(e r0) {
        return ((HttpURLConnection) r0).instanceFollowRedirects;
    }

    private void q() throws IOException {
        if (this.o == false) goto L13;
        CronetException r0 = this.l;
        if (r0 == null) goto L7;
        throw r0;
    L7:
        if (this.k == null) goto L10;
        return;
    L10:
        throw new NullPointerException("Response info is null when there is no exception.");
    L13:
        throw new IllegalStateException("No response.");
    }

    private int r(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.d.size()) goto L9;
        if (((String) this.d.get(r0).first).equalsIgnoreCase(r3) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    private Map<String, List<String>> s() {
        Map<String, List<String>> r0 = this.q;
        if (r0 == null) goto L5;
        return r0;
    L5:
        TreeMap r1 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<Map.Entry<String, String>> r2 = t().iterator();
    L7:
        if (r2.hasNext() == false) goto L12;
        Map.Entry<String, String> r3 = r2.next();
        ArrayList r4 = new ArrayList();
        if (r1.containsKey(r3.getKey()) == false) goto L11;
        r4.addAll((Collection) r1.get(r3.getKey()));
    L11:
        r4.add(r3.getValue());
        r1.put(r3.getKey(), Collections.unmodifiableList(r4));
        goto L7
    L12:
        Map<String, List<String>> r5 = Collections.unmodifiableMap(r1);
        this.q = r5;
        return r5;
    }

    private List<Map.Entry<String, String>> t() {
        List<Map.Entry<String, String>> r0 = this.p;
        if (r0 == null) goto L5;
        return r0;
    L5:
        this.p = new ArrayList();
        Iterator<Map.Entry<String, String>> r1 = this.k.b().iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        Map.Entry<String, String> r2 = r1.next();
        if (r2.getKey().equalsIgnoreCase("Content-Encoding") == true) goto L7;
        this.p.add(new AbstractMap.SimpleImmutableEntry(r2));
        goto L7
    L11:
        List<Map.Entry<String, String>> r3 = Collections.unmodifiableList(this.p);
        this.p = r3;
        return r3;
    }

    private Map.Entry<String, String> u(int r4) {
        x();     // Catch: IOException -> L9
        List<Map.Entry<String, String>> r1 = t();
        if (r4 < r1.size()) goto L8;
        return null;
    L8:
        return r1.get(r4);
    L9:
        return null;
    }

    private void x() throws IOException {
        g r0 = this.j;
        if (r0 == null) goto L8;
        r0.c();
        if (z() == false) goto L8;
        this.j.close();
    L8:
        if (this.o == true) goto L19;
        D();
        if (this.s >= 0) goto L21;
        this.s = 0;
    L21:
        this.b.b(this.s);     // Catch: IOException -> L14
    L14:
        e = move-exception;
        if ((e instanceof SocketTimeoutException) == false) goto L18;
        p();
    L18:
        throw e;
    L19:
        q();
    }

    @SuppressLint({"NewApi"})
    private long y() {
        long r0 = ((HttpURLConnection) this).fixedContentLength;
        long r2 = getClass().getField("fixedContentLengthLong").getLong(this);     // Catch: Throwable -> L8
        if (r2 != (-1)) goto L7;
        return r0;
    L7:
        return r2;
    L12:
        return r0;
    }

    private boolean z() {
        if (((HttpURLConnection) this).chunkLength <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean A() {
        return this.m;
    }

    public void B(o r3) throws IOException {
        if (r3 == null) goto L12;
        this.t = r3;
        setDoOutput(true);
        if (getRequestProperties().containsKey("Content-Type") == true) goto L8;
        k r0 = r3.c();
        if (r0 == null) goto L8;
        setRequestProperty("Content-Type", r0.toString());
    L8:
        OutputStream r1 = getOutputStream();
        if ((r1 instanceof c) == true) goto L13;
        Buffer r2 = new Buffer();
        r3.f(r2);
        r1.write(r2.readByteArray());
        r1.close();
        return;
    L13:
        return;
    }

    public boolean E() {
        x();     // Catch: IOException -> L4
        return this.k.h();
    L4:
        return false;
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String r2, String r3) {
        C(r2, r3, false);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        getOutputStream();
        D();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        if (((HttpURLConnection) this).connected == false) goto L6;
        this.c.b();
        return;
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        x();     // Catch: IOException -> L8
        if (this.k.c() >= 400) goto L7;
        return null;
    L7:
        return this.i;
    L12:
        return null;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int r1) {
        Map.Entry<String, String> r2 = u(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getValue();
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String r4) {
        x();     // Catch: IOException -> L9
        Map<String, List<String>> r1 = s();
        if (r1.containsKey(r4) == true) goto L7;
        return null;
    L7:
        List<String> r5 = r1.get(r4);
        return r5.get(r5.size() - 1);
    L9:
        return null;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int r1) {
        Map.Entry<String, String> r2 = u(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getKey();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        x();     // Catch: IOException -> L5
        return s();
    L6:
        return Collections.emptyMap();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        x();
        return this.i;
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        if (this.j != null) goto L32;
        if (((HttpURLConnection) this).doOutput == false) goto L32;
        if (((HttpURLConnection) this).connected == true) goto L30;
        if (z() == false) goto L12;
        this.j = new com.yy.hago.urlconnection.b(this, ((HttpURLConnection) this).chunkLength, this.b);
    L11:
        D();
        goto L32
    L12:
        long r0 = y();
        if (r0 == (-1)) goto L15;
        this.j = new d(this, r0, this.b);
        goto L11
    L15:
        o r1 = this.t;
        com.yy.hago.cronet.h r2 = null;
        if ((r1 instanceof m) == false) goto L18;
        m r3 = (m) r1;
        l r4 = r3.h();
        r1 = r3.i();
    L20:
        if ((r1 instanceof com.yy.hago.cronet.h) == false) goto L22;
        r2 = (com.yy.hago.cronet.h) r1;
    L22:
        if (r2 == null) goto L25;
        g r5 = new c(this, r2, r4);
    L24:
        this.j = r5;
        goto L32
    L25:
        String r6 = getRequestProperty("Content-Length");
        if (r6 != null) goto L28;
        r5 = new com.yy.hago.urlconnection.a(this);
        goto L24
    L28:
        this.j = new com.yy.hago.urlconnection.a(this, Long.parseLong(r6));
        goto L32
    L18:
        r4 = null;
        goto L20
    L30:
        throw new ProtocolException("Cannot write to OutputStream after receiving response.");
    L32:
        return this.j;
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        if (((HttpURLConnection) this).connected == true) goto L15;
        TreeMap r0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<Pair<String, String>> r1 = this.d.iterator();
    L6:
        if (r1.hasNext() == false) goto L13;
        Pair<String, String> r2 = r1.next();
        if (r0.containsKey(r2.first) == true) goto L11;
        ArrayList r3 = new ArrayList();
        r3.add(r2.second);
        r0.put(r2.first, Collections.unmodifiableList(r3));
        goto L6
    L11:
        throw new IllegalStateException("Should not have multiple values.");
    L13:
        return Collections.unmodifiableMap(r0);
    L15:
        throw new IllegalStateException("Cannot access request headers after connection is set.");
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String r2) {
        int r3 = r(r2);
        if (r3 >= 0) goto L5;
        return null;
    L5:
        return (String) this.d.get(r3).second;
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        x();
        return this.k.c();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        x();
        return this.k.d();
    }

    public void p() {
        if (((HttpURLConnection) this).connected == false) goto L6;
        this.c.a();
        return;
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int r1) {
        this.s = r1;
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String r2, String r3) {
        C(r2, r3, true);
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return false;
    }

    void v(ByteBuffer r2) throws IOException {
        this.c.e(r2);
        this.b.b(getReadTimeout());
    }

    public String w() throws IOException {
        x();
        return this.k.g();
    }
}
