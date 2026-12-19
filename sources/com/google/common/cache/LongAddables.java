package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.s;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class LongAddables {
    private static final s<g> a = null;

    private static final class PureJavaLongAddable extends AtomicLong implements g {
        private PureJavaLongAddable() {
        }

        /* synthetic */ PureJavaLongAddable(a r1) {
            this();
        }

        @Override // com.google.common.cache.g
        public void add(long r1) {
            getAndAdd(r1);
        }

        @Override // com.google.common.cache.g
        public void increment() {
            getAndIncrement();
        }

        @Override // com.google.common.cache.g
        public long sum() {
            return get();
        }
    }

    class a implements s<g> {
        a() {
        }

        public g a() {
            return new LongAdder();
        }

        @Override // com.google.common.base.s
        public /* bridge */ /* synthetic */ g get() {
            return a();
        }
    }

    class b implements s<g> {
        b() {
        }

        public g a() {
            return new PureJavaLongAddable(null);
        }

        @Override // com.google.common.base.s
        public /* bridge */ /* synthetic */ g get() {
            return a();
        }
    }

    static {
        new LongAdder();     // Catch: Throwable -> L4
        s<g> r0 = new a();     // Catch: Throwable -> L4
    L5:
        a = r0;
        return;
    L4:
        r0 = new b();
        goto L5
    }

    public static g a() {
        return a.get();
    }
}
