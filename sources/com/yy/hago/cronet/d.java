package com.yy.hago.cronet;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.hms.android.HwBuildEx;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static final AtomicInteger s = null;
    private final Context a;
    private final g b;
    private final org.chromium.net.g c;
    private final int d;
    private final int e;
    private final int f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final org.chromium.net.i l;
    private final org.chromium.net.j m;
    private final boolean n;
    private final q o;
    private final List<com.yy.hago.config.a> p;
    private final JSONObject q;
    private final List<j> r;

    public static final class a {
        g a;
        int b;
        int c;
        int d;
        boolean e;
        boolean f;
        boolean g;
        boolean h;
        boolean i;
        org.chromium.net.i j;
        JSONObject k;
        Context l;
        q m;
        List<com.yy.hago.config.a> n;
        List<j> o;
        org.chromium.net.j p;
        boolean q;
        boolean r;
        org.chromium.net.g s;

        public a(Context r2) {
            this.b = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.c = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.f = true;
            this.g = true;
            this.i = true;
            this.l = r2;
        }

        public a(d r2) {
            this.b = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.c = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.f = true;
            this.g = true;
            this.i = true;
            this.l = d.a(r2);
            this.a = d.b(r2);
            this.b = d.k(r2);
            this.c = d.l(r2);
            this.e = d.m(r2);
            this.f = d.n(r2);
            this.g = d.o(r2);
            this.j = d.p(r2);
            this.i = d.q(r2);
            this.n = d.r(r2);
            this.o = d.c(r2);
            this.h = d.d(r2);
            this.k = d.e(r2);
            this.m = d.f(r2);
            this.d = d.g(r2);
            this.p = d.h(r2);
            this.q = d.i(r2);
            this.s = d.j(r2);
        }

        public d a() {
            return new d(this);
        }

        public a b(long r2, TimeUnit r4) {
            int r3 = t.a("timeout", r2, r4);
            if (r3 == this.b) goto L7;
            this.b = r3;
            if (this.i == false) goto L7;
            this.r = true;
        L7:
            return this;
        }

        public a c(boolean r2) {
            if (this.e == r2) goto L5;
            this.e = r2;
            this.r = true;
        L5:
            return this;
        }

        public a d(boolean r2) {
            if (this.f == r2) goto L5;
            this.f = r2;
            this.r = true;
        L5:
            return this;
        }

        public a e(boolean r2) {
            if (this.i == r2) goto L5;
            this.i = r2;
            this.r = true;
        L5:
            return this;
        }

        public a f(boolean r2) {
            if (this.g == r2) goto L5;
            this.g = r2;
            this.r = true;
        L5:
            return this;
        }

        public a g(q r1) {
            this.m = r1;
            return this;
        }

        public a h(org.chromium.net.i r2) {
            if (Objects.equals(this.j, r2) == true) goto L5;
            this.j = r2;
            this.r = true;
        L5:
            return this;
        }

        public a i(boolean r2) {
            if (this.h == r2) goto L5;
            this.h = r2;
            this.r = true;
        L5:
            return this;
        }

        public a j(List<com.yy.hago.config.a> r2) {
            if (Objects.equals(this.n, r2) == true) goto L5;
            this.n = r2;
            this.r = true;
        L5:
            return this;
        }

        public a k(JSONObject r1) {
            this.k = r1;
            this.r = true;
            return this;
        }

        public a l(long r2, TimeUnit r4) {
            this.c = t.a("timeout", r2, r4);
            return this;
        }

        public a m(g r1) {
            this.a = r1;
            return this;
        }

        public a n(boolean r2) {
            if (this.q == r2) goto L5;
            this.q = r2;
            this.r = true;
        L5:
            return this;
        }

        public a o(org.chromium.net.j r2) {
            if (Objects.equals(this.p, r2) == true) goto L5;
            this.p = r2;
            this.r = true;
        L5:
            return this;
        }

        @Deprecated
        public a p(int r2) {
            if (this.d == r2) goto L5;
            this.d = r2;
            this.r = true;
        L5:
            return this;
        }
    }

    static {
        s = new AtomicInteger(0);
    }

    public d(a r2) {
        g r0 = r2.a;
        if (r0 != null) goto L6;
        r0 = new g();
    L6:
        this.b = r0;
        this.d = r2.b;
        this.e = r2.c;
        this.f = r2.d;
        this.g = r2.e;
        this.o = r2.m;
        this.h = r2.g;
        this.i = r2.f;
        this.k = r2.i;
        this.q = r2.k;
        this.p = r2.n;
        this.r = r2.o;
        this.l = r2.j;
        this.j = r2.h;
        this.a = r2.l.getApplicationContext();
        this.m = r2.p;
        this.n = r2.q;
        org.chromium.net.g r1 = r2.s;
        if (r2.r == true) goto L9;
        if (r1 == null) goto L9;
    L10:
        this.c = r1;
        return;
    L9:
        r1 = s();
        goto L10
    }

    static /* synthetic */ Context a(d r0) {
        return r0.a;
    }

    static /* synthetic */ g b(d r0) {
        return r0.b;
    }

    static /* synthetic */ List c(d r0) {
        return r0.r;
    }

    static /* synthetic */ boolean d(d r0) {
        return r0.j;
    }

    static /* synthetic */ JSONObject e(d r0) {
        return r0.q;
    }

    static /* synthetic */ q f(d r0) {
        return r0.o;
    }

    static /* synthetic */ int g(d r0) {
        return r0.f;
    }

    static /* synthetic */ org.chromium.net.j h(d r0) {
        return r0.m;
    }

    static /* synthetic */ boolean i(d r0) {
        return r0.n;
    }

    static /* synthetic */ org.chromium.net.g j(d r0) {
        return r0.c;
    }

    static /* synthetic */ int k(d r0) {
        return r0.d;
    }

    static /* synthetic */ int l(d r0) {
        return r0.e;
    }

    static /* synthetic */ boolean m(d r0) {
        return r0.g;
    }

    static /* synthetic */ boolean n(d r0) {
        return r0.i;
    }

    static /* synthetic */ boolean o(d r0) {
        return r0.h;
    }

    static /* synthetic */ org.chromium.net.i p(d r0) {
        return r0.l;
    }

    static /* synthetic */ boolean q(d r0) {
        return r0.k;
    }

    static /* synthetic */ List r(d r0) {
        return r0.p;
    }

    private org.chromium.net.g s() {
        org.chromium.net.g.a r0 = new org.chromium.net.g.a(this.a);
        int r2 = 3;
        if (this.g == true) goto L32;
    L7:
        r0.q(this.h);
        r0.n(this.i);
        List<com.yy.hago.config.a> r1 = this.p;
        if (r1 == null) goto L16;
        Iterator<com.yy.hago.config.a> r3 = r1.iterator();
    L11:
        if (r3.hasNext() == false) goto L16;
        com.yy.hago.config.a r4 = r3.next();
        if (TextUtils.isEmpty(r4.a) == true) goto L11;
        r0.l(r4.a, r4.b, r4.c);
    L16:
        if (this.q != null) goto L30;
    L21:
        r0.h(this.l);
        r0.p(true);
        if (this.j == false) goto L24;
        r2 = -1;
    L24:
        r0.i(r2);
        r0.k(this.f);
        r0.v(this.n);
        r0.u(this.m);
        if (this.k == false) goto L27;
        r0.r(this.d);
    L29:
        return r0.m();
    L27:
        r0.r(0);
        goto L29
    L30:
        r0.s(new JSONObject().putOpt("QUIC", this.q).toString());     // Catch: JSONException -> L19
    L19:
        e = move-exception;
        e.printStackTrace();
        goto L21
    L32:
        File r5 = new File(z(this.a));     // Catch: Exception -> L6
        r5.mkdirs();     // Catch: Exception -> L6
        r0.t(r5.getPath());     // Catch: Exception -> L6
        r0.o(3, 10485760);     // Catch: Exception -> L6
    L6:
        r0.o(0, 0);
        goto L7
    }

    private Map<String, String> u(n r6) {
        HashMap r0 = new HashMap();
        int r1 = r6.c.g();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.put(r6.c().e(r2), r6.c().i(r2));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    private String v(n r7) {
        String r8 = r7.h().toString();
        if (r8.regionMatches(true, 0, "http:", 0, 5) == false) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("ws:");
        int r1 = 5;
    L5:
        r0.append(r8.substring(r1));
        return r0.toString();
    L7:
        if (r8.regionMatches(true, 0, "https:", 0, 6) == false) goto L10;
        r0 = new StringBuilder();
        r0.append("wss:");
        r1 = 6;
        goto L5
    L10:
        return r8;
    }

    private String z(@NonNull Context r4) {
        int r0 = s.getAndIncrement();
        if (r0 != 0) goto L5;
        String r1 = "";
    L6:
        StringBuilder r2 = new StringBuilder();
        r2.append(r4.getCacheDir().getAbsolutePath());
        String r5 = File.separator;
        r2.append(r5);
        r2.append("cronet");
        r2.append(r5);
        r2.append(r1);
        return r2.toString();
    L5:
        r1 = r0 + File.separator;
        goto L6
    }

    public q A() {
        return this.o;
    }

    public boolean B() {
        return this.g;
    }

    public boolean C() {
        return this.k;
    }

    public com.yy.hago.cronet.a D(n r2) {
        return new e(r2, this);
    }

    public f0 E(n r4, f0.a r5) {
        return this.c.d(v(r4), r5, null, u(r4));
    }

    public int F() {
        return t.a("timeout", this.e, TimeUnit.MILLISECONDS);
    }

    public int t() {
        return t.a("timeout", this.d, TimeUnit.MILLISECONDS);
    }

    public org.chromium.net.d w() {
        return this.c;
    }

    public g x() {
        return this.b;
    }

    public List<j> y() {
        if (this.r != null) goto L7;
        return Collections.emptyList();
    L7:
        return new ArrayList(this.r);
    }
}
