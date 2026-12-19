package com.applovin.exoplayer2.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ForOverride;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class Converter<A, B> implements Function<A, B> {
    private final boolean handleNullAutomatically;

    @LazyInit
    @MonotonicNonNullDecl
    private transient Converter<B, A> reverse;

    class a implements Iterable {
        final /* synthetic */ Iterable a;
        final /* synthetic */ Converter b;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Converter$a$a, reason: collision with other inner class name */
        class C0110a implements Iterator {
            private final Iterator a;
            final /* synthetic */ a b;

            C0110a(a r1) {
                this.b = r1;
                this.a = r1.a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Iterator
            public Object next() {
                return this.b.b.convert(this.a.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
            }
        }

        a(Converter r1, Iterable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new C0110a(this);
        }
    }

    private static final class b extends Converter implements Serializable {
        final Converter a;
        final Converter b;

        b(Converter r1, Converter r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.base.Converter
        Object correctedDoBackward(Object r3) {
            return this.a.correctedDoBackward(this.b.correctedDoBackward(r3));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.base.Converter
        Object correctedDoForward(Object r3) {
            return this.b.correctedDoForward(this.a.correctedDoForward(r3));
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doBackward(Object r1) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doForward(Object r1) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof b) == false) goto L10;
            b r5 = (b) r4;
            if (this.a.equals(r5.a) == true) goto L7;
            return false;
        L7:
            if (this.b.equals(r5.b) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return this.a + ".andThen(" + this.b + ")";
        }
    }

    private static final class c extends Converter implements Serializable {
        private final Function a;
        private final Function b;

        private c(Function r1, Function r2) {
            this.a = (Function) Preconditions.checkNotNull(r1);
            this.b = (Function) Preconditions.checkNotNull(r2);
        }

        /* synthetic */ c(Function r1, Function r2, a r3) {
            this(r1, r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doBackward(Object r2) {
            return this.b.apply(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doForward(Object r2) {
            return this.a.apply(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof c) == false) goto L10;
            c r5 = (c) r4;
            if (this.a.equals(r5.a) == true) goto L7;
            return false;
        L7:
            if (this.b.equals(r5.b) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.a + ", " + this.b + ")";
        }
    }

    private static final class d extends Converter implements Serializable {
        static final d a = null;

        static {
            a = new d();
        }

        private d() {
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        Converter doAndThen(Converter r2) {
            return (Converter) Preconditions.checkNotNull(r2, "otherConverter");
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doBackward(Object r1) {
            return r1;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doForward(Object r1) {
            return r1;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        public d reverse() {
            return this;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        public /* bridge */ /* synthetic */ Converter reverse() {
            return reverse();
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    private static final class e extends Converter implements Serializable {
        final Converter a;

        e(Converter r1) {
            this.a = r1;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        Object correctedDoBackward(Object r2) {
            return this.a.correctedDoForward(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        Object correctedDoForward(Object r2) {
            return this.a.correctedDoBackward(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doBackward(Object r1) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doForward(Object r1) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(Object r2) {
            if ((r2 instanceof e) == true) goto L5;
            return false;
        L5:
            return this.a.equals(((e) r2).a);
        }

        public int hashCode() {
            return ~this.a.hashCode();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        public Converter reverse() {
            return this.a;
        }

        public String toString() {
            return this.a + ".reverse()";
        }
    }

    protected Converter() {
        this(true);
    }

    Converter(boolean r1) {
        this.handleNullAutomatically = r1;
    }

    public static <A, B> Converter<A, B> from(Function<? super A, ? extends B> r2, Function<? super B, ? extends A> r3) {
        return new c(r2, r3, null);
    }

    public static <T> Converter<T, T> identity() {
        return d.a;
    }

    public final <C> Converter<A, C> andThen(Converter<B, C> r1) {
        return doAndThen(r1);
    }

    @Override // com.applovin.exoplayer2.common.base.Function
    @CanIgnoreReturnValue
    @NullableDecl
    @Deprecated
    public final B apply(@NullableDecl A r1) {
        return convert(r1);
    }

    @CanIgnoreReturnValue
    @NullableDecl
    public final B convert(@NullableDecl A r1) {
        return correctedDoForward(r1);
    }

    @CanIgnoreReturnValue
    public Iterable<B> convertAll(Iterable<? extends A> r2) {
        Preconditions.checkNotNull(r2, "fromIterable");
        return new a(this, r2);
    }

    @NullableDecl
    A correctedDoBackward(@NullableDecl B r2) {
        if (this.handleNullAutomatically == false) goto L9;
        if (r2 != null) goto L7;
        return null;
    L7:
        return (A) Preconditions.checkNotNull(doBackward(r2));
    L9:
        return doBackward(r2);
    }

    @NullableDecl
    B correctedDoForward(@NullableDecl A r2) {
        if (this.handleNullAutomatically == false) goto L9;
        if (r2 != null) goto L7;
        return null;
    L7:
        return (B) Preconditions.checkNotNull(doForward(r2));
    L9:
        return doForward(r2);
    }

    <C> Converter<A, C> doAndThen(Converter<B, C> r2) {
        return new b(this, (Converter) Preconditions.checkNotNull(r2));
    }

    @ForOverride
    protected abstract A doBackward(B r1);

    @ForOverride
    protected abstract B doForward(A r1);

    @Override // com.applovin.exoplayer2.common.base.Function
    public boolean equals(@NullableDecl Object r1) {
        return super.equals(r1);
    }

    @CanIgnoreReturnValue
    public Converter<B, A> reverse() {
        Converter<B, A> r0 = this.reverse;
        if (r0 != null) goto L6;
        e r1 = new e(this);
        this.reverse = r1;
        return r1;
    L6:
        return r0;
    }
}
