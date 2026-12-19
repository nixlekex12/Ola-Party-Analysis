package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class d1<T> {
    private final int a;
    private final Comparator<? super T> b;
    private final T[] c;
    private int d;

    @CheckForNull
    private T e;

    private d1(Comparator<? super T> r4, int r5) {
        this.b = (Comparator) com.google.common.base.o.q(r4, "comparator");
        this.a = r5;
        boolean r6 = true;
        if (r5 < 0) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.f(r1, "k (%s) must be >= 0", r5);
        if (r5 <= 1073741823) goto L10;
        r6 = false;
    L10:
        com.google.common.base.o.f(r6, "k (%s) must be <= Integer.MAX_VALUE / 2", r5);
        this.c = (T[]) new Object[com.google.common.math.c.b(r5, 2)];
        this.d = 0;
        this.e = null;
        return;
    L5:
        r1 = false;
        goto L6
    }

    public static <T> d1<T> a(int r1, Comparator<? super T> r2) {
        return new d1(r2, r1);
    }

    private int d(int r4, int r5, int r6) {
        Object r0 = l0.a(this.c[r6]);
        T[] r1 = this.c;
        r1[r6] = r1[r5];
        int r7 = r4;
    L3:
        if (r4 >= r5) goto L8;
        if (this.b.compare((Object) l0.a(this.c[r4]), r0) >= 0) goto L7;
        e(r7, r4);
        r7 = r7 + 1;
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        T[] r8 = this.c;
        r8[r5] = r8[r7];
        r8[r7] = r0;
        return r7;
    }

    private void e(int r4, int r5) {
        T[] r0 = this.c;
        T r1 = r0[r4];
        r0[r4] = r0[r5];
        r0[r5] = r1;
    }

    private void g() {
        int r0 = (this.a * 2) - 1;
        int r1 = com.google.common.math.c.e(r0 + 0, RoundingMode.CEILING) * 3;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r2 >= r0) goto L12;
        int r5 = d(r2, r0, ((r2 + r0) + 1) >>> 1);
        int r6 = this.a;
        if (r5 <= r6) goto L7;
        r0 = r5 - 1;
    L9:
        r3 = r3 + 1;
        if (r3 < r1) goto L3;
        Arrays.sort(this.c, r2, r0 + 1, this.b);
        goto L12
    L7:
        if (r5 >= r6) goto L12;
        r2 = Math.max(r5, r2 + 1);
        r4 = r5;
    L12:
        this.d = this.a;
        this.e = (T) l0.a(this.c[r4]);
    L13:
        r4 = r4 + 1;
        if (r4 >= this.a) goto L19;
        if (this.b.compare((Object) l0.a(this.c[r4]), (Object) l0.a(this.e)) <= 0) goto L13;
        this.e = this.c[r4];
        goto L13
    }

    public void b(@ParametricNullness T r4) {
        int r0 = this.a;
        if (r0 != 0) goto L5;
        return;
    L5:
        int r1 = this.d;
        if (r1 != 0) goto L8;
        this.c[0] = r4;
        this.e = r4;
        this.d = 1;
        return;
    L8:
        if (r1 >= r0) goto L13;
        T[] r2 = this.c;
        this.d = r1 + 1;
        r2[r1] = r4;
        if (this.b.compare(r4, (Object) l0.a(this.e)) <= 0) goto L19;
        this.e = r4;
        return;
    L19:
        return;
    L13:
        if (this.b.compare(r4, (Object) l0.a(this.e)) >= 0) goto L21;
        T[] r3 = this.c;
        int r5 = this.d;
        int r6 = r5 + 1;
        this.d = r6;
        r3[r5] = r4;
        if (r6 != (this.a * 2)) goto L22;
        g();
        return;
    L22:
        return;
    }

    public void c(Iterator<? extends T> r2) {
    L3:
        if (r2.hasNext() == false) goto L5;
        b(r2.next());
        goto L3
    }

    public List<T> f() {
        Arrays.sort(this.c, 0, this.d, this.b);
        int r0 = this.d;
        int r1 = this.a;
        if (r0 <= r1) goto L6;
        T[] r2 = this.c;
        Arrays.fill(r2, r1, r2.length, null);
        int r3 = this.a;
        this.d = r3;
        this.e = this.c[r3 - 1];
    L6:
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(this.c, this.d)));
    }
}
