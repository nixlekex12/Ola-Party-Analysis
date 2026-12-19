package org.chromium.net.impl;

import android.util.Log;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.chromium.net.d0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes10.dex */
public class m extends org.chromium.net.h.a {
    private static final String t = "m";
    private final CronetEngineBase a;
    private final String b;
    private final d0.b c;
    private final Executor d;
    private String e;
    private final ArrayList<Pair<String, String>> f;
    private boolean g;
    private boolean h;
    private int i;
    private Collection<Object> j;
    private z k;
    private Executor l;
    private boolean m;
    private boolean n;
    private int o;
    private boolean p;
    private int q;
    private org.chromium.net.x.a r;
    private int s;

    static {
    }

    m(String r2, d0.b r3, Executor r4, CronetEngineBase r5) {
        this.f = new ArrayList();
        this.i = 3;
        this.s = 0;
        if (r2 == null) goto L16;
        if (r3 == null) goto L14;
        if (r4 == null) goto L12;
        if (r5 == null) goto L10;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.a = r5;
        return;
    L10:
        throw new NullPointerException("CronetEngine is required.");
    L12:
        throw new NullPointerException("Executor is required.");
    L14:
        throw new NullPointerException("Callback is required.");
    L16:
        throw new NullPointerException("URL is required.");
    }

    @Override // org.chromium.net.h.a, org.chromium.net.d0.a
    public /* bridge */ /* synthetic */ d0.a a(String r1, String r2) {
        return n(r1, r2);
    }

    @Override // org.chromium.net.h.a, org.chromium.net.d0.a
    public /* bridge */ /* synthetic */ d0 b() {
        return o();
    }

    @Override // org.chromium.net.h.a, org.chromium.net.d0.a
    public /* bridge */ /* synthetic */ d0.a c(String r1) {
        return h(r1);
    }

    @Override // org.chromium.net.h.a, org.chromium.net.d0.a
    public /* bridge */ /* synthetic */ d0.a d(int r1) {
        return q(r1);
    }

    @Override // org.chromium.net.h.a
    public /* bridge */ /* synthetic */ org.chromium.net.h.a e(String r1, String r2) {
        return n(r1, r2);
    }

    @Override // org.chromium.net.h.a
    public /* bridge */ /* synthetic */ org.chromium.net.h f() {
        return o();
    }

    @Override // org.chromium.net.h.a
    public /* bridge */ /* synthetic */ org.chromium.net.h.a g() {
        return p();
    }

    @Override // org.chromium.net.h.a
    public org.chromium.net.h.a h(String r2) {
        if (r2 == null) goto L6;
        this.e = r2;
        return this;
    L6:
        throw new NullPointerException("Method is required.");
    }

    @Override // org.chromium.net.h.a
    public /* bridge */ /* synthetic */ org.chromium.net.h.a i(int r1) {
        return q(r1);
    }

    @Override // org.chromium.net.h.a
    public /* bridge */ /* synthetic */ org.chromium.net.h.a j(org.chromium.net.x.a r1) {
        return r(r1);
    }

    @Override // org.chromium.net.h.a
    public /* bridge */ /* synthetic */ org.chromium.net.h.a k(int r1) {
        return s(r1);
    }

    @Override // org.chromium.net.h.a
    public /* bridge */ /* synthetic */ org.chromium.net.h.a l(int r1) {
        return t(r1);
    }

    @Override // org.chromium.net.h.a
    public /* bridge */ /* synthetic */ org.chromium.net.h.a m(z r1, Executor r2) {
        return u(r1, r2);
    }

    public m n(String r2, String r3) {
        if (r2 == null) goto L13;
        if (r3 == null) goto L11;
        if ("Accept-Encoding".equalsIgnoreCase(r2) == false) goto L8;
        Log.w(t, "It's not necessary to set Accept-Encoding on requests - cronet will do this automatically for you, and setting it yourself has no effect. See https://crbug.com/581399 for details.", new Exception());
        return this;
    L8:
        this.f.add(Pair.create(r2, r3));
        return this;
    L11:
        throw new NullPointerException("Invalid header value.");
    L13:
        throw new NullPointerException("Invalid header name.");
    }

    public UrlRequestBase o() {
        UrlRequestBase r0 = this.a.i(this.b, this.c, this.d, this.i, this.j, this.g, this.h, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
        String r1 = this.e;
        if (r1 == null) goto L5;
        r0.i(r1);
    L5:
        Iterator<Pair<String, String>> r2 = this.f.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        Pair<String, String> r3 = r2.next();
        r0.g((String) r3.first, (String) r3.second);
        goto L7
    L9:
        z r4 = this.k;
        if (r4 == null) goto L12;
        r0.j(r4, this.l);
    L12:
        return r0;
    }

    public m p() {
        this.g = true;
        return this;
    }

    public m q(int r1) {
        this.i = r1;
        return this;
    }

    public m r(org.chromium.net.x.a r1) {
        this.r = r1;
        return this;
    }

    public m s(int r2) {
        this.n = true;
        this.o = r2;
        return this;
    }

    public m t(int r2) {
        this.p = true;
        this.q = r2;
        return this;
    }

    public m u(z r2, Executor r3) {
        if (r2 == null) goto L12;
        if (r3 == null) goto L10;
        if (this.e != null) goto L7;
        this.e = "POST";
    L7:
        this.k = r2;
        this.l = r3;
        return this;
    L10:
        throw new NullPointerException("Invalid UploadDataProvider Executor.");
    L12:
        throw new NullPointerException("Invalid UploadDataProvider.");
    }
}
