package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class eb extends ya implements Set {
    private transient ab b;

    eb() {
    }

    static int a(int r6) {
        int r7 = Math.max(r6, 2);
        boolean r0 = true;
        if (r7 >= 751619276) goto L10;
        int r1 = Integer.highestOneBit(r7 - 1) << 1;
    L6:
        if ((((double) r1) * 0.7d) >= r7) goto L8;
        r1 = r1 << 1;
        goto L6
    L8:
        return r1;
    L10:
        if (r7 < 1073741824) goto L13;
        r0 = false;
    L13:
        Preconditions.checkArgument(r0, "collection too large");
        return 1073741824;
    }

    private static eb a(int r13, Object... r14) {
        if (r13 == 0) goto L31;
        if (r13 == 1) goto L29;
        int r2 = a(r13);
        Object[] r6 = new Object[r2];
        int r7 = r2 - 1;
        int r3 = 0;
        int r5 = 0;
        int r8 = 0;
    L6:
        if (r3 >= r13) goto L15;
        Object r4 = cg.a(r14[r3], r3);
        int r9 = r4.hashCode();
        int r10 = ia.a(r9);
    L8:
        int r11 = r10 & r7;
        Object r12 = r6[r11];
        if (r12 == null) goto L10;
        if (r12.equals(r4) == true) goto L13;
        r10 = r10 + 1;
    L13:
        r3 = r3 + 1;
        goto L6
    L10:
        r14[r8] = r4;
        r6[r11] = r4;
        r5 = r5 + r9;
        r8 = r8 + 1;
        goto L13
    L15:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L20;
        return new ek(r14[0], r5);
    L20:
        if (a(r8) >= (r2 / 2)) goto L24;
        return a(r8, r14);
    L24:
        if (a(r8, r14.length) == false) goto L27;
        r14 = Arrays.copyOf(r14, r8);
    L27:
        return new ki(r14, r5, r6, r7, r8);
    L29:
        return a(r14[0]);
    L31:
        return h();
    }

    public static eb a(Object r1) {
        return new ek(r1);
    }

    public static eb a(Object r3, Object r4) {
        return a(2, new Object[]{r3, r4});
    }

    public static eb a(Object r3, Object r4, Object r5) {
        return a(3, new Object[]{r3, r4, r5});
    }

    public static eb a(Collection r2) {
        if ((r2 instanceof eb) == true) goto L5;
    L9:
        Object[] r3 = r2.toArray();
        return a(r3.length, r3);
    L5:
        if ((r2 instanceof SortedSet) == true) goto L9;
        eb r0 = (eb) r2;
        if (r0.e() == true) goto L9;
        return r0;
    }

    public static eb a(Object[] r2) {
        int r0 = r2.length;
        if (r0 == 0) goto L11;
        if (r0 == 1) goto L9;
        return a(r2.length, (Object[]) r2.clone());
    L9:
        return a(r2[0]);
    L11:
        return h();
    }

    private static boolean a(int r1, int r2) {
        if (r1 >= ((r2 >> 1) + (r2 >> 2))) goto L5;
        return true;
    L5:
        return false;
    }

    public static eb h() {
        return ki.i;
    }

    @Override // com.applovin.impl.ya
    public ab a() {
        ab r0 = this.b;
        if (r0 != null) goto L6;
        ab r1 = f();
        this.b = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof eb) == false) goto L16;
        if (g() == false) goto L16;
        if (((eb) r3).g() == false) goto L16;
        if (hashCode() == r3.hashCode()) goto L16;
        return false;
    L16:
        return nj.a(this, r3);
    }

    ab f() {
        return ab.a(toArray());
    }

    boolean g() {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return nj.a(this);
    }

    @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public abstract qp iterator();
}
