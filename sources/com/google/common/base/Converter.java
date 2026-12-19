package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.ForOverride;
import com.google.errorprone.annotations.InlineMe;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Converter<A, B> implements g<A, B> {
    private final boolean handleNullAutomatically;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient Converter<B, A> reverse;

    private static final class ConverterComposition<A, B, C> extends Converter<A, C> implements Serializable {
        private static final long serialVersionUID = 0;
        final Converter<A, B> first;
        final Converter<B, C> second;

        ConverterComposition(Converter<A, B> r1, Converter<B, C> r2) {
            this.first = r1;
            this.second = r2;
        }

        @Override // com.google.common.base.Converter
        @CheckForNull
        A correctedDoBackward(@CheckForNull C r3) {
            return (A) this.first.correctedDoBackward(this.second.correctedDoBackward(r3));
        }

        @Override // com.google.common.base.Converter
        @CheckForNull
        C correctedDoForward(@CheckForNull A r3) {
            return (C) this.second.correctedDoForward(this.first.correctedDoForward(r3));
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(C r1) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected C doForward(A r1) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.g
        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof ConverterComposition) == false) goto L10;
            ConverterComposition r5 = (ConverterComposition) r4;
            if (this.first.equals(r5.first) == true) goto L7;
            return false;
        L7:
            if (this.second.equals(r5.second) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return (this.first.hashCode() * 31) + this.second.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.first);
            String r1 = String.valueOf(this.second);
            StringBuilder r3 = new StringBuilder((r0.length() + 10) + r1.length());
            r3.append(r0);
            r3.append(".andThen(");
            r3.append(r1);
            r3.append(")");
            return r3.toString();
        }
    }

    private static final class FunctionBasedConverter<A, B> extends Converter<A, B> implements Serializable {
        private final g<? super B, ? extends A> backwardFunction;
        private final g<? super A, ? extends B> forwardFunction;

        private FunctionBasedConverter(g<? super A, ? extends B> r1, g<? super B, ? extends A> r2) {
            this.forwardFunction = (g) o.p(r1);
            this.backwardFunction = (g) o.p(r2);
        }

        /* synthetic */ FunctionBasedConverter(g r1, g r2, a r3) {
            this(r1, r2);
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(B r2) {
            return this.backwardFunction.apply(r2);
        }

        @Override // com.google.common.base.Converter
        protected B doForward(A r2) {
            return this.forwardFunction.apply(r2);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.g
        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof FunctionBasedConverter) == false) goto L10;
            FunctionBasedConverter r5 = (FunctionBasedConverter) r4;
            if (this.forwardFunction.equals(r5.forwardFunction) == true) goto L7;
            return false;
        L7:
            if (this.backwardFunction.equals(r5.backwardFunction) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return (this.forwardFunction.hashCode() * 31) + this.backwardFunction.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.forwardFunction);
            String r1 = String.valueOf(this.backwardFunction);
            StringBuilder r3 = new StringBuilder((r0.length() + 18) + r1.length());
            r3.append("Converter.from(");
            r3.append(r0);
            r3.append(", ");
            r3.append(r1);
            r3.append(")");
            return r3.toString();
        }
    }

    private static final class IdentityConverter<T> extends Converter<T, T> implements Serializable {
        static final IdentityConverter<?> INSTANCE = null;
        private static final long serialVersionUID = 0;

        static {
            INSTANCE = new IdentityConverter();
        }

        private IdentityConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Converter
        <S> Converter<T, S> doAndThen(Converter<T, S> r2) {
            return (Converter) o.q(r2, "otherConverter");
        }

        @Override // com.google.common.base.Converter
        protected T doBackward(T r1) {
            return r1;
        }

        @Override // com.google.common.base.Converter
        protected T doForward(T r1) {
            return r1;
        }

        @Override // com.google.common.base.Converter
        public IdentityConverter<T> reverse() {
            return this;
        }

        @Override // com.google.common.base.Converter
        public /* bridge */ /* synthetic */ Converter reverse() {
            return reverse();
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    private static final class ReverseConverter<A, B> extends Converter<B, A> implements Serializable {
        private static final long serialVersionUID = 0;
        final Converter<A, B> original;

        ReverseConverter(Converter<A, B> r1) {
            this.original = r1;
        }

        @Override // com.google.common.base.Converter
        @CheckForNull
        B correctedDoBackward(@CheckForNull A r2) {
            return this.original.correctedDoForward(r2);
        }

        @Override // com.google.common.base.Converter
        @CheckForNull
        A correctedDoForward(@CheckForNull B r2) {
            return this.original.correctedDoBackward(r2);
        }

        @Override // com.google.common.base.Converter
        protected B doBackward(A r1) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected A doForward(B r1) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.g
        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof ReverseConverter) == true) goto L5;
            return false;
        L5:
            return this.original.equals(((ReverseConverter) r2).original);
        }

        public int hashCode() {
            return ~this.original.hashCode();
        }

        @Override // com.google.common.base.Converter
        public Converter<A, B> reverse() {
            return this.original;
        }

        public String toString() {
            String r0 = String.valueOf(this.original);
            StringBuilder r2 = new StringBuilder(r0.length() + 10);
            r2.append(r0);
            r2.append(".reverse()");
            return r2.toString();
        }
    }

    class a implements Iterable<B> {
        final /* synthetic */ Iterable a;
        final /* synthetic */ Converter b;

        /* JADX INFO: renamed from: com.google.common.base.Converter$a$a, reason: collision with other inner class name */
        class C0360a implements Iterator<B> {
            private final Iterator<? extends A> a;
            final /* synthetic */ a b;

            C0360a(a r1) {
                this.b = r1;
                this.a = r1.a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            @CheckForNull
            public B next() {
                return (B) this.b.b.convert(this.a.next());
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
        public Iterator<B> iterator() {
            return new C0360a(this);
        }
    }

    protected Converter() {
        this(true);
    }

    Converter(boolean r1) {
        this.handleNullAutomatically = r1;
    }

    public static <A, B> Converter<A, B> from(g<? super A, ? extends B> r2, g<? super B, ? extends A> r3) {
        return new FunctionBasedConverter(r2, r3, null);
    }

    public static <T> Converter<T, T> identity() {
        return IdentityConverter.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckForNull
    private A unsafeDoBackward(@CheckForNull B r1) {
        return (A) doBackward(k.a(r1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckForNull
    private B unsafeDoForward(@CheckForNull A r1) {
        return (B) doForward(k.a(r1));
    }

    public final <C> Converter<A, C> andThen(Converter<B, C> r1) {
        return doAndThen(r1);
    }

    @Override // com.google.common.base.g
    @CheckForNull
    @Deprecated
    @CanIgnoreReturnValue
    @InlineMe
    public final B apply(@CheckForNull A r1) {
        return convert(r1);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public final B convert(@CheckForNull A r1) {
        return correctedDoForward(r1);
    }

    @CanIgnoreReturnValue
    public Iterable<B> convertAll(Iterable<? extends A> r2) {
        o.q(r2, "fromIterable");
        return new a(this, r2);
    }

    @CheckForNull
    A correctedDoBackward(@CheckForNull B r2) {
        if (this.handleNullAutomatically == false) goto L9;
        if (r2 != null) goto L7;
        return null;
    L7:
        return (A) o.p(doBackward(r2));
    L9:
        return unsafeDoBackward(r2);
    }

    @CheckForNull
    B correctedDoForward(@CheckForNull A r2) {
        if (this.handleNullAutomatically == false) goto L9;
        if (r2 != null) goto L7;
        return null;
    L7:
        return (B) o.p(doForward(r2));
    L9:
        return unsafeDoForward(r2);
    }

    <C> Converter<A, C> doAndThen(Converter<B, C> r2) {
        return new ConverterComposition(this, (Converter) o.p(r2));
    }

    @ForOverride
    protected abstract A doBackward(B r1);

    @ForOverride
    protected abstract B doForward(A r1);

    @Override // com.google.common.base.g
    public boolean equals(@CheckForNull Object r1) {
        return super.equals(r1);
    }

    @CheckReturnValue
    public Converter<B, A> reverse() {
        Converter<B, A> r0 = this.reverse;
        if (r0 != null) goto L6;
        ReverseConverter r1 = new ReverseConverter(this);
        this.reverse = r1;
        return r1;
    L6:
        return r0;
    }
}
