package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class dc {
    public static ArrayList a() {
        return new ArrayList();
    }

    public static ArrayList a(Iterator r1) {
        ArrayList r0 = a();
        sb.a(r0, r1);
        return r0;
    }

    static boolean a(List r6, Object r7) {
        if (r7 != Preconditions.checkNotNull(r6)) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L8;
        return false;
    L8:
        List r8 = (List) r7;
        int r0 = r6.size();
        if (r0 == r8.size()) goto L12;
        return false;
    L12:
        if ((r6 instanceof RandomAccess) == false) goto L23;
        if ((r8 instanceof RandomAccess) == false) goto L23;
        int r3 = 0;
    L16:
        if (r3 >= r0) goto L21;
        if (Objects.equal(r6.get(r3), r8.get(r3)) == false) goto L19;
        r3 = r3 + 1;
        goto L16
    L19:
        return false;
    L21:
        return true;
    L23:
        return sb.a(r6.iterator(), r8.iterator());
    }

    static int b(List r1, Object r2) {
        if ((r1 instanceof RandomAccess) == true) goto L5;
        ListIterator r3 = r1.listIterator();
    L8:
        if (r3.hasNext() == false) goto L13;
        if (Objects.equal(r2, r3.next()) == false) goto L8;
        return r3.previousIndex();
    L13:
        return -1;
    L5:
        return c(r1, r2);
    }

    private static int c(List r3, Object r4) {
        int r0 = r3.size();
        int r1 = 0;
        if (r4 != null) goto L9;
    L4:
        if (r1 >= r0) goto L14;
        if (r3.get(r1) == null) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return r1;
    L14:
        return -1;
    L9:
        if (r1 >= r0) goto L20;
        if (r4.equals(r3.get(r1)) == true) goto L12;
        r1 = r1 + 1;
        goto L9
    L12:
        return r1;
    L20:
        return -1;
    }

    static int d(List r1, Object r2) {
        if ((r1 instanceof RandomAccess) == true) goto L5;
        ListIterator r3 = r1.listIterator(r1.size());
    L8:
        if (r3.hasPrevious() == false) goto L13;
        if (Objects.equal(r2, r3.previous()) == false) goto L8;
        return r3.nextIndex();
    L13:
        return -1;
    L5:
        return e(r1, r2);
    }

    private static int e(List r2, Object r3) {
        if (r3 != null) goto L9;
        int r4 = r2.size() - 1;
    L4:
        if (r4 < 0) goto L15;
        if (r2.get(r4) == null) goto L7;
        r4 = r4 - 1;
        goto L4
    L7:
        return r4;
    L15:
        return -1;
    L9:
        int r0 = r2.size() - 1;
    L10:
        if (r0 < 0) goto L21;
        if (r3.equals(r2.get(r0)) == true) goto L13;
        r0 = r0 - 1;
        goto L10
    L13:
        return r0;
    L21:
        return -1;
    }
}
