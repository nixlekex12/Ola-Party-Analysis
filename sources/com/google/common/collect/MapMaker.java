package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Equivalence;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MapMaker {
    boolean a;
    int b;
    int c;

    @CheckForNull
    MapMakerInternalMap.Strength d;

    @CheckForNull
    MapMakerInternalMap.Strength e;

    @CheckForNull
    Equivalence<Object> f;

    static final enum Dummy extends Enum<Dummy> {
        private static final /* synthetic */ Dummy[] $VALUES = null;
        public static final Dummy VALUE = null;

        private static /* synthetic */ Dummy[] $values() {
            return new Dummy[]{VALUE};
        }

        static {
            VALUE = new Dummy("VALUE", 0);
            $VALUES = $values();
        }

        private Dummy(String r1, int r2) {
            super(r1, r2);
        }

        public static Dummy valueOf(String r1) {
            return (Dummy) Enum.valueOf(Dummy.class, r1);
        }

        public static Dummy[] values() {
            return (Dummy[]) $VALUES.clone();
        }
    }

    public MapMaker() {
        this.b = -1;
        this.c = -1;
    }

    @CanIgnoreReturnValue
    public MapMaker a(int r6) {
        int r0 = this.c;
        boolean r1 = true;
        if (r0 != (-1)) goto L5;
        boolean r3 = true;
    L6:
        com.google.common.base.o.x(r3, "concurrency level was already set to %s", r0);
        if (r6 > 0) goto L10;
        r1 = false;
    L10:
        com.google.common.base.o.d(r1);
        this.c = r6;
        return this;
    L5:
        r3 = false;
        goto L6
    }

    int b() {
        int r0 = this.c;
        if (r0 != (-1)) goto L6;
        return 4;
    L6:
        return r0;
    }

    int c() {
        int r0 = this.b;
        if (r0 != (-1)) goto L6;
        return 16;
    L6:
        return r0;
    }

    Equivalence<Object> d() {
        return (Equivalence) com.google.common.base.j.a(this.f, e().defaultEquivalence());
    }

    MapMakerInternalMap.Strength e() {
        return (MapMakerInternalMap.Strength) com.google.common.base.j.a(this.d, MapMakerInternalMap.Strength.STRONG);
    }

    MapMakerInternalMap.Strength f() {
        return (MapMakerInternalMap.Strength) com.google.common.base.j.a(this.e, MapMakerInternalMap.Strength.STRONG);
    }

    @CanIgnoreReturnValue
    public MapMaker g(int r6) {
        int r0 = this.b;
        boolean r1 = true;
        if (r0 != (-1)) goto L5;
        boolean r3 = true;
    L6:
        com.google.common.base.o.x(r3, "initial capacity was already set to %s", r0);
        if (r6 >= 0) goto L10;
        r1 = false;
    L10:
        com.google.common.base.o.d(r1);
        this.b = r6;
        return this;
    L5:
        r3 = false;
        goto L6
    }

    @CanIgnoreReturnValue
    @GwtIncompatible
    MapMaker h(Equivalence<Object> r5) {
        Equivalence<Object> r0 = this.f;
        if (r0 != null) goto L5;
        boolean r2 = true;
    L6:
        com.google.common.base.o.z(r2, "key equivalence was already set to %s", r0);
        this.f = (Equivalence) com.google.common.base.o.p(r5);
        this.a = true;
        return this;
    L5:
        r2 = false;
        goto L6
    }

    public <K, V> ConcurrentMap<K, V> i() {
        if (this.a == true) goto L7;
        return new ConcurrentHashMap(c(), 0.75f, b());
    L7:
        return MapMakerInternalMap.create(this);
    }

    MapMaker j(MapMakerInternalMap.Strength r5) {
        MapMakerInternalMap.Strength r0 = this.d;
        if (r0 != null) goto L5;
        boolean r2 = true;
    L6:
        com.google.common.base.o.z(r2, "Key strength was already set to %s", r0);
        this.d = (MapMakerInternalMap.Strength) com.google.common.base.o.p(r5);
        if (r5 == MapMakerInternalMap.Strength.STRONG) goto L9;
        this.a = true;
    L9:
        return this;
    L5:
        r2 = false;
        goto L6
    }

    MapMaker k(MapMakerInternalMap.Strength r5) {
        MapMakerInternalMap.Strength r0 = this.e;
        if (r0 != null) goto L5;
        boolean r2 = true;
    L6:
        com.google.common.base.o.z(r2, "Value strength was already set to %s", r0);
        this.e = (MapMakerInternalMap.Strength) com.google.common.base.o.p(r5);
        if (r5 == MapMakerInternalMap.Strength.STRONG) goto L9;
        this.a = true;
    L9:
        return this;
    L5:
        r2 = false;
        goto L6
    }

    @CanIgnoreReturnValue
    @GwtIncompatible
    public MapMaker l() {
        return j(MapMakerInternalMap.Strength.WEAK);
    }

    public String toString() {
        com.google.common.base.j.b r0 = com.google.common.base.j.b(this);
        int r1 = this.b;
        if (r1 == (-1)) goto L5;
        r0.b("initialCapacity", r1);
    L5:
        int r2 = this.c;
        if (r2 == (-1)) goto L8;
        r0.b("concurrencyLevel", r2);
    L8:
        MapMakerInternalMap.Strength r3 = this.d;
        if (r3 == null) goto L11;
        r0.d("keyStrength", com.google.common.base.a.c(r3.toString()));
    L11:
        MapMakerInternalMap.Strength r4 = this.e;
        if (r4 == null) goto L15;
        r0.d("valueStrength", com.google.common.base.a.c(r4.toString()));
    L15:
        if (this.f == null) goto L18;
        r0.j("keyEquivalence");
    L18:
        return r0.toString();
    }
}
