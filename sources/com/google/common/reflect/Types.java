package com.google.common.reflect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Predicates;
import com.google.common.base.i;
import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.g0;
import com.google.common.collect.h1;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
final class Types {
    private static final i a = null;

    private static abstract enum ClassOwnership extends Enum<ClassOwnership> {
        private static final /* synthetic */ ClassOwnership[] $VALUES = null;
        static final ClassOwnership JVM_BEHAVIOR = null;
        public static final ClassOwnership LOCAL_CLASS_HAS_NO_OWNER = null;
        public static final ClassOwnership OWNED_BY_ENCLOSING_CLASS = null;

        class a<T> {
            a() {
            }
        }

        class b extends a<String> {
            b() {
            }
        }

        private static /* synthetic */ ClassOwnership[] $values() {
            return new ClassOwnership[]{OWNED_BY_ENCLOSING_CLASS, LOCAL_CLASS_HAS_NO_OWNER};
        }

        static {
            final String r1 = "OWNED_BY_ENCLOSING_CLASS";
            final int r2 = 0;
            OWNED_BY_ENCLOSING_CLASS = new AnonymousClass1(r1, r2);
            final String r3 = "LOCAL_CLASS_HAS_NO_OWNER";
            final int r4 = 1;
            LOCAL_CLASS_HAS_NO_OWNER = new AnonymousClass2(r3, r4);
            $VALUES = $values();
            JVM_BEHAVIOR = detectJvmBehavior();
        }

        private ClassOwnership(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ ClassOwnership(String r1, int r2, a r3) {
            this(r1, r2);
        }

        private static ClassOwnership detectJvmBehavior() {
            new b();
            ParameterizedType r0 = (ParameterizedType) b.class.getGenericSuperclass();
            Objects.requireNonNull(r0);
            ParameterizedType r1 = r0;
            ClassOwnership[] r2 = values();
            int r3 = r2.length;
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            ClassOwnership r5 = r2[r4];
            if (r5.getOwnerType(a.class) == r1.getOwnerType()) goto L6;
            r4 = r4 + 1;
            goto L3
        L6:
            return r5;
        L9:
            throw new AssertionError();
        }

        public static ClassOwnership valueOf(String r1) {
            return (ClassOwnership) Enum.valueOf(ClassOwnership.class, r1);
        }

        public static ClassOwnership[] values() {
            return (ClassOwnership[]) $VALUES.clone();
        }

        @CheckForNull
        abstract Class<?> getOwnerType(Class<?> r1);
    }

