package com.yy.mobile.http;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.location.LocationRequest;
import com.hiyo.grace.RequestMethod;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.net.NetworkConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import okio.Segment;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes10.dex */
public class BaseNetwork implements o {
    protected static int e = 3000;
    protected static Map<String, String> f;
    private static NetworkConnection.b g;
    private static volatile a h;
    protected long a;
    protected long b;
    protected boolean c;
    private NetworkConnection d;

    public interface a {
        String a(String r1);
    }

    public static class b {
        public b() {
        }
    }

    static {
    }

    public BaseNetwork() {
        this.b = 100;
    }

    private void c(Map<String, String> r2) {
        Map<String, String> r0 = f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L9;
        r2.putAll(f);
        return;
    }

    protected static Map<String, String> e(Map<String, List<String>> r4) {
        HashMap r0 = new HashMap();
        if (com.yy.base.utils.r.g(r4) == false) goto L5;
        return r0;
    L5:
        Iterator<Map.Entry<String, List<String>>> r5 = r4.entrySet().iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        Map.Entry<String, List<String>> r1 = r5.next();
        List<String> r2 = r1.getValue();
        r0.put(r1.getKey(), r2.get(r2.size() - 1));
        goto L7
    L9:
        return r0;
    }

    private int h(IOException r3) {
        if (r3 == null) goto L23;
        String r0 = r3.toString();
        if (r0.contains("write failed") == false) goto L6;
        return -18;
    L6:
        if (r0.contains("ENOSPC") == false) goto L8;
        return -18;
    L8:
        if (r0.contains("No space left on device") == false) goto L11;
        return -18;
    L11:
        if (r0.contains("open failed") == false) goto L13;
        return LocationRequest.PRIORITY_LOW_POWER;
    L13:
        if (r0.contains("ENOENT") == false) goto L15;
        return LocationRequest.PRIORITY_LOW_POWER;
    L15:
        if (r0.contains("No such file or directory") == false) goto L18;
        return LocationRequest.PRIORITY_LOW_POWER;
    L18:
        return com.yy.base.utils.network.g.s(r3);
    L23:
        return 31;
    }

    private Map<String, String> i(Request<?> r5) {
        HashMap r0 = new HashMap();
        b(r0, r5.R());
        c(r0);
        Iterator<String> r1 = r5.getHeaders().keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.put(r2, r5.getHeaders().get(r2));
        goto L4
    L6:
        Iterator<String> r3 = r5.I().keySet().iterator();
    L8:
        if (r3.hasNext() == false) goto L11;
        String r4 = r3.next();
        r0.put(r4, r5.I().get(r4).toString());
        goto L8
    L11:
        if (r5.I().containsKey("http.virtual-host") == false) goto L13;
        r0.put("Host", com.yy.mobile.http.httpsparser.a.c(r5.I().get("http.virtual-host").toString()));
    L13:
        return r0;
    }

