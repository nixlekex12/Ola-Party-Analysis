package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.i;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.google.common.collect.b0;
import com.google.common.collect.h1;
import com.google.common.collect.r;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
public abstract class TypeToken<T> extends com.google.common.reflect.c<T> implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;

    @CheckForNull
    private transient com.google.common.reflect.e covariantTypeResolver;

    @CheckForNull
    private transient com.google.common.reflect.e invariantTypeResolver;
    private final Type runtimeType;

    private final class ClassSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;

        @CheckForNull
        private transient ImmutableSet<TypeToken<? super T>> classes;
        final /* synthetic */ TypeToken this$0;

        private ClassSet(TypeToken r1) {
            this.this$0 = r1;
            super(r1);
        }

        /* synthetic */ ClassSet(TypeToken r1, a r2) {
            this(r1);
        }

        private Object readResolve() {
            return this.this$0.getTypes().classes();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> r0 = this.classes;
            if (r0 != null) goto L6;
            ImmutableSet<TypeToken<? super T>> r1 = r.d(f.a.a().d(this.this$0)).c(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).f();
            this.classes = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf(f.b.a().c(TypeToken.access$300(this.this$0)));
        }
    }

    private final class InterfaceSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        private final transient TypeToken<T>.TypeSet allTypes;

        @CheckForNull
        private transient ImmutableSet<TypeToken<? super T>> interfaces;
        final /* synthetic */ TypeToken this$0;

        InterfaceSet(TypeToken r1, TypeToken<T>.TypeSet r2) {
            this.this$0 = r1;
            super(r1);
            this.allTypes = r2;
        }

        private Object readResolve() {
            return this.this$0.getTypes().interfaces();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> r0 = this.interfaces;
            if (r0 != null) goto L6;
            ImmutableSet<TypeToken<? super T>> r1 = r.d(this.allTypes).c(TypeFilter.INTERFACE_ONLY).f();
            this.interfaces = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            return r.d(f.b.c(TypeToken.access$300(this.this$0))).c(new com.google.common.reflect.f()).f();
        }
    }

    private static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        SimpleTypeToken(Type r2) {
            super(r2, null);
        }
    }

    private static abstract enum TypeFilter extends Enum<TypeFilter> implements p<TypeToken<?>> {
        private static final /* synthetic */ TypeFilter[] $VALUES = null;
        public static final TypeFilter IGNORE_TYPE_VARIABLE_OR_WILDCARD = null;
        public static final TypeFilter INTERFACE_ONLY = null;

        private static /* synthetic */ TypeFilter[] $values() {
            return new TypeFilter[]{IGNORE_TYPE_VARIABLE_OR_WILDCARD, INTERFACE_ONLY};
        }

        static {
            final String r1 = "IGNORE_TYPE_VARIABLE_OR_WILDCARD";
            final int r2 = 0;
            IGNORE_TYPE_VARIABLE_OR_WILDCARD = new AnonymousClass1(r1, r2);
            final String r3 = "INTERFACE_ONLY";
            final int r4 = 1;
            INTERFACE_ONLY = new AnonymousClass2(r3, r4);
            $VALUES = $values();
        }

        private TypeFilter(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ TypeFilter(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static TypeFilter valueOf(String r1) {
            return (TypeFilter) Enum.valueOf(TypeFilter.class, r1);
        }

        public static TypeFilter[] values() {
            return (TypeFilter[]) $VALUES.clone();
        }

        @Override // com.google.common.base.p
        @CanIgnoreReturnValue
        public abstract /* synthetic */ boolean apply(@com.google.common.base.ParametricNullness T r1);
    }

    public class TypeSet extends b0<TypeToken<? super T>> implements Serializable {
        private static final long serialVersionUID = 0;
        final /* synthetic */ TypeToken this$0;

        @CheckForNull
        private transient ImmutableSet<TypeToken<? super T>> types;

        TypeSet(TypeToken r1) {
            this.this$0 = r1;
        }

        public TypeToken<T>.TypeSet classes() {
            return new ClassSet(this.this$0, null);
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> r0 = this.types;
            if (r0 != null) goto L6;
            ImmutableSet<TypeToken<? super T>> r1 = r.d(f.a.d(this.this$0)).c(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).f();
            this.types = r1;
            return r1;
        L6:
            return r0;
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new InterfaceSet(this.this$0, this);
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf(f.b.c(TypeToken.access$300(this.this$0)));
        }
    }

    class a extends com.google.common.reflect.a.b<T> {
        final /* synthetic */ TypeToken d;

        a(TypeToken r1, Method r2) {
            this.d = r1;
            super(r2);
        }

        @Override // com.google.common.reflect.a
        public TypeToken<T> a() {
            return this.d;
        }

        @Override // com.google.common.reflect.a
        public String toString() {
            String r0 = String.valueOf(a());
            String r1 = super.toString();
            StringBuilder r3 = new StringBuilder((r0.length() + 1) + String.valueOf(r1).length());
            r3.append(r0);
            r3.append(".");
            r3.append(r1);
            return r3.toString();
        }
    }

    class b extends com.google.common.reflect.a.C0377a<T> {
        final /* synthetic */ TypeToken d;

        b(TypeToken r1, Constructor r2) {
            this.d = r1;
            super(r2);
        }

        @Override // com.google.common.reflect.a
        public TypeToken<T> a() {
            return this.d;
        }

        @Override // com.google.common.reflect.a.C0377a
        Type[] b() {
            return TypeToken.access$100(this.d).l(super.b());
        }

        @Override // com.google.common.reflect.a
        public String toString() {
            String r0 = String.valueOf(a());
            String r1 = i.g(", ").e(b());
            StringBuilder r3 = new StringBuilder((r0.length() + 2) + String.valueOf(r1).length());
            r3.append(r0);
            r3.append("(");
            r3.append(r1);
            r3.append(")");
            return r3.toString();
        }
    }

    class c extends g {
        final /* synthetic */ TypeToken b;

        c(TypeToken r1) {
            this.b = r1;
        }

        @Override // com.google.common.reflect.g
        void c(GenericArrayType r3) {
            a(new Type[]{r3.getGenericComponentType()});
        }

        @Override // com.google.common.reflect.g
        void d(ParameterizedType r3) {
            a(r3.getActualTypeArguments());
            a(new Type[]{r3.getOwnerType()});
        }

        @Override // com.google.common.reflect.g
        void e(TypeVariable<?> r4) {
            String r0 = String.valueOf(TypeToken.access$500(this.b));
            StringBuilder r2 = new StringBuilder(r0.length() + 58);
            r2.append(r0);
            r2.append("contains a type variable and is not safe for the operation");
            throw new IllegalArgumentException(r2.toString());
        }

        @Override // com.google.common.reflect.g
        void f(WildcardType r2) {
            a(r2.getLowerBounds());
            a(r2.getUpperBounds());
        }
    }

    class d extends g {
        final /* synthetic */ ImmutableSet.a b;

        d(TypeToken r1, ImmutableSet.a r2) {
            this.b = r2;
        }

        @Override // com.google.common.reflect.g
        void b(Class<?> r2) {
            this.b.i(r2);
        }

        @Override // com.google.common.reflect.g
        void c(GenericArrayType r2) {
            this.b.i(Types.h(TypeToken.of(r2.getGenericComponentType()).getRawType()));
        }

        @Override // com.google.common.reflect.g
        void d(ParameterizedType r2) {
            this.b.i((Class) r2.getRawType());
        }

        @Override // com.google.common.reflect.g
        void e(TypeVariable<?> r1) {
            a(r1.getBounds());
        }

        @Override // com.google.common.reflect.g
        void f(WildcardType r1) {
            a(r1.getUpperBounds());
        }
    }

    private static class e {
        private final Type[] a;
        private final boolean b;

        e(Type[] r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        boolean a(Type r6) {
            Type[] r0 = this.a;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            boolean r3 = TypeToken.of(r0[r2]).isSubtypeOf(r6);
            boolean r4 = this.b;
            if (r3 == r4) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r4;
        L9:
            return !this.b;
        }

        boolean b(Type r6) {
            TypeToken<?> r7 = TypeToken.of(r6);
            Type[] r0 = this.a;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            boolean r3 = r7.isSubtypeOf(r0[r2]);
            boolean r4 = this.b;
            if (r3 == r4) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r4;
        L9:
            return !this.b;
        }
    }

    private static abstract class f<K> {
        static final f<TypeToken<?>> a = null;
        static final f<Class<?>> b = null;

        class a extends f<TypeToken<?>> {
            a() {
                super(null);
            }

            @Override // com.google.common.reflect.TypeToken.f
            /* bridge */ /* synthetic */ Iterable<? extends TypeToken<?>> e(TypeToken<?> r1) {
                return i(r1);
            }

            @Override // com.google.common.reflect.TypeToken.f
            /* bridge */ /* synthetic */ Class f(TypeToken<?> r1) {
                return j(r1);
            }

            @Override // com.google.common.reflect.TypeToken.f
            @CheckForNull
            /* bridge */ /* synthetic */ TypeToken<?> g(TypeToken<?> r1) {
                return k(r1);
            }

            Iterable<? extends TypeToken<?>> i(TypeToken<?> r1) {
                return r1.getGenericInterfaces();
            }

            Class<?> j(TypeToken<?> r1) {
                return r1.getRawType();
            }

            @CheckForNull
            TypeToken<?> k(TypeToken<?> r1) {
                return r1.getGenericSuperclass();
            }
        }

        class b extends f<Class<?>> {
            b() {
                super(null);
            }

            @Override // com.google.common.reflect.TypeToken.f
            /* bridge */ /* synthetic */ Iterable<? extends Class<?>> e(Class<?> r1) {
                return i(r1);
            }

            @Override // com.google.common.reflect.TypeToken.f
            /* bridge */ /* synthetic */ Class f(Class<?> r1) {
                return j(r1);
            }

            @Override // com.google.common.reflect.TypeToken.f
            @CheckForNull
            /* bridge */ /* synthetic */ Class<?> g(Class<?> r1) {
                return k(r1);
            }

            Iterable<? extends Class<?>> i(Class<?> r1) {
                return Arrays.asList(r1.getInterfaces());
            }

            Class<?> j(Class<?> r1) {
                return r1;
            }

            @CheckForNull
            Class<?> k(Class<?> r1) {
                return r1.getSuperclass();
            }
        }

        class c extends e<K> {
            c(f r1, f r2) {
                super(r2);
            }

            @Override // com.google.common.reflect.TypeToken.f
            ImmutableList<K> c(Iterable<? extends K> r4) {
                ImmutableList.a r0 = ImmutableList.builder();
                Iterator<? extends K> r5 = r4.iterator();
            L4:
                if (r5.hasNext() == false) goto L9;
                K r1 = r5.next();
                if (f(r1).isInterface() == true) goto L4;
                r0.i(r1);
                goto L4
            L9:
                return super.c(r0.k());
            }

            @Override // com.google.common.reflect.TypeToken.f
            Iterable<? extends K> e(K r1) {
                return ImmutableSet.of();
            }
        }

        class d extends Ordering<K> {
            final /* synthetic */ Comparator a;
            final /* synthetic */ Map b;

            d(Comparator r1, Map r2) {
                this.a = r1;
                this.b = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Ordering, java.util.Comparator
            public int compare(K r3, K r4) {
                Comparator r0 = this.a;
                Object r5 = this.b.get(r3);
                Objects.requireNonNull(r5);
                Object r6 = this.b.get(r4);
                Objects.requireNonNull(r6);
                return r0.compare(r5, r6);
            }
        }

        private static class e<K> extends f<K> {
            private final f<K> c;

            e(f<K> r2) {
                super(null);
                this.c = r2;
            }

            @Override // com.google.common.reflect.TypeToken.f
            Class<?> f(K r2) {
                return this.c.f(r2);
            }

            @Override // com.google.common.reflect.TypeToken.f
            @CheckForNull
            K g(K r2) {
                return this.c.g(r2);
            }
        }

        static {
            a = new a();
            b = new b();
        }

        private f() {
        }

        /* synthetic */ f(a r1) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CanIgnoreReturnValue
        private int b(K r4, Map<? super K, Integer> r5) {
            Integer r0 = r5.get(r4);
            if (r0 != null) goto L5;
            boolean r1 = f(r4).isInterface();
            Iterator<? extends K> r2 = e(r4).iterator();
            int r3 = r1;
        L8:
            if (r2.hasNext() == false) goto L10;
            r3 = Math.max(r3, b(r2.next(), r5));
            goto L8
        L10:
            K r6 = g(r4);
            int r7 = r3;
            if (r6 == null) goto L13;
            r7 = Math.max(r3, b(r6, r5));
        L13:
            int r8 = r7 + 1;
            r5.put(r4, Integer.valueOf(r8));
            return r8;
        L5:
            return r0.intValue();
        }

        private static <K, V> ImmutableList<K> h(Map<K, V> r1, Comparator<? super V> r2) {
            return (ImmutableList<K>) new d(r2, r1).immutableSortedCopy(r1.keySet());
        }

        final f<K> a() {
            return new c(this, this);
        }

        ImmutableList<K> c(Iterable<? extends K> r3) {
            HashMap r0 = Maps.p();
            Iterator<? extends K> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L7;
            b(r4.next(), r0);
            goto L4
        L7:
            return h(r0, Ordering.natural().reverse());
        }

        final ImmutableList<K> d(K r1) {
            return c(ImmutableList.of(r1));
        }

        abstract Iterable<? extends K> e(K r1);

        abstract Class<?> f(K r1);

        @CheckForNull
        abstract K g(K r1);
    }

    protected TypeToken() {
        Type r0 = capture();
        this.runtimeType = r0;
        o.z(!(r0 instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", r0);
    }

    protected TypeToken(Class<?> r3) {
        Type r0 = super.capture();
        if ((r0 instanceof Class) == false) goto L5;
        this.runtimeType = r0;
        return;
    L5:
        this.runtimeType = com.google.common.reflect.e.d(r3).j(r0);
    }

    private TypeToken(Type r1) {
        this.runtimeType = (Type) o.p(r1);
    }

    /* synthetic */ TypeToken(Type r1, a r2) {
        this(r1);
    }

    static /* synthetic */ com.google.common.reflect.e access$000(TypeToken r0) {
        return r0.getCovariantTypeResolver();
    }

    static /* synthetic */ com.google.common.reflect.e access$100(TypeToken r0) {
        return r0.getInvariantTypeResolver();
    }

    static /* synthetic */ ImmutableSet access$300(TypeToken r0) {
        return r0.getRawTypes();
    }

    static /* synthetic */ Type access$500(TypeToken r0) {
        return r0.runtimeType;
    }

    private static e any(Type[] r2) {
        return new e(r2, true);
    }

    @CheckForNull
    private TypeToken<? super T> boundAsSuperclass(Type r2) {
        TypeToken<? super T> r3 = (TypeToken<? super T>) of(r2);
        if (r3.getRawType().isInterface() == false) goto L6;
        return null;
    L6:
        return r3;
    }

    private ImmutableList<TypeToken<? super T>> boundsAsInterfaces(Type[] r6) {
        ImmutableList.a r0 = ImmutableList.builder();
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        TypeToken<?> r3 = of(r6[r2]);
        if (r3.getRawType().isInterface() == false) goto L7;
        r0.i(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    L9:
        return r0.k();
    }

    private static Type canonicalizeTypeArg(TypeVariable<?> r1, Type r2) {
        if ((r2 instanceof WildcardType) == false) goto L6;
        return canonicalizeWildcardType(r1, (WildcardType) r2);
    L6:
        return canonicalizeWildcardsInType(r2);
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable<?> r7, WildcardType r8) {
        Type[] r9 = r7.getBounds();
        ArrayList r0 = new ArrayList();
        Type[] r1 = r8.getUpperBounds();
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L9;
        Type r5 = r1[r4];
        if (any(r9).a(r5) == true) goto L7;
        r0.add(canonicalizeWildcardsInType(r5));
    L7:
        r4 = r4 + 1;
        goto L3
    L9:
        return new Types.WildcardTypeImpl(r8.getLowerBounds(), (Type[]) r0.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType r6) {
        Class r0 = (Class) r6.getRawType();
        TypeVariable<Class<T>>[] r1 = r0.getTypeParameters();
        Type[] r2 = r6.getActualTypeArguments();
        int r3 = 0;
    L4:
        if (r3 >= r2.length) goto L7;
        r2[r3] = canonicalizeTypeArg(r1[r3], r2[r3]);
        r3 = r3 + 1;
        goto L4
    L7:
        return Types.m(r6.getOwnerType(), r0, r2);
    }

    private static Type canonicalizeWildcardsInType(Type r1) {
        if ((r1 instanceof ParameterizedType) == false) goto L7;
        return canonicalizeWildcardsInParameterizedType((ParameterizedType) r1);
    L7:
        if ((r1 instanceof GenericArrayType) == true) goto L9;
        return r1;
    L9:
        return Types.j(canonicalizeWildcardsInType(((GenericArrayType) r1).getGenericComponentType()));
    }

    private static e every(Type[] r2) {
        return new e(r2, false);
    }

    private TypeToken<? extends T> getArraySubtype(Class<?> r5) {
        Class<?> r0 = r5.getComponentType();
        if (r0 == null) goto L6;
        TypeToken<?> r6 = getComponentType();
        Objects.requireNonNull(r6);
        return (TypeToken<? extends T>) of(newArrayClassOrGenericArrayType(r6.getSubtype(r0).runtimeType));
    L6:
        String r7 = String.valueOf(r5);
        String r1 = String.valueOf(this);
        StringBuilder r3 = new StringBuilder((r7.length() + 36) + r1.length());
        r3.append(r7);
        r3.append(" does not appear to be a subtype of ");
        r3.append(r1);
        throw new IllegalArgumentException(r3.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TypeToken<? super T> getArraySupertype(Class<? super T> r5) {
        TypeToken<?> r0 = getComponentType();
        if (r0 == 0) goto L6;
        Class<?> r6 = r5.getComponentType();
        Objects.requireNonNull(r6);
        return (TypeToken<? super T>) of(newArrayClassOrGenericArrayType(r0.getSupertype(r6).runtimeType));
    L6:
        String r7 = String.valueOf(r5);
        String r1 = String.valueOf(this);
        StringBuilder r3 = new StringBuilder((r7.length() + 23) + r1.length());
        r3.append(r7);
        r3.append(" isn't a super type of ");
        r3.append(r1);
        throw new IllegalArgumentException(r3.toString());
    }

    private com.google.common.reflect.e getCovariantTypeResolver() {
        com.google.common.reflect.e r0 = this.covariantTypeResolver;
        if (r0 != null) goto L6;
        com.google.common.reflect.e r1 = com.google.common.reflect.e.d(this.runtimeType);
        this.covariantTypeResolver = r1;
        return r1;
    L6:
        return r0;
    }

    private com.google.common.reflect.e getInvariantTypeResolver() {
        com.google.common.reflect.e r0 = this.invariantTypeResolver;
        if (r0 != null) goto L6;
        com.google.common.reflect.e r1 = com.google.common.reflect.e.f(this.runtimeType);
        this.invariantTypeResolver = r1;
        return r1;
    L6:
        return r0;
    }

    @CheckForNull
    private Type getOwnerTypeIfPresent() {
        Type r0 = this.runtimeType;
        if ((r0 instanceof ParameterizedType) == false) goto L7;
        return ((ParameterizedType) r0).getOwnerType();
    L7:
        if ((r0 instanceof Class) == true) goto L9;
        return null;
    L9:
        return ((Class) r0).getEnclosingClass();
    }

    private ImmutableSet<Class<? super T>> getRawTypes() {
        ImmutableSet.a r0 = ImmutableSet.builder();
        new d(this, r0).a(new Type[]{this.runtimeType});
        return r0.m();
    }

    private TypeToken<? extends T> getSubtypeFromLowerBounds(Class<?> r4, Type[] r5) {
        if (r5.length > 0) goto L5;
        String r6 = String.valueOf(r4);
        String r0 = String.valueOf(this);
        StringBuilder r2 = new StringBuilder((r6.length() + 21) + r0.length());
        r2.append(r6);
        r2.append(" isn't a subclass of ");
        r2.append(r0);
        throw new IllegalArgumentException(r2.toString());
    L5:
        return (TypeToken<? extends T>) of(r5[0]).getSubtype(r4);
    }

    private TypeToken<? super T> getSupertypeFromUpperBounds(Class<? super T> r5, Type[] r6) {
        int r0 = r6.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        TypeToken<?> r2 = of(r6[r1]);
        if (r2.isSubtypeOf(r5) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return (TypeToken<? super T>) r2.getSupertype(r5);
    L9:
        String r7 = String.valueOf(r5);
        String r3 = String.valueOf(this);
        StringBuilder r4 = new StringBuilder((r7.length() + 23) + r3.length());
        r4.append(r7);
        r4.append(" isn't a super type of ");
        r4.append(r3);
        throw new IllegalArgumentException(r4.toString());
    }

    private boolean is(Type r3, TypeVariable<?> r4) {
        if (this.runtimeType.equals(r3) == false) goto L6;
        return true;
    L6:
        if ((r3 instanceof WildcardType) == false) goto L15;
        WildcardType r5 = canonicalizeWildcardType(r4, (WildcardType) r3);
        if (every(r5.getUpperBounds()).b(this.runtimeType) == true) goto L10;
    L12:
        return false;
    L10:
        if (every(r5.getLowerBounds()).a(this.runtimeType) == false) goto L12;
        return true;
    L15:
        return canonicalizeWildcardsInType(this.runtimeType).equals(canonicalizeWildcardsInType(r3));
    }

    private boolean isOwnedBySubtypeOf(Type r3) {
        Iterator<TypeToken<? super T>> r0 = getTypes().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Type r1 = r0.next().getOwnerTypeIfPresent();
        if (r1 == null) goto L4;
        if (of(r1).isSubtypeOf(r3) == false) goto L4;
        return true;
    L11:
        return false;
    }

    private boolean isSubtypeOfArrayType(GenericArrayType r4) {
        Type r0 = this.runtimeType;
        if ((r0 instanceof Class) == false) goto L11;
        Class r1 = (Class) r0;
        if (r1.isArray() == true) goto L7;
        return false;
    L7:
        TypeToken<?> r2 = of(r1.getComponentType());
    L9:
        return r2.isSubtypeOf(r4.getGenericComponentType());
    L11:
        if ((r0 instanceof GenericArrayType) == false) goto L13;
        r2 = of(((GenericArrayType) r0).getGenericComponentType());
        goto L9
    L13:
        return false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType r8) {
        Class<? super Object> r0 = of(r8).getRawType();
        if (someRawTypeIsSubclassOf(r0) == true) goto L5;
        return false;
    L5:
        TypeVariable<Class<? super Object>>[] r1 = r0.getTypeParameters();
        Type[] r2 = r8.getActualTypeArguments();
        int r3 = 0;
    L7:
        if (r3 >= r1.length) goto L13;
        if (of(getCovariantTypeResolver().j(r1[r3])).is(r2[r3], r1[r3]) == false) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return false;
    L13:
        if (Modifier.isStatic(((Class) r8.getRawType()).getModifiers()) == false) goto L15;
    L18:
        return true;
    L15:
        if (r8.getOwnerType() == null) goto L18;
        if (isOwnedBySubtypeOf(r8.getOwnerType()) == true) goto L18;
        return false;
    }

    private boolean isSupertypeOfArray(GenericArrayType r3) {
        Type r0 = this.runtimeType;
        if ((r0 instanceof Class) == false) goto L11;
        Class r1 = (Class) r0;
        if (r1.isArray() == true) goto L9;
        return r1.isAssignableFrom(Object[].class);
    L9:
        return of(r3.getGenericComponentType()).isSubtypeOf(r1.getComponentType());
    L11:
        if ((r0 instanceof GenericArrayType) == true) goto L13;
        return false;
    L13:
        return of(r3.getGenericComponentType()).isSubtypeOf(((GenericArrayType) this.runtimeType).getGenericComponentType());
    }

    private boolean isWrapper() {
        return com.google.common.primitives.d.b().contains(this.runtimeType);
    }

    private static Type newArrayClassOrGenericArrayType(Type r1) {
        return Types.JavaVersion.JAVA7.newArrayType(r1);
    }

    public static <T> TypeToken<T> of(Class<T> r1) {
        return new SimpleTypeToken(r1);
    }

    public static TypeToken<?> of(Type r1) {
        return new SimpleTypeToken(r1);
    }

    private TypeToken<?> resolveSupertype(Type r2) {
        TypeToken<?> r3 = of(getCovariantTypeResolver().j(r2));
        r3.covariantTypeResolver = this.covariantTypeResolver;
        r3.invariantTypeResolver = this.invariantTypeResolver;
        return r3;
    }

    private Type resolveTypeArgsForSubclass(Class<?> r4) {
        if ((this.runtimeType instanceof Class) == true) goto L5;
    L9:
        TypeToken r5 = toGenericType(r4);
        Type r0 = r5.getSupertype(getRawType()).runtimeType;
        return new com.google.common.reflect.e().n(r0, this.runtimeType).j(r5.runtimeType);
    L5:
        if (r4.getTypeParameters().length != 0) goto L7;
    L8:
        return r4;
    L7:
        if (getRawType().getTypeParameters().length == 0) goto L9;
        goto L8
    }

    private boolean someRawTypeIsSubclassOf(Class<?> r3) {
        h1<Class<? super T>> r0 = getRawTypes().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r3.isAssignableFrom(r0.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @VisibleForTesting
    static <T> TypeToken<? extends T> toGenericType(Class<T> r3) {
        if (r3.isArray() == false) goto L7;
        Type r4 = Types.j(toGenericType(r3.getComponentType()).runtimeType);
    L6:
        return (TypeToken<? extends T>) of(r4);
    L7:
        TypeVariable<Class<T>>[] r0 = r3.getTypeParameters();
        if (r3.isMemberClass() == true) goto L10;
    L12:
        Type r1 = null;
    L14:
        if (r0.length > 0) goto L21;
        if (r1 == null) goto L20;
        if (r1 != r3.getEnclosingClass()) goto L21;
    L20:
        return of(r3);
    L21:
        r4 = Types.m(r1, r3, r0);
        goto L6
    L10:
        if (Modifier.isStatic(r3.getModifiers()) == true) goto L12;
        r1 = toGenericType(r3.getEnclosingClass()).runtimeType;
        goto L14
    }

    @Beta
    public final com.google.common.reflect.a<T, T> constructor(Constructor<?> r4) {
        if (r4.getDeclaringClass() != getRawType()) goto L5;
        boolean r0 = true;
    L6:
        o.l(r0, "%s not declared by %s", r4, getRawType());
        return new b(this, r4);
    L5:
        r0 = false;
        goto L6
    }

    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof TypeToken) == true) goto L5;
        return false;
    L5:
        return this.runtimeType.equals(((TypeToken) r2).runtimeType);
    }

    @CheckForNull
    public final TypeToken<?> getComponentType() {
        Type r0 = Types.i(this.runtimeType);
        if (r0 != null) goto L7;
        return null;
    L7:
        return of(r0);
    }

    final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type r0 = this.runtimeType;
        if ((r0 instanceof TypeVariable) == false) goto L7;
        return boundsAsInterfaces(((TypeVariable) r0).getBounds());
    L7:
        if ((r0 instanceof WildcardType) == true) goto L9;
        ImmutableList.a r1 = ImmutableList.builder();
        Type[] r2 = getRawType().getGenericInterfaces();
        int r3 = r2.length;
        int r4 = 0;
    L11:
        if (r4 >= r3) goto L14;
        r1.i(resolveSupertype(r2[r4]));
        r4 = r4 + 1;
        goto L11
    L14:
        return r1.k();
    L9:
        return boundsAsInterfaces(((WildcardType) r0).getUpperBounds());
    }

    @CheckForNull
    final TypeToken<? super T> getGenericSuperclass() {
        Type r0 = this.runtimeType;
        if ((r0 instanceof TypeVariable) == false) goto L8;
        Type r1 = ((TypeVariable) r0).getBounds()[0];
    L6:
        return boundAsSuperclass(r1);
    L8:
        if ((r0 instanceof WildcardType) == false) goto L10;
        r1 = ((WildcardType) r0).getUpperBounds()[0];
        goto L6
    L10:
        Type r2 = getRawType().getGenericSuperclass();
        if (r2 != null) goto L15;
        return null;
    L15:
        return (TypeToken<? super T>) resolveSupertype(r2);
    }

    public final Class<? super T> getRawType() {
        return getRawTypes().iterator().next();
    }

    public final TypeToken<? extends T> getSubtype(Class<?> r3) {
        o.k(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type r0 = this.runtimeType;
        if ((r0 instanceof WildcardType) == false) goto L7;
        return getSubtypeFromLowerBounds(r3, ((WildcardType) r0).getLowerBounds());
    L7:
        if (isArray() == true) goto L9;
        o.l(getRawType().isAssignableFrom(r3), "%s isn't a subclass of %s", r3, this);
        TypeToken<? extends T> r4 = (TypeToken<? extends T>) of(resolveTypeArgsForSubclass(r3));
        o.l(r4.isSubtypeOf(this), "%s does not appear to be a subtype of %s", r4, this);
        return r4;
    L9:
        return getArraySubtype(r3);
    }

    public final TypeToken<? super T> getSupertype(Class<? super T> r3) {
        o.l(someRawTypeIsSubclassOf(r3), "%s is not a super class of %s", r3, this);
        Type r0 = this.runtimeType;
        if ((r0 instanceof TypeVariable) == false) goto L7;
        return getSupertypeFromUpperBounds(r3, ((TypeVariable) r0).getBounds());
    L7:
        if ((r0 instanceof WildcardType) == false) goto L11;
        return getSupertypeFromUpperBounds(r3, ((WildcardType) r0).getUpperBounds());
    L11:
        if (r3.isArray() == false) goto L15;
        return getArraySupertype(r3);
    L15:
        return (TypeToken<? super T>) resolveSupertype(toGenericType(r3).runtimeType);
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final TypeToken<T>.TypeSet getTypes() {
        return new TypeSet(this);
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final boolean isArray() {
        if (getComponentType() == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isPrimitive() {
        Type r0 = this.runtimeType;
        if ((r0 instanceof Class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((Class) r0).isPrimitive() == false) goto L7;
        return true;
    }

    public final boolean isSubtypeOf(TypeToken<?> r1) {
        return isSubtypeOf(r1.getType());
    }

    public final boolean isSubtypeOf(Type r4) {
        o.p(r4);
        if ((r4 instanceof WildcardType) == true) goto L5;
        Type r0 = this.runtimeType;
        if ((r0 instanceof WildcardType) == false) goto L11;
        return any(((WildcardType) r0).getUpperBounds()).a(r4);
    L11:
        if ((r0 instanceof TypeVariable) == false) goto L19;
        if (r0.equals(r4) == false) goto L15;
    L16:
        return true;
    L15:
        if (any(((TypeVariable) this.runtimeType).getBounds()).a(r4) == true) goto L16;
        return false;
    L19:
        if ((r0 instanceof GenericArrayType) == false) goto L23;
        return of(r4).isSupertypeOfArray((GenericArrayType) this.runtimeType);
    L23:
        if ((r4 instanceof Class) == false) goto L27;
        return someRawTypeIsSubclassOf((Class) r4);
    L27:
        if ((r4 instanceof ParameterizedType) == false) goto L31;
        return isSubtypeOfParameterizedType((ParameterizedType) r4);
    L31:
        if ((r4 instanceof GenericArrayType) == true) goto L33;
        return false;
    L33:
        return isSubtypeOfArrayType((GenericArrayType) r4);
    L5:
        return any(((WildcardType) r4).getLowerBounds()).b(this.runtimeType);
    }

    public final boolean isSupertypeOf(TypeToken<?> r2) {
        return r2.isSubtypeOf(getType());
    }

    public final boolean isSupertypeOf(Type r2) {
        return of(r2).isSubtypeOf(getType());
    }

    @Beta
    public final com.google.common.reflect.a<T, Object> method(Method r3) {
        o.l(someRawTypeIsSubclassOf(r3.getDeclaringClass()), "%s not declared by %s", r3, this);
        return new a(this, r3);
    }

    @CanIgnoreReturnValue
    final TypeToken<T> rejectTypeVariables() {
        new c(this).a(new Type[]{this.runtimeType});
        return this;
    }

    public final TypeToken<?> resolveType(Type r2) {
        o.p(r2);
        return of(getInvariantTypeResolver().j(r2));
    }

    public String toString() {
        return Types.s(this.runtimeType);
    }

    public final TypeToken<T> unwrap() {
        if (isWrapper() == true) goto L5;
        return this;
    L5:
        return of(com.google.common.primitives.d.c((Class) this.runtimeType));
    }

    public final <X> TypeToken<T> where(com.google.common.reflect.d<X> r1, TypeToken<X> r2) {
        new com.google.common.reflect.e();
        throw null;
    }

    public final <X> TypeToken<T> where(com.google.common.reflect.d<X> r1, Class<X> r2) {
        return where(r1, of(r2));
    }

    public final TypeToken<T> wrap() {
        if (isPrimitive() == true) goto L5;
        return this;
    L5:
        return of(com.google.common.primitives.d.d((Class) this.runtimeType));
    }

    protected Object writeReplace() {
        return of(new com.google.common.reflect.e().j(this.runtimeType));
    }
}
