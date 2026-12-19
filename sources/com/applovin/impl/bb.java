package com.applovin.impl;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class bb extends db implements ac {

    public static final class a extends db.b {
        public a() {
        }

        @Override // com.applovin.impl.db.b
        public /* bridge */ /* synthetic */ db.b a(Object r1, Iterable r2) {
            return b(r1, r2);
        }

        public a b(Object r1, Iterable r2) {
            super.a(r1, r2);
            return this;
        }

        public a b(Object r1, Object... r2) {
            super.a(r1, r2);
            return this;
        }

        public bb c() {
            return (bb) super.a();
        }
    }

    bb(cb r1, int r2) {
        super(r1, r2);
    }

    static bb a(Collection r5, Comparator r6) {
        if (r5.isEmpty() == true) goto L5;
        cb.a r0 = new cb.a(r5.size());
        int r1 = 0;
        Iterator r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L17;
        Map.Entry r2 = (Map.Entry) r7.next();
        Object r3 = r2.getKey();
        Collection r4 = (Collection) r2.getValue();
        if (r6 != null) goto L12;
        ab r8 = ab.a(r4);
    L14:
        if (r8.isEmpty() == true) goto L8;
        r0.a(r3, r8);
        r1 = r1 + r8.size();
        goto L8
    L12:
        r8 = ab.a(r6, r4);
        goto L14
    L17:
        return new bb(r0.a(), r1);
    L5:
        return l();
    }

    public static a k() {
        return new a();
    }

    public static bb l() {
        return p7.g;
    }

    public ab b(Object r2) {
        ab r3 = (ab) this.d.get(r2);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return ab.h();
    }
}
