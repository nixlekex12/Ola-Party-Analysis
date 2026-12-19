package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.l;
import com.google.common.base.o;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class d {
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;

    public d(long r19, long r21, long r23, long r25, long r27, long r29) {
        boolean r13 = true;
        if (r19 < 0) goto L5;
        boolean r17 = true;
    L6:
        o.d(r17);
        if (r21 < 0) goto L9;
        boolean r18 = true;
    L10:
        o.d(r18);
        if (r23 < 0) goto L13;
        boolean r110 = true;
    L14:
        o.d(r110);
        if (r25 < 0) goto L17;
        boolean r111 = true;
    L18:
        o.d(r111);
        if (r27 < 0) goto L21;
        boolean r112 = true;
    L22:
        o.d(r112);
        if (r29 >= 0) goto L26;
        r13 = false;
    L26:
        o.d(r13);
        this.a = r19;
        this.b = r21;
        this.c = r23;
        this.d = r25;
        this.e = r27;
        this.f = r29;
        return;
    L21:
        r112 = false;
        goto L22
    L17:
        r111 = false;
        goto L18
    L13:
        r110 = false;
        goto L14
    L9:
        r18 = false;
        goto L10
    L5:
        r17 = false;
        goto L6
    }

    public long a() {
        return this.f;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.d;
    }

    public long d() {
        return this.c;
    }

    public long e() {
        return this.b;
    }

    public boolean equals(@CheckForNull Object r7) {
        if ((r7 instanceof d) == false) goto L18;
        d r8 = (d) r7;
        if (this.a == r8.a) goto L7;
        return false;
    L7:
        if (this.b == r8.b) goto L9;
        return false;
    L9:
        if (this.c == r8.c) goto L11;
        return false;
    L11:
        if (this.d == r8.d) goto L13;
        return false;
    L13:
        if (this.e == r8.e) goto L15;
        return false;
    L15:
        if (this.f != r8.f) goto L24;
        return true;
    L24:
        return false;
    L18:
        return false;
    }

    public long f() {
        return this.e;
    }

    public int hashCode() {
        return l.b(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f)});
    }

    public String toString() {
        return com.google.common.base.j.b(this).c("hitCount", this.a).c("missCount", this.b).c("loadSuccessCount", this.c).c("loadExceptionCount", this.d).c("totalLoadTime", this.e).c("evictionCount", this.f).toString();
    }
}
