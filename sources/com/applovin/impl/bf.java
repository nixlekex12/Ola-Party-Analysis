package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bf extends d2 implements Handler.Callback {
    private final ye n;
    private final af o;
    private final Handler p;
    private final ze q;
    private xe r;
    private boolean s;
    private boolean t;
    private long u;
    private long v;
    private we w;

    public bf(af r2, Looper r3) {
        this(r2, r3, ye.a);
    }

    public bf(af r2, Looper r3, ye r4) {
        super(5);
        this.o = (af) a1.a(r2);
        if (r3 != null) goto L5;
        Handler r5 = null;
    L6:
        this.p = r5;
        this.n = (ye) a1.a(r4);
        this.q = new ze();
        this.v = -9223372036854775807L;
        return;
    L5:
        r5 = yp.a(r3, this);
        goto L6
    }

    private void a(we r3) {
        Handler r0 = this.p;
        if (r0 == null) goto L5;
        r0.obtainMessage(0, r3).sendToTarget();
        return;
    L5:
        b(r3);
    }

    private void a(we r6, List r7) {
        int r0 = 0;
    L4:
        if (r0 >= r6.c()) goto L14;
        d9 r1 = r6.a(r0).b();
        if (r1 != null) goto L8;
    L12:
        r7.add(r6.a(r0));
    L13:
        r0 = r0 + 1;
        goto L4
    L8:
        if (this.n.a(r1) == false) goto L12;
        xe r2 = this.n.b(r1);
        byte[] r3 = (byte[]) a1.a(r6.a(r0).a());
        this.q.b();
        this.q.g(r3.length);
        ((ByteBuffer) yp.a(this.q.c)).put(r3);
        this.q.g();
        we r4 = r2.a(this.q);
        if (r4 == null) goto L13;
        a(r4, r7);
        goto L13
    }

    private void b(we r2) {
        this.o.a(r2);
    }

    private boolean c(long r6) {
        we r0 = this.w;
        if (r0 != null) goto L5;
    L7:
        boolean r7 = false;
    L9:
        if (this.s == true) goto L11;
    L13:
        return r7;
    L11:
        if (this.w != null) goto L13;
        this.t = true;
        goto L13
    L5:
        if (this.v > r6) goto L7;
        a(r0);
        this.w = null;
        this.v = -9223372036854775807L;
        r7 = true;
        goto L9
    }

    private void z() {
        if (this.s == false) goto L5;
        return;
    L5:
        if (this.w != null) goto L21;
        this.q.b();
        e9 r0 = r();
        int r1 = a(r0, this.q, 0);
        if (r1 != (-4)) goto L17;
        if (this.q.e() == false) goto L11;
        this.s = true;
        return;
    L11:
        ze r2 = this.q;
        r2.j = this.u;
        r2.g();
        we r3 = ((xe) yp.a(this.r)).a(this.q);
        if (r3 == null) goto L23;
        ArrayList r4 = new ArrayList(r3.c());
        a(r3, r4);
        if (r4.isEmpty() == true) goto L24;
        this.w = new we(r4);
        this.v = this.q.f;
        return;
    L24:
        return;
    L23:
        return;
    L17:
        if (r1 != (-5)) goto L26;
        this.u = ((d9) a1.a(r0.b)).q;
        return;
    L26:
        return;
    }

    @Override // com.applovin.impl.mi
    public int a(d9 r2) {
        if (this.n.a(r2) == false) goto L11;
        if (r2.F != 0) goto L7;
        int r3 = 4;
    L9:
        return a00.a(r3);
    L7:
        r3 = 2;
        goto L9
    L11:
        return a00.a(0);
    }

    @Override // com.applovin.impl.li
    public void a(long r1, long r3) {
        boolean r4 = true;
    L3:
        if (r4 == false) goto L5;
        z();
        r4 = c(r1);
        goto L3
    }

    @Override // com.applovin.impl.d2
    protected void a(long r1, boolean r3) {
        this.w = null;
        this.v = -9223372036854775807L;
        this.s = false;
        this.t = false;
    }

    @Override // com.applovin.impl.d2
    protected void a(d9[] r1, long r2, long r4) {
        this.r = this.n.b(r1[0]);
    }

    @Override // com.applovin.impl.li
    public boolean c() {
        return this.t;
    }

    @Override // com.applovin.impl.li
    public boolean d() {
        return true;
    }

    @Override // com.applovin.impl.li, com.applovin.impl.mi
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r2) {
        if (r2.what != 0) goto L7;
        b((we) r2.obj);
        return true;
    L7:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.d2
    protected void v() {
        this.w = null;
        this.v = -9223372036854775807L;
        this.r = null;
    }
}
