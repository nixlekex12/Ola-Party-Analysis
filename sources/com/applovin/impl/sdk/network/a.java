package com.applovin.impl.sdk.network;

import com.applovin.impl.oj;
import com.applovin.impl.qi;
import com.applovin.impl.sdk.k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private String a;
    private String b;
    private Map c;
    private Map d;
    private final JSONObject e;
    private String f;
    private final Object g;
    private final int h;
    private int i;
    private final int j;
    private final int k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final qi.a p;
    private final boolean q;
    private final boolean r;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.a$a, reason: collision with other inner class name */
    public static class C0141a {
        String a;
        String b;
        String c;
        Map d;
        Map e;
        JSONObject f;
        Object g;
        int h;
        int i;
        int j;
        boolean k;
        boolean l;
        boolean m;
        boolean n;
        boolean o;
        boolean p;
        qi.a q;

        public C0141a(k r3) {
            this.h = 1;
            this.i = ((Integer) r3.a(oj.b3)).intValue();
            this.j = ((Integer) r3.a(oj.a3)).intValue();
            this.l = true;
            this.m = ((Boolean) r3.a(oj.y3)).booleanValue();
            this.n = ((Boolean) r3.a(oj.j5)).booleanValue();
            this.q = qi.a.a(((Integer) r3.a(oj.k5)).intValue());
            this.p = ((Boolean) r3.a(oj.H5)).booleanValue();
            this.d = new HashMap();
        }

        public C0141a a(int r1) {
            this.h = r1;
            return this;
        }

        public C0141a a(qi.a r1) {
            this.q = r1;
            return this;
        }

        public C0141a a(Object r1) {
            this.g = r1;
            return this;
        }

        public C0141a a(String r1) {
            this.c = r1;
            return this;
        }

        public C0141a a(Map r1) {
            this.e = r1;
            return this;
        }

        public C0141a a(JSONObject r1) {
            this.f = r1;
            return this;
        }

        public C0141a a(boolean r1) {
            this.n = r1;
            return this;
        }

        public a a() {
            return new a(this);
        }

        public C0141a b(int r1) {
            this.j = r1;
            return this;
        }

        public C0141a b(String r1) {
            this.b = r1;
            return this;
        }

        public C0141a b(Map r1) {
            this.d = r1;
            return this;
        }

        public C0141a b(boolean r1) {
            this.p = r1;
            return this;
        }

        public C0141a c(int r1) {
            this.i = r1;
            return this;
        }

        public C0141a c(String r1) {
            this.a = r1;
            return this;
        }

        public C0141a c(boolean r1) {
            this.k = r1;
            return this;
        }

        public C0141a d(boolean r1) {
            this.l = r1;
            return this;
        }

        public C0141a e(boolean r1) {
            this.m = r1;
            return this;
        }

        public C0141a f(boolean r1) {
            this.o = r1;
            return this;
        }
    }

    protected a(C0141a r2) {
        this.a = r2.b;
        this.b = r2.a;
        this.c = r2.d;
        this.d = r2.e;
        this.e = r2.f;
        this.f = r2.c;
        this.g = r2.g;
        int r0 = r2.h;
        this.h = r0;
        this.i = r0;
        this.j = r2.i;
        this.k = r2.j;
        this.l = r2.k;
        this.m = r2.l;
        this.n = r2.m;
        this.o = r2.n;
        this.p = r2.q;
        this.q = r2.o;
        this.r = r2.p;
    }

    public static C0141a a(k r1) {
        return new C0141a(r1);
    }

    public String a() {
        return this.f;
    }

    public void a(int r1) {
        this.i = r1;
    }

    public void a(String r1) {
        this.a = r1;
    }

    public JSONObject b() {
        return this.e;
    }

    public void b(String r1) {
        this.b = r1;
    }

    public int c() {
        return this.h - this.i;
    }

    public Object d() {
        return this.g;
    }

    public qi.a e() {
        return this.p;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        String r1 = this.a;
        if (r1 == null) goto L14;
        if (r1.equals(r6.a) == false) goto L15;
    L16:
        Map r2 = this.c;
        if (r2 == null) goto L22;
        if (r2.equals(r6.c) == false) goto L23;
    L24:
        Map r3 = this.d;
        if (r3 == null) goto L30;
        if (r3.equals(r6.d) == false) goto L31;
    L32:
        String r4 = this.f;
        if (r4 == null) goto L38;
        if (r4.equals(r6.f) == false) goto L39;
    L40:
        String r7 = this.b;
        if (r7 == null) goto L46;
        if (r7.equals(r6.b) == false) goto L47;
    L48:
        JSONObject r8 = this.e;
        if (r8 == null) goto L54;
        if (r8.equals(r6.e) == false) goto L55;
    L56:
        Object r9 = this.g;
        if (r9 == null) goto L62;
        if (r9.equals(r6.g) == true) goto L65;
    L63:
        return false;
    L65:
        if (this.h == r6.h) goto L68;
        return false;
    L68:
        if (this.i == r6.i) goto L71;
        return false;
    L71:
        if (this.j == r6.j) goto L74;
        return false;
    L74:
        if (this.k == r6.k) goto L77;
        return false;
    L77:
        if (this.l == r6.l) goto L80;
        return false;
    L80:
        if (this.m == r6.m) goto L83;
        return false;
    L83:
        if (this.n == r6.n) goto L86;
        return false;
    L86:
        if (this.o == r6.o) goto L89;
        return false;
    L89:
        if (this.p == r6.p) goto L92;
        return false;
    L92:
        if (this.q == r6.q) goto L95;
        return false;
    L95:
        if (this.r == r6.r) goto L97;
        return false;
    L97:
        return true;
    L62:
        if (r6.g == null) goto L65;
    L55:
        return false;
    L54:
        if (r6.e == null) goto L56;
    L47:
        return false;
    L46:
        if (r6.b == null) goto L48;
    L39:
        return false;
    L38:
        if (r6.f == null) goto L40;
    L31:
        return false;
    L30:
        if (r6.d == null) goto L32;
    L23:
        return false;
    L22:
        if (r6.c == null) goto L24;
    L15:
        return false;
    L14:
        if (r6.a == null) goto L16;
        goto L15
    }

    public String f() {
        return this.a;
    }

    public Map g() {
        return this.d;
    }

    public String h() {
        return this.b;
    }

    public int hashCode() {
        int r0 = super.hashCode() * 31;
        String r1 = this.a;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.f;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.b;
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (r7 + r9) * 31;
        Object r11 = this.g;
        if (r11 == null) goto L17;
        r2 = r11.hashCode();
    L17:
        int r12 = ((((((((((((((((((((((r10 + r2) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + (this.l ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + this.p.b()) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0);
        Map r13 = this.c;
        if (r13 == null) goto L20;
        r12 = (r12 * 31) + r13.hashCode();
    L20:
        Map r14 = this.d;
        if (r14 == null) goto L23;
        r12 = (r12 * 31) + r14.hashCode();
    L23:
        JSONObject r15 = this.e;
        if (r15 == null) goto L27;
        char[] r16 = r15.toString().toCharArray();
        Arrays.sort(r16);
        return (r12 * 31) + new String(r16).hashCode();
    L27:
        return r12;
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public Map i() {
        return this.c;
    }

    public int j() {
        return this.i;
    }

    public int k() {
        return this.k;
    }

    public int l() {
        return this.j;
    }

    public boolean m() {
        return this.o;
    }

    public boolean n() {
        return this.l;
    }

    public boolean o() {
        return this.r;
    }

    public boolean p() {
        return this.m;
    }

    public boolean q() {
        return this.n;
    }

    public boolean r() {
        return this.q;
    }

    public String toString() {
        return "HttpRequest {endpoint=" + this.a + ", backupEndpoint=" + this.f + ", httpMethod=" + this.b + ", httpHeaders=" + this.d + ", body=" + this.e + ", emptyResponse=" + this.g + ", initialRetryAttempts=" + this.h + ", retryAttemptsLeft=" + this.i + ", timeoutMillis=" + this.j + ", retryDelayMillis=" + this.k + ", exponentialRetries=" + this.l + ", retryOnAllErrors=" + this.m + ", retryOnNoConnection=" + this.n + ", encodingEnabled=" + this.o + ", encodingType=" + this.p + ", trackConnectionSpeed=" + this.q + ", gzipBodyEncoding=" + this.r + '}';
    }
}
