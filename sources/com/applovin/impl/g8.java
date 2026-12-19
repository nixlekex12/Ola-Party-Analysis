package com.applovin.impl;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g8 implements ll {
    private final a5 a;
    private final ol b;
    private final Deque c;
    private int d;
    private boolean e;

    private static final class a implements kl {
        private final long a;
        private final ab b;

        public a(long r1, ab r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.applovin.impl.kl
        public int a() {
            return 1;
        }

        @Override // com.applovin.impl.kl
        public int a(long r4) {
            if (this.a <= r4) goto L5;
            return 0;
        L5:
            return -1;
        }

        @Override // com.applovin.impl.kl
        public long a(int r3) {
            if (r3 != 0) goto L4;
            boolean r4 = true;
        L5:
            a1.a(r4);
            return this.a;
        L4:
            r4 = false;
            goto L5
        }

        @Override // com.applovin.impl.kl
        public List b(long r4) {
            if (r4 < this.a) goto L6;
            return this.b;
        L6:
            return ab.h();
        }
    }

    public g8() {
        this.a = new a5();
        this.b = new ol();
        this.c = new ArrayDeque();
        int r1 = 0;
    L4:
        if (r1 >= 2) goto L6;
        this.c.addFirst(new ck(new lx(this)));
        r1 = r1 + 1;
        goto L4
    L6:
        this.d = 0;
    }

    public static /* synthetic */ void a(g8 r0, pl r1) {
        r0.a(r1);
    }

    private void a(pl r4) {
        if (this.c.size() >= 2) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        a1.a(!this.c.contains(r4));
        r4.b();
        this.c.addFirst(r4);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.k5
    public void a() {
        this.e = true;
    }

    @Override // com.applovin.impl.ll
    public void a(long r1) {
    }

    public void a(ol r4) {
        boolean r1 = true;
        a1.b(!this.e);
        if (this.d != 1) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        if (this.b == r4) goto L10;
        r1 = false;
    L10:
        a1.a(r1);
        this.d = 2;
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ void a(Object r1) {
        a((ol) r1);
    }

    @Override // com.applovin.impl.k5
    public void b() {
        a1.b(!this.e);
        this.b.b();
        this.d = 0;
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ Object c() {
        return f();
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ Object d() {
        return e();
    }

    public ol e() {
        a1.b(!this.e);
        if (this.d == 0) goto L6;
        return null;
    L6:
        this.d = 1;
        return this.b;
    }

    public pl f() {
        a1.b(!this.e);
        if (this.d == 2) goto L5;
        return null;
    L5:
        if (this.c.isEmpty() == true) goto L15;
        pl r0 = (pl) this.c.removeFirst();
        if (this.b.e() == false) goto L10;
        r0.b(4);
    L11:
        this.b.b();
        this.d = 0;
        return r0;
    L10:
        ol r1 = this.b;
        r0.a(this.b.f, new a(r1.f, this.a.a(((ByteBuffer) a1.a(r1.c)).array())), 0);
        goto L11
    L15:
        return null;
    }
}
