package org.chromium.net.urlconnection;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import android.os.Build;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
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
import org.chromium.net.CronetException;
import org.chromium.net.d0;
import org.chromium.net.e0;

/* JADX INFO: loaded from: classes10.dex */
public class e extends HttpURLConnection {
    private static final String q = null;
    private final org.chromium.net.d a;
    private final h b;
    private d0 c;
    private final List<Pair<String, String>> d;
    private boolean e;
    private int f;
    private boolean g;
    private int h;
    private f i;
    private g j;
    private e0 k;
    private IOException l;
    private boolean m;
    private boolean n;
    private List<Map.Entry<String, String>> o;
    private Map<String, List<String>> p;

    private class a extends d0.b {
        final /* synthetic */ e a;

        public a(e r1) {
            this.a = r1;
        }

        private void g(IOException r2) {
            e.l(this.a, r2);
            if (e.b(this.a) == null) goto L6;
            e.b(this.a).c(r2);
        L6:
            if (e.d(this.a) == null) goto L8;
            e.d(this.a).g(r2);
        L8:
            e.c(this.a, true);
            e.e(this.a).c();
        }

        @Override // org.chromium.net.d0.b
        public void a(d0 r1, e0 r2) {
            e.a(this.a, r2);
            g(new IOException("disconnect() called"));
        }

        @Override // org.chromium.net.d0.b
        public void b(d0 r1, e0 r2, CronetException r3) {
            if (r3 == null) goto L6;
            e.a(this.a, r2);
            g(r3);
            return;
        L6:
            throw new IllegalStateException("Exception cannot be null in onFailed.");
        }

        @Override // org.chromium.net.d0.b
        public void c(d0 r1, e0 r2, ByteBuffer r3) {
            e.a(this.a, r2);
            e.e(this.a).c();
        }

        @Override // org.chromium.net.d0.b
        public void d(d0 r2, e0 r3, String r4) {
            e.f(this.a, true);
            URL r5 = new URL(r4);     // Catch: MalformedURLException -> L13
            boolean r6 = r5.getProtocol().equals(e.g(this.a).getProtocol());     // Catch: MalformedURLException -> L13
            if (e.h(this.a) == false) goto L7;
            e.i(this.a, r5);     // Catch: MalformedURLException -> L13
        L7:
            if (e.j(this.a) == false) goto L11;
            if (r6 == false) goto L11;
            e.k(this.a).c();     // Catch: MalformedURLException -> L13
            return;
        L11:
            e.a(this.a, r3);
            e.k(this.a).a();
            g(null);
        }

        @Override // org.chromium.net.d0.b
        public void e(d0 r1, e0 r2) {
            e.a(this.a, r2);
            e.c(this.a, true);
            e.e(this.a).c();
        }

        @Override // org.chromium.net.d0.b
        public void f(d0 r1, e0 r2) {
            e.a(this.a, r2);
            g(null);
        }
    }

    static {
        q = e.class.getSimpleName();
    }

    public e(URL r1, org.chromium.net.d r2) {
        super(r1);
        this.a = r2;
        this.b = new h();
        this.i = new f(this);
        this.d = new ArrayList();
    }

