package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.ForOverride;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Equivalence<T> {

    static final class Equals extends Equivalence<Object> implements Serializable {
        static final Equals INSTANCE = null;
        private static final long serialVersionUID = 1;

        static {
            INSTANCE = new Equals();
        }

        Equals() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Equivalence
        protected boolean doEquivalent(Object r1, Object r2) {
            return r1.equals(r2);
        }

        @Override // com.google.common.base.Equivalence
        protected int doHash(Object r1) {
            return r1.hashCode();
        }
    }

    private static final class EquivalentToPredicate<T> implements p<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence<T> equivalence;

        @CheckForNull
        private final T target;

        EquivalentToPredicate(Equivalence<T> r1, @CheckForNull T r2) {
            this.equivalence = (Equivalence) o.p(r1);
            this.target = r2;
        }

        @Override // com.google.common.base.p
        public boolean apply(@CheckForNull T r3) {
            return this.equivalence.equivalent(r3, this.target);
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof EquivalentToPredicate) == false) goto L14;
            EquivalentToPredicate r6 = (EquivalentToPredicate) r5;
            if (this.equivalence.equals(r6.equivalence) == true) goto L10;
        L12:
            return false;
        L10:
            if (l.a(this.target, r6.target) == false) goto L12;
            return true;
        L14:
            return false;
        }

        public int hashCode() {
            return l.b(new Object[]{this.equivalence, this.target});
        }

        public String toString() {
            String r0 = String.valueOf(this.equivalence);
            String r1 = String.valueOf(this.target);
            StringBuilder r3 = new StringBuilder((r0.length() + 15) + r1.length());
            r3.append(r0);
            r3.append(".equivalentTo(");
            r3.append(r1);
            r3.append(")");
            return r3.toString();
        }
    }

    static final class Identity extends Equivalence<Object> implements Serializable {
        static final Identity INSTANCE = null;
        private static final long serialVersionUID = 1;

        static {
            INSTANCE = new Identity();
        }

        Identity() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Equivalence
        protected boolean doEquivalent(Object r1, Object r2) {
            return false;
        }

        @Override // com.google.common.base.Equivalence
        protected int doHash(Object r1) {
            return System.identityHashCode(r1);
        }
    }

    public static final class Wrapper<T> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence<? super T> equivalence;

        @ParametricNullness
        private final T reference;

        private Wrapper(Equivalence<? super T> r1, @ParametricNullness T r2) {
            this.equivalence = (Equivalence) o.p(r1);
            this.reference = r2;
        }

        /* synthetic */ Wrapper(Equivalence r1, Object r2, a r3) {
            this(r1, r2);
        }

        public boolean equals(@CheckForNull Object r3) {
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

        @ParametricNullness
        public T get() {
            return this.reference;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public String toString() {
            String r0 = String.valueOf(this.equivalence);
            String r1 = String.valueOf(this.reference);
            StringBuilder r3 = new StringBuilder((r0.length() + 7) + r1.length());
            r3.append(r0);
            r3.append(".wrap(");
            r3.append(r1);
            r3.append(")");
            return r3.toString();
        }
    }

    static /* synthetic */ class a {
    }

    protected Equivalence() {
    }

    public static Equivalence<Object> equals() {
        return Equals.INSTANCE;
    }

    public static Equivalence<Object> identity() {
        return Identity.INSTANCE;
    }

    @ForOverride
    protected abstract boolean doEquivalent(T r1, T r2);

    @ForOverride
    protected abstract int doHash(T r1);

    public final boolean equivalent(@CheckForNull T r1, @CheckForNull T r2) {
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

    public final p<T> equivalentTo(@CheckForNull T r2) {
        return new EquivalentToPredicate(this, r2);
    }

    public final int hash(@CheckForNull T r1) {
        if (r1 != null) goto L6;
        return 0;
    L6:
        return doHash(r1);
    }

    public final <F> Equivalence<F> onResultOf(g<? super F, ? extends T> r2) {
        return new FunctionalEquivalence(r2, this);
    }

    @GwtCompatible
    public final <S extends T> Equivalence<Iterable<S>> pairwise() {
        return new PairwiseEquivalence(this);
    }

    public final <S extends T> Wrapper<S> wrap(@ParametricNullness S r3) {
        return new Wrapper(this, r3, null);
    }
}
