package com.applovin.impl;

import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b4 {
    private static final List e = null;
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final zf c;
    private d d;

    static /* synthetic */ class a {
    }

    public static class b {
        private long a;
        private long b;

        public b() {
        }

        private void a(long r1) {
            this.a = r1;
        }

        static /* synthetic */ void a(b r0, long r1) {
            r0.a(r1);
        }

        private void b(long r1) {
            this.b = r1;
        }

        static /* synthetic */ void b(b r0, long r1) {
            r0.b(r1);
        }

        public long a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }
    }

    private class c implements androidx.core.util.a {
        private final String a;
        private final com.applovin.impl.sdk.network.a b;
        private final String c;
        private final Object d;
        private final boolean e;
        private final b f;
        private final e g;
        final /* synthetic */ b4 h;

        private c(b4 r1, String r2, com.applovin.impl.sdk.network.a r3, String r4, Object r5, boolean r6, b r7, e r8) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
        }

        /* synthetic */ c(b4 r1, String r2, com.applovin.impl.sdk.network.a r3, String r4, Object r5, boolean r6, b r7, e r8, a r9) {
            this(r1, r2, r3, r4, r5, r6, r7, r8);
        }

        public void a(zf.d r16) {
            long r9 = r16.e();
            Object r11 = null;
            int r2 = 0;
            int r12 = r16.c();     // Catch: Throwable -> L56 MalformedURLException -> L70
            if (r12 > 0) goto L6;
            b4.a(this.h, this.c, this.a, r12, r9, null);     // Catch: Throwable -> L52 MalformedURLException -> L54
            e r0 = this.g;     // Catch: Throwable -> L52 MalformedURLException -> L54
            String r3 = this.a;     // Catch: Throwable -> L52 MalformedURLException -> L54
        L49:
            r0.a(r3, r12, null, null);     // Catch: Throwable -> L52 MalformedURLException -> L54
            return;
        L6:
            if (r12 >= 200) goto L8;
        L48:
            r0 = this.g;     // Catch: Throwable -> L52 MalformedURLException -> L54
            r3 = this.a;     // Catch: Throwable -> L52 MalformedURLException -> L54
            goto L49
        L8:
            if (r12 >= 400) goto L48;
            b r1 = this.f;     // Catch: Throwable -> L52 MalformedURLException -> L54
            if (r1 == null) goto L12;
            b.a(r1, r9);     // Catch: Throwable -> L52 MalformedURLException -> L54
        L12:
            b4.a(this.h, this.c, this.a, r12, r9);     // Catch: Throwable -> L52 MalformedURLException -> L54
            byte[] r4 = r16.d();     // Catch: Throwable -> L52 MalformedURLException -> L54
            if (zp.f(com.applovin.impl.sdk.k.k()) == true) goto L16;
        L27:
            if (r4 == null) goto L47;
            String r8 = new String(r16.d(), Charset.forName("UTF-8"));     // Catch: Throwable -> L52 MalformedURLException -> L54
            b r5 = this.f;     // Catch: Throwable -> L52 MalformedURLException -> L54
            if (r5 == null) goto L34;
            b.b(r5, r4.length);     // Catch: Throwable -> L52 MalformedURLException -> L54
            if (this.b.r() == false) goto L34;
            b4.a(this.h, new d(this.b.f(), r4.length, r9));     // Catch: Throwable -> L52 MalformedURLException -> L54
        L34:
            if (this.e == false) goto L81;
            String r6 = qi.b(r4, b4.a(this.h).d0(), b4.a(this.h));     // Catch: Throwable -> L52 MalformedURLException -> L54
            if (r6 != null) goto L38;
            HashMap r7 = new HashMap(2);     // Catch: Throwable -> L52 MalformedURLException -> L54
            r7.put("request", StringUtils.getHostAndPath(this.a));     // Catch: Throwable -> L52 MalformedURLException -> L54
            r7.put("response", r8);     // Catch: Throwable -> L52 MalformedURLException -> L54
            b4.a(this.h).C().trackEvent("rdf", r7);     // Catch: Throwable -> L52 MalformedURLException -> L54
        L38:
            r8 = r6;
        L81:
            this.g.a(this.a, b4.a(this.h, r8, this.d), r12);     // Catch: Throwable -> L41
        L90:
            return;
        L41:
            th = move-exception;
            String r10 = "Unable to parse response from " + StringUtils.getHostAndPath(this.a) + " because of " + th.getClass().getName() + " : " + th.getMessage();     // Catch: Throwable -> L52 MalformedURLException -> L54
            b4.b(this.h);     // Catch: Throwable -> L52 MalformedURLException -> L54
            if (com.applovin.impl.sdk.t.a() == false) goto L46;
            b4.b(this.h).a("ConnectionManager", r10, th);     // Catch: Throwable -> L52 MalformedURLException -> L54
        L46:
            b4.a(this.h).F().c(aa.n);     // Catch: Throwable -> L52 MalformedURLException -> L54
            b4.a(this.h).B().a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, StringUtils.getHostAndPath(this.a)));     // Catch: Throwable -> L52 MalformedURLException -> L54
            this.g.a(this.a, -800, r10, null);     // Catch: Throwable -> L52 MalformedURLException -> L54
            return;
        L47:
            this.g.a(this.a, this.d, r12);     // Catch: Throwable -> L52 MalformedURLException -> L54
            return;
        L16:
            if (this.e == true) goto L18;
        L19:
            String r13 = "";
            if (r4 == null) goto L22;
            String r14 = new String(r16.d(), Charset.forName("UTF-8"));     // Catch: Throwable -> L52 MalformedURLException -> L54
        L24:
            if (this.b.b() == null) goto L26;
            r13 = this.b.b().toString();     // Catch: Throwable -> L52 MalformedURLException -> L54
        L26:
            b4.a(this.h).o().a(r14, this.a, r13);     // Catch: Throwable -> L52 MalformedURLException -> L54
            goto L27
        L22:
            r14 = "";
            goto L24
        L18:
            if (qi.b(r4) == qi.a.d) goto L27;
        L54:
            e = e;
            int r15 = r12;
        L72:
            int r17 = -901;
            if (this.d == null) goto L76;
            b4 r18 = this.h;
            String r19 = this.c;
            String r20 = this.a;
        L75:
            b4.a(r18, r19, r20, r15, r9, e);
            this.g.a(this.a, r17, e.getMessage(), r11);
            return;
        L76:
            b4.a(this.h, this.c, this.a, r15, r9);
            this.g.a(this.a, this.d, -901);
            return;
        L52:
            e = th;
            r2 = r12;
        L58:
            if (((Boolean) b4.a(this.h).a(oj.u)).booleanValue() == false) goto L60;
            r2 = r16.b();
        L60:
            if (r2 != 0) goto L62;
            r2 = b4.a(this.h, e);
        L62:
            r17 = r2;
            byte[] r21 = r16.f();     // Catch: Throwable -> L78
            String r22 = new String(r21);     // Catch: Throwable -> L78
            if (r21 == null) goto L69;
            if (this.e == false) goto L68;
            r22 = qi.b(r21, b4.a(this.h).d0(), b4.a(this.h));     // Catch: Throwable -> L78
        L68:
            r11 = b4.a(this.h, r22, this.d);     // Catch: Throwable -> L78
        L69:
            r18 = this.h;
            r19 = this.c;
            r20 = this.a;
            r15 = r17;
            goto L75
        L70:
            e = e;
            r15 = 0;
        L56:
            e = th;
            goto L58
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(Object r1) {
            a((zf.d) r1);
        }
    }

    public static class d {
        private final long a;
        private final String b;
        private final long c;
        private final long d;

        public d(String r3, long r4, long r6) {
            this.a = System.currentTimeMillis();
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        public long a() {
            return this.d;
        }

        protected boolean a(Object r1) {
            return r1 instanceof d;
        }

        public long b() {
            return this.c;
        }

        public long c() {
            return this.a;
        }

        public String d() {
            return this.b;
        }

        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof d) == true) goto L8;
            return false;
        L8:
            d r9 = (d) r8;
            if (r9.a(this) == true) goto L12;
            return false;
        L12:
            if (c() == r9.c()) goto L15;
            return false;
        L15:
            if (b() == r9.b()) goto L18;
            return false;
        L18:
            if (a() == r9.a()) goto L20;
            return false;
        L20:
            String r1 = d();
            String r10 = r9.d();
            if (r1 != null) goto L25;
            if (r10 != null) goto L26;
        L27:
            return true;
        L26:
            return false;
        L25:
            if (r1.equals(r10) == true) goto L27;
            goto L26
        }

        public int hashCode() {
            long r0 = c();
            int r1 = ((int) (r0 ^ (r0 >>> 32))) + 59;
            long r3 = b();
            int r2 = (r1 * 59) + ((int) (r3 ^ (r3 >>> 32)));
            long r4 = a();
            int r5 = (r2 * 59) + ((int) ((r4 >>> 32) ^ r4));
            String r6 = d();
            int r7 = r5 * 59;
            if (r6 != null) goto L5;
            int r8 = 43;
        L7:
            return r7 + r8;
        L5:
            r8 = r6.hashCode();
            goto L7
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + c() + ", urlHostAndPathString=" + d() + ", responseSizeBytes=" + b() + ", connectionTimeMillis=" + a() + ")";
        }
    }

    public interface e {
        void a(String r1, int r2, String r3, Object r4);

        void a(String r1, Object r2, int r3);
    }

    static {
        e = Arrays.asList(new String[]{"5.0/i", "4.0/ad", "1.0/mediate"});
    }

    public b4(com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = r2.L();
        zf r0 = new zf(r2);
        this.c = r0;
        r0.a();
    }

    static /* synthetic */ int a(b4 r0, Throwable r1) {
        return r0.a(r1);
    }

    private int a(Throwable r2) {
        if ((r2 instanceof UnknownHostException) == false) goto L7;
        return -1009;
    L7:
        if ((r2 instanceof SocketTimeoutException) == false) goto L11;
        return -1001;
    L11:
        if ((r2 instanceof IOException) == false) goto L15;
        return -100;
    L15:
        if ((r2 instanceof JSONException) == false) goto L18;
        return -104;
    L18:
        return -1;
    }

    static /* synthetic */ d a(b4 r0, d r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ com.applovin.impl.sdk.k a(b4 r0) {
        return r0.a;
    }

    static /* synthetic */ Object a(b4 r0, String r1, Object r2) {
        return r0.a(r1, r2);
    }

    private Object a(String r3, Object r4) {
        if (r4 != null) goto L4;
        return r3;
    L4:
        if (r3 != null) goto L6;
    L22:
        return r4;
    L6:
        if (r3.length() < 3) goto L22;
        if ((r4 instanceof JSONObject) == false) goto L13;
        return new JSONObject(r3);
    L13:
        if ((r4 instanceof fs) == false) goto L17;
        return gs.a(r3, this.a);
    L17:
        if ((r4 instanceof String) == false) goto L20;
        return r3;
    L20:
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.b.b("ConnectionManager", "Failed to process response of type '" + r4.getClass().getName() + "'");
        goto L22
    }

    private String a(String r3) {
        return "#" + r3.hashCode() + " \"" + StringUtils.getHostAndPath(r3) + "\"";
    }

    static /* synthetic */ void a(b4 r0, String r1, String r2, int r3, long r4) {
        r0.a(r1, r2, r3, r4);
    }

    static /* synthetic */ void a(b4 r0, String r1, String r2, int r3, long r4, Throwable r6) {
        r0.a(r1, r2, r3, r4, r6);
    }

    private void a(String r4, String r5, int r6, long r7) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.b.d("ConnectionManager", "Successful " + r4 + " returned " + r6 + " in " + (r7 / 1000.0f) + " s over " + c4.g(this.a) + " to " + a(r5));
        return;
    }

    private void a(String r4, String r5, int r6, long r7, Throwable r9) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.b.a("ConnectionManager", "Failed " + r4 + " returned " + r6 + " in " + (r7 / 1000.0f) + " s over " + c4.g(this.a) + " to " + a(r5), r9);
        return;
    }

    static /* synthetic */ com.applovin.impl.sdk.t b(b4 r0) {
        return r0.b;
    }

    public d a() {
        return this.d;
    }

    public void a(com.applovin.impl.sdk.network.a r24, b r25, e r26) {
        if (r24 == null) goto L103;
        String r0 = r24.f();
        String r13 = r24.h();
        if (r0 == null) goto L101;
        if (r13 == null) goto L99;
        if (r26 == null) goto L97;
        if (r0.toLowerCase().startsWith("http") == true) goto L13;
        String r1 = "Requested postback submission to non HTTP endpoint " + r0 + "; skipping...";
        com.applovin.impl.sdk.t.h("ConnectionManager", r1);
        r26.a(r0, -900, r1, null);
        return;
    L13:
        if (((Boolean) this.a.a(oj.d3)).booleanValue() == true) goto L15;
    L20:
        HashMap r2 = new HashMap(2);
        boolean r7 = r24.m();
        if (((Boolean) this.a.a(oj.n5)).booleanValue() == false) goto L23;
        qi.a r3 = qi.a.a(((Integer) this.a.a(oj.k5)).intValue());
    L24:
        long r4 = zp.a(this.a);
        if (r24.i() == null) goto L29;
        if (r24.i().isEmpty() == true) goto L29;
    L30:
        Map r6 = r24.i();
        Boolean r8 = (Boolean) this.a.a(oj.r3);
        if (r6 != null) goto L33;
    L35:
        boolean r9 = r8.booleanValue();
        if (r7 == false) goto L43;
        String r10 = zp.a(r6, r9);
        String r11 = qi.b(r10, r4, r3, this.a.d0(), this.a);
        if (StringUtils.isValidString(r10) == true) goto L40;
    L42:
        r0 = StringUtils.appendQueryParameter(r0, "p", r11);
    L44:
        String r12 = r0;
        long r21 = SystemClock.elapsedRealtime();
        Boolean r5 = StringUtils.endsWith(StringUtils.getHostAndPath(r12), e);     // Catch: Throwable -> L92
        if (com.applovin.impl.sdk.t.a() == false) goto L52;
        com.applovin.impl.sdk.t r14 = this.b;     // Catch: Throwable -> L92
        StringBuilder r15 = new StringBuilder();     // Catch: Throwable -> L92
        r15.append("Sending ");     // Catch: Throwable -> L92
        r15.append(r13);     // Catch: Throwable -> L92
        r15.append(" request to id=#");     // Catch: Throwable -> L92
        r15.append(r12.hashCode());     // Catch: Throwable -> L92
        r15.append(" \"");     // Catch: Throwable -> L92
        if (r5.booleanValue() == false) goto L50;
        String r16 = r12;
    L51:
        r15.append(r16);     // Catch: Throwable -> L92
        r15.append("\"...");     // Catch: Throwable -> L92
        r14.d("ConnectionManager", r15.toString());     // Catch: Throwable -> L92
        goto L52
    L50:
        r16 = StringUtils.getHostAndPath(r12);     // Catch: Throwable -> L92
    L52:
        zf.c.a r17 = new zf.c.a().a(r12).b(r13).a(r24.g()).a(r24.l());     // Catch: Throwable -> L92
        if (r24.b() == null) goto L84;
        if (r7 == false) goto L58;
        byte[] r18 = qi.a(r24.b().toString(), r4, r3, this.a.d0(), this.a);     // Catch: Throwable -> L92
        if (r18 != null) goto L59;
        r2.put("body", r24.b().toString());     // Catch: Throwable -> L92
    L59:
        byte[] r19 = r18;
        if (r7 == false) goto L64;
        if (r3 != qi.a.d) goto L64;
    L76:
        byte[] r20 = null;
    L77:
        r17.a("Content-Type", "application/json; charset=utf-8");     // Catch: Throwable -> L92
        if (r24.o() == false) goto L81;
        if (r20 == null) goto L81;
        r17.a("Content-Encoding", "gzip");     // Catch: Throwable -> L92
        r17.a(r20);     // Catch: Throwable -> L92
    L81:
        if (r19 == null) goto L84;
        r17.a(r19);     // Catch: Throwable -> L92
    L64:
        if (r24.o() == false) goto L76;
        if (r19 == null) goto L76;
        if (r19.length <= ((Integer) this.a.a(oj.G5)).intValue()) goto L76;
        r20 = zp.a(r19);     // Catch: Throwable -> L70
    L70:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L75;
        this.b.a("ConnectionManager", "Failed to gzip POST body for request " + a(r12), th);     // Catch: Throwable -> L92
    L75:
        this.a.B().a("ConnectionManager", "gzip", th, CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, StringUtils.getHostAndPath(r12)));     // Catch: Throwable -> L92
        goto L76
    L58:
        r18 = r24.b().toString().getBytes("UTF-8");     // Catch: Throwable -> L92
    L84:
        if (r2.isEmpty() == true) goto L86;
        r2.put("request", StringUtils.getHostAndPath(r12));     // Catch: Throwable -> L92
        this.a.C().trackEvent("ref", r2);     // Catch: Throwable -> L92
    L86:
        this.c.a(r17.a(new c(this, r12, r24, r13, r24.d(), r7, r25, r26, null)).a(this.a.l0().c()).a());     // Catch: Throwable -> L90
        return;
    L90:
        th = th;
    L94:
        a(r13, r12, 0, SystemClock.elapsedRealtime() - r21, th);
        r26.a(r12, 0, th.getMessage(), null);
        return;
    L92:
        th = th;
        goto L94
    L40:
        if (TextUtils.isEmpty(r11) == false) goto L42;
        r2.put(SearchIntents.EXTRA_QUERY, r10);
        goto L42
    L43:
        r0 = StringUtils.appendQueryParameters(r0, r6, r9);
        goto L44
    L33:
        if (r24.c() <= 0) goto L35;
        r6.put("current_retry_attempt", String.valueOf(r24.c()));
    L29:
        if (r24.c() <= 0) goto L44;
    L23:
        r3 = r24.e();
        goto L24
    L15:
        if (r0.contains("https://") == true) goto L20;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.a.L().k("ConnectionManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
    L19:
        r0 = r0.replace("http://", "https://");
        goto L20
    L97:
        throw new IllegalArgumentException("No callback specified");
    L99:
        throw new IllegalArgumentException("No method specified");
    L101:
        throw new IllegalArgumentException("No endpoint specified");
    L103:
        throw new IllegalArgumentException("No request specified");
    }
}
