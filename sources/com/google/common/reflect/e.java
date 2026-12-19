package com.google.common.reflect;

import com.google.common.base.i;
import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
public final class e {
    private final c a;

    class a extends g {
        final /* synthetic */ Map b;
        final /* synthetic */ Type c;

        a(Map r1, Type r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.google.common.reflect.g
        void b(Class<?> r5) {
            if ((this.c instanceof WildcardType) == false) goto L5;
            return;
        L5:
            String r6 = String.valueOf(r5);
            String r1 = String.valueOf(this.c);
            StringBuilder r3 = new StringBuilder((r6.length() + 25) + r1.length());
            r3.append("No type mapping from ");
            r3.append(r6);
            r3.append(" to ");
            r3.append(r1);
            throw new IllegalArgumentException(r3.toString());
        }

        @Override // com.google.common.reflect.g
        void c(GenericArrayType r5) {
            Type r0 = this.c;
            if ((r0 instanceof WildcardType) == false) goto L5;
            return;
        L5:
            Type r1 = Types.i(r0);
            if (r1 == null) goto L8;
            boolean r2 = true;
        L9:
            o.k(r2, "%s is not an array type.", this.c);
            e.a(this.b, r5.getGenericComponentType(), r1);
            return;
        L8:
            r2 = false;
            goto L9
        }

        @Override // com.google.common.reflect.g
        void d(ParameterizedType r7) {
            Type r0 = this.c;
            if ((r0 instanceof WildcardType) == false) goto L5;
            return;
        L5:
            ParameterizedType r1 = (ParameterizedType) e.b(ParameterizedType.class, r0);
            if (r7.getOwnerType() != null) goto L8;
        L10:
            o.l(r7.getRawType().equals(r1.getRawType()), "Inconsistent raw type: %s vs. %s", r7, this.c);
            Type[] r2 = r7.getActualTypeArguments();
            Type[] r3 = r1.getActualTypeArguments();
            int r5 = 0;
            if (r2.length != r3.length) goto L13;
            boolean r4 = true;
        L14:
            o.l(r4, "%s not compatible with %s", r7, r1);
        L16:
            if (r5 >= r2.length) goto L18;
            e.a(this.b, r2[r5], r3[r5]);
            r5 = r5 + 1;
            goto L16
        L18:
            return;
        L13:
            r4 = false;
            goto L14
        L8:
            if (r1.getOwnerType() == null) goto L10;
            e.a(this.b, r7.getOwnerType(), r1.getOwnerType());
            goto L10
        }

        @Override // com.google.common.reflect.g
        void e(TypeVariable<?> r3) {
            this.b.put(new d(r3), this.c);
        }

        @Override // com.google.common.reflect.g
        void f(WildcardType r9) {
            Type r0 = this.c;
            if ((r0 instanceof WildcardType) == true) goto L5;
            return;
        L5:
            WildcardType r1 = (WildcardType) r0;
            Type[] r2 = r9.getUpperBounds();
            Type[] r3 = r1.getUpperBounds();
            Type[] r4 = r9.getLowerBounds();
            Type[] r5 = r1.getLowerBounds();
            int r6 = 0;
            if (r2.length == r3.length) goto L8;
        L10:
            boolean r7 = false;
        L11:
            o.l(r7, "Incompatible type: %s vs. %s", r9, this.c);
            int r10 = 0;
        L13:
            if (r10 >= r2.length) goto L16;
            e.a(this.b, r2[r10], r3[r10]);
            r10 = r10 + 1;
        L16:
            if (r6 >= r4.length) goto L18;
            e.a(this.b, r4[r6], r5[r6]);
            r6 = r6 + 1;
            goto L16
        L18:
            return;
        L8:
            if (r4.length != r5.length) goto L10;
            r7 = true;
            goto L11
        }
    }

    private static final class b extends g {
        private final Map<d, Type> b;

        private b() {
            this.b = Maps.p();
        }

        static ImmutableMap<d, Type> g(Type r3) {
            o.p(r3);
            b r0 = new b();
            r0.a(new Type[]{r3});
            return ImmutableMap.copyOf(r0.b);
        }

        private void h(d r3, Type r4) {
            if (this.b.containsKey(r3) == false) goto L5;
            return;
        L5:
            Type r0 = r4;
        L6:
            if (r0 == null) goto L13;
            if (r3.a(r0) == true) goto L9;
            r0 = this.b.get(d.c(r0));
        L9:
            if (r4 == null) goto L11;
            r4 = this.b.remove(d.c(r4));
            goto L9
        L11:
            return;
        L13:
            this.b.put(r3, r4);
        }