    static /* synthetic */ e0 a(e r0, e0 r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ f b(e r0) {
        return r0.i;
    }

    static /* synthetic */ boolean c(e r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ g d(e r0) {
        return r0.j;
    }

    static /* synthetic */ h e(e r0) {
        return r0.b;
    }

    static /* synthetic */ boolean f(e r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ URL g(e r0) {
        return ((HttpURLConnection) r0).url;
    }

    static /* synthetic */ boolean h(e r0) {
        return ((HttpURLConnection) r0).instanceFollowRedirects;
    }

    static /* synthetic */ URL i(e r0, URL r1) {
        ((HttpURLConnection) r0).url = r1;
        return r1;
    }

    static /* synthetic */ boolean j(e r0) {
        return ((HttpURLConnection) r0).instanceFollowRedirects;
    }

    static /* synthetic */ d0 k(e r0) {
        return r0.c;
    }

    static /* synthetic */ IOException l(e r0, IOException r1) {
        r0.l = r1;
        return r1;
    }

    private void m() throws IOException {
        if (this.n == false) goto L13;
        IOException r0 = this.l;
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

    private boolean n() {
        if (this.e == false) goto L5;
        return true;
    L5:
        int r0 = TrafficStats.getThreadStatsTag();
        if (r0 == (-1)) goto L9;
        this.f = r0;
        this.e = true;
    L9:
        return this.e;
    }

    private boolean o() {
        if (this.g == false) goto L6;
        return true;
    L6:
        if (Build.VERSION.SDK_INT >= 28) goto L9;
        return false;
    L9:
        int r0 = d.a();
        if (r0 == (-1)) goto L13;
        this.h = r0;
        this.g = true;
    L13:
        return this.g;
    }

    private int p(String r3) {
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

    private Map<String, List<String>> q() {
        Map<String, List<String>> r0 = this.p;
        if (r0 == null) goto L5;
        return r0;
    L5:
        TreeMap r1 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<Map.Entry<String, String>> r2 = r().iterator();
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
        this.p = r5;
        return r5;
    }

    private List<Map.Entry<String, String>> r() {
        List<Map.Entry<String, String>> r0 = this.o;
        if (r0 == null) goto L5;
        return r0;
    L5:
        this.o = new ArrayList();
        Iterator<Map.Entry<String, String>> r1 = this.k.b().iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        Map.Entry<String, String> r2 = r1.next();
        if (r2.getKey().equalsIgnoreCase("Content-Encoding") == true) goto L7;
        this.o.add(new AbstractMap.SimpleImmutableEntry(r2));
        goto L7
    L11:
        List<Map.Entry<String, String>> r3 = Collections.unmodifiableList(this.o);
        this.o = r3;
        return r3;
    }

    private Map.Entry<String, String> s(int r4) {
        u();     // Catch: IOException -> L9
        List<Map.Entry<String, String>> r1 = r();
        if (r4 < r1.size()) goto L8;
        return null;
    L8:
        return r1.get(r4);
    L9:
        return null;
    }

    private void u() throws IOException {
        g r0 = this.j;
        if (r0 == null) goto L8;
        r0.c();
        if (w() == false) goto L8;
        this.j.close();
    L8:
        if (this.n == true) goto L10;
        y();
        this.b.a();
    L10:
        m();
    }

    @SuppressLint({"NewApi"})
    private long v() {
        long r0 = ((HttpURLConnection) this).fixedContentLength;
        long r2 = getClass().getField("fixedContentLengthLong").getLong(this);     // Catch: Throwable -> L8
        if (r2 != (-1)) goto L7;
        return r0;
    L7:
        return r2;
    L12:
        return r0;
    }

    private boolean w() {
        if (((HttpURLConnection) this).chunkLength <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private final void x(String r2, String r3, boolean r4) {
        if (((HttpURLConnection) this).connected == true) goto L13;
        int r0 = p(r2);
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

    private void y() throws IOException {
        if (((HttpURLConnection) this).connected == false) goto L5;
        return;
    L5:
        org.chromium.net.h.a r0 = (org.chromium.net.h.a) this.a.e(getURL().toString(), new a(this), this.b);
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
        if (n() == false) goto L35;
        r0.k(this.f);
    L35:
        if (o() == false) goto L37;
        r0.l(this.h);
    L37:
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
        if (w() == true) goto L17;
        addRequestProperty("Content-Length", Long.toString(this.j.d().a()));
        goto L17
    L19:
        if (getRequestProperty("Content-Length") != null) goto L22;
        addRequestProperty("Content-Length", "0");
        goto L22
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String r2, String r3) {
        x(r2, r3, false);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        getOutputStream();
        y();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        if (((HttpURLConnection) this).connected == false) goto L6;
        this.c.a();
        return;
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        u();     // Catch: IOException -> L8
        if (this.k.c() >= 400) goto L7;
        return null;
    L7:
        return this.i;
    L12:
        return null;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int r1) {
        Map.Entry<String, String> r2 = s(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getValue();
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String r4) {
        u();     // Catch: IOException -> L9
        Map<String, List<String>> r1 = q();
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
        Map.Entry<String, String> r2 = s(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getKey();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        u();     // Catch: IOException -> L5
        return q();
    L6:
        return Collections.emptyMap();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        u();
        if (((HttpURLConnection) this).instanceFollowRedirects == true) goto L10;
        if (this.m == false) goto L10;
        throw new IOException("Cannot read response body of a redirect.");
    L10:
        if (this.k.c() >= 400) goto L14;
        return this.i;
    L14:
        throw new FileNotFoundException(((HttpURLConnection) this).url.toString());
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        if (this.j != null) goto L22;
        if (((HttpURLConnection) this).doOutput == false) goto L22;
        if (((HttpURLConnection) this).connected == true) goto L20;
        if (w() == false) goto L12;
        this.j = new b(this, ((HttpURLConnection) this).chunkLength, this.b);
    L11:
        y();
        goto L22
    L12:
        long r0 = v();
        if (r0 == (-1)) goto L15;
        this.j = new c(this, r0, this.b);
        goto L11
    L15:
        String r1 = getRequestProperty("Content-Length");
        if (r1 != null) goto L18;
        this.j = new org.chromium.net.urlconnection.a(this);
        goto L22
    L18:
        this.j = new org.chromium.net.urlconnection.a(this, Long.parseLong(r1));
        goto L22
    L20:
        throw new ProtocolException("Cannot write to OutputStream after receiving response.");
    L22:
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
        r3.add((String) r2.second);
        r0.put((String) r2.first, Collections.unmodifiableList(r3));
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
        int r3 = p(r2);
        if (r3 >= 0) goto L5;
        return null;
    L5:
        return (String) this.d.get(r3).second;
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        u();
        return this.k.c();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        u();
        return this.k.d();
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int r1) {
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String r2, String r3) {
        x(r2, r3, true);
    }

    void t(ByteBuffer r2) throws IOException {
        this.c.e(r2);
        this.b.b(getReadTimeout());
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return false;
    }
}
