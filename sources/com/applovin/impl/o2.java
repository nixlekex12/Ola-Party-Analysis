package com.applovin.impl;

import android.net.Uri;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o2 implements wh {
    private final m8 a;
    private i8 b;
    private j8 c;

    public o2(m8 r1) {
        this.a = r1;
    }

    @Override // com.applovin.impl.wh
    public int a(qh r3) {
        return ((i8) a1.a(this.b)).a((j8) a1.a(this.c), r3);
    }

    @Override // com.applovin.impl.wh
    public void a() {
        i8 r0 = this.b;
        if (r0 == null) goto L5;
        r0.a();
        this.b = null;
    L5:
        this.c = null;
    }

    @Override // com.applovin.impl.wh
    public void a(long r2, long r4) {
        ((i8) a1.a(this.b)).a(r2, r4);
    }

    @Override // com.applovin.impl.wh
    public void a(e5 r8, Uri r9, Map r10, long r11, long r13, k8 r15) {
        z5 r6 = new z5(r8, r11, r13);
        this.c = r6;
        if (this.b == null) goto L5;
        return;
    L5:
        i8[] r12 = this.a.a(r9, r10);
        boolean r14 = false;
        if (r12.length != 1) goto L8;
        this.b = r12[0];
    L39:
        this.b.a(r15);
        return;
    L8:
        int r16 = r12.length;
        int r0 = 0;
    L9:
        if (r0 >= r16) goto L38;
        i8 r1 = r12[r0];
    L23:
        th = move-exception;
        if (this.b == null) goto L27;
    L28:
        r14 = true;
    L29:
        a1.b(r14);
        r6.b();
        throw th;
    L27:
        if (r6.f() != r11) goto L29;
    L12:
        if (r1.a(r6) == false) goto L16;
        this.b = r1;     // Catch: Throwable -> L23 EOFException -> L31
        goto L32
    L14:
        a1.b(true);
        r6.b();
        goto L38
    L16:
        if (this.b == null) goto L18;
    L21:
        boolean r2 = true;
    L22:
        a1.b(r2);
        r6.b();
        r0 = r0 + 1;
        goto L9
    L18:
        if (r6.f() == r11) goto L21;
    L20:
        r2 = false;
    L32:
        if (this.b != null) goto L21;
        if (r6.f() != r11) goto L20;
    L38:
        if (this.b != null) goto L39;
        throw new sp("None of the available extractors (" + yp.b(r12) + ") could read the stream.", (Uri) a1.a(r9));
    }

    @Override // com.applovin.impl.wh
    public long b() {
        j8 r0 = this.c;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.f();
    }

    @Override // com.applovin.impl.wh
    public void c() {
        i8 r0 = this.b;
        if ((r0 instanceof jf) == false) goto L6;
        ((jf) r0).c();
        return;
    }
}
