package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Predicates {

    private static class AndPredicate<T> implements p<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends p<? super T>> components;

        private AndPredicate(List<? extends p<? super T>> r1) {
            this.components = r1;
        }

        /* synthetic */ AndPredicate(List r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.base.p
        public boolean apply(@ParametricNullness T r4) {
            int r1 = 0;
        L4:
            if (r1 >= this.components.size()) goto L9;
            if (this.components.get(r1).apply(r4) == false) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return false;
        L9:
            return true;
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof AndPredicate) == true) goto L5;
            return false;
        L5:
            return this.components.equals(((AndPredicate) r2).components);
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.a("and", this.components);
        }
    }

    private static class CompositionPredicate<A, B> implements p<A>, Serializable {
        private static final long serialVersionUID = 0;
        final g<A, ? extends B> f;
        final p<B> p;

        private CompositionPredicate(p<B> r1, g<A, ? extends B> r2) {
            this.p = (p) o.p(r1);
            this.f = (g) o.p(r2);
        }

        /* synthetic */ CompositionPredicate(p r1, g r2, a r3) {
            this(r1, r2);
        }

        @Override // com.google.common.base.p
        public boolean apply(@ParametricNullness A r3) {
            return this.p.apply(this.f.apply(r3));
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof CompositionPredicate) == false) goto L10;
            CompositionPredicate r5 = (CompositionPredicate) r4;
            if (this.f.equals(r5.f) == true) goto L7;
            return false;
        L7:
            if (this.p.equals(r5.p) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return this.f.hashCode() ^ this.p.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.p);
            String r1 = String.valueOf(this.f);
            StringBuilder r3 = new StringBuilder((r0.length() + 2) + r1.length());
            r3.append(r0);
            r3.append("(");
            r3.append(r1);
            r3.append(")");
            return r3.toString();
        }
    }

    @GwtIncompatible
    private static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate {
        private static final long serialVersionUID = 0;

        ContainsPatternFromStringPredicate(String r1) {
            super(n.a(r1));
        }

        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public String toString() {
            String r0 = this.pattern.pattern();
            StringBuilder r2 = new StringBuilder(String.valueOf(r0).length() + 28);
            r2.append("Predicates.containsPattern(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    @GwtIncompatible
    private static class ContainsPatternPredicate implements p<CharSequence>, Serializable {
        private static final long serialVersionUID = 0;
        final e pattern;

        ContainsPatternPredicate(e r1) {
            this.pattern = (e) o.p(r1);
        }

        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
        public boolean apply2(CharSequence r2) {
            return this.pattern.matcher(r2).a();
        }

        @Override // com.google.common.base.p
        public /* bridge */ /* synthetic */ boolean apply(CharSequence r1) {
            return apply2(r1);
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof ContainsPatternPredicate) == false) goto L10;
            ContainsPatternPredicate r5 = (ContainsPatternPredicate) r4;
            if (l.a(this.pattern.pattern(), r5.pattern.pattern()) == true) goto L7;
            return false;
        L7:
            if (this.pattern.flags() != r5.pattern.flags()) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return l.b(new Object[]{this.pattern.pattern(), Integer.valueOf(this.pattern.flags())});
        }

        public String toString() {
            String r0 = j.b(this.pattern).d("pattern", this.pattern.pattern()).b("pattern.flags", this.pattern.flags()).toString();
            StringBuilder r2 = new StringBuilder(String.valueOf(r0).length() + 21);
            r2.append("Predicates.contains(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    private static class InPredicate<T> implements p<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Collection<?> target;

        private InPredicate(Collection<?> r1) {
            this.target = (Collection) o.p(r1);
        }

        /* synthetic */ InPredicate(Collection r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.base.p
        public boolean apply(@ParametricNullness T r2) {
            return this.target.contains(r2);
        L4:
            return false;
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof InPredicate) == true) goto L5;
            return false;
        L5:
            return this.target.equals(((InPredicate) r2).target);
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.target);
            StringBuilder r2 = new StringBuilder(r0.length() + 15);
            r2.append("Predicates.in(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    @GwtIncompatible
    private static class InstanceOfPredicate<T> implements p<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        private InstanceOfPredicate(Class<?> r1) {
            this.clazz = (Class) o.p(r1);
        }

        /* synthetic */ InstanceOfPredicate(Class r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.base.p
        public boolean apply(@ParametricNullness T r2) {
            return this.clazz.isInstance(r2);
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r3) {
            if ((r3 instanceof InstanceOfPredicate) == true) goto L5;
            return false;
        L5:
            if (this.clazz != ((InstanceOfPredicate) r3).clazz) goto L9;
            return true;
        L9:
            return false;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            String r0 = this.clazz.getName();
            StringBuilder r2 = new StringBuilder(r0.length() + 23);
            r2.append("Predicates.instanceOf(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    private static class IsEqualToPredicate implements p<Object>, Serializable {
        private static final long serialVersionUID = 0;
        private final Object target;

        private IsEqualToPredicate(Object r1) {
            this.target = r1;
        }

        /* synthetic */ IsEqualToPredicate(Object r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.base.p
        public boolean apply(@CheckForNull Object r2) {
            return this.target.equals(r2);
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof IsEqualToPredicate) == true) goto L5;
            return false;
        L5:
            return this.target.equals(((IsEqualToPredicate) r2).target);
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.target);
            StringBuilder r2 = new StringBuilder(r0.length() + 20);
            r2.append("Predicates.equalTo(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }

        <T> p<T> withNarrowedType() {
            return this;
        }
    }

    private static class NotPredicate<T> implements p<T>, Serializable {
        private static final long serialVersionUID = 0;
        final p<T> predicate;

        NotPredicate(p<T> r1) {
            this.predicate = (p) o.p(r1);
        }

        @Override // com.google.common.base.p
        public boolean apply(@ParametricNullness T r2) {
            return !this.predicate.apply(r2);
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof NotPredicate) == true) goto L5;
            return false;
        L5:
            return this.predicate.equals(((NotPredicate) r2).predicate);
        }

        public int hashCode() {
            return ~this.predicate.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.predicate);
            StringBuilder r2 = new StringBuilder(r0.length() + 16);
            r2.append("Predicates.not(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    static abstract enum ObjectPredicate extends Enum<ObjectPredicate> implements p<Object> {
        private static final /* synthetic */ ObjectPredicate[] $VALUES = null;
        public static final ObjectPredicate ALWAYS_FALSE = null;
        public static final ObjectPredicate ALWAYS_TRUE = null;
        public static final ObjectPredicate IS_NULL = null;
        public static final ObjectPredicate NOT_NULL = null;

        private static /* synthetic */ ObjectPredicate[] $values() {
            return new ObjectPredicate[]{ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL};
        }

        static {
            final String r1 = "ALWAYS_TRUE";
            final int r2 = 0;
            ALWAYS_TRUE = new AnonymousClass1(r1, r2);
            final String r3 = "ALWAYS_FALSE";
            final int r4 = 1;
            ALWAYS_FALSE = new AnonymousClass2(r3, r4);
            final String r5 = "IS_NULL";
            final int r6 = 2;
            IS_NULL = new AnonymousClass3(r5, r6);
            final String r7 = "NOT_NULL";
            final int r8 = 3;
            NOT_NULL = new AnonymousClass4(r7, r8);
            $VALUES = $values();
        }

        private ObjectPredicate(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ ObjectPredicate(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static ObjectPredicate valueOf(String r1) {
            return (ObjectPredicate) Enum.valueOf(ObjectPredicate.class, r1);
        }

        public static ObjectPredicate[] values() {
            return (ObjectPredicate[]) $VALUES.clone();
        }

        @Override // com.google.common.base.p
        @CanIgnoreReturnValue
        public abstract /* synthetic */ boolean apply(@ParametricNullness Object r1);

        <T> p<T> withNarrowedType() {
            return this;
        }
    }

    private static class OrPredicate<T> implements p<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends p<? super T>> components;

        private OrPredicate(List<? extends p<? super T>> r1) {
            this.components = r1;
        }

        /* synthetic */ OrPredicate(List r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.base.p
        public boolean apply(@ParametricNullness T r4) {
            int r1 = 0;
        L4:
            if (r1 >= this.components.size()) goto L10;
            if (this.components.get(r1).apply(r4) == true) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof OrPredicate) == true) goto L5;
            return false;
        L5:
            return this.components.equals(((OrPredicate) r2).components);
        }

        public int hashCode() {
            return this.components.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.a("or", this.components);
        }
    }

    @GwtIncompatible
    private static class SubtypeOfPredicate implements p<Class<?>>, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        private SubtypeOfPredicate(Class<?> r1) {
            this.clazz = (Class) o.p(r1);
        }

        /* synthetic */ SubtypeOfPredicate(Class r1, a r2) {
            this(r1);
        }

        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
        public boolean apply2(Class<?> r2) {
            return this.clazz.isAssignableFrom(r2);
        }

        @Override // com.google.common.base.p
        public /* bridge */ /* synthetic */ boolean apply(Class<?> r1) {
            return apply2(r1);
        }

        @Override // com.google.common.base.p
        public boolean equals(@CheckForNull Object r3) {
            if ((r3 instanceof SubtypeOfPredicate) == true) goto L5;
            return false;
        L5:
            if (this.clazz != ((SubtypeOfPredicate) r3).clazz) goto L9;
            return true;
        L9:
            return false;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            String r0 = this.clazz.getName();
            StringBuilder r2 = new StringBuilder(r0.length() + 22);
            r2.append("Predicates.subtypeOf(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    static /* synthetic */ class a {
    }

    static /* synthetic */ String a(String r0, Iterable r1) {
        return h(r0, r1);
    }

    @GwtCompatible
    public static <T> p<T> b() {
        return ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static <A, B> p<A> c(p<B> r2, g<A, ? extends B> r3) {
        return new CompositionPredicate(r2, r3, null);
    }

    public static <T> p<T> d(@ParametricNullness T r2) {
        if (r2 != null) goto L5;
        return f();
    L5:
        return new IsEqualToPredicate(r2, null).withNarrowedType();
    }

    public static <T> p<T> e(Collection<? extends T> r2) {
        return new InPredicate(r2, null);
    }

    @GwtCompatible
    public static <T> p<T> f() {
        return ObjectPredicate.IS_NULL.withNarrowedType();
    }

    public static <T> p<T> g(p<T> r1) {
        return new NotPredicate(r1);
    }

    private static String h(String r2, Iterable<?> r3) {
        StringBuilder r0 = new StringBuilder("Predicates.");
        r0.append(r2);
        r0.append('(');
        Iterator<?> r4 = r3.iterator();
        boolean r5 = true;
    L4:
        if (r4.hasNext() == false) goto L9;
        Object r1 = r4.next();
        if (r5 == true) goto L8;
        r0.append(',');
    L8:
        r0.append(r1);
        r5 = false;
        goto L4
    L9:
        r0.append(')');
        return r0.toString();
    }
}
