package com.applovin.impl;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Predicate;
import com.facebook.ads.AdError;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public class b6 extends z1 implements ma {
    private final boolean e;
    private final int f;
    private final int g;
    private final String h;
    private final ma.f i;
    private final ma.f j;
    private final boolean k;
    private Predicate l;
    private j5 m;
    private HttpURLConnection n;
    private InputStream o;
    private boolean p;
    private int q;
    private long r;
    private long s;

    static /* synthetic */ class a {
    }

    public static final class b implements ma.b {
        private final ma.f a;
        private yo b;
        private Predicate c;
        private String d;
        private int e;
        private int f;
        private boolean g;
        private boolean h;

        public b() {
            this.a = new ma.f();
            this.e = JosStatusCodes.RTN_CODE_COMMON_ERROR;
            this.f = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        }

        public b a(String r1) {
            this.d = r1;
            return this;
        }

        @Override // com.applovin.impl.g5.a
        public /* bridge */ /* synthetic */ g5 a() {
            return b();
        }

        @Override // com.applovin.impl.ma.b, com.applovin.impl.g5.a
        public /* bridge */ /* synthetic */ ma a() {
            return b();
        }

        public b6 b() {
            b6 r9 = new b6(this.d, this.e, this.f, this.g, this.a, this.c, this.h, null);
            yo r0 = this.b;
            if (r0 == null) goto L5;
            r9.a(r0);
        L5:
            return r9;
        }
    }

    private b6(String r2, int r3, int r4, boolean r5, ma.f r6, Predicate r7, boolean r8) {
        super(true);
        this.h = r2;
        this.f = r3;
        this.g = r4;
        this.e = r5;
        this.i = r6;
        this.l = r7;
        this.j = new ma.f();
        this.k = r8;
    }

    /* synthetic */ b6(String r1, int r2, int r3, boolean r4, ma.f r5, Predicate r6, boolean r7, a r8) {
        this(r1, r2, r3, r4, r5, r6, r7);
    }

    private HttpURLConnection a(URL r3, int r4, byte[] r5, long r6, long r8, boolean r10, boolean r11, Map r12) {
        HttpURLConnection r7 = a(r3);
        r7.setConnectTimeout(this.f);
        r7.setReadTimeout(this.g);
        HashMap r0 = new HashMap();
        ma.f r1 = this.i;
        if (r1 == null) goto L5;
        r0.putAll(r1.a());
    L5:
        r0.putAll(this.j.a());
        r0.putAll(r12);
        Iterator r13 = r0.entrySet().iterator();
    L7:
        if (r13.hasNext() == false) goto L9;
        Map.Entry r2 = (Map.Entry) r13.next();
        r7.setRequestProperty((String) r2.getKey(), (String) r2.getValue());
        goto L7
    L9:
        String r9 = oa.a(r6, r8);
        if (r9 == null) goto L12;
        r7.setRequestProperty("Range", r9);
    L12:
        String r14 = this.h;
        if (r14 == null) goto L15;
        r7.setRequestProperty("User-Agent", r14);
    L15:
        if (r10 == false) goto L17;
        String r15 = "gzip";
    L18:
        r7.setRequestProperty("Accept-Encoding", r15);
        r7.setInstanceFollowRedirects(r11);
        if (r5 == null) goto L21;
        boolean r16 = true;
    L22:
        r7.setDoOutput(r16);
        r7.setRequestMethod(j5.a(r4));
        if (r5 == null) goto L25;
        r7.setFixedLengthStreamingMode(r5.length);
        r7.connect();
        OutputStream r17 = r7.getOutputStream();
        r17.write(r5);
        r17.close();
    L26:
        return r7;
    L25:
        r7.connect();
        goto L26
    L21:
        r16 = false;
        goto L22
    L17:
        r15 = "identity";
        goto L18
    }

    private URL a(URL r6, String r7, j5 r8) {
        if (r7 == null) goto L24;
        URL r2 = new URL(r6, r7);     // Catch: MalformedURLException -> L20
        String r9 = r2.getProtocol();
        if ("https".equals(r9) == true) goto L13;
        if ("http".equals(r9) == true) goto L13;
        throw new ma.c("Unsupported protocol redirect: " + r9, r8, AdError.INTERNAL_ERROR_CODE, 1);
    L13:
        if (this.e == false) goto L15;
    L19:
        return r2;
    L15:
        if (r9.equals(r6.getProtocol()) == true) goto L19;
        throw new ma.c("Disallowed cross-protocol redirect (" + r6.getProtocol() + " to " + r9 + ")", r8, AdError.INTERNAL_ERROR_CODE, 1);
    L20:
        e = move-exception;
        throw new ma.c(e, r8, AdError.INTERNAL_ERROR_CODE, 1);
    L24:
        throw new ma.c("Null location redirect", r8, AdError.INTERNAL_ERROR_CODE, 1);
    }

    private void a(long r8, j5 r10) {
        if (r8 != 0) goto L5;
        return;
    L5:
        byte[] r3 = new byte[4096];
    L7:
        if (r8 <= 0) goto L17;
        int r4 = ((InputStream) yp.a(this.o)).read(r3, 0, (int) Math.min(r8, 4096));
        if (Thread.currentThread().isInterrupted() == true) goto L16;
        if (r4 == (-1)) goto L14;
        r8 = r8 - ((long) r4);
        d(r4);
        goto L7
    L14:
        throw new ma.c(r10, AdError.REMOTE_ADS_SERVICE_ERROR, 1);
    L16:
        throw new ma.c(new InterruptedIOException(), r10, AdError.SERVER_ERROR_CODE, 1);
    }

    private static void a(HttpURLConnection r3, long r4) {
        if (r3 == null) goto L25;
        int r0 = yp.a;
        if (r0 >= 19) goto L6;
        return;
    L6:
        if (r0 > 20) goto L28;
        InputStream r5 = r3.getInputStream();     // Catch: Exception -> L22
        if (r4 != (-1)) goto L14;
        if (r5.read() != (-1)) goto L16;
        return;
    L16:
        String r6 = r5.getClass().getName();     // Catch: Exception -> L22
        if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(r6) == false) goto L19;
    L20:
        Method r7 = ((Class) a1.a(r5.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);     // Catch: Exception -> L22
        r7.setAccessible(true);     // Catch: Exception -> L22
        r7.invoke(r5, new Object[0]);     // Catch: Exception -> L22
        return;
    L19:
        if ("com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(r6) == true) goto L20;
        return;
    L14:
        if (r4 > 2048) goto L16;
        return;
    L29:
        return;
    L28:
        return;
    }

    private static boolean a(HttpURLConnection r1) {
        return "gzip".equalsIgnoreCase(r1.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection d(j5 r26) {
        URL r1 = new URL(r26.a.toString());
        int r2 = r26.c;
        byte[] r3 = r26.d;
        long r13 = r26.g;
        long r9 = r26.h;
        boolean r16 = r26.b(1);
        if (this.e == false) goto L5;
    L8:
        int r0 = 0;
        URL r8 = r1;
        int r6 = r2;
        byte[] r17 = r3;
    L9:
        int r7 = r0 + 1;
        if (r0 > 20) goto L40;
        long r4 = r13;
        long r20 = r13;
        int r14 = r6;
        URL r22 = r8;
        long r23 = r9;
        HttpURLConnection r5 = a(r8, r6, r17, r4, r9, r16, false, r26.e);
        int r10 = r5.getResponseCode();
        String r11 = r5.getHeaderField("Location");
        if (r14 != 1) goto L14;
    L15:
        if (r10 == 300) goto L37;
        if (r10 == 301) goto L37;
        if (r10 == 302) goto L37;
        if (r10 == 303) goto L37;
        if (r10 == 307) goto L37;
        if (r10 == 308) goto L37;
    L25:
        if (r14 != 2) goto L36;
        if (r10 == 300) goto L30;
        if (r10 == 301) goto L30;
        if (r10 == 302) goto L30;
        if (r10 != 303) goto L36;
    L30:
        r5.disconnect();
        if (this.k == false) goto L34;
        if (r10 != 302) goto L34;
        r6 = r14;
    L35:
        r8 = a(r22, r11, r26);
    L38:
        r0 = r7;
        r13 = r20;
        r9 = r23;
    L34:
        r17 = null;
        r6 = 1;
    L36:
        return r5;
    L37:
        r5.disconnect();
        r8 = a(r22, r11, r26);
        r6 = r14;
        goto L38
    L14:
        if (r14 != 3) goto L25;
    L40:
        throw new ma.c(new NoRouteToHostException("Too many redirects: " + r7), r26, AdError.INTERNAL_ERROR_CODE, 1);
    L5:
        if (this.k == true) goto L8;
        return a(r1, r2, r3, r13, r9, r16, true, r26.e);
    }

    private int e(byte[] r7, int r8, int r9) {
        if (r9 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.r;
        if (r0 == (-1)) goto L11;
        long r1 = r0 - this.s;
        if (r1 != 0) goto L10;
        return -1;
    L10:
        r9 = (int) Math.min(r9, r1);
    L11:
        int r10 = ((InputStream) yp.a(this.o)).read(r7, r8, r9);
        if (r10 != (-1)) goto L14;
        return -1;
    L14:
        this.s += (long) r10;
        d(r10);
        return r10;
    }

    private void h() {
        HttpURLConnection r0 = this.n;
        if (r0 == null) goto L12;
        r0.disconnect();     // Catch: Exception -> L6
    L8:
        this.n = null;
        return;
    L6:
        e = move-exception;
        kc.a("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
        goto L8
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r1, int r2, int r3) {
        return e(r1, r2, r3);
    L4:
        e = move-exception;
        throw ma.c.a(e, (j5) yp.a(this.m), 2);
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r15) {
        this.m = r15;
        long r0 = 0;
        this.s = 0;
        this.r = 0;
        b(r15);
        HttpURLConnection r3 = d(r15);     // Catch: IOException -> L69
        this.n = r3;     // Catch: IOException -> L69
        this.q = r3.getResponseCode();     // Catch: IOException -> L69
        String r7 = r3.getResponseMessage();     // Catch: IOException -> L69
        int r4 = this.q;
        long r8 = -1;
        if (r4 >= 200) goto L7;
    L49:
        Map<String, List<String>> r5 = r3.getHeaderFields();
        if (this.q != 416) goto L57;
        long r6 = oa.a(r3.getHeaderField("Content-Range"));
        if (r15.g != r6) goto L57;
        this.p = true;
        c(r15);
        long r2 = r15.h;
        if (r2 != (-1)) goto L56;
        return 0;
    L56:
        return r2;
    L57:
        InputStream r1 = r3.getErrorStream();
        if (r1 == null) goto L60;
        byte[] r9 = yp.a(r1);     // Catch: IOException -> L62
    L78:
    L61:
        byte[] r11 = r9;
        h();
        if (this.q != 416) goto L66;
        h5 r10 = new h5(AdError.REMOTE_ADS_SERVICE_ERROR);
    L67:
        int r12 = this.q;
        throw new ma.e(r12, r7, r10, r5, r15, r11);
    L66:
        r10 = null;
        goto L67
    L60:
        r9 = yp.f;     // Catch: IOException -> L62
    L62:
        r9 = yp.f;
        goto L61
    L7:
        if (r4 > 299) goto L49;
        String r13 = r3.getContentType();
        Predicate r14 = this.l;
        if (r14 == null) goto L17;
        if (r14.apply(r13) == true) goto L17;
        h();
        throw new ma.d(r13, r15);
    L17:
        if (this.q != 200) goto L21;
        long r16 = r15.g;
        if (r16 == 0) goto L21;
        r0 = r16;
    L21:
        boolean r17 = a(r3);
        if (r17 == true) goto L30;
        long r18 = r15.h;
        if (r18 == (-1)) goto L26;
        this.r = r18;
    L74:
        this.o = r3.getInputStream();     // Catch: IOException -> L46
        if (r17 == false) goto L35;
        this.o = new GZIPInputStream(this.o);     // Catch: IOException -> L46
    L35:
        this.p = true;
        c(r15);
        a(r0, r15);     // Catch: IOException -> L39
        return this.r;
    L39:
        e = move-exception;
        h();
        if ((e instanceof ma.c) == false) goto L45;
        throw ((ma.c) e);
    L45:
        throw new ma.c(e, r15, AdError.SERVER_ERROR_CODE, 1);
    L46:
        e = move-exception;
        h();
        throw new ma.c(e, r15, AdError.SERVER_ERROR_CODE, 1);
    L26:
        long r19 = oa.a(r3.getHeaderField("Content-Length"), r3.getHeaderField("Content-Range"));
        if (r19 == (-1)) goto L29;
        r8 = r19 - r0;
    L29:
        this.r = r8;
        goto L74
    L30:
        this.r = r15.h;
    L69:
        e = move-exception;
        h();
        throw ma.c.a(e, r15, 1);
    }

    HttpURLConnection a(URL r1) {
        return (HttpURLConnection) r1.openConnection();
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        HttpURLConnection r0 = this.n;
        if (r0 != null) goto L6;
        return null;
    L6:
        return Uri.parse(r0.getURL().toString());
    }

    @Override // com.applovin.impl.g5
    public void close() {
        InputStream r2 = this.o;     // Catch: Throwable -> L19
        if (r2 == null) goto L15;
        long r3 = this.r;     // Catch: Throwable -> L19
        long r5 = -1;
        if (r3 == (-1)) goto L9;
        r5 = r3 - this.s;     // Catch: Throwable -> L19
    L9:
        a(this.n, r5);     // Catch: Throwable -> L19
        r2.close();     // Catch: IOException -> L12 Throwable -> L19
    L12:
        e = move-exception;
        throw new ma.c(e, (j5) yp.a(this.m), AdError.SERVER_ERROR_CODE, 3);     // Catch: Throwable -> L19
    L15:
        this.o = null;
        h();
        if (this.p == false) goto L27;
        this.p = false;
        g();
        return;
    L27:
        return;
    L19:
        th = move-exception;
        this.o = null;
        h();
        if (this.p == false) goto L23;
        this.p = false;
        g();
    L23:
        throw th;
    }

    @Override // com.applovin.impl.z1, com.applovin.impl.g5
    public Map e() {
        HttpURLConnection r0 = this.n;
        if (r0 != null) goto L6;
        return Collections.emptyMap();
    L6:
        return r0.getHeaderFields();
    }
}
