package org.apache.commons.lang3.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.e;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public static final WildcardType a = null;

    public static class a {
        private Type[] a;
        private Type[] b;

        private a() {
        }

        /* synthetic */ a(org.apache.commons.lang3.reflect.a r1) {
            this();
        }

        public WildcardType a() {
            return new C2816b(this.a, this.b, null);
        }

        public a b(Type... r1) {
            this.a = r1;
            return this;
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.reflect.b$b, reason: collision with other inner class name */
    private static final class C2816b implements WildcardType {
        private static final Type[] c = null;
        private final Type[] a;
        private final Type[] b;

        static {
            c = new Type[0];
        }

        private C2816b(Type[] r2, Type[] r3) {
            Type[] r0 = c;
            this.a = (Type[]) ObjectUtils.a(r2, r0);
            this.b = (Type[]) ObjectUtils.a(r3, r0);
        }

        /* synthetic */ C2816b(Type[] r1, Type[] r2, org.apache.commons.lang3.reflect.a r3) {
            this(r1, r2);
        }

        public boolean equals(Object r2) {
            if (r2 != this) goto L4;
        L9:
            return true;
        L4:
            if ((r2 instanceof WildcardType) == true) goto L6;
        L8:
            return false;
        L6:
            if (b.a(this, (WildcardType) r2) == false) goto L8;
            goto L8
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return (Type[]) this.b.clone();
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return (Type[]) this.a.clone();
        }

        public int hashCode() {
            return ((Arrays.hashCode(this.a) | 18688) << 8) | Arrays.hashCode(this.b);
        }

        public String toString() {
            return b.C(this);
        }
    }

    static {
        a = F().b(new Type[]{Object.class}).a();
    }

    private static String A(ParameterizedType r4) {
        StringBuilder r0 = new StringBuilder();
        Type r1 = r4.getOwnerType();
        Class r2 = (Class) r4.getRawType();
        Type[] r5 = r4.getActualTypeArguments();
        if (r1 != null) goto L7;
        String r3 = r2.getName();
    L5:
        r0.append(r3);
        r0.append('<');
        b(r0, ", ", r5).append('>');
        return r0.toString();
    L7:
        if ((r1 instanceof Class) == false) goto L9;
        String r6 = ((Class) r1).getName();
    L10:
        r0.append(r6);
        r0.append('.');
        r3 = r2.getSimpleName();
        goto L5
    L9:
        r6 = r1.toString();
        goto L10
    }

    private static Type B(Type r2, Map<TypeVariable<?>, Type> r3) {
        if ((r2 instanceof TypeVariable) == false) goto L10;
        if (r3 == null) goto L10;
        Type r4 = r3.get(r2);
        if (r4 == null) goto L9;
        return r4;
    L9:
        throw new IllegalArgumentException("missing assignment type for type variable " + r2);
    L10:
        return r2;
    }

    public static String C(Type r1) {
        e.h(r1);
        if ((r1 instanceof Class) == false) goto L7;
        return c((Class) r1);
    L7:
        if ((r1 instanceof ParameterizedType) == false) goto L11;
        return A((ParameterizedType) r1);
    L11:
        if ((r1 instanceof WildcardType) == false) goto L15;
        return G((WildcardType) r1);
    L15:
        if ((r1 instanceof TypeVariable) == false) goto L19;
        return D((TypeVariable) r1);
    L19:
        if ((r1 instanceof GenericArrayType) == false) goto L23;
        return i((GenericArrayType) r1);
    L23:
        throw new IllegalArgumentException(ObjectUtils.d(r1));
    }

    private static String D(TypeVariable<?> r4) {
        StringBuilder r0 = new StringBuilder(r4.getName());
        Type[] r1 = r4.getBounds();
        if (r1.length <= 0) goto L10;
        if (r1.length == 1) goto L7;
    L8:
        r0.append(" extends ");
        b(r0, " & ", r4.getBounds());
        goto L10
    L7:
        if (Object.class.equals(r1[0]) == false) goto L8;
    L10:
        return r0.toString();
    }

    private static Type E(TypeVariable<?> r2, Map<TypeVariable<?>, Type> r3) {
    L2:
        Type r0 = r3.get(r2);
        if ((r0 instanceof TypeVariable) == false) goto L7;
        if (r0.equals(r2) == true) goto L7;
        r2 = (TypeVariable) r0;
    L7:
        return r0;
    }

    public static a F() {
        return new a(null);
    }

    private static String G(WildcardType r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append('?');
        Type[] r1 = r4.getLowerBounds();
        Type[] r5 = r4.getUpperBounds();
        if (r1.length <= 0) goto L6;
        r0.append(" super ");
        b(r0, " & ", r1);
    L11:
        return r0.toString();
    L6:
        if (r5.length == 1) goto L8;
    L9:
        r0.append(" extends ");
        b(r0, " & ", r5);
        goto L11
    L8:
        if (Object.class.equals(r5[0]) == true) goto L11;
        goto L9
    }

    static /* synthetic */ boolean a(WildcardType r0, Type r1) {
        return g(r0, r1);
    }

    private static StringBuilder b(StringBuilder r2, String r3, Type... r4) {
        e.f(e.d(r4));
        if (r4.length <= 0) goto L8;
        r2.append(C(r4[0]));
        int r0 = 1;
    L6:
        if (r0 >= r4.length) goto L8;
        r2.append(r3);
        r2.append(C(r4[r0]));
        r0 = r0 + 1;
    L8:
        return r2;
    }

    private static String c(Class<?> r2) {
        StringBuilder r0 = new StringBuilder();
        if (r2.getEnclosingClass() == null) goto L5;
        r0.append(c(r2.getEnclosingClass()));
        r0.append('.');
        String r1 = r2.getSimpleName();
    L6:
        r0.append(r1);
        if (r2.getTypeParameters().length <= 0) goto L10;
        r0.append('<');
        b(r0, ", ", r2.getTypeParameters());
        r0.append('>');
    L10:
        return r0.toString();
    L5:
        r1 = r2.getName();
        goto L6
    }

    private static boolean d(GenericArrayType r1, Type r2) {
        if ((r2 instanceof GenericArrayType) == true) goto L5;
    L7:
        return false;
    L5:
        if (f(r1.getGenericComponentType(), ((GenericArrayType) r2).getGenericComponentType()) == false) goto L7;
        return true;
    }

    private static boolean e(ParameterizedType r2, Type r3) {
        if ((r3 instanceof ParameterizedType) == false) goto L10;
        ParameterizedType r4 = (ParameterizedType) r3;
        if (f(r2.getRawType(), r4.getRawType()) == true) goto L7;
        return false;
    L7:
        if (f(r2.getOwnerType(), r4.getOwnerType()) == true) goto L9;
        return false;
    L9:
        return h(r2.getActualTypeArguments(), r4.getActualTypeArguments());
    L10:
        return false;
    }

    public static boolean f(Type r1, Type r2) {
        if (ObjectUtils.b(r1, r2) == false) goto L7;
        return true;
    L7:
        if ((r1 instanceof ParameterizedType) == false) goto L11;
        return e((ParameterizedType) r1, r2);
    L11:
        if ((r1 instanceof GenericArrayType) == false) goto L15;
        return d((GenericArrayType) r1, r2);
    L15:
        if ((r1 instanceof WildcardType) == true) goto L17;
        return false;
    L17:
        return g((WildcardType) r1, r2);
    }

    private static boolean g(WildcardType r3, Type r4) {
        if ((r4 instanceof WildcardType) == false) goto L11;
        WildcardType r5 = (WildcardType) r4;
        if (h(r3.getLowerBounds(), r5.getLowerBounds()) == true) goto L7;
    L9:
        return false;
    L7:
        if (h(m(r3), m(r5)) == false) goto L9;
        return true;
    L11:
        return true;
    }

    private static boolean h(Type[] r4, Type[] r5) {
        if (r4.length != r5.length) goto L13;
        int r0 = 0;
    L6:
        if (r0 >= r4.length) goto L11;
        if (f(r4[r0], r5[r0]) == false) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    L13:
        return false;
    }

    private static String i(GenericArrayType r2) {
        return String.format("%s[]", new Object[]{C(r2.getGenericComponentType())});
    }

    private static Type j(Class<?> r7, Class<?> r8) {
        if (r8.isInterface() == false) goto L23;
        Type[] r0 = r7.getGenericInterfaces();
        Type r1 = null;
        int r2 = r0.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L20;
        Type r4 = r0[r3];
        if ((r4 instanceof ParameterizedType) == false) goto L10;
        Class<?> r5 = n((ParameterizedType) r4);
    L13:
        if (s(r5, r8) == false) goto L17;
        if (v(r1, r5) == false) goto L17;
        r1 = r4;
    L17:
        r3 = r3 + 1;
        goto L5
    L10:
        if ((r4 instanceof Class) == false) goto L19;
        r5 = (Class) r4;
        goto L13
    L19:
        throw new IllegalStateException("Unexpected generic interface type found: " + r4);
    L20:
        if (r1 == null) goto L23;
        return r1;
    L23:
        return r7.getGenericSuperclass();
    }

    public static Type[] k(TypeVariable<?> r3) {
        e.i(r3, "typeVariable is null", new Object[0]);
        Type[] r4 = r3.getBounds();
        if (r4.length != 0) goto L6;
        return new Type[]{Object.class};
    L6:
        return z(r4);
    }

    public static Type[] l(WildcardType r3) {
        e.i(r3, "wildcardType is null", new Object[0]);
        Type[] r4 = r3.getLowerBounds();
        if (r4.length == 0) goto L5;
        return r4;
    L5:
        return new Type[]{null};
    }

    public static Type[] m(WildcardType r3) {
        e.i(r3, "wildcardType is null", new Object[0]);
        Type[] r4 = r3.getUpperBounds();
        if (r4.length != 0) goto L6;
        return new Type[]{Object.class};
    L6:
        return z(r4);
    }

    private static Class<?> n(ParameterizedType r3) {
        Type r4 = r3.getRawType();
        if ((r4 instanceof Class) == false) goto L7;
        return (Class) r4;
    L7:
        throw new IllegalStateException("Wait... What!? Type of rawType: " + r4);
    }

    private static Map<TypeVariable<?>, Type> o(Class<?> r1, Class<?> r2, Map<TypeVariable<?>, Type> r3) {
        if (s(r1, r2) == true) goto L7;
        return null;
    L7:
        if (r1.isPrimitive() == true) goto L9;
    L13:
        if (r3 != null) goto L15;
        HashMap r4 = new HashMap();
    L17:
        if (r2.equals(r1) == false) goto L20;
        return r4;
    L20:
        return r(j(r1, r2), r2, r4);
    L15:
        r4 = new HashMap(r3);
        goto L17
    L9:
        if (r2.isPrimitive() == true) goto L11;
        r1 = ClassUtils.h(r1);
        goto L13
    L11:
        return new HashMap();
    }

    private static Map<TypeVariable<?>, Type> p(ParameterizedType r6, Class<?> r7, Map<TypeVariable<?>, Type> r8) {
        Class<?> r0 = n(r6);
        if (s(r0, r7) == true) goto L6;
        return null;
    L6:
        Type r1 = r6.getOwnerType();
        if ((r1 instanceof ParameterizedType) == false) goto L9;
        ParameterizedType r2 = (ParameterizedType) r1;
        Map<TypeVariable<?>, Type> r9 = p(r2, n(r2), r8);
    L12:
        Type[] r10 = r6.getActualTypeArguments();
        TypeVariable<Class<?>>[] r3 = r0.getTypeParameters();
        int r4 = 0;
    L14:
        if (r4 >= r3.length) goto L20;
        Type r5 = r10[r4];
        TypeVariable<Class<?>> r11 = r3[r4];
        if (r9.containsKey(r5) == false) goto L18;
        r5 = r9.get(r5);
    L18:
        r9.put(r11, r5);
        r4 = r4 + 1;
        goto L14
    L20:
        if (r7.equals(r0) == false) goto L23;
        return r9;
    L23:
        return r(j(r0, r7), r7, r9);
    L9:
        if (r8 != null) goto L11;
        r9 = new HashMap();
        goto L12
    L11:
        r9 = new HashMap(r8);
        goto L12
    }

    public static Map<TypeVariable<?>, Type> q(Type r1, Class<?> r2) {
        return r(r1, r2, null);
    }

    private static Map<TypeVariable<?>, Type> r(Type r5, Class<?> r6, Map<TypeVariable<?>, Type> r7) {
        if ((r5 instanceof Class) == false) goto L7;
        return o((Class) r5, r6, r7);
    L7:
        if ((r5 instanceof ParameterizedType) == false) goto L11;
        return p((ParameterizedType) r5, r6, r7);
    L11:
        if ((r5 instanceof GenericArrayType) == false) goto L17;
        Type r8 = ((GenericArrayType) r5).getGenericComponentType();
        if (r6.isArray() == false) goto L16;
        r6 = r6.getComponentType();
    L16:
        return r(r8, r6, r7);
    L17:
        int r2 = 0;
        if ((r5 instanceof WildcardType) == false) goto L28;
        Type[] r9 = m((WildcardType) r5);
        int r0 = r9.length;
    L20:
        if (r2 >= r0) goto L26;
        Type r3 = r9[r2];
        if (s(r3, r6) == true) goto L24;
        r2 = r2 + 1;
        goto L20
    L24:
        return r(r3, r6, r7);
    L26:
        return null;
    L28:
        if ((r5 instanceof TypeVariable) == false) goto L38;
        Type[] r10 = k((TypeVariable) r5);
        int r1 = r10.length;
    L30:
        if (r2 >= r1) goto L36;
        Type r4 = r10[r2];
        if (s(r4, r6) == true) goto L34;
        r2 = r2 + 1;
        goto L30
    L34:
        return r(r4, r6, r7);
    L36:
        return null;
    L38:
        throw new IllegalStateException("found an unhandled type: " + r5);
    }

    private static boolean s(Type r5, Class<?> r6) {
        if (r5 != null) goto L10;
        if (r6 != null) goto L6;
        return true;
    L6:
        if (r6.isPrimitive() == false) goto L51;
        return false;
    L51:
        return true;
    L10:
        if (r6 != null) goto L13;
        return false;
    L13:
        if (r6.equals(r5) == false) goto L16;
        return true;
    L16:
        if ((r5 instanceof Class) == false) goto L20;
        return ClassUtils.e((Class) r5, r6);
    L20:
        if ((r5 instanceof ParameterizedType) == false) goto L24;
        return s(n((ParameterizedType) r5), r6);
    L24:
        if ((r5 instanceof TypeVariable) == false) goto L33;
        Type[] r7 = ((TypeVariable) r5).getBounds();
        int r2 = r7.length;
        int r3 = 0;
    L26:
        if (r3 >= r2) goto L31;
        if (s(r7[r3], r6) == true) goto L29;
        r3 = r3 + 1;
        goto L26
    L29:
        return true;
    L31:
        return false;
    L33:
        if ((r5 instanceof GenericArrayType) == false) goto L44;
        if (r6.equals(Object.class) == false) goto L37;
        return true;
    L37:
        if (r6.isArray() == true) goto L39;
    L41:
        return false;
    L39:
        if (s(((GenericArrayType) r5).getGenericComponentType(), r6.getComponentType()) == false) goto L41;
        return true;
    L44:
        if ((r5 instanceof WildcardType) == false) goto L47;
        return false;
    L47:
        throw new IllegalStateException("found an unhandled type: " + r5);
    }

    private static boolean t(Type r4, GenericArrayType r5, Map<TypeVariable<?>, Type> r6) {
        if (r4 != null) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (r5.equals(r4) == false) goto L11;
        return true;
    L11:
        Type r2 = r5.getGenericComponentType();
        if ((r4 instanceof Class) == false) goto L21;
        Class r7 = (Class) r4;
        if (r7.isArray() == true) goto L16;
    L18:
        return false;
    L16:
        if (w(r7.getComponentType(), r2, r6) == false) goto L18;
        return true;
    L21:
        if ((r4 instanceof GenericArrayType) == false) goto L25;
        return w(((GenericArrayType) r4).getGenericComponentType(), r2, r6);
    L25:
        if ((r4 instanceof WildcardType) == false) goto L34;
        Type[] r8 = m((WildcardType) r4);
        int r9 = r8.length;
        int r3 = 0;
    L27:
        if (r3 >= r9) goto L32;
        if (v(r8[r3], r5) == true) goto L30;
        r3 = r3 + 1;
        goto L27
    L30:
        return true;
    L32:
        return false;
    L34:
        if ((r4 instanceof TypeVariable) == false) goto L43;
        Type[] r10 = k((TypeVariable) r4);
        int r11 = r10.length;
        int r12 = 0;
    L36:
        if (r12 >= r11) goto L41;
        if (v(r10[r12], r5) == true) goto L39;
        r12 = r12 + 1;
        goto L36
    L39:
        return true;
    L41:
        return false;
    L43:
        if ((r4 instanceof ParameterizedType) == false) goto L46;
        return false;
    L46:
        throw new IllegalStateException("found an unhandled type: " + r4);
    }

    private static boolean u(Type r6, ParameterizedType r7, Map<TypeVariable<?>, Type> r8) {
        if (r6 != null) goto L6;
        return true;
    L6:
        if (r7 != null) goto L9;
        return false;
    L9:
        if (r7.equals(r6) == false) goto L11;
        return true;
    L11:
        Class<?> r2 = n(r7);
        Map<TypeVariable<?>, Type> r9 = r(r6, r2, null);
        if (r9 != null) goto L15;
        return false;
    L15:
        if (r9.isEmpty() == false) goto L17;
        return true;
    L17:
        Map<TypeVariable<?>, Type> r10 = p(r7, r2, r8);
        Iterator<TypeVariable<?>> r3 = r10.keySet().iterator();
    L19:
        if (r3.hasNext() == false) goto L29;
        TypeVariable<?> r4 = r3.next();
        Type r5 = E(r4, r10);
        Type r11 = E(r4, r9);
        if (r11 == null) goto L19;
        if (r5.equals(r11) == true) goto L19;
        if ((r5 instanceof WildcardType) == false) goto L28;
        if (w(r11, r5, r8) == true) goto L19;
    L28:
        return false;
    L29:
        return true;
    }

    public static boolean v(Type r1, Type r2) {
        return w(r1, r2, null);
    }

    private static boolean w(Type r1, Type r2, Map<TypeVariable<?>, Type> r3) {
        if (r2 == null) goto L25;
        if ((r2 instanceof Class) == true) goto L25;
        if ((r2 instanceof ParameterizedType) == false) goto L11;
        return u(r1, (ParameterizedType) r2, r3);
    L11:
        if ((r2 instanceof GenericArrayType) == false) goto L15;
        return t(r1, (GenericArrayType) r2, r3);
    L15:
        if ((r2 instanceof WildcardType) == false) goto L19;
        return y(r1, (WildcardType) r2, r3);
    L19:
        if ((r2 instanceof TypeVariable) == false) goto L23;
        return x(r1, (TypeVariable) r2, r3);
    L23:
        throw new IllegalStateException("found an unhandled type: " + r2);
    L25:
        return s(r1, (Class) r2);
    }

    private static boolean x(Type r6, TypeVariable<?> r7, Map<TypeVariable<?>, Type> r8) {
        if (r6 != null) goto L6;
        return true;
    L6:
        if (r7 != null) goto L9;
        return false;
    L9:
        if (r7.equals(r6) == false) goto L12;
        return true;
    L12:
        if ((r6 instanceof TypeVariable) == false) goto L20;
        Type[] r2 = k((TypeVariable) r6);
        int r3 = r2.length;
        int r4 = 0;
    L14:
        if (r4 >= r3) goto L20;
        if (x(r2[r4], r7, r8) == true) goto L17;
        r4 = r4 + 1;
        goto L14
    L17:
        return true;
    L20:
        if ((r6 instanceof Class) == false) goto L22;
    L30:
        return false;
    L22:
        if ((r6 instanceof ParameterizedType) == true) goto L30;
        if ((r6 instanceof GenericArrayType) == true) goto L30;
        if ((r6 instanceof WildcardType) == true) goto L30;
        throw new IllegalStateException("found an unhandled type: " + r6);
    }

    private static boolean y(Type r10, WildcardType r11, Map<TypeVariable<?>, Type> r12) {
        if (r10 != null) goto L6;
        return true;
    L6:
        if (r11 != null) goto L9;
        return false;
    L9:
        if (r11.equals(r10) == false) goto L11;
        return true;
    L11:
        Type[] r2 = m(r11);
        Type[] r13 = l(r11);
        if ((r10 instanceof WildcardType) == false) goto L32;
        WildcardType r14 = (WildcardType) r10;
        Type[] r3 = m(r14);
        Type[] r15 = l(r14);
        int r4 = r2.length;
        int r5 = 0;
    L14:
        if (r5 >= r4) goto L22;
        Type r6 = B(r2[r5], r12);
        int r7 = r3.length;
        int r8 = 0;
    L16:
        if (r8 >= r7) goto L21;
        if (w(r3[r8], r6, r12) == false) goto L19;
        r8 = r8 + 1;
        goto L16
    L19:
        return false;
    L21:
        r5 = r5 + 1;
        goto L14
    L22:
        int r9 = r13.length;
        int r16 = 0;
    L23:
        if (r16 >= r9) goto L31;
        Type r17 = B(r13[r16], r12);
        int r18 = r15.length;
        int r19 = 0;
    L25:
        if (r19 >= r18) goto L30;
        if (w(r17, r15[r19], r12) == false) goto L28;
        r19 = r19 + 1;
        goto L25
    L28:
        return false;
    L30:
        r16 = r16 + 1;
        goto L23
    L31:
        return true;
    L32:
        int r20 = r2.length;
        int r21 = 0;
    L33:
        if (r21 >= r20) goto L38;
        if (w(r10, B(r2[r21], r12), r12) == false) goto L36;
        r21 = r21 + 1;
        goto L33
    L36:
        return false;
    L38:
        int r22 = r13.length;
        int r23 = 0;
    L39:
        if (r23 >= r22) goto L44;
        if (w(B(r13[r23], r12), r10, r12) == false) goto L42;
        r23 = r23 + 1;
        goto L39
    L42:
        return false;
    L44:
        return true;
    }

    public static Type[] z(Type[] r9) {
        e.i(r9, "null value specified for bounds array", new Object[0]);
        if (r9.length >= 2) goto L5;
        return r9;
    L5:
        HashSet r1 = new HashSet(r9.length);
        int r2 = r9.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L20;
        Type r4 = r9[r3];
        int r5 = r9.length;
        int r6 = 0;
    L8:
        if (r6 >= r5) goto L15;
        Type r7 = r9[r6];
        if (r4 == r7) goto L14;
        if (w(r7, r4, null) == false) goto L14;
        boolean r8 = true;
    L16:
        if (r8 == true) goto L18;
        r1.add(r4);
    L18:
        r3 = r3 + 1;
    L14:
        r6 = r6 + 1;
        goto L8
    L15:
        r8 = false;
        goto L16
    L20:
        return (Type[]) r1.toArray(new Type[r1.size()]);
    }
}
