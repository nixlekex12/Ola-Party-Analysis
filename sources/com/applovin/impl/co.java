package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class co extends d2 implements Handler.Callback {
    private int A;
    private long B;
    private final Handler n;
    private final bo o;
    private final nl p;
    private final e9 q;
    private boolean r;
    private boolean s;
    private boolean t;
    private int u;
    private d9 v;
    private ll w;
    private ol x;
    private pl y;
    private pl z;

    public co(bo r2, Looper r3) {
        this(r2, r3, nl.a);
    }

    public co(bo r2, Looper r3, nl r4) {
        super(3);
        this.o = (bo) a1.a(r2);
        if (r3 != null) goto L5;
        Handler r5 = null;
    L6:
        this.n = r5;
        this.p = r4;
        this.q = new e9();
        this.B = -9223372036854775807L;
        return;
    L5:
        r5 = yp.a(r3, this);
        goto L6
    }

    private long A() {
        if (this.A != (-1)) goto L5;
        return Long.MAX_VALUE;
    L5:
        a1.a(this.y);
        if (this.A < this.y.a()) goto L9;
        return Long.MAX_VALUE;
    L9:
        return this.y.a(this.A);
    }

    private void B() {
        this.t = true;
        this.w = this.p.b((d9) a1.a(this.v));
    }

    private void C() {
        this.x = null;
        this.A = -1;
        pl r1 = this.y;
        if (r1 == null) goto L5;
        r1.g();
        this.y = null;
    L5:
        pl r2 = this.z;
        if (r2 == null) goto L9;
        r2.g();
        this.z = null;
        return;
    }

    private void D() {
        C();
        ((ll) a1.a(this.w)).a();
        this.w = null;
        this.u = 0;
    }

    private void E() {
        D();
        B();
    }

    private void a(ml r3) {
        kc.a("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.v, r3);
        z();
        E();
    }

    private void a(List r2) {
        this.o.a(r2);
    }

    private void b(List r3) {
        Handler r0 = this.n;
        if (r0 == null) goto L5;
        r0.obtainMessage(0, r3).sendToTarget();
        return;
    L5:
        a(r3);
    }

    private void z() {
        b(Collections.emptyList());
    }

    @Override // com.applovin.impl.mi
    public int a(d9 r2) {
        if (this.p.a(r2) == false) goto L11;
        if (r2.F != 0) goto L7;
        int r3 = 4;
    L9:
        return a00.a(r3);
    L7:
        r3 = 2;
        goto L9
    L11:
        if (df.h(r2.m) == false) goto L15;
        int r4 = 1;
    L14:
        return a00.a(r4);
    L15:
        r4 = 0;
        goto L14
    }

    @Override // com.applovin.impl.li
    public void a(long r9, long r11) {
        if (k() == false) goto L10;
        long r0 = this.B;
        if (r0 == (-9223372036854775807L)) goto L10;
        if (r9 < r0) goto L10;
        C();
        this.s = true;
    L10:
        if (this.s == false) goto L13;
        return;
    L13:
        if (this.z != null) goto L21;
        ((ll) a1.a(this.w)).a(r9);
        this.z = (pl) ((ll) a1.a(this.w)).c();     // Catch: ml -> L17
    L17:
        e = move-exception;
        a(e);
        return;
    L21:
        if (b() == 2) goto L24;
        return;
    L24:
        if (this.y == null) goto L29;
        long r2 = A();
        boolean r12 = false;
    L27:
        if (r2 > r9) goto L30;
        this.A++;
        r2 = A();
        r12 = true;
    L30:
        pl r3 = this.z;
        if (r3 != null) goto L33;
    L47:
        if (r12 == false) goto L50;
    L48:
        a1.a(this.y);
        b(this.y.b(r9));
    L50:
        if (this.u != 2) goto L83;
        return;
    L83:
    L80:
        e = move-exception;
        a(e);
        return;
    L53:
        if (this.r == true) goto L100;
        ol r10 = this.x;     // Catch: ml -> L80
        if (r10 != null) goto L61;
        r10 = (ol) ((ll) a1.a(this.w)).d();     // Catch: ml -> L80
        if (r10 == null) goto L58;
        this.x = r10;     // Catch: ml -> L80
        goto L61
    L58:
        return;
    L61:
        if (this.u == 1) goto L62;
        int r13 = a(this.q, r10, 0);     // Catch: ml -> L80
        if (r13 == (-4)) goto L67;
        if (r13 != (-3)) goto L83;
        return;
    L67:
        if (r10.e() == false) goto L69;
        this.r = true;     // Catch: ml -> L80
        this.t = false;     // Catch: ml -> L80
    L74:
        if (this.t == true) goto L83;
        ((ll) a1.a(this.w)).a(r10);     // Catch: ml -> L80
        this.x = null;     // Catch: ml -> L80
        goto L83
    L69:
        d9 r14 = this.q.b;     // Catch: ml -> L80
        if (r14 == null) goto L71;
        r10.j = r14.q;     // Catch: ml -> L80
        r10.g();     // Catch: ml -> L80
        this.t &= !r10.f();     // Catch: ml -> L80
        goto L74
    L71:
        return;
    L62:
        r10.e(4);     // Catch: ml -> L80
        ((ll) a1.a(this.w)).a(r10);     // Catch: ml -> L80
        this.x = null;     // Catch: ml -> L80
        this.u = 2;     // Catch: ml -> L80
        return;
    L100:
        return;
    L33:
        if (r3.e() == false) goto L42;
        if (r12 == true) goto L47;
        if (A() != Long.MAX_VALUE) goto L47;
        if (this.u != 2) goto L40;
        E();
        goto L47
    L40:
        C();
        this.s = true;
        goto L47
    L42:
        if (r3.b > r9) goto L47;
        pl r15 = this.y;
        if (r15 == null) goto L46;
        r15.g();
    L46:
        this.A = r3.a(r9);
        this.y = r3;
        this.z = null;
        goto L48
    L29:
        r12 = false;
        goto L30
    }

    @Override // com.applovin.impl.d2
    protected void a(long r1, boolean r3) {
        z();
        this.r = false;
        this.s = false;
        this.B = -9223372036854775807L;
        if (this.u == 0) goto L5;
        E();
        return;
    L5:
        C();
        ((ll) a1.a(this.w)).b();
    }

    @Override // com.applovin.impl.d2
    protected void a(d9[] r1, long r2, long r4) {
        this.v = r1[0];
        if (this.w == null) goto L5;
        this.u = 1;
        return;
    L5:
        B();
    }

    public void c(long r2) {
        a1.b(k());
        this.B = r2;
    }

    @Override // com.applovin.impl.li
    public boolean c() {
        return this.s;
    }

    @Override // com.applovin.impl.li
    public boolean d() {
        return true;
    }

    @Override // com.applovin.impl.li, com.applovin.impl.mi
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r2) {
        if (r2.what != 0) goto L7;
        a((List) r2.obj);
        return true;
    L7:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.d2
    protected void v() {
        this.v = null;
        this.B = -9223372036854775807L;
        z();
        D();
    }
}
