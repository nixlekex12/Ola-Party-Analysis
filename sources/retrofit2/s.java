package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;
import okio.Buffer;

/* JADX INFO: loaded from: classes12.dex */
final class s {
    static final Type[] a = null;

    private static final class a implements GenericArrayType {
        private final Type a;

        a(Type r1) {
            this.a = r1;
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof GenericArrayType) == true) goto L5;
        L7:
            return false;
        L5:
            if (s.e(this, (GenericArrayType) r2) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return s.q(this.a) + "[]";
        }
    }

    private static final class b implements ParameterizedType {
        private final Type a;
        private final Type b;
        private final Type[] c;

        b(@Nullable Type r5, Type r6, Type... r7) {
            int r1 = 0;
            if ((r6 instanceof Class) == false) goto L16;
            boolean r0 = true;
            if (r5 != null) goto L7;
            boolean r2 = true;
        L9:
            if (((Class) r6).getEnclosingClass() == null) goto L12;
            r0 = false;
        L12:
            if (r2 == r0) goto L16;
            throw new IllegalArgumentException();
        L7:
            r2 = false;
        L16:
            int r3 = r7.length;
        L17:
            if (r1 >= r3) goto L19;
            Type r4 = r7[r1];
            s.b(r4, "typeArgument == null");
            s.c(r4);
            r1 = r1 + 1;
            goto L17
        L19:
            this.a = r5;
            this.b = r6;
            this.c = (Type[]) r7.clone();
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof ParameterizedType) == true) goto L5;
        L7:
            return false;
        L5:
            if (s.e(this, (ParameterizedType) r2) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.b;
        }

        public int hashCode() {
            int r0 = Arrays.hashCode(this.c) ^ this.b.hashCode();
            Type r1 = this.a;
            if (r1 == null) goto L5;
            int r2 = r1.hashCode();
        L7:
            return r0 ^ r2;
        L5:
            r2 = 0;
            goto L7
        }

        public String toString() {
            Type[] r0 = this.c;
            if (r0.length == 0) goto L5;
            int r2 = 1;
            StringBuilder r1 = new StringBuilder((r0.length + 1) * 30);
            r1.append(s.q(this.b));
            r1.append("<");
            r1.append(s.q(this.c[0]));
        L8:
            if (r2 >= this.c.length) goto L10;
            r1.append(", ");
            r1.append(s.q(this.c[r2]));
            r2 = r2 + 1;
            goto L8
        L10:
            r1.append(">");
            return r1.toString();
        L5:
            return s.q(this.b);
        }
    }

    private static final class c implements WildcardType {
        private final Type a;
        private final Type b;

        c(Type[] r5, Type[] r6) {
            if (r6.length > 1) goto L18;
            if (r5.length != 1) goto L16;
            if (r6.length != 1) goto L13;
            Type r1 = r6[0];
            r1.getClass();
            s.c(r1);
            if (r5[0] != Object.class) goto L12;
            this.b = r6[0];
            this.a = Object.class;
            return;
        L12:
            throw new IllegalArgumentException();
        L13:
            Type r7 = r5[0];
            r7.getClass();
            s.c(r7);
            this.b = null;
            this.a = r5[0];
            return;
        L16:
            throw new IllegalArgumentException();
        L18:
            throw new IllegalArgumentException();
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof WildcardType) == true) goto L5;
        L7:
            return false;
        L5:
            if (s.e(this, (WildcardType) r2) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type r0 = this.b;
            if (r0 == null) goto L6;
            return new Type[]{r0};
        L6:
            return s.a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.a};
        }

        public int hashCode() {
            Type r0 = this.b;
            if (r0 == null) goto L5;
            int r1 = r0.hashCode() + 31;
        L7:
            return r1 ^ (this.a.hashCode() + 31);
        L5:
            r1 = 1;
            goto L7
        }

        public String toString() {
            if (this.b == null) goto L8;
            StringBuilder r0 = new StringBuilder();
            r0.append("? super ");
            Type r1 = this.b;
        L5:
            r0.append(s.q(r1));
            return r0.toString();
        L8:
            if (this.a != Object.class) goto L11;
            return "?";
        L11:
            r0 = new StringBuilder();
            r0.append("? extends ");
            r1 = this.a;
            goto L5
        }
    }

    static {
        a = new Type[0];
    }

    static ResponseBody a(ResponseBody r4) throws IOException {
        Buffer r0 = new Buffer();
        r4.source().readAll(r0);
        return ResponseBody.create(r4.contentType(), r4.contentLength(), r0);
    }

    static <T> T b(@Nullable T r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }

    static void c(Type r1) {
        if ((r1 instanceof Class) == true) goto L5;
        return;
    L5:
        if (((Class) r1).isPrimitive() == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException();
    }

    private static Class<?> d(TypeVariable<?> r1) {
        GenericDeclaration r2 = r1.getGenericDeclaration();
        if ((r2 instanceof Class) == true) goto L7;
        return null;
    L7:
        return (Class) r2;
    }

    static boolean e(Type r4, Type r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r4 instanceof Class) == false) goto L10;
        return r4.equals(r5);
    L10:
        if ((r4 instanceof ParameterizedType) == false) goto L27;
        if ((r5 instanceof ParameterizedType) == true) goto L14;
        return false;
    L14:
        ParameterizedType r6 = (ParameterizedType) r4;
        ParameterizedType r7 = (ParameterizedType) r5;
        Type r1 = r6.getOwnerType();
        Type r3 = r7.getOwnerType();
        if (r1 == r3) goto L20;
        if (r1 != null) goto L18;
    L24:
        return false;
    L18:
        if (r1.equals(r3) == false) goto L24;
    L20:
        if (r6.getRawType().equals(r7.getRawType()) == false) goto L24;
        if (Arrays.equals(r6.getActualTypeArguments(), r7.getActualTypeArguments()) == false) goto L24;
        return true;
    L27:
        if ((r4 instanceof GenericArrayType) == false) goto L34;
        if ((r5 instanceof GenericArrayType) == true) goto L32;
        return false;
    L32:
        return e(((GenericArrayType) r4).getGenericComponentType(), ((GenericArrayType) r5).getGenericComponentType());
    L34:
        if ((r4 instanceof WildcardType) == false) goto L46;
        if ((r5 instanceof WildcardType) == true) goto L38;
        return false;
    L38:
        WildcardType r8 = (WildcardType) r4;
        WildcardType r9 = (WildcardType) r5;
        if (Arrays.equals(r8.getUpperBounds(), r9.getUpperBounds()) == true) goto L41;
    L43:
        return false;
    L41:
        if (Arrays.equals(r8.getLowerBounds(), r9.getLowerBounds()) == false) goto L43;
        return true;
    L46:
        if ((r4 instanceof TypeVariable) == true) goto L48;
        return false;
    L48:
        if ((r5 instanceof TypeVariable) == true) goto L50;
        return false;
    L50:
        TypeVariable r10 = (TypeVariable) r4;
        TypeVariable r11 = (TypeVariable) r5;
        if (r10.getGenericDeclaration() == r11.getGenericDeclaration()) goto L53;
    L55:
        return false;
    L53:
        if (r10.getName().equals(r11.getName()) == false) goto L55;
        return true;
    }

    static Type f(Type r1) {
        if ((r1 instanceof ParameterizedType) == false) goto L7;
        return h(0, (ParameterizedType) r1);
    L7:
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }

    static Type g(Type r3, Class<?> r4, Class<?> r5) {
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
        return g(r4.getGenericInterfaces()[r0], r6[r0], r5);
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
        return g(r4.getGenericSuperclass(), r7, r5);
    L24:
        return r4.getGenericSuperclass();
    }

    static Type h(int r4, ParameterizedType r5) {
        Type[] r0 = r5.getActualTypeArguments();
        if (r4 < 0) goto L11;
        if (r4 >= r0.length) goto L11;
        Type r6 = r0[r4];
        if ((r6 instanceof WildcardType) == true) goto L9;
        return r6;
    L9:
        return ((WildcardType) r6).getUpperBounds()[0];
    L11:
        throw new IllegalArgumentException("Index " + r4 + " not in range [0," + r0.length + ") for " + r5);
    }

    static Class<?> i(Type r3) {
        b(r3, "type == null");
        if ((r3 instanceof Class) == false) goto L7;
        return (Class) r3;
    L7:
        if ((r3 instanceof ParameterizedType) == false) goto L15;
        Type r4 = ((ParameterizedType) r3).getRawType();
        if ((r4 instanceof Class) == false) goto L13;
        return (Class) r4;
    L13:
        throw new IllegalArgumentException();
    L15:
        if ((r3 instanceof GenericArrayType) == false) goto L19;
        return Array.newInstance(i(((GenericArrayType) r3).getGenericComponentType()), 0).getClass();
    L19:
        if ((r3 instanceof TypeVariable) == false) goto L23;
        return Object.class;
    L23:
        if ((r3 instanceof WildcardType) == false) goto L27;
        return i(((WildcardType) r3).getUpperBounds()[0]);
    L27:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r3 + "> is of type " + r3.getClass().getName());
    }

    static Type j(Type r1, Class<?> r2, Class<?> r3) {
        if (r3.isAssignableFrom(r2) == false) goto L7;
        return n(r1, r2, g(r1, r2, r3));
    L7:
        throw new IllegalArgumentException();
    }

    static boolean k(@Nullable Type r5) {
        if ((r5 instanceof Class) == false) goto L6;
        return false;
    L6:
        if ((r5 instanceof ParameterizedType) == false) goto L15;
        Type[] r6 = ((ParameterizedType) r5).getActualTypeArguments();
        int r0 = r6.length;
        int r3 = 0;
    L8:
        if (r3 >= r0) goto L13;
        if (k(r6[r3]) == true) goto L11;
        r3 = r3 + 1;
        goto L8
    L11:
        return true;
    L13:
        return false;
    L15:
        if ((r5 instanceof GenericArrayType) == false) goto L19;
        return k(((GenericArrayType) r5).getGenericComponentType());
    L19:
        if ((r5 instanceof TypeVariable) == false) goto L22;
        return true;
    L22:
        if ((r5 instanceof WildcardType) == false) goto L24;
        return true;
    L24:
        if (r5 != null) goto L26;
        String r1 = "null";
    L28:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r5 + "> is of type " + r1);
    L26:
        r1 = r5.getClass().getName();
        goto L28
    }

    private static int l(Object[] r2, Object r3) {
        int r0 = 0;
    L4:
        if (r0 >= r2.length) goto L10;
        if (r3.equals(r2[r0]) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L10:
        throw new NoSuchElementException();
    }

    static boolean m(Annotation[] r4, Class<? extends Annotation> r5) {
        int r0 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r5.isInstance(r4[r2]) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    static Type n(Type r8, Class<?> r9, Type r10) {
    L3:
        if ((r10 instanceof TypeVariable) == false) goto L9;
        TypeVariable r11 = (TypeVariable) r10;
        Type r0 = o(r8, r9, r11);
        if (r0 == r11) goto L6;
        Type r12 = r0;
        goto L3
    L6:
        return r0;
    L9:
        if ((r12 instanceof Class) == false) goto L18;
        Class r1 = (Class) r12;
        if (r1.isArray() == false) goto L18;
        Class<?> r13 = r1.getComponentType();
        Type r14 = n(r8, r9, r13);
        if (r13 != r14) goto L16;
        return r1;
    L16:
        return new a(r14);
    L18:
        if ((r12 instanceof GenericArrayType) == false) goto L24;
        GenericArrayType r15 = (GenericArrayType) r12;
        Type r2 = r15.getGenericComponentType();
        Type r16 = n(r8, r9, r2);
        if (r2 != r16) goto L23;
        return r15;
    L23:
        return new a(r16);
    L24:
        int r3 = 0;
        if ((r12 instanceof ParameterizedType) == false) goto L41;
        ParameterizedType r17 = (ParameterizedType) r12;
        Type r4 = r17.getOwnerType();
        Type r5 = n(r8, r9, r4);
        if (r5 == r4) goto L29;
        boolean r6 = true;
    L30:
        Type[] r7 = r17.getActualTypeArguments();
        int r18 = r7.length;
    L31:
        if (r3 >= r18) goto L38;
        Type r19 = n(r8, r9, r7[r3]);
        if (r19 == r7[r3]) goto L37;
        if (r6 == true) goto L36;
        r7 = (Type[]) r7.clone();
        r6 = true;
    L36:
        r7[r3] = r19;
    L37:
        r3 = r3 + 1;
        goto L31
    L38:
        if (r6 == true) goto L40;
        return r17;
    L40:
        return new b(r5, r17.getRawType(), r7);
    L29:
        r6 = false;
        goto L30
    L41:
        boolean r20 = r12 instanceof WildcardType;
        Type r110 = r12;
        if (r20 == false) goto L57;
        WildcardType r111 = (WildcardType) r12;
        Type[] r21 = r111.getLowerBounds();
        Type[] r22 = r111.getUpperBounds();
        if (r21.length != 1) goto L49;
        Type r23 = n(r8, r9, r21[0]);
        r110 = r111;
        if (r23 == r21[0]) goto L57;
        return new c(new Type[]{Object.class}, new Type[]{r23});
    L49:
        r110 = r111;
        if (r22.length != 1) goto L57;
        Type r24 = n(r8, r9, r22[0]);     // Catch: Throwable -> L58
        r110 = r111;
        if (r24 == r22[0]) goto L57;
        return new c(new Type[]{r24}, a);
    L58:
        th = move-exception;
        throw th;
    L57:
        return r110;
    }

    private static Type o(Type r1, Class<?> r2, TypeVariable<?> r3) {
        Class<?> r0 = d(r3);
        if (r0 != null) goto L5;
        return r3;
    L5:
        Type r4 = g(r1, r2, r0);
        if ((r4 instanceof ParameterizedType) == false) goto L9;
        int r5 = l(r0.getTypeParameters(), r3);
        return ((ParameterizedType) r4).getActualTypeArguments()[r5];
    L9:
        return r3;
    }

    static void p(Throwable r1) {
        if ((r1 instanceof VirtualMachineError) == true) goto L14;
        if ((r1 instanceof ThreadDeath) == true) goto L12;
        if ((r1 instanceof LinkageError) == true) goto L10;
        return;
    L10:
        throw ((LinkageError) r1);
    L12:
        throw ((ThreadDeath) r1);
    L14:
        throw ((VirtualMachineError) r1);
    }

    static String q(Type r1) {
        if ((r1 instanceof Class) == false) goto L6;
        return ((Class) r1).getName();
    L6:
        return r1.toString();
    }

    static <T> void r(Class<T> r1) {
        if (r1.isInterface() == false) goto L10;
        if (r1.getInterfaces().length > 0) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("API interfaces must not extend other interfaces.");
    L10:
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }
}
