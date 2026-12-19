package com.applovin.exoplayer2.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    class a implements Iterable {
        final /* synthetic */ Iterable a;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Optional$a$a, reason: collision with other inner class name */
        class C0111a extends b {
            private final Iterator c;
            final /* synthetic */ a d;

            C0111a(a r1) {
                this.d = r1;
                this.c = (Iterator) Preconditions.checkNotNull(r1.a.iterator());
            }

            @Override // com.applovin.exoplayer2.common.base.b
            protected Object a() {
            L3:
                if (this.c.hasNext() == false) goto L9;
                Optional r0 = (Optional) this.c.next();
                if (r0.isPresent() == false) goto L3;
                return r0.get();
            L9:
                return b();
            }
        }

        a(Iterable r1) {
            this.a = r1;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new C0111a(this);
        }
    }

    Optional() {
    }

    public static <T> Optional<T> absent() {
        return com.applovin.exoplayer2.common.base.a.a();
    }

    public static <T> Optional<T> fromNullable(@NullableDecl T r1) {
        if (r1 != null) goto L5;
        return absent();
    L5:
        return new d(r1);
    }

    public static <T> Optional<T> of(T r1) {
        return new d(Preconditions.checkNotNull(r1));
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> r1) {
        Preconditions.checkNotNull(r1);
        return new a(r1);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(@NullableDecl Object r1);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> r1);

    public abstract T or(Supplier<? extends T> r1);

    public abstract T or(T r1);

    @NullableDecl
    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(Function<? super T, V> r1);
}
