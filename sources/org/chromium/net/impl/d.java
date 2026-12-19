package org.chromium.net.impl;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
@VisibleForTesting
public final class d extends org.chromium.net.x.b {
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final long k;
    private final long l;
    private final long m;
    private final boolean n;
    private final String o;

    @Nullable
    private final Long p;

    @Nullable
    private final Long q;

    @Nullable
    private final Long r;

    @Nullable
    private final Long s;

    static {
    }

    public d(long r13, long r15, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, boolean r39, long r40, long r42, String r44) {
        this.a = r13;
        this.b = r15;
        this.c = r17;
        this.d = r19;
        this.e = r21;
        this.f = r23;
        this.g = r25;
        this.h = r27;
        this.i = r29;
        this.j = r31;
        this.k = r33;
        this.l = r35;
        this.m = r37;
        this.n = r39;
        this.r = Long.valueOf(r40);
        this.s = Long.valueOf(r42);
        this.o = r44;
        if (r13 != (-1)) goto L5;
    L7:
        this.p = null;
    L8:
        if (r13 != (-1)) goto L10;
    L12:
        this.q = null;
        return;
    L10:
        if (r37 == (-1)) goto L12;
        this.q = Long.valueOf(r37 - r13);
        return;
    L5:
        if (r35 == (-1)) goto L7;
        this.p = Long.valueOf(r35 - r13);
        goto L8
    }

    @Nullable
    private static Date n(long r3) {
        if (r3 != (-1)) goto L5;
        return null;
    L5:
        return new Date(r3);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date a() {
        return n(this.e);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date b() {
        return n(this.d);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date c() {
        return n(this.c);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date d() {
        return n(this.b);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public String e() {
        return this.o;
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date f() {
        return n(this.m);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date g() {
        return n(this.a);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date h() {
        return n(this.l);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date i() {
        return n(this.i);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date j() {
        return n(this.h);
    }

    @Override // org.chromium.net.x.b
    public boolean k() {
        return this.n;
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date l() {
        return n(this.g);
    }

    @Override // org.chromium.net.x.b
    @Nullable
    public Date m() {
        return n(this.f);
    }
}
