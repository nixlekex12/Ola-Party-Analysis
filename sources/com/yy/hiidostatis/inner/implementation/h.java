package com.yy.hiidostatis.inner.implementation;

import android.content.Context;
import com.yy.hiidostatis.inner.util.http.i;
import com.yy.hiidostatis.inner.util.http.j;
import com.yy.hiidostatis.inner.util.n;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class h implements d {
    private static final int k = 0;
    private static final int l = 0;
    private volatile boolean a;
    private volatile com.yy.hiidostatis.inner.a b;
    private final g c;
    private e d;
    private AtomicInteger e;
    private Set<String> f;
    private LinkedList<String> g;
    private AtomicInteger h;
    private AtomicLong i;
    private ThreadLocal<com.yy.hiidostatis.inner.util.http.f> j;

    class a extends ThreadLocal<com.yy.hiidostatis.inner.util.http.f> {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        protected com.yy.hiidostatis.inner.util.http.f a() {
            if (h.c(this.a) == false) goto L5;
            com.yy.hiidostatis.inner.util.http.f r0 = new i();
        L6:
            r0.k(h.d(this.a).d());
            r0.a(new com.yy.hiidostatis.inner.util.http.b());
            return r0;
        L5:
            r0 = new j();
            goto L6
        }

        @Override // java.lang.ThreadLocal
        protected /* bridge */ /* synthetic */ com.yy.hiidostatis.inner.util.http.f initialValue() {
            return a();
        }
    }

    static {
        k = com.yy.hiidostatis.inner.a.i;
        l = com.yy.hiidostatis.inner.a.j;
    }

    public h(Context r3, com.yy.hiidostatis.inner.a r4) {
        this.a = true;
        this.e = new AtomicInteger(0);
        this.f = new HashSet();
        this.g = new LinkedList();
        this.h = new AtomicInteger(0);
        this.i = new AtomicLong();
        this.j = new a(this);
        this.b = r4;
        this.d = new e(r3, r4.a());
        this.c = new g(null, "Statis_SDK_Send_Worker", 2);
    }

    static /* synthetic */ boolean c(h r0) {
        return r0.f();
    }

    static /* synthetic */ com.yy.hiidostatis.inner.a d(h r0) {
        return r0.b;
    }

    private boolean f() {
        boolean r0 = this.b.g();
        String r1 = this.b.d();
        com.yy.hiidostatis.inner.util.log.c.a("isEncrypt[%b],isEncryptTestServer[%b],testServer[%s]", new Object[]{Boolean.valueOf(this.b.f()), Boolean.valueOf(r0), r1});
        if (this.b.f() == false) goto L9;
        if (r0 == false) goto L6;
    L7:
        return true;
    L6:
        if (n.c(r1) == true) goto L7;
        return false;
    L9:
        return false;
    }

    @Override // com.yy.hiidostatis.inner.implementation.d
    public void a(Context r1) {
    }

    @Override // com.yy.hiidostatis.inner.implementation.d
    public void b(boolean r1) {
        this.a = r1;
    }

    public int e(Context r2) {
        return this.d.k(r2);
    }
}
