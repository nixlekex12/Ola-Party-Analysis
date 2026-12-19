package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class b2 implements wd {
    private final ArrayList a;
    private final HashSet b;
    private final xd.a c;
    private final y6.a d;
    private Looper e;
    private go f;

    public b2() {
        this.a = new ArrayList(1);
        this.b = new HashSet(1);
        this.c = new xd.a();
        this.d = new y6.a();
    }

    protected final xd.a a(int r2, wd.a r3, long r4) {
        return this.c.a(r2, r3, r4);
    }

    protected final y6.a a(int r2, wd.a r3) {
        return this.d.a(r2, r3);
    }

    protected final y6.a a(wd.a r3) {
        return this.d.a(0, r3);
    }

    @Override // com.applovin.impl.wd
    public final void a(Handler r2, xd r3) {
        a1.a(r2);
        a1.a(r3);
        this.c.a(r2, r3);
    }

    @Override // com.applovin.impl.wd
    public final void a(Handler r2, y6 r3) {
        a1.a(r2);
        a1.a(r3);
        this.d.a(r2, r3);
    }

    protected final void a(go r3) {
        this.f = r3;
        Iterator r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((wd.b) r0.next()).a(this, r3);
        goto L4
    }

    @Override // com.applovin.impl.wd
    public final void a(wd.b r3) {
        boolean r0 = !this.b.isEmpty();
        this.b.remove(r3);
        if (r0 == true) goto L5;
        return;
    L5:
        if (this.b.isEmpty() == false) goto L9;
        e();
        return;
    }

    @Override // com.applovin.impl.wd
    public final void a(wd.b r4, yo r5) {
        Looper r0 = Looper.myLooper();
        Looper r1 = this.e;
        if (r1 == null) goto L7;
        if (r1 == r0) goto L7;
        boolean r2 = false;
    L8:
        a1.a(r2);
        go r3 = this.f;
        this.a.add(r4);
        if (this.e != null) goto L11;
        this.e = r0;
        this.b.add(r4);
        a(r5);
        return;
    L11:
        if (r3 == null) goto L15;
        b(r4);
        r4.a(this, r3);
        return;
    L15:
        return;
    L7:
        r2 = true;
        goto L8
    }

    @Override // com.applovin.impl.wd
    public final void a(xd r2) {
        this.c.a(r2);
    }

    @Override // com.applovin.impl.wd
    public final void a(y6 r2) {
        this.d.e(r2);
    }

    protected abstract void a(yo r1);

    protected final xd.a b(wd.a r5) {
        return this.c.a(0, r5, 0);
    }

    @Override // com.applovin.impl.wd
    public final void b(wd.b r3) {
        a1.a(this.e);
        boolean r0 = this.b.isEmpty();
        this.b.add(r3);
        if (r0 == false) goto L6;
        f();
        return;
    }

    @Override // com.applovin.impl.wd
    public final void c(wd.b r2) {
        this.a.remove(r2);
        if (this.a.isEmpty() == false) goto L5;
        this.e = null;
        this.f = null;
        this.b.clear();
        h();
        return;
    L5:
        a(r2);
    }

    @Override // com.applovin.impl.wd
    public /* synthetic */ boolean c() {
        return e90.a(this);
    }

    @Override // com.applovin.impl.wd
    public /* synthetic */ go d() {
        return e90.b(this);
    }

    protected void e() {
    }

    protected void f() {
    }

    protected final boolean g() {
        return !this.b.isEmpty();
    }

    protected abstract void h();
}
