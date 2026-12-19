package com.google.common.hash;

import com.google.common.base.s;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
final class LongAddables {
    private static final s<j> a = null;

    private static final class PureJavaLongAddable extends AtomicLong implements j {
        private PureJavaLongAddable() {
        }

        /* synthetic */ PureJavaLongAddable(a r1) {
            this();
        }

        @Override // com.google.common.hash.j
        public void add(long r1) {
            getAndAdd(r1);
        }

        @Override // com.google.common.hash.j
        public void increment() {
            getAndIncrement();
        }

        @Override // com.google.common.hash.j
        public long sum() {
            return get();
        }
    }

    class a implements s<j> {
        a() {
        }

        public j a() {
            return new LongAdder();
        }

        @Override // com.google.common.base.s
        public /* bridge */ /* synthetic */ j get() {
            return a();
        }
    }

    class b implements s<j> {
        b() {
        }

        public j a() {
            return new PureJavaLongAddable(null);
        }

        @Override // com.google.common.base.s
        public /* bridge */ /* synthetic */ j get() {
            return a();
        }
    }

    static {
        new LongAdder();     // Catch: Throwable -> L4
        s<j> r0 = new a();     // Catch: Throwable -> L4
    L5:
        a = r0;
        return;
    L4:
        r0 = new b();
        goto L5
    }

    public static j a() {
        return a.get();
    }
}
