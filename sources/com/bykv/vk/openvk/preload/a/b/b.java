package com.bykv.vk.openvk.preload.a.b;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    static final Type[] a = null;

    static final class a implements Serializable, GenericArrayType {
        private final Type a;

        public a(Type r1) {
            this.a = b.a(r1);
        }

        public final boolean equals(Object r2) {
            if ((r2 instanceof GenericArrayType) == true) goto L5;
            return false;
        L5:
            if (b.a(this, (GenericArrayType) r2) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.a;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return b.c(this.a) + "[]";
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.b$b, reason: collision with other inner class name */
    static final class C0188b implements Serializable, ParameterizedType {
        private final Type a;
        private final Type b;
        private final Type[] c;

        public C0188b(Type r5, Type r6, Type... r7) {
            int r1 = 0;
            if ((r6 instanceof Class) == false) goto L16;
            Class r0 = (Class) r6;
            boolean r3 = true;
            if (Modifier.isStatic(r0.getModifiers()) == false) goto L7;
        L10:
            boolean r2 = true;
        L11:
            if (r5 != null) goto L15;
            if (r2 == true) goto L15;
            r3 = false;
        L15:
            com.bykv.vk.openvk.preload.a.b.a.a(r3);
            goto L16
        L7:
            if (r0.getEnclosingClass() == null) goto L10;
            r2 = false;
        L16:
            if (r5 != null) goto L18;
            Type r8 = null;
        L19:
            this.a = r8;
            this.b = b.a(r6);
            Type[] r9 = (Type[]) r7.clone();
            this.c = r9;
            int r10 = r9.length;
        L20:
            if (r1 >= r10) goto L22;
            com.bykv.vk.openvk.preload.a.b.a.a(this.c[r1]);
            b.e(this.c[r1]);
            Type[] r11 = this.c;
            r11[r1] = b.a(r11[r1]);
            r1 = r1 + 1;
            goto L20
        L22:
            return;
        L18:
            r8 = b.a(r5);
            goto L19
        }

        public final boolean equals(Object r2) {
            if ((r2 instanceof ParameterizedType) == true) goto L5;
            return false;
        L5:
            if (b.a(this, (ParameterizedType) r2) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return this.a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.b;
        }

        public final int hashCode() {
            return (Arrays.hashCode(this.c) ^ this.b.hashCode()) ^ b.a(this.a);
        }

        public final String toString() {
            int r0 = this.c.length;
            if (r0 == 0) goto L5;
            StringBuilder r1 = new StringBuilder((r0 + 1) * 30);
            r1.append(b.c(this.b));
            r1.append("<");
            r1.append(b.c(this.c[0]));
            int r2 = 1;
        L7:
            if (r2 >= r0) goto L9;
            r1.append(", ");
            r1.append(b.c(this.c[r2]));
            r2 = r2 + 1;
            goto L7
        L9:
            r1.append(">");
            return r1.toString();
        L5:
            return b.c(this.b);
        }
    }

    static final class c implements Serializable, WildcardType {
        private final Type a;
        private final Type b;

        public c(Type[] r5, Type[] r6) {
            boolean r2 = true;
            if (r6.length > 1) goto L5;
            boolean r1 = true;
        L6:
            com.bykv.vk.openvk.preload.a.b.a.a(r1);
            if (r5.length != 1) goto L9;
            boolean r3 = true;
        L10:
            com.bykv.vk.openvk.preload.a.b.a.a(r3);
            if (r6.length != 1) goto L18;
            com.bykv.vk.openvk.preload.a.b.a.a(r6[0]);
            b.e(r6[0]);
            if (r5[0] == Object.class) goto L16;
            r2 = false;
        L16:
            com.bykv.vk.openvk.preload.a.b.a.a(r2);
            this.b = b.a(r6[0]);
            this.a = Object.class;
            return;
        L18:
            com.bykv.vk.openvk.preload.a.b.a.a(r5[0]);
            b.e(r5[0]);
            this.b = null;
            this.a = b.a(r5[0]);
            return;
        L9:
            r3 = false;
            goto L10
        L5:
            r1 = false;
            goto L6
        }

        public final boolean equals(Object r2) {
            if ((r2 instanceof WildcardType) == true) goto L5;
            return false;
        L5:
            if (b.a(this, (WildcardType) r2) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type r0 = this.b;
            if (r0 == null) goto L7;
            return new Type[]{r0};
        L7:
            return b.a;
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.a};
        }

        public final int hashCode() {
            Type r0 = this.b;
            if (r0 == null) goto L5;
            int r1 = r0.hashCode() + 31;
        L7:
            return r1 ^ (this.a.hashCode() + 31);
        L5:
            r1 = 1;
            goto L7
        }

        public final String toString() {
            if (this.b == null) goto L8;
            StringBuilder r0 = new StringBuilder("? super ");
            Type r1 = this.b;
        L5:
            r0.append(b.c(r1));
            return r0.toString();
        L8:
            if (this.a != Object.class) goto L11;
            return "?";
        L11:
            r0 = new StringBuilder("? extends ");
            r1 = this.a;
            goto L5
        }
    }

    static {
        a = new Type[0];
    }

    static int a(Object r0) {
        if (r0 != null) goto L4;
        return 0;
    L4:
        return r0.hashCode();
    }

    public static Type a(Type r3) {
        if ((r3 instanceof Class) == false) goto L9;
        Class r4 = (Class) r3;
        if (r4.isArray() == true) goto L7;
        return r4;
    L7:
        return new a(a(r4.getComponentType()));
    L9:
        if ((r3 instanceof ParameterizedType) == false) goto L13;
        ParameterizedType r5 = (ParameterizedType) r3;
        return new C0188b(r5.getOwnerType(), r5.getRawType(), r5.getActualTypeArguments());
    L13:
        if ((r3 instanceof GenericArrayType) == false) goto L17;
        return new a(((GenericArrayType) r3).getGenericComponentType());
    L17:
        if ((r3 instanceof WildcardType) == false) goto L20;
        WildcardType r6 = (WildcardType) r3;
        return new c(r6.getUpperBounds(), r6.getLowerBounds());
    L20:
        return r3;
    }

    public static Type a(Type r1, Class<?> r2) {
        Type r3 = b(r1, r2, Collection.class);
        if ((r3 instanceof WildcardType) == false) goto L6;
        r3 = ((WildcardType) r3).getUpperBounds()[0];
    L6:
        if ((r3 instanceof ParameterizedType) == true) goto L8;
        return Object.class;
    L8:
        return ((ParameterizedType) r3).getActualTypeArguments()[0];
    }

    private static Type a(Type r4, Class<?> r5, Class<?> r6) {
    L2:
        if (r6 == r5) goto L3;
        if (r6.isInterface() == false) goto L17;
        Class<?>[] r7 = r5.getInterfaces();
        int r0 = 0;
        int r1 = r7.length;
    L7:
        if (r0 >= r1) goto L17;
        Class<?> r2 = r7[r0];
        if (r2 == r6) goto L11;
        if (r6.isAssignableFrom(r2) == true) goto L14;
        r0 = r0 + 1;
        goto L7
    L14:
        Type r8 = r5.getGenericInterfaces()[r0];
        Class<?> r9 = r7[r0];
    L27:
        Type r3 = r8;
        r5 = r9;
        r4 = r3;
        goto L2
    L11:
        return r5.getGenericInterfaces()[r0];
    L17:
        if (r5.isInterface() == true) goto L29;
    L19:
        if (r5 == Object.class) goto L29;
        r9 = r5.getSuperclass();
        if (r9 == r6) goto L23;
        if (r6.isAssignableFrom(r9) == true) goto L26;
        r5 = r9;
        goto L19
    L26:
        r8 = r5.getGenericSuperclass();
        goto L27
    L23:
        return r5.getGenericSuperclass();
    L29:
        return r6;
    L3:
        return r4;
    }

    public static Type a(Type r1, Class<?> r2, Type r3) {
        return a(r1, r2, r3, new HashSet());
    }

    private static Type a(Type r8, Class<?> r9, Type r10, Collection<TypeVariable> r11) {
    L2:
        int r1 = 0;
        if ((r10 instanceof TypeVariable) == false) goto L26;
        TypeVariable r0 = (TypeVariable) r10;
        if (r11.contains(r0) == true) goto L6;
        r11.add(r0);
        GenericDeclaration r12 = r0.getGenericDeclaration();
        if ((r12 instanceof Class) == false) goto L10;
        Class r13 = (Class) r12;
    L11:
        if (r13 == null) goto L22;
        Type r2 = a(r8, r9, r13);
        if ((r2 instanceof ParameterizedType) == false) goto L22;
        TypeVariable[] r14 = r13.getTypeParameters();
        int r3 = r14.length;
    L15:
        if (r1 >= r3) goto L21;
        if (r0.equals(r14[r1]) == true) goto L18;
        r1 = r1 + 1;
        goto L15
    L18:
        r10 = ((ParameterizedType) r2).getActualTypeArguments()[r1];
    L23:
        if (r10 != r0) goto L2;
        return r10;
    L21:
        throw new NoSuchElementException();
    L22:
        r10 = r0;
        goto L23
    L10:
        r13 = null;
        goto L11
    L6:
        return r10;
    L26:
        if ((r10 instanceof Class) == false) goto L35;
        Class r4 = (Class) r10;
        if (r4.isArray() == false) goto L35;
        Class<?> r15 = r4.getComponentType();
        Type r16 = a(r8, r9, r15, r11);
        if (r15 != r16) goto L33;
        return r4;
    L33:
        return f(r16);
    L35:
        if ((r10 instanceof GenericArrayType) == false) goto L42;
        GenericArrayType r17 = (GenericArrayType) r10;
        Type r5 = r17.getGenericComponentType();
        Type r18 = a(r8, r9, r5, r11);
        if (r5 != r18) goto L40;
        return r17;
    L40:
        return f(r18);
    L42:
        if ((r10 instanceof ParameterizedType) == false) goto L59;
        ParameterizedType r19 = (ParameterizedType) r10;
        Type r6 = r19.getOwnerType();
        Type r7 = a(r8, r9, r6, r11);
        if (r7 == r6) goto L46;
        boolean r20 = true;
    L47:
        Type[] r21 = r19.getActualTypeArguments();
        int r22 = r21.length;
    L48:
        if (r1 >= r22) goto L55;
        Type r23 = a(r8, r9, r21[r1], r11);
        if (r23 == r21[r1]) goto L54;
        if (r20 == true) goto L53;
        r21 = (Type[]) r21.clone();
        r20 = true;
    L53:
        r21[r1] = r23;
    L54:
        r1 = r1 + 1;
        goto L48
    L55:
        if (r20 == true) goto L57;
        return r19;
    L57:
        return new C0188b(r7, r19.getRawType(), r21);
    L46:
        r20 = false;
        goto L47
    L59:
        boolean r24 = r10 instanceof WildcardType;
        Type r110 = r10;
        if (r24 == false) goto L83;
        WildcardType r111 = (WildcardType) r10;
        Type[] r25 = r111.getLowerBounds();
        Type[] r26 = r111.getUpperBounds();
        if (r25.length != 1) goto L71;
        Type r27 = a(r8, r9, r25[0], r11);
        r110 = r111;
        if (r27 == r25[0]) goto L83;
        if ((r27 instanceof WildcardType) == false) goto L68;
        Type[] r28 = ((WildcardType) r27).getLowerBounds();
    L70:
        return new c(new Type[]{Object.class}, r28);
    L68:
        r28 = new Type[]{r27};
        goto L70
    L71:
        r110 = r111;
        if (r26.length != 1) goto L83;
        Type r29 = a(r8, r9, r26[0], r11);     // Catch: Throwable -> L84
        r110 = r111;
        if (r29 == r26[0]) goto L83;
        if ((r29 instanceof WildcardType) == false) goto L80;
        Type[] r30 = ((WildcardType) r29).getUpperBounds();
    L82:
        return new c(r30, a);
    L80:
        r30 = new Type[]{r29};
    L84:
        th = move-exception;
        throw th;
    L83:
        return r110;
    }

    public static boolean a(Type r4, Object r5) {
    L3:
        if (r4 == r5) goto L4;
        if ((r4 instanceof Class) == true) goto L8;
        if ((r4 instanceof ParameterizedType) == true) goto L12;
        if ((r4 instanceof GenericArrayType) == false) goto L36;
        if ((r5 instanceof GenericArrayType) == false) goto L33;
        r4 = ((GenericArrayType) r4).getGenericComponentType();
        r5 = ((GenericArrayType) r5).getGenericComponentType();
        goto L3
    L33:
        return false;
    L36:
        if ((r4 instanceof WildcardType) == false) goto L47;
        if ((r5 instanceof WildcardType) == true) goto L40;
        return false;
    L40:
        WildcardType r6 = (WildcardType) r4;
        WildcardType r7 = (WildcardType) r5;
        if (Arrays.equals(r6.getUpperBounds(), r7.getUpperBounds()) == true) goto L43;
    L45:
        return false;
    L43:
        if (Arrays.equals(r6.getLowerBounds(), r7.getLowerBounds()) == false) goto L45;
        return true;
    L47:
        if ((r4 instanceof TypeVariable) == true) goto L49;
    L56:
        return false;
    L49:
        if ((r5 instanceof TypeVariable) == true) goto L51;
        return false;
    L51:
        TypeVariable r8 = (TypeVariable) r4;
        TypeVariable r9 = (TypeVariable) r5;
        if (r8.getGenericDeclaration() != r9.getGenericDeclaration()) goto L56;
        if (r8.getName().equals(r9.getName()) == false) goto L56;
        return true;
    L12:
        if ((r5 instanceof ParameterizedType) == true) goto L14;
        return false;
    L14:
        ParameterizedType r10 = (ParameterizedType) r4;
        ParameterizedType r11 = (ParameterizedType) r5;
        Type r1 = r10.getOwnerType();
        Type r3 = r11.getOwnerType();
        if (r1 == r3) goto L21;
        if (r1 != null) goto L18;
    L20:
        boolean r2 = false;
    L22:
        if (r2 == true) goto L24;
    L28:
        return false;
    L24:
        if (r10.getRawType().equals(r11.getRawType()) == false) goto L28;
        if (Arrays.equals(r10.getActualTypeArguments(), r11.getActualTypeArguments()) == false) goto L28;
        return true;
    L18:
        if (r1.equals(r3) == false) goto L20;
    L21:
        r2 = true;
        goto L22
    L8:
        return r4.equals(r5);
    L4:
        return true;
    }

    public static Class<?> b(Type r4) {
    L3:
        if ((r4 instanceof Class) == true) goto L5;
        if ((r4 instanceof ParameterizedType) == true) goto L8;
        if ((r4 instanceof GenericArrayType) == true) goto L13;
        if ((r4 instanceof TypeVariable) == true) goto L16;
        if ((r4 instanceof WildcardType) == false) goto L21;
        r4 = ((WildcardType) r4).getUpperBounds()[0];
        goto L3
    L21:
        if (r4 != null) goto L23;
        String r0 = "null";
    L25:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r4 + "> is of type " + r0);
    L23:
        r0 = r4.getClass().getName();
        goto L25
    L16:
        return Object.class;
    L13:
        return Array.newInstance(b(((GenericArrayType) r4).getGenericComponentType()), 0).getClass();
    L8:
        Type r5 = ((ParameterizedType) r4).getRawType();
        com.bykv.vk.openvk.preload.a.b.a.a(r5 instanceof Class);
        return (Class) r5;
    L5:
        return (Class) r4;
    }

    private static Type b(Type r1, Class<?> r2, Class<?> r3) {
        if ((r1 instanceof WildcardType) == false) goto L5;
        r1 = ((WildcardType) r1).getUpperBounds()[0];
    L5:
        com.bykv.vk.openvk.preload.a.b.a.a(r3.isAssignableFrom(r2));
        return a(r1, r2, a(r1, r2, r3));
    }

    public static Type[] b(Type r6, Class<?> r7) {
        if (r6 == Properties.class) goto L5;
        Type r8 = b(r6, r7, Map.class);
        if ((r8 instanceof ParameterizedType) == false) goto L11;
        return ((ParameterizedType) r8).getActualTypeArguments();
    L11:
        return new Type[]{Object.class, Object.class};
    L5:
        return new Type[]{String.class, String.class};
    }

    public static String c(Type r1) {
        if ((r1 instanceof Class) == false) goto L7;
        return ((Class) r1).getName();
    L7:
        return r1.toString();
    }

    public static Type d(Type r1) {
        if ((r1 instanceof GenericArrayType) == false) goto L7;
        return ((GenericArrayType) r1).getGenericComponentType();
    L7:
        return ((Class) r1).getComponentType();
    }

    static void e(Type r1) {
        if ((r1 instanceof Class) == true) goto L5;
    L8:
        boolean r2 = true;
    L9:
        com.bykv.vk.openvk.preload.a.b.a.a(r2);
        return;
    L5:
        if (((Class) r1).isPrimitive() == false) goto L8;
        r2 = false;
        goto L9
    }

    private static GenericArrayType f(Type r1) {
        return new a(r1);
    }
}
