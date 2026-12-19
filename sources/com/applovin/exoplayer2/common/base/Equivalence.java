package com.applovin.exoplayer2.common.base;

import com.google.errorprone.annotations.ForOverride;
import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class Equivalence<T> {

    public static final class Wrapper<T> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence<? super T> equivalence;

        @NullableDecl
        private final T reference;

        private Wrapper(Equivalence<? super T> r1, @NullableDecl T r2) {
            this.equivalence = (Equivalence) Preconditions.checkNotNull(r1);
            this.reference = r2;
        }

        /* synthetic */ Wrapper(Equivalence r1, Object r2, a r3) {
            this(r1, r2);
        }

        public boolean equals(@NullableDecl Object r3) {
            if (r3 != this) goto L6;
            return true;
        L6:
            if ((r3 instanceof Wrapper) == false) goto L11;
            Wrapper r4 = (Wrapper) r3;
            if (this.equivalence.equals(r4.equivalence) == true) goto L10;
            return false;
        L10:
            return this.equivalence.equivalent(this.reference, r4.reference);
        L11:
            return false;
        }

        @NullableDecl
        public T get() {
            return this.reference;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public String toString() {
            return this.equivalence + ".wrap(" + this.reference + ")";
        }
    }

    static /* synthetic */ class a {
    }

    static final class b extends Equivalence implements Serializable {
        static final b a = null;

        static {
            a = new b();
        }

        b() {
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected boolean doEquivalent(Object r1, Object r2) {
            return r1.equals(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected int doHash(Object r1) {
            return r1.hashCode();
        }
    }

    private static final class c implements Predicate, Serializable {
        private final Equivalence a;
        private final Object b;

        c(Equivalence r1, Object r2) {
            this.a = (Equivalence) Preconditions.checkNotNull(r1);
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object r3) {
            return this.a.equivalent(r3, this.b);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == false) goto L14;
            c r6 = (c) r5;
            if (this.a.equals(r6.a) == true) goto L10;
        L12:
            return false;
        L10:
            if (Objects.equal(this.b, r6.b) == false) goto L12;
            return true;
        L14:
            return false;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{this.a, this.b});
        }

        public String toString() {
            return this.a + ".equivalentTo(" + this.b + ")";
        }
    }

    static final class d extends Equivalence implements Serializable {
        static final d a = null;

        static {
            a = new d();
        }

        d() {
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected boolean doEquivalent(Object r1, Object r2) {
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected int doHash(Object r1) {
            return System.identityHashCode(r1);
        }
    }

    protected Equivalence() {
    }

    public static Equivalence<Object> equals() {
        return b.a;
    }

    public static Equivalence<Object> identity() {
        return d.a;
    }

    @ForOverride
    protected abstract boolean doEquivalent(T r1, T r2);

    @ForOverride
    protected abstract int doHash(T r1);

    public final boolean equivalent(@NullableDecl T r1, @NullableDecl T r2) {
        if (r1 != r2) goto L5;
        return true;
    L5:
        if (r1 == null) goto L10;
        if (r2 != null) goto L9;
        return false;
    L9:
        return doEquivalent(r1, r2);
    L10:
        return false;
    }

    public final Predicate<T> equivalentTo(@NullableDecl T r2) {
        return new c(this, r2);
    }

    public final int hash(@NullableDecl T r1) {
        if (r1 != null) goto L6;
        return 0;
    L6:
        return doHash(r1);
    }

    public final <S extends T> Wrapper<S> wrap(@NullableDecl S r3) {
        return new Wrapper(this, r3, null);
    }
}