    private static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        GenericArrayTypeImpl(Type r2) {
            this.componentType = JavaVersion.CURRENT.usedInGenericType(r2);
        }

        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof GenericArrayType) == true) goto L5;
            return false;
        L5:
            return l.a(getGenericComponentType(), ((GenericArrayType) r2).getGenericComponentType());
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return String.valueOf(Types.s(this.componentType)).concat("[]");
        }
    }

    static abstract enum JavaVersion extends Enum<JavaVersion> {
        private static final /* synthetic */ JavaVersion[] $VALUES = null;
        static final JavaVersion CURRENT = null;
        public static final JavaVersion JAVA6 = null;
        public static final JavaVersion JAVA7 = null;
        public static final JavaVersion JAVA8 = null;
        public static final JavaVersion JAVA9 = null;

        class a extends com.google.common.reflect.c<Map.Entry<String, int[][]>> {
            a() {
            }
        }

        class b extends com.google.common.reflect.c<int[]> {
            b() {
            }
        }

        private static /* synthetic */ JavaVersion[] $values() {
            return new JavaVersion[]{JAVA6, JAVA7, JAVA8, JAVA9};
        }

        static {
            final String r1 = "JAVA6";
            final int r2 = 0;
            JavaVersion r0 = new AnonymousClass1(r1, r2);
            JAVA6 = r0;
            final String r3 = "JAVA7";
            final int r4 = 1;
            JavaVersion r5 = new AnonymousClass2(r3, r4);
            JAVA7 = r5;
            final String r6 = "JAVA8";
            final int r7 = 2;
            JavaVersion r8 = new AnonymousClass3(r6, r7);
            JAVA8 = r8;
            final String r9 = "JAVA9";
            final int r10 = 3;
            JavaVersion r11 = new AnonymousClass4(r9, r10);
            JAVA9 = r11;
            $VALUES = $values();
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class) == false) goto L9;
            if (new a().capture().toString().contains("java.util.Map.java.util.Map") == false) goto L7;
            CURRENT = r8;
            return;
        L7:
            CURRENT = r11;
            return;
        L9:
            if ((new b().capture() instanceof Class) == false) goto L11;
            CURRENT = r5;
            return;
        L11:
            CURRENT = r0;
        }

        private JavaVersion(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ JavaVersion(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static JavaVersion valueOf(String r1) {
            return (JavaVersion) Enum.valueOf(JavaVersion.class, r1);
        }

        public static JavaVersion[] values() {
            return (JavaVersion[]) $VALUES.clone();
        }

        boolean jdkTypeDuplicatesOwnerName() {
            return true;
        }

        abstract Type newArrayType(Type r1);

        String typeName(Type r1) {
            return Types.s(r1);
        }

        final ImmutableList<Type> usedInGenericType(Type[] r5) {
            ImmutableList.a r0 = ImmutableList.builder();
            int r1 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L6;
            r0.i(usedInGenericType(r5[r2]));
            r2 = r2 + 1;
            goto L3
        L6:
            return r0.k();
        }

        abstract Type usedInGenericType(Type r1);
    }

    private static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableList<Type> argumentsList;

        @CheckForNull
        private final Type ownerType;
        private final Class<?> rawType;

        ParameterizedTypeImpl(@CheckForNull Type r3, Class<?> r4, Type[] r5) {
            o.p(r4);
            if (r5.length != r4.getTypeParameters().length) goto L5;
            boolean r0 = true;
        L6:
            o.d(r0);
            Types.b(r5, "type parameter");
            this.ownerType = r3;
            this.rawType = r4;
            this.argumentsList = JavaVersion.CURRENT.usedInGenericType(r5);
            return;
        L5:
            r0 = false;
            goto L6
        }

        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof ParameterizedType) == true) goto L5;
            return false;
        L5:
            ParameterizedType r5 = (ParameterizedType) r4;
            if (getRawType().equals(r5.getRawType()) == true) goto L8;
            return false;
        L8:
            if (l.a(getOwnerType(), r5.getOwnerType()) == true) goto L10;
            return false;
        L10:
            if (Arrays.equals(getActualTypeArguments(), r5.getActualTypeArguments()) == false) goto L15;
            return true;
        L15:
            return false;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return Types.c(this.argumentsList);
        }

        @Override // java.lang.reflect.ParameterizedType
        @CheckForNull
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        public int hashCode() {
            Type r0 = this.ownerType;
            if (r0 != null) goto L5;
            int r1 = 0;
        L7:
            return (r1 ^ this.argumentsList.hashCode()) ^ this.rawType.hashCode();
        L5:
            r1 = r0.hashCode();
            goto L7
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder();
            if (this.ownerType == null) goto L7;
            JavaVersion r1 = JavaVersion.CURRENT;
            if (r1.jdkTypeDuplicatesOwnerName() == false) goto L7;
            r0.append(r1.typeName(this.ownerType));
            r0.append('.');
        L7:
            r0.append(this.rawType.getName());
            r0.append('<');
            i r2 = Types.d();
            ImmutableList<Type> r3 = this.argumentsList;
            final JavaVersion r4 = JavaVersion.CURRENT;
            Objects.requireNonNull(r4);
            r0.append(r2.c(g0.n(r3, new h(r4))));
            r0.append('>');
            return r0.toString();
        }
    }

    static final class WildcardTypeImpl implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableList<Type> lowerBounds;
        private final ImmutableList<Type> upperBounds;

        WildcardTypeImpl(Type[] r2, Type[] r3) {
            Types.b(r2, "lower bound for wildcard");
            Types.b(r3, "upper bound for wildcard");
            JavaVersion r0 = JavaVersion.CURRENT;
            this.lowerBounds = r0.usedInGenericType(r2);
            this.upperBounds = r0.usedInGenericType(r3);
        }

        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof WildcardType) == false) goto L10;
            WildcardType r5 = (WildcardType) r4;
            if (this.lowerBounds.equals(Arrays.asList(r5.getLowerBounds())) == true) goto L7;
            return false;
        L7:
            if (this.upperBounds.equals(Arrays.asList(r5.getUpperBounds())) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return Types.c(this.lowerBounds);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return Types.c(this.upperBounds);
        }

        public int hashCode() {
            return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder("?");
            h1<Type> r1 = this.lowerBounds.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            Type r2 = r1.next();
            r0.append(" super ");
            r0.append(JavaVersion.CURRENT.typeName(r2));
            goto L4
        L6:
            Iterator r3 = Types.e(this.upperBounds).iterator();
        L8:
            if (r3.hasNext() == false) goto L11;
            Type r4 = (Type) r3.next();
            r0.append(" extends ");
            r0.append(JavaVersion.CURRENT.typeName(r4));
            goto L8
        L11:
            return r0.toString();
        }
    }

    class a extends g {
        final /* synthetic */ AtomicReference b;

        a(AtomicReference r1) {
            this.b = r1;
        }

        @Override // com.google.common.reflect.g
        void b(Class<?> r2) {
            this.b.set(r2.getComponentType());
        }

        @Override // com.google.common.reflect.g
        void c(GenericArrayType r2) {
            this.b.set(r2.getGenericComponentType());
        }

        @Override // com.google.common.reflect.g
        void e(TypeVariable<?> r2) {
            this.b.set(Types.a(r2.getBounds()));
        }

        @Override // com.google.common.reflect.g
        void f(WildcardType r2) {
            this.b.set(Types.a(r2.getUpperBounds()));
        }
    }

    static final class b<X> {
        static final boolean a = false;

        static {
            a = !b.class.getTypeParameters()[0].equals(Types.k(b.class, "X", new Type[0]));
        }

        b() {
        }
    }

    private static final class c<D extends GenericDeclaration> {
        private final D a;
        private final String b;
        private final ImmutableList<Type> c;

        c(D r2, String r3, Type[] r4) {
            Types.b(r4, "bound for type variable");
            this.a = (D) o.p(r2);
            this.b = (String) o.p(r3);
            this.c = ImmutableList.copyOf(r4);
        }

        public D a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public boolean equals(@CheckForNull Object r5) {
            if (b.a == false) goto L20;
            if (r5 != null) goto L6;
        L18:
            return false;
        L6:
            if (Proxy.isProxyClass(r5.getClass()) == false) goto L18;
            if ((Proxy.getInvocationHandler(r5) instanceof d) == false) goto L18;
            c r6 = d.a((d) Proxy.getInvocationHandler(r5));
            if (this.b.equals(r6.b()) == true) goto L12;
        L16:
            return false;
        L12:
            if (this.a.equals(r6.a()) == false) goto L16;
            if (this.c.equals(r6.c) == false) goto L16;
            return true;
        L20:
            if ((r5 instanceof TypeVariable) == false) goto L28;
            TypeVariable r7 = (TypeVariable) r5;
            if (this.b.equals(r7.getName()) == true) goto L24;
        L26:
            return false;
        L24:
            if (this.a.equals(r7.getGenericDeclaration()) == false) goto L26;
            return true;
        L28:
            return false;
        }

        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        public String toString() {
            return this.b;
        }
    }

    private static final class d implements InvocationHandler {
        private static final ImmutableMap<String, Method> b = null;
        private final c<?> a;

        static {
            ImmutableMap.b r1 = ImmutableMap.builder();
            Method[] r2 = c.class.getMethods();
            int r3 = r2.length;
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L10;
            Method r5 = r2[r4];
            if (r5.getDeclaringClass().equals(c.class) == false) goto L9;
            r5.setAccessible(true);     // Catch: AccessControlException -> L12
        L8:
            r1.g(r5.getName(), r5);
        L9:
            r4 = r4 + 1;
            goto L3
        L10:
            b = r1.c();
        }

        d(c<?> r1) {
            this.a = r1;
        }

        static /* synthetic */ c a(d r0) {
            return r0.a;
        }

        @Override // java.lang.reflect.InvocationHandler
        @CheckForNull
        public Object invoke(Object r1, Method r2, @CheckForNull Object[] r3) throws Throwable {
            String r4 = r2.getName();
            Method r5 = b.get(r4);
            if (r5 == null) goto L10;
            return r5.invoke(this.a, r3);
        L6:
            e = move-exception;
            throw e.getCause();
        L10:
            throw new UnsupportedOperationException(r4);
        }
    }

    static {
        a = i.g(", ").i("null");
    }

    static /* synthetic */ Type a(Type[] r0) {
        return p(r0);
    }

    static /* synthetic */ void b(Type[] r0, String r1) {
        f(r0, r1);
    }

    static /* synthetic */ Type[] c(Collection r0) {
        return r(r0);
    }

    static /* synthetic */ i d() {
        return a;
    }

    static /* synthetic */ Iterable e(Iterable r0) {
        return g(r0);
    }

    private static void f(Type[] r5, String r6) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        Type r2 = r5[r1];
        if ((r2 instanceof Class) == false) goto L7;
        Class r3 = (Class) r2;
        o.l(!r3.isPrimitive(), "Primitive type '%s' used as %s", r3, r6);
    L7:
        r1 = r1 + 1;
        goto L3
    }

    private static Iterable<Type> g(Iterable<Type> r1) {
        return g0.d(r1, Predicates.g(Predicates.d(Object.class)));
    }

    static Class<?> h(Class<?> r1) {
        return Array.newInstance(r1, 0).getClass();
    }

    @CheckForNull
    static Type i(Type r4) {
        o.p(r4);
        AtomicReference r0 = new AtomicReference();
        new a(r0).a(new Type[]{r4});
        return (Type) r0.get();
    }

    static Type j(Type r5) {
        if ((r5 instanceof WildcardType) == false) goto L19;
        WildcardType r6 = (WildcardType) r5;
        Type[] r0 = r6.getLowerBounds();
        boolean r3 = true;
        if (r0.length > 1) goto L7;
        boolean r1 = true;
    L8:
        o.e(r1, "Wildcard cannot have more than one lower bounds.");
        if (r0.length == 1) goto L11;
        Type[] r7 = r6.getUpperBounds();
        if (r7.length == 1) goto L16;
        r3 = false;
    L16:
        o.e(r3, "Wildcard should have only one upper bound.");
        return o(j(r7[0]));
    L11:
        return q(j(r0[0]));
    L7:
        r1 = false;
        goto L8
    L19:
        return JavaVersion.CURRENT.newArrayType(r5);
    }

    static <D extends GenericDeclaration> TypeVariable<D> k(D r2, String r3, Type... r4) {
        if (r4.length != 0) goto L6;
        r4 = new Type[]{Object.class};
    L6:
        return n(r2, r3, r4);
    }

    static ParameterizedType l(Class<?> r2, Type... r3) {
        return new ParameterizedTypeImpl(ClassOwnership.JVM_BEHAVIOR.getOwnerType(r2), r2, r3);
    }

    static ParameterizedType m(@CheckForNull Type r2, Class<?> r3, Type... r4) {
        if (r2 == null) goto L4;
        o.p(r4);
        if (r3.getEnclosingClass() == null) goto L8;
        boolean r0 = true;
    L9:
        o.k(r0, "Owner type for unenclosed %s", r3);
        return new ParameterizedTypeImpl(r2, r3, r4);
    L8:
        r0 = false;
        goto L9
    L4:
        return l(r3, r4);
    }

    private static <D extends GenericDeclaration> TypeVariable<D> n(D r1, String r2, Type[] r3) {
        return (TypeVariable) com.google.common.reflect.b.a(TypeVariable.class, new d(new c(r1, r2, r3)));
    }

    @VisibleForTesting
    static WildcardType o(Type r4) {
        return new WildcardTypeImpl(new Type[0], new Type[]{r4});
    }

    @CheckForNull
    private static Type p(Type[] r3) {
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L14;
        Type r2 = i(r3[r1]);
        if (r2 != null) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        if ((r2 instanceof Class) == false) goto L12;
        Class r4 = (Class) r2;
        if (r4.isPrimitive() == false) goto L12;
        return r4;
    L12:
        return o(r2);
    L14:
        return null;
    }

    @VisibleForTesting
    static WildcardType q(Type r4) {
        return new WildcardTypeImpl(new Type[]{r4}, new Type[]{Object.class});
    }

    private static Type[] r(Collection<Type> r1) {
        return (Type[]) r1.toArray(new Type[0]);
    }

    static String s(Type r1) {
        if ((r1 instanceof Class) == false) goto L6;
        return ((Class) r1).getName();
    L6:
        return r1.toString();
    }
}