    public static boolean k(byte[] r4) {
        if (r4.length >= 3) goto L6;
        return false;
    L6:
        if ((r4[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 239) goto L8;
    L12:
        return false;
    L8:
        if ((r4[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 187) goto L12;
        if ((r4[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 191) goto L12;
        return true;
    }

    public static void n(NetworkConnection.b r0) {
        g = r0;
    }

    public static void o(a r0) {
        h = r0;
    }

    @Override // com.yy.mobile.http.o
    public x a(Request<?> r24) throws RequestError {
        long r5 = SystemClock.elapsedRealtime();
    L3:
        String r7 = "";
        String r8 = r24.Q();
        final int r10 = -1;
        n.d("HttpRequestUrl:" + r24.getUrl(), new Object[0]);     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        NetworkConnection r0 = f(r24);     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        r7 = r0.networkLibType();     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        r8 = r0.host();     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        NetworkConnection.a r1 = r0.execute();     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        r10 = r1.getResponseCode();     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        n.d("response:" + r10 + " HttpRequestUrl:" + r24.getUrl(), new Object[0]);     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        StringBuilder r13 = new StringBuilder();     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        r13.append(Thread.currentThread().getName());     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        r13.append(" Network status code is %d");     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        n.f(r13.toString(), new Object[]{Integer.valueOf(r10)});     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        Map<String, String> r9 = e(r1.getResponseHeaderFields());     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        if (r10 == 304) goto L6;
        if (r10 < 200) goto L48;
        if (r10 > 299) goto L48;
        if (r1.getInputStream() == null) goto L27;
        InputStream r14 = r1.getInputStream();     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        InputStream r22 = r14;
        byte[] r15 = g(r24, r1, r10);     // Catch: IOException -> L20 ConnectTimeoutException -> L22 SocketTimeoutException -> L24 MalformedURLException -> L132 Throwable -> L121
    L148:
        l(SystemClock.elapsedRealtime() - r5, r24, r10);     // Catch: Throwable -> L38 IOException -> L40 MalformedURLException -> L42 ConnectTimeoutException -> L43 SocketTimeoutException -> L45
        x r11 = new x(r10, r15, r9, false, r7, r8);     // Catch: Throwable -> L38 IOException -> L40 MalformedURLException -> L42 ConnectTimeoutException -> L43 SocketTimeoutException -> L45
        goto L97
    L29:
        if (r22 != null) goto L140;
    L34:
        NetworkConnection r2 = this.d;
        if (r2 == null) goto L37;
        r2.release();
    L37:
        return r11;
    L140:
        r22.close();     // Catch: IOException -> L32
    L32:
        e = move-exception;
        e.printStackTrace();
    L45:
        e = e;
        r14 = r22;
    L112:
        n.b("guozhi,localIP:" + com.yy.base.utils.network.g.t().a() + " SocketTimeoutException " + e.getMessage() + ",url:" + r24.getUrl(), new Object[0]);     // Catch: Throwable -> L121
        d("Socket", r24, new TimeoutError(e, -118, r10).networkLibType(r7).realRequestHost(r8));     // Catch: Throwable -> L121
        if (r14 != null) goto L138;
    L118:
        NetworkConnection r3 = this.d;
        if (r3 == null) goto L3;
    L65:
        r3.release();
        goto L3
    L138:
        r14.close();     // Catch: IOException -> L116
    L116:
        e = move-exception;
        e.printStackTrace();
    L43:
        e = e;
        r14 = r22;
    L101:
        n.b("guozhi,localIP:" + com.yy.base.utils.network.g.t().a() + " no connection error " + e.getMessage() + ",url:" + r24.getUrl(), new Object[0]);     // Catch: Throwable -> L121
        d("Connection", r24, new TimeoutError(e, -118, r10).networkLibType(r7).realRequestHost(r8));     // Catch: Throwable -> L121
        if (r14 != null) goto L135;
    L107:
        r3 = this.d;
        if (r3 == null) goto L3;
    L135:
        r14.close();     // Catch: IOException -> L105
    L105:
        e = move-exception;
        e.printStackTrace();
    L40:
        e = e;
        Map<String, String> r18 = r9;
        byte[] r17 = r15;
        r14 = r22;
    L137:
    L121:
        th = move-exception;
        Throwable r4 = th;
    L123:
        if (r14 != null) goto L133;
    L128:
        NetworkConnection r6 = this.d;
        if (r6 == null) goto L170;
        r6.release();
        throw r4;
    L170:
        throw r4;
    L133:
        r14.close();     // Catch: IOException -> L126
    L126:
        e = move-exception;
        e.printStackTrace();
        goto L128
    L55:
        if ((e instanceof SocketException) == false) goto L66;
        if (j(r24, (SocketException) e, r10) == false) goto L66;
        if (r14 != null) goto L142;
    L63:
        r3 = this.d;
        if (r3 == null) goto L3;
    L142:
        r14.close();     // Catch: IOException -> L61
    L61:
        e = move-exception;
        e.printStackTrace();
    L66:
        n.c(e, Thread.currentThread().getName() + "guozhi, Unexpected response code %d for %s", new Object[]{Integer.valueOf(r10), r24.getUrl()});     // Catch: Throwable -> L121
        int r12 = h(e);     // Catch: Throwable -> L121
        if (r10 != 404) goto L69;
        r12 = 404;
    L73:
        if (r17 == null) goto L95;
        x r16 = new x(r10, r17, r18, false, r7, r8);     // Catch: Throwable -> L121
        if (r10 != 401) goto L77;
    L85:
        d("auth", r24, new AuthFailureError(r16, -338, r10).networkLibType(r7).realRequestHost(r8));     // Catch: Throwable -> L121
        if (r14 != null) goto L144;
    L91:
        r3 = this.d;
        if (r3 == null) goto L3;
    L144:
        r14.close();     // Catch: IOException -> L89
    L89:
        e = move-exception;
        e.printStackTrace();
        goto L91
    L77:
        if (r10 == 403) goto L85;
        if (k(r16.d) == false) goto L82;
        String r19 = new String(r16.d);     // Catch: Throwable -> L121
    L83:
        n.c(e, Thread.currentThread().getName() + " localIP:" + com.yy.base.utils.network.g.t().a() + " Server error code:" + r16.a + ", url:" + r24.getUrl() + ", data:" + r19, new Object[0]);     // Catch: Throwable -> L121
        throw new ServerError(r16, r12, r10).networkLibType(r7).realRequestHost(r8);     // Catch: Throwable -> L121
    L82:
        r19 = "not utf8 format, length=" + r16.d.length;     // Catch: Throwable -> L121
        goto L83
    L95:
        throw new NetworkError(e, r12, r10).networkLibType(r7).realRequestHost(r8);     // Catch: Throwable -> L121
    L69:
        if (r10 < 500) goto L71;
        r12 = 500;
        goto L73
    L71:
        if (r10 < 400) goto L73;
        r12 = 400;
    L38:
        th = move-exception;
        r4 = th;
        r14 = r22;
        goto L123
    L24:
        e = e;
    L22:
        e = e;
    L20:
        e = e;
        r18 = r9;
    L53:
        r17 = null;
        goto L137
    L27:
        r15 = new byte[0];     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        r22 = null;
    L48:
        throw new IOException("httpcode = " + r10);     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
    L6:
        x r20 = new x(304, r24.R().a, r9, true, r7, r8);     // Catch: Throwable -> L49 IOException -> L51 MalformedURLException -> L96 ConnectTimeoutException -> L99 SocketTimeoutException -> L110
        NetworkConnection r21 = this.d;
        if (r21 == null) goto L10;
        r21.release();
    L10:
        return r20;
    L110:
        e = e;
        r14 = null;
    L99:
        e = e;
        r14 = null;
    L51:
        e = e;
        r18 = new HashMap();
        r14 = null;
    L49:
        th = move-exception;
        r4 = th;
        r14 = null;
    L97:
        final String r23 = "Bad URL :" + r24.getUrl();     // Catch: Throwable -> L121
        throw new AnonymousClass1(this, r23, r10).networkLibType(r7).realRequestHost(r8);     // Catch: Throwable -> L121
    }

    protected void b(Map<String, String> r6, c.a r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        String r0 = r7.b;
        if (r0 == null) goto L8;
        r6.put("If-None-Match", r0);
    L8:
        if (r7.c <= 0) goto L11;
        String r8 = g.a(new Date(r7.c));
        r6.put("If-Modified-Since", r8.substring(0, r8.length() - 6));
        return;
    }

    @Override // com.yy.mobile.http.o
    public void cancel() {
        NetworkConnection r0 = this.d;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    protected void d(String r6, Request<?> r7, RequestError r8) throws RequestError {
        a0 r0 = r7.S();
        int r1 = r7.getTimeoutMs();
        r0.c(r7, r8);     // Catch: RequestError -> L6
        n.f("%s %s retry,timeout=%s", new Object[]{Thread.currentThread().getName(), r6, Integer.valueOf(r1)});
        return;
    L6:
        e = move-exception;
        n.b("%s timeout giveup,timeout=%s", new Object[]{r6, Integer.valueOf(r1)});
        throw e;
    }

    public NetworkConnection f(Request<?> r5) throws IOException, AuthFailureError, IllegalStateException {
        a r0 = h;
        if (r0 == null) goto L5;
        String r1 = r0.a(r5.getUrl());
    L6:
        this.d = g.create(r1);
        if (r5.getTag() == null) goto L9;
        this.d.tag(r5.getTag());
    L9:
        this.d.setRequestMethod(String.valueOf(RequestMethod.GET));
        Map<String, String> r6 = i(r5);
        Iterator<String> r2 = r6.keySet().iterator();
    L11:
        if (r2.hasNext() == false) goto L14;
        String r3 = r2.next();
        this.d.addHeader(r3, r6.get(r3));
        goto L11
    L14:
        return this.d;
    L5:
        r1 = r5.getUrl();
        goto L6
    }

    public byte[] g(Request<?> r25, NetworkConnection.a r26, int r27) throws IOException, ServerError {
        int r6 = 0;
        if (TextUtils.equals(r26.getResponseHeaderField("Content-Encoding"), "gzip") == false) goto L15;
        byte[] r0 = new byte[4096];
        long r1 = SystemClock.uptimeMillis();
        GZIPInputStream r7 = new GZIPInputStream(r26.getInputStream());
        StringBuilder r8 = new StringBuilder();
    L5:
        int r9 = r7.read(r0);
        if (r9 == (-1)) goto L11;
        if (r25.isCanceled() == true) goto L9;
        r8.append(new String(r0, 0, r9));
        goto L5
    L9:
        r26.cancel();
    L11:
        r7.close();
        byte[] r2 = r8.toString().getBytes();
        if (n.e() == false) goto L14;
        n.f("%s copy Gzip response body timecost=%d", new Object[]{Thread.currentThread().getName(), Long.valueOf(SystemClock.uptimeMillis() - r1)});
    L14:
        return r2;
    L15:
        com.yy.mobile.http.b r10 = r25.L().g();
        q r11 = new q(r10, (int) r26.getContentLength());
        InputStream r12 = null;
        byte[] r13 = null;
        r13 = null;
        r13 = null;
        r13 = null;
        r12 = null;
        InputStream r14 = r26.getInputStream();     // Catch: Throwable -> L71 OutOfMemoryError -> L73
        if (r14 != null) goto L102;
        com.yy.mobile.http.b r15 = r10;
    L69:
        e = e;
    L63:
        byte[] r4 = r13;
        r12 = r14;
    L116:
        n.c(e, "Bytes.toByteArray from network oom.", new Object[0]);     // Catch: Throwable -> L87
        System.gc();     // Catch: Throwable -> L87
        byte[] r16 = new byte[0];     // Catch: Throwable -> L87
        r26.getInputStream().close();     // Catch: Exception -> L84
        if (r12 != null) goto L120;
    L110:
    L85:
        r15.b(r4);
        r11.close();
        return r16;
    L120:
        r12.close();     // Catch: IOException -> L80 Exception -> L84
    L80:
        e = move-exception;
        n.c(e, "InputStream close error.", new Object[]{e});     // Catch: Exception -> L84
    L84:
        n.f("entity to bytes consumingContent error", new Object[0]);
    L87:
        Throwable th = th;
    L88:
        Throwable r17 = th;
    L101:
        r26.getInputStream().close();     // Catch: Exception -> L97
        if (r12 != null) goto L114;
    L98:
        r15.b(r4);
        r11.close();
        throw r17;
    L114:
        r12.close();     // Catch: IOException -> L93 Exception -> L97
    L93:
        e = move-exception;
        n.c(e, "InputStream close error.", new Object[]{e});     // Catch: Exception -> L97
    L97:
        n.f("entity to bytes consumingContent error", new Object[0]);
    L67:
        th = th;
    L60:
        r17 = th;
        r4 = r13;
        r12 = r14;
        goto L101
    L66:
        throw new ServerError("input stream is null", 31, r27);     // Catch: Throwable -> L67 OutOfMemoryError -> L69
    L102:
        r13 = r10.a(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L58 OutOfMemoryError -> L61
        long r18 = 0;
        long r19 = r26.getContentLength();     // Catch: Throwable -> L58 OutOfMemoryError -> L61
    L20:
        int r3 = r14.read(r13);     // Catch: Throwable -> L58 OutOfMemoryError -> L61
        if (r3 == (-1)) goto L39;
    L37:
        th = th;
        r15 = r10;
        r4 = r13;
        r12 = r14;
        goto L88
    L23:
        if (r25.isCanceled() == true) goto L24;
        r11.write(r13, r6, r3);     // Catch: Throwable -> L37 OutOfMemoryError -> L61
        com.yy.mobile.http.b r21 = r10;
        long r20 = r3;
        r18 = r18 + r20;
        long r22 = r19;
    L35:
        e = e;
        r4 = r13;
        r12 = r14;
        r15 = r21;
    L33:
        th = move-exception;
        r17 = th;
        r4 = r13;
        r12 = r14;
        r15 = r21;
        goto L101
    L28:
        if (m(r20, r22, r25, r18) == false) goto L31;
        long r23 = r22;
        r25.M(new r(r18, r23));     // Catch: Throwable -> L33 OutOfMemoryError -> L35
    L32:
        r19 = r23;
        r10 = r21;
        r6 = 0;
        goto L20
    L31:
        r23 = r22;
        goto L32
    L24:
        r26.cancel();     // Catch: Throwable -> L37 OutOfMemoryError -> L61
    L39:
        com.yy.mobile.http.b r24 = r10;
        byte[] r5 = r11.toByteArray();     // Catch: Throwable -> L54 OutOfMemoryError -> L56
        r26.getInputStream().close();     // Catch: Exception -> L50
        r14.close();     // Catch: IOException -> L44 Exception -> L50
    L107:
    L52:
        r24.b(r13);
        r11.close();
        return r5;
    L44:
        e = move-exception;
        Object[] r28 = new Object[1];     // Catch: Exception -> L50
        int r29 = 0;
        r28[0] = e;     // Catch: Exception -> L100
        n.c(e, "InputStream close error.", r28);     // Catch: Exception -> L100
    L51:
        n.f("entity to bytes consumingContent error", new Object[r29]);
    L50:
        r29 = 0;
        goto L51
    L56:
        e = e;
        r15 = r24;
    L54:
        th = th;
        r15 = r24;
    L58:
        th = th;
        r15 = r10;
    L61:
        e = e;
        r15 = r10;
        goto L63
    L73:
        e = e;
        r15 = r10;
        r4 = null;
    L71:
        th = move-exception;
        r15 = r10;
        r17 = th;
        r4 = null;
        goto L101
    }

    protected boolean j(Request r4, SocketException r5, int r6) throws RequestError {
        if (r5.getMessage().contains("Connection reset by peer") == false) goto L6;
        d("Connection reset by peer", r4, new TimeoutError(r5, -101, r6));
        return true;
    L6:
        return false;
    }

    protected void l(long r4, Request<?> r6, int r7) {
        if (r4 > e) goto L5;
        return;
    L5:
        if (n.e() == false) goto L9;
        n.a("Slow request lifetime=%d, sc=%d, retryCount=%s, request=%s ", new Object[]{Long.valueOf(r4), Integer.valueOf(r7), Integer.valueOf(r6.S().a()), r6});
        return;
    }

    protected boolean m(long r6, long r8, Request<?> r10, long r11) {
        if (r10.K() != null) goto L6;
        return false;
    L6:
        if (r8 >= 0) goto L8;
        return false;
    L8:
        long r3 = this.a + r6;
        this.a = r3;
        if (r3 <= (r8 / this.b)) goto L11;
    L14:
        this.a = 0;
        return true;
    L11:
        if (r11 >= r8) goto L14;
        return false;
    }

    public void p(boolean r1) {
        this.c = r1;
    }
}
