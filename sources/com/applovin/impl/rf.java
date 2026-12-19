package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class rf {

    class a extends d {
        final /* synthetic */ Comparator a;

        a(Comparator r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.rf.d
        Map b() {
            return new TreeMap(this.a);
        }
    }

    private static final class b implements Supplier, Serializable {
        private final int a;

        b(int r2) {
            this.a = n3.a(r2, "expectedValuesPerKey");
        }

        @Override // com.applovin.exoplayer2.common.base.Supplier
        public /* bridge */ /* synthetic */ Object get() {
            return get();
        }

        @Override // com.applovin.exoplayer2.common.base.Supplier
        public List get() {
            return new ArrayList(this.a);
        }
    }

    public static abstract class c extends rf {
        c() {
            super(null);
        }

        public abstract ac b();
    }

    public static abstract class d {

        class a extends c {
            final /* synthetic */ int a;
            final /* synthetic */ d b;

            a(d r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.applovin.impl.rf.c
            public ac b() {
                return sf.a(this.b.b(), new b(this.a));
            }
        }

        d() {
        }

        public c a() {
            return a(2);
        }

        public c a(int r2) {
            n3.a(r2, "expectedValuesPerKey");
            return new a(this, r2);
        }

        abstract Map b();
    }

    private rf() {
    }

    /* synthetic */ rf(qf r1) {
        this();
    }

    public static d a() {
        return a(tg.a());
    }

    public static d a(Comparator r1) {
        Preconditions.checkNotNull(r1);
        return new a(r1);
    }
}
