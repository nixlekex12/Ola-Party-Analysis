package com.google.gson.internal;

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

/* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public final class C$Gson$Types {
    static final Type[] EMPTY_TYPE_ARRAY = null;

    /* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types$GenericArrayTypeImpl */
    private static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        public GenericArrayTypeImpl(Type r1) {
            this.componentType = C$Gson$Types.canonicalize(r1);
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof GenericArrayType) == true) goto L5;
        L7:
            return false;
        L5:
            if (C$Gson$Types.equals(this, (GenericArrayType) r2) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return C$Gson$Types.typeToString(this.componentType) + "[]";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types$ParameterizedTypeImpl */
    private static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        public ParameterizedTypeImpl(Type r5, Type r6, Type... r7) {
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
            a.a(r3);
            goto L16
        L7:
            if (r0.getEnclosingClass() == null) goto L10;
            r2 = false;
        L16:
            if (r5 != null) goto L18;
            Type r8 = null;
        L19:
            this.ownerType = r8;
            this.rawType = C$Gson$Types.canonicalize(r6);
            Type[] r9 = (Type[]) r7.clone();
            this.typeArguments = r9;
            int r10 = r9.length;
        L20:
            if (r1 >= r10) goto L22;
            a.b(this.typeArguments[r1]);
            C$Gson$Types.checkNotPrimitive(this.typeArguments[r1]);
            Type[] r11 = this.typeArguments;
            r11[r1] = C$Gson$Types.canonicalize(r11[r1]);
            r1 = r1 + 1;
            goto L20
        L22:
            return;
        L18:
            r8 = C$Gson$Types.canonicalize(r5);
            goto L19
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof ParameterizedType) == true) goto L5;
        L7:
            return false;
        L5:
            if (C$Gson$Types.equals(this, (ParameterizedType) r2) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ C$Gson$Types.hashCodeOrZero(this.ownerType);
        }

        public String toString() {
            int r0 = this.typeArguments.length;
            if (r0 == 0) goto L5;
            StringBuilder r1 = new StringBuilder((r0 + 1) * 30);
            r1.append(C$Gson$Types.typeToString(this.rawType));
            r1.append("<");
            r1.append(C$Gson$Types.typeToString(this.typeArguments[0]));
            int r2 = 1;
        L7:
            if (r2 >= r0) goto L9;
            r1.append(", ");
            r1.append(C$Gson$Types.typeToString(this.typeArguments[r2]));
            r2 = r2 + 1;
            goto L7
        L9:
            r1.append(">");
            return r1.toString();
        L5:
            return C$Gson$Types.typeToString(this.rawType);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types$WildcardTypeImpl */
    private static final class WildcardTypeImpl implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type lowerBound;
        private final Type upperBound;

        public WildcardTypeImpl(Type[] r5, Type[] r6) {
            boolean r2 = true;
            if (r6.length > 1) goto L5;
            boolean r1 = true;
        L6:
            a.a(r1);
            if (r5.length != 1) goto L9;
            boolean r3 = true;
        L10:
            a.a(r3);
            if (r6.length != 1) goto L17;
            a.b(r6[0]);
            C$Gson$Types.checkNotPrimitive(r6[0]);
            if (r5[0] == Object.class) goto L16;
            r2 = false;
        L16:
            a.a(r2);
            this.lowerBound = C$Gson$Types.canonicalize(r6[0]);
            this.upperBound = Object.class;
            return;
        L17:
            a.b(r5[0]);
            C$Gson$Types.checkNotPrimitive(r5[0]);
            this.lowerBound = null;
            this.upperBound = C$Gson$Types.canonicalize(r5[0]);
            return;
        L9:
            r3 = false;
            goto L10
        L5:
            r1 = false;
            goto L6
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof WildcardType) == true) goto L5;
        L7:
            return false;
        L5:
            if (C$Gson$Types.equals(this, (WildcardType) r2) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type r0 = this.lowerBound;
            if (r0 == null) goto L6;
            return new Type[]{r0};
        L6:
            return C$Gson$Types.EMPTY_TYPE_ARRAY;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        public int hashCode() {
            Type r0 = this.lowerBound;
            if (r0 == null) goto L5;
            int r1 = r0.hashCode() + 31;
        L7:
            return r1 ^ (this.upperBound.hashCode() + 31);
        L5:
            r1 = 1;
            goto L7
        }

        public String toString() {
            if (this.lowerBound == null) goto L8;
            StringBuilder r0 = new StringBuilder();
            r0.append("? super ");
            Type r1 = this.lowerBound;
        L5:
            r0.append(C$Gson$Types.typeToString(r1));
            return r0.toString();
        L8:
            if (this.upperBound != Object.class) goto L11;
            return "?";
        L11:
            r0 = new StringBuilder();
            r0.append("? extends ");
            r1 = this.upperBound;
            goto L5
        }
    }

    static {
        EMPTY_TYPE_ARRAY = new Type[0];
    }

    private C$Gson$Types() {
        throw new UnsupportedOperationException();
    }

    public static GenericArrayType arrayOf(Type r1) {
        return new GenericArrayTypeImpl(r1);
    }

    public static Type canonicalize(Type r3) {
        if ((r3 instanceof Class) == false) goto L9;
        Class r4 = (Class) r3;
        if (r4.isArray() == true) goto L7;
        return r4;
    L7:
        return new GenericArrayTypeImpl(canonicalize(r4.getComponentType()));
    L9:
        if ((r3 instanceof ParameterizedType) == false) goto L13;
        ParameterizedType r5 = (ParameterizedType) r3;
        return new ParameterizedTypeImpl(r5.getOwnerType(), r5.getRawType(), r5.getActualTypeArguments());
    L13:
        if ((r3 instanceof GenericArrayType) == false) goto L17;
        return new GenericArrayTypeImpl(((GenericArrayType) r3).getGenericComponentType());
    L17:
        if ((r3 instanceof WildcardType) == false) goto L20;
        WildcardType r6 = (WildcardType) r3;
        return new WildcardTypeImpl(r6.getUpperBounds(), r6.getLowerBounds());
    L20:
        return r3;
    }

    static void checkNotPrimitive(Type r1) {
        if ((r1 instanceof Class) == true) goto L5;
    L8:
        boolean r2 = true;
    L9:
        a.a(r2);
        return;
    L5:
        if (((Class) r1).isPrimitive() == false) goto L8;
        r2 = false;
        goto L9
    }

    private static Class<?> declaringClassOf(TypeVariable<?> r1) {
        GenericDeclaration r2 = r1.getGenericDeclaration();
        if ((r2 instanceof Class) == true) goto L7;
        return null;
    L7:
        return (Class) r2;
    }

    static boolean equal(Object r0, Object r1) {
        if (r0 == r1) goto L8;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equals(r1) == false) goto L7;
    L8:
        return true;
    }

    public static boolean equals(Type r4, Type r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r4 instanceof Class) == false) goto L10;
        return r4.equals(r5);
    L10:
        if ((r4 instanceof ParameterizedType) == false) goto L24;
        if ((r5 instanceof ParameterizedType) == true) goto L14;
        return false;
    L14:
        ParameterizedType r6 = (ParameterizedType) r4;
        ParameterizedType r7 = (ParameterizedType) r5;
        if (equal(r6.getOwnerType(), r7.getOwnerType()) == true) goto L17;
    L21:
        return false;
    L17:
        if (r6.getRawType().equals(r7.getRawType()) == false) goto L21;
        if (Arrays.equals(r6.getActualTypeArguments(), r7.getActualTypeArguments()) == false) goto L21;
        return true;
    L24:
        if ((r4 instanceof GenericArrayType) == false) goto L31;
        if ((r5 instanceof GenericArrayType) == true) goto L29;
        return false;
    L29:
        return equals(((GenericArrayType) r4).getGenericComponentType(), ((GenericArrayType) r5).getGenericComponentType());
    L31:
        if ((r4 instanceof WildcardType) == false) goto L43;
        if ((r5 instanceof WildcardType) == true) goto L35;
        return false;
    L35:
        WildcardType r8 = (WildcardType) r4;
        WildcardType r9 = (WildcardType) r5;
        if (Arrays.equals(r8.getUpperBounds(), r9.getUpperBounds()) == true) goto L38;
    L40:
        return false;
    L38:
        if (Arrays.equals(r8.getLowerBounds(), r9.getLowerBounds()) == false) goto L40;
        return true;
    L43:
        if ((r4 instanceof TypeVariable) == true) goto L45;
        return false;
    L45:
        if ((r5 instanceof TypeVariable) == true) goto L47;
        return false;
    L47:
        TypeVariable r10 = (TypeVariable) r4;
        TypeVariable r11 = (TypeVariable) r5;
        if (r10.getGenericDeclaration() == r11.getGenericDeclaration()) goto L50;
    L52:
        return false;
    L50:
        if (r10.getName().equals(r11.getName()) == false) goto L52;
        return true;
    }

    public static Type getArrayComponentType(Type r1) {
        if ((r1 instanceof GenericArrayType) == false) goto L6;
        return ((GenericArrayType) r1).getGenericComponentType();
    L6:
        return ((Class) r1).getComponentType();
    }

    public static Type getCollectionElementType(Type r1, Class<?> r2) {
        Type r3 = getSupertype(r1, r2, Collection.class);
        if ((r3 instanceof WildcardType) == false) goto L6;
        r3 = ((WildcardType) r3).getUpperBounds()[0];
    L6:
        if ((r3 instanceof ParameterizedType) == true) goto L8;
        return Object.class;
    L8:
        return ((ParameterizedType) r3).getActualTypeArguments()[0];
    }

    static Type getGenericSupertype(Type r3, Class<?> r4, Class<?> r5) {
        if (r5 != r4) goto L5;
        return r3;
    L5:
        if (r5.isInterface() == false) goto L18;
        Class<?>[] r6 = r4.getInterfaces();
        int r0 = 0;
        int r1 = r6.length;
    L7:
        if (r0 >= r1) goto L18;
        Class<?> r2 = r6[r0];
        if (r2 == r5) goto L11;
        if (r5.isAssignableFrom(r2) == true) goto L15;
        r0 = r0 + 1;
        goto L7
    L15:
        return getGenericSupertype(r4.getGenericInterfaces()[r0], r6[r0], r5);
    L11:
        return r4.getGenericInterfaces()[r0];
    L18:
        if (r4.isInterface() == false) goto L20;
    L30:
        return r5;
    L20:
        if (r4 == Object.class) goto L30;
        Class<? super Object> r7 = r4.getSuperclass();
        if (r7 == r5) goto L24;
        if (r5.isAssignableFrom(r7) == true) goto L28;
        r4 = r7;
        goto L20
    L28:
        return getGenericSupertype(r4.getGenericSuperclass(), r7, r5);
    L24:
        return r4.getGenericSuperclass();
    }

    public static Type[] getMapKeyAndValueTypes(Type r6, Class<?> r7) {
        if (r6 == Properties.class) goto L5;
        Type r8 = getSupertype(r6, r7, Map.class);
        if ((r8 instanceof ParameterizedType) == false) goto L11;
        return ((ParameterizedType) r8).getActualTypeArguments();
    L11:
        return new Type[]{Object.class, Object.class};
    L5:
        return new Type[]{String.class, String.class};
    }

    public static Class<?> getRawType(Type r4) {
        if ((r4 instanceof Class) == false) goto L7;
        return (Class) r4;
    L7:
        if ((r4 instanceof ParameterizedType) == false) goto L11;
        Type r5 = ((ParameterizedType) r4).getRawType();
        a.a(r5 instanceof Class);
        return (Class) r5;
    L11:
        if ((r4 instanceof GenericArrayType) == false) goto L15;
        return Array.newInstance(getRawType(((GenericArrayType) r4).getGenericComponentType()), 0).getClass();
    L15:
        if ((r4 instanceof TypeVariable) == false) goto L19;
        return Object.class;
    L19:
        if ((r4 instanceof WildcardType) == true) goto L21;
        if (r4 != null) goto L24;
        String r0 = "null";
    L26:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r4 + "> is of type " + r0);
    L24:
        r0 = r4.getClass().getName();
        goto L26
    L21:
        return getRawType(((WildcardType) r4).getUpperBounds()[0]);
    }

    static Type getSupertype(Type r1, Class<?> r2, Class<?> r3) {
        if ((r1 instanceof WildcardType) == false) goto L5;
        r1 = ((WildcardType) r1).getUpperBounds()[0];
    L5:
        a.a(r3.isAssignableFrom(r2));
        return resolve(r1, r2, getGenericSupertype(r1, r2, r3));
    }

    static int hashCodeOrZero(Object r0) {
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    private static int indexOf(Object[] r3, Object r4) {
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (r4.equals(r3[r1]) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L9:
        throw new NoSuchElementException();
    }

    public static ParameterizedType newParameterizedTypeWithOwner(Type r1, Type r2, Type... r3) {
        return new ParameterizedTypeImpl(r1, r2, r3);
    }

    public static Type resolve(Type r1, Class<?> r2, Type r3) {
        return resolve(r1, r2, r3, new HashSet());
    }

    private static Type resolve(Type r8, Class<?> r9, Type r10, Collection<TypeVariable> r11) {
    L3:
        if ((r10 instanceof TypeVariable) == false) goto L11;
        TypeVariable r0 = (TypeVariable) r10;
        if (r11.contains(r0) == true) goto L6;
        r11.add(r0);
        r10 = resolveTypeVariable(r8, r9, r0);
        if (r10 != r0) goto L3;
        return r10;
    L6:
        return r10;
    L11:
        if ((r10 instanceof Class) == false) goto L20;
        Class r1 = (Class) r10;
        if (r1.isArray() == false) goto L20;
        Class<?> r12 = r1.getComponentType();
        Type r13 = resolve(r8, r9, r12, r11);
        if (r12 != r13) goto L18;
        return r1;
    L18:
        return arrayOf(r13);
    L20:
        if ((r10 instanceof GenericArrayType) == false) goto L26;
        GenericArrayType r14 = (GenericArrayType) r10;
        Type r2 = r14.getGenericComponentType();
        Type r15 = resolve(r8, r9, r2, r11);
        if (r2 != r15) goto L25;
        return r14;
    L25:
        return arrayOf(r15);
    L26:
        int r3 = 0;
        if ((r10 instanceof ParameterizedType) == false) goto L43;
        ParameterizedType r16 = (ParameterizedType) r10;
        Type r4 = r16.getOwnerType();
        Type r5 = resolve(r8, r9, r4, r11);
        if (r5 == r4) goto L31;
        boolean r6 = true;
    L32:
        Type[] r7 = r16.getActualTypeArguments();
        int r17 = r7.length;
    L33:
        if (r3 >= r17) goto L40;
        Type r18 = resolve(r8, r9, r7[r3], r11);
        if (r18 == r7[r3]) goto L39;
        if (r6 == true) goto L38;
        r7 = (Type[]) r7.clone();
        r6 = true;
    L38:
        r7[r3] = r18;
    L39:
        r3 = r3 + 1;
        goto L33
    L40:
        if (r6 == true) goto L42;
        return r16;
    L42:
        return newParameterizedTypeWithOwner(r5, r16.getRawType(), r7);
    L31:
        r6 = false;
        goto L32
    L43:
        boolean r19 = r10 instanceof WildcardType;
        Type r110 = r10;
        if (r19 == false) goto L59;
        WildcardType r111 = (WildcardType) r10;
        Type[] r20 = r111.getLowerBounds();
        Type[] r21 = r111.getUpperBounds();
        if (r20.length != 1) goto L51;
        Type r22 = resolve(r8, r9, r20[0], r11);
        r110 = r111;
        if (r22 == r20[0]) goto L59;
        return supertypeOf(r22);
    L51:
        r110 = r111;
        if (r21.length != 1) goto L59;
        Type r23 = resolve(r8, r9, r21[0], r11);     // Catch: Throwable -> L60
        r110 = r111;
        if (r23 == r21[0]) goto L59;
        return subtypeOf(r23);
    L60:
        th = move-exception;
        throw th;
    L59:
        return r110;
    }

    static Type resolveTypeVariable(Type r1, Class<?> r2, TypeVariable<?> r3) {
        Class<?> r0 = declaringClassOf(r3);
        if (r0 != null) goto L5;
        return r3;
    L5:
        Type r4 = getGenericSupertype(r1, r2, r0);
        if ((r4 instanceof ParameterizedType) == false) goto L9;
        int r5 = indexOf(r0.getTypeParameters(), r3);
        return ((ParameterizedType) r4).getActualTypeArguments()[r5];
    L9:
        return r3;
    }

    public static WildcardType subtypeOf(Type r2) {
        if ((r2 instanceof WildcardType) == false) goto L5;
        Type[] r3 = ((WildcardType) r2).getUpperBounds();
    L7:
        return new WildcardTypeImpl(r3, EMPTY_TYPE_ARRAY);
    L5:
        r3 = new Type[]{r2};
        goto L7
    }

    public static WildcardType supertypeOf(Type r4) {
        if ((r4 instanceof WildcardType) == false) goto L5;
        Type[] r5 = ((WildcardType) r4).getLowerBounds();
    L7:
        return new WildcardTypeImpl(new Type[]{Object.class}, r5);
    L5:
        r5 = new Type[]{r4};
        goto L7
    }

    public static String typeToString(Type r1) {
        if ((r1 instanceof Class) == false) goto L6;
        return ((Class) r1).getName();
    L6:
        return r1.toString();
    }
}