        @Override // com.google.common.reflect.g
        void b(Class<?> r4) {
            a(new Type[]{r4.getGenericSuperclass()});
            a(r4.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.g
        void d(ParameterizedType r9) {
            Class r0 = (Class) r9.getRawType();
            TypeVariable[] r1 = r0.getTypeParameters();
            Type[] r2 = r9.getActualTypeArguments();
            if (r1.length != r2.length) goto L5;
            boolean r3 = true;
        L6:
            o.v(r3);
            int r4 = 0;
        L8:
            if (r4 >= r1.length) goto L10;
            h(new d(r1[r4]), r2[r4]);
            r4 = r4 + 1;
            goto L8
        L10:
            a(new Type[]{r0});
            a(new Type[]{r9.getOwnerType()});
            return;
        L5:
            r3 = false;
            goto L6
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

    private static class c {
        private final ImmutableMap<d, Type> a;

        class a extends c {
            final /* synthetic */ TypeVariable b;
            final /* synthetic */ c c;

            a(c r1, TypeVariable r2, c r3) {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.google.common.reflect.e.c
            public Type b(TypeVariable<?> r3, c r4) {
                if (r3.getGenericDeclaration().equals(this.b.getGenericDeclaration()) == false) goto L6;
                return r3;
            L6:
                return this.c.b(r3, r4);
            }
        }

        c() {
            this.a = ImmutableMap.of();
        }

        private c(ImmutableMap<d, Type> r1) {
            this.a = r1;
        }

        final Type a(TypeVariable<?> r2) {
            return b(r2, new a(this, r2, this));
        }

        Type b(TypeVariable<?> r4, c r5) {
            Type r0 = this.a.get(new d(r4));
            a r1 = null;
            if (r0 != null) goto L15;
            Type[] r2 = r4.getBounds();
            if (r2.length != 0) goto L7;
            return r4;
        L7:
            Type[] r6 = e.c(new e(r5, r1), r2);
            if (Types.b.a == false) goto L13;
            if (Arrays.equals(r2, r6) == false) goto L13;
            return r4;
        L13:
            return Types.k(r4.getGenericDeclaration(), r4.getName(), r6);
        L15:
            return new e(r5, r1).j(r0);
        }

        final c c(Map<d, ? extends Type> r6) {
            ImmutableMap.b r0 = ImmutableMap.builder();
            r0.j(this.a);
            Iterator<Map.Entry<d, ? extends Type>> r7 = r6.entrySet().iterator();
        L4:
            if (r7.hasNext() == false) goto L7;
            Map.Entry<d, ? extends Type> r1 = r7.next();
            d r2 = r1.getKey();
            Type r3 = r1.getValue();
            o.k(!r2.a(r3), "Type variable %s bound to itself", r2);
            r0.g(r2, r3);
            goto L4
        L7:
            return new c(r0.d());
        }
    }

    static final class d {
        private final TypeVariable<?> a;

        d(TypeVariable<?> r1) {
            this.a = (TypeVariable) o.p(r1);
        }

        private boolean b(TypeVariable<?> r3) {
            if (this.a.getGenericDeclaration().equals(r3.getGenericDeclaration()) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.a.getName().equals(r3.getName()) == false) goto L7;
            return true;
        }

        @CheckForNull
        static d c(Type r1) {
            if ((r1 instanceof TypeVariable) == true) goto L5;
            return null;
        L5:
            return new d((TypeVariable) r1);
        }

        boolean a(Type r2) {
            if ((r2 instanceof TypeVariable) == true) goto L5;
            return false;
        L5:
            return b((TypeVariable) r2);
        }

        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof d) == true) goto L5;
            return false;
        L5:
            return b(((d) r2).a);
        }

        public int hashCode() {
            return l.b(new Object[]{this.a.getGenericDeclaration(), this.a.getName()});
        }

        public String toString() {
            return this.a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.e$e, reason: collision with other inner class name */
    private static class C0378e {
        static final C0378e b = null;
        private final AtomicInteger a;

        /* JADX INFO: renamed from: com.google.common.reflect.e$e$a */
        class a extends C0378e {
            final /* synthetic */ TypeVariable c;

            a(C0378e r1, AtomicInteger r2, TypeVariable r3) {
                this.c = r3;
                super(r2, null);
            }

            @Override // com.google.common.reflect.e.C0378e
            TypeVariable<?> b(Type[] r3) {
                LinkedHashSet r0 = new LinkedHashSet(Arrays.asList(r3));
                r0.addAll(Arrays.asList(this.c.getBounds()));
                if (r0.size() <= 1) goto L6;
                r0.remove(Object.class);
            L6:
                return super.b((Type[]) r0.toArray(new Type[0]));
            }
        }

        static {
            b = new C0378e();
        }

        private C0378e() {
            this(new AtomicInteger());
        }

        private C0378e(AtomicInteger r1) {
            this.a = r1;
        }

        /* synthetic */ C0378e(AtomicInteger r1, a r2) {
            this(r1);
        }

        @CheckForNull
        private Type c(@CheckForNull Type r1) {
            if (r1 != null) goto L6;
            return null;
        L6:
            return a(r1);
        }

        private C0378e d(TypeVariable<?> r3) {
            return new a(this, this.a, r3);
        }

        private C0378e e() {
            return new C0378e(this.a);
        }

        final Type a(Type r7) {
            o.p(r7);
            if ((r7 instanceof Class) == false) goto L6;
            return r7;
        L6:
            if ((r7 instanceof TypeVariable) == false) goto L9;
            return r7;
        L9:
            if ((r7 instanceof GenericArrayType) == false) goto L13;
            return Types.j(e().a(((GenericArrayType) r7).getGenericComponentType()));
        L13:
            if ((r7 instanceof ParameterizedType) == false) goto L21;
            ParameterizedType r8 = (ParameterizedType) r7;
            Class r0 = (Class) r8.getRawType();
            TypeVariable<?>[] r1 = r0.getTypeParameters();
            Type[] r2 = r8.getActualTypeArguments();
            int r3 = 0;
        L16:
            if (r3 >= r2.length) goto L19;
            r2[r3] = d(r1[r3]).a(r2[r3]);
            r3 = r3 + 1;
            goto L16
        L19:
            return Types.m(e().c(r8.getOwnerType()), r0, r2);
        L21:
            if ((r7 instanceof WildcardType) == false) goto L27;
            WildcardType r4 = (WildcardType) r7;
            if (r4.getLowerBounds().length == 0) goto L25;
            return r7;
        L25:
            return b(r4.getUpperBounds());
        L27:
            throw new AssertionError("must have been one of the known types");
        }

        TypeVariable<?> b(Type[] r5) {
            int r0 = this.a.incrementAndGet();
            String r1 = i.f('&').e(r5);
            StringBuilder r3 = new StringBuilder(String.valueOf(r1).length() + 33);
            r3.append("capture#");
            r3.append(r0);
            r3.append("-of ? extends ");
            r3.append(r1);
            return Types.k(C0378e.class, r3.toString(), r5);
        }
    }

    public e() {
        this.a = new c();
    }

    private e(c r1) {
        this.a = r1;
    }

    /* synthetic */ e(c r1, a r2) {
        this(r1);
    }

    static /* synthetic */ void a(Map r0, Type r1, Type r2) {
        g(r0, r1, r2);
    }

    static /* synthetic */ Object b(Class r0, Object r1) {
        return e(r0, r1);
    }

    static /* synthetic */ Type[] c(e r0, Type[] r1) {
        return r0.k(r1);
    }

    static e d(Type r1) {
        return new e().o(b.g(r1));
    }

    private static <T> T e(Class<T> r3, Object r4) {
        return r3.cast(r4);
    L4:
        String r5 = String.valueOf(r4);
        String r6 = r3.getSimpleName();
        StringBuilder r2 = new StringBuilder((r5.length() + 10) + r6.length());
        r2.append(r5);
        r2.append(" is not a ");
        r2.append(r6);
        throw new IllegalArgumentException(r2.toString());
    }

    static e f(Type r1) {
        Type r2 = C0378e.b.a(r1);
        return new e().o(b.g(r2));
    }

    private static void g(Map<d, Type> r1, Type r2, Type r3) {
        if (r2.equals(r3) == false) goto L5;
        return;
    L5:
        new a(r1, r3).a(new Type[]{r2});
    }

    private Type h(GenericArrayType r1) {
        return Types.j(j(r1.getGenericComponentType()));
    }

    private ParameterizedType i(ParameterizedType r3) {
        Type r0 = r3.getOwnerType();
        if (r0 != null) goto L5;
        Type r1 = null;
    L6:
        Type r2 = j(r3.getRawType());
        Class r4 = (Class) r2;
        return Types.m(r1, r4, k(r3.getActualTypeArguments()));
    L5:
        r1 = j(r0);
        goto L6
    }

    private Type[] k(Type[] r4) {
        Type[] r0 = new Type[r4.length];
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L6;
        r0[r1] = j(r4[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    private WildcardType m(WildcardType r3) {
        Type[] r0 = r3.getLowerBounds();
        Type[] r4 = r3.getUpperBounds();
        return new Types.WildcardTypeImpl(k(r0), k(r4));
    }

    public Type j(Type r2) {
        o.p(r2);
        if ((r2 instanceof TypeVariable) == false) goto L7;
        return this.a.a((TypeVariable) r2);
    L7:
        if ((r2 instanceof ParameterizedType) == false) goto L11;
        return i((ParameterizedType) r2);
    L11:
        if ((r2 instanceof GenericArrayType) == false) goto L15;
        return h((GenericArrayType) r2);
    L15:
        if ((r2 instanceof WildcardType) == true) goto L17;
        return r2;
    L17:
        return m((WildcardType) r2);
    }

    Type[] l(Type[] r3) {
        int r0 = 0;
    L4:
        if (r0 >= r3.length) goto L6;
        r3[r0] = j(r3[r0]);
        r0 = r0 + 1;
        goto L4
    L6:
        return r3;
    }

    public e n(Type r2, Type r3) {
        HashMap r0 = Maps.p();
        g(r0, (Type) o.p(r2), (Type) o.p(r3));
        return o(r0);
    }

    e o(Map<d, ? extends Type> r3) {
        return new e(this.a.c(r3));
    }
}
