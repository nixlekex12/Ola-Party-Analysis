package kotlinx.serialization.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Polymorphic;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i1 {
    private static final Object a(Class<?> r2) {
        Field r3 = r2.getDeclaredField("Companion");     // Catch: Throwable -> L5
        r3.setAccessible(true);     // Catch: Throwable -> L5
        return r3.get(null);
    L8:
        return null;
    }

    @Nullable
    public static final <T> kotlinx.serialization.c<T> b(@NotNull kotlin.reflect.c<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return d(r1, new kotlinx.serialization.c[0]);
    }

    @Nullable
    public static final <T> kotlinx.serialization.c<T> c(@NotNull Class<T> r8, @NotNull kotlinx.serialization.c<Object>... r9) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "args");
        if (r8.isEnum() == false) goto L9;
        if (j(r8) == false) goto L9;
        return e(r8);
    L9:
        if (r8.isInterface() == false) goto L13;
        kotlinx.serialization.c<T> r0 = g(r8);
        if (r0 == null) goto L13;
        return r0;
    L13:
        kotlinx.serialization.c<T> r10 = h(r8, (kotlinx.serialization.c[]) Arrays.copyOf(r9, r9.length));
        if (r10 == null) goto L16;
        return r10;
    L16:
        kotlinx.serialization.c<T> r11 = f(r8);
        if (r11 == null) goto L48;
        return r11;
    L48:
        Class<?>[] r1 = r8.getDeclaredClasses();     // Catch: NoSuchFieldException -> L40
        Intrinsics.checkNotNullExpressionValue(r1, "declaredClasses");     // Catch: NoSuchFieldException -> L40
        int r2 = r1.length;     // Catch: NoSuchFieldException -> L40
        int r3 = 0;
        Class<?> r4 = null;
        boolean r5 = false;
    L21:
        if (r3 >= r2) goto L28;
        Class<?> r6 = r1[r3];     // Catch: NoSuchFieldException -> L40
        if (Intrinsics.c(r6.getSimpleName(), "$serializer") == false) goto L27;
        if (r5 == true) goto L29;
        r5 = true;
        r4 = r6;
    L29:
        r4 = null;
    L30:
        Class<?> r7 = r4;     // Catch: NoSuchFieldException -> L40
        if (r7 == null) goto L35;
        Field r12 = r7.getField("INSTANCE");     // Catch: NoSuchFieldException -> L40
        if (r12 == null) goto L35;
        Object r13 = r12.get(null);     // Catch: NoSuchFieldException -> L40
    L37:
        if ((r13 instanceof kotlinx.serialization.c) == false) goto L41;
        kotlinx.serialization.c<T> r14 = (kotlinx.serialization.c) r13;     // Catch: NoSuchFieldException -> L40
    L42:
        if (r14 == null) goto L45;
        return r14;
    L45:
        if (k(r8) == true) goto L47;
        return null;
    L47:
        return new PolymorphicSerializer(kotlin.jvm.a.c(r8));
    L35:
        r13 = null;
    L27:
        r3 = r3 + 1;     // Catch: NoSuchFieldException -> L40
        goto L21
    L28:
        if (r5 == true) goto L30;
    L41:
        r14 = null;
        goto L42
    }

    @Nullable
    public static final <T> kotlinx.serialization.c<T> d(@NotNull kotlin.reflect.c<T> r1, @NotNull kotlinx.serialization.c<Object>... r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "args");
        return c(kotlin.jvm.a.a(r1), (kotlinx.serialization.c[]) Arrays.copyOf(r2, r2.length));
    }

    private static final <T> kotlinx.serialization.c<T> e(Class<T> r3) {
        T[] r0 = r3.getEnumConstants();
        String r4 = r3.getCanonicalName();
        Intrinsics.checkNotNullExpressionValue(r4, "canonicalName");
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new EnumSerializer(r4, (Enum[]) r0);
    }

    private static final <T> kotlinx.serialization.c<T> f(Class<T> r11) {
        Field[] r0 = r11.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(r0, "declaredFields");
        int r1 = r0.length;
        Field r6 = null;
        int r4 = 0;
        boolean r5 = false;
    L4:
        if (r4 >= r1) goto L18;
        Field r8 = r0[r4];
        if (Intrinsics.c(r8.getName(), "INSTANCE") == true) goto L8;
    L12:
        boolean r9 = false;
    L13:
        if (r9 == false) goto L17;
        if (r5 == true) goto L19;
        r6 = r8;
        r5 = true;
    L19:
        r6 = null;
    L20:
        Field r7 = r6;
        if (r7 != null) goto L23;
        return null;
    L23:
        Object r2 = r7.get(null);
        Method[] r12 = r11.getMethods();
        Intrinsics.checkNotNullExpressionValue(r12, "methods");
        int r3 = r12.length;
        Method r10 = null;
        int r13 = 0;
        boolean r14 = false;
    L24:
        if (r13 >= r3) goto L41;
        Method r15 = r12[r13];
        if (Intrinsics.c(r15.getName(), "serializer") == false) goto L35;
        Class<?>[] r16 = r15.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(r16, "it.parameterTypes");
        if (r16.length != 0) goto L30;
        boolean r17 = true;
    L31:
        if (r17 == false) goto L35;
        if (Intrinsics.c(r15.getReturnType(), kotlinx.serialization.c.class) == false) goto L35;
        boolean r18 = true;
    L36:
        if (r18 == false) goto L40;
        if (r14 == true) goto L42;
        r10 = r15;
        r14 = true;
    L42:
        r10 = null;
    L43:
        Method r19 = r10;
        if (r19 != null) goto L46;
        return null;
    L46:
        Object r110 = r19.invoke(r2, new Object[0]);
        if ((r110 instanceof kotlinx.serialization.c) == true) goto L49;
        return null;
    L49:
        return (kotlinx.serialization.c) r110;
    L40:
        r13 = r13 + 1;
        goto L24
    L30:
        r17 = false;
    L35:
        r18 = false;
        goto L36
    L41:
        if (r14 == true) goto L43;
    L17:
        r4 = r4 + 1;
        goto L4
    L8:
        if (Intrinsics.c(r8.getType(), r11) == false) goto L12;
        if (Modifier.isStatic(r8.getModifiers()) == false) goto L12;
        r9 = true;
        goto L13
    L18:
        if (r5 == true) goto L20;
        goto L19
    }

    private static final <T> kotlinx.serialization.c<T> g(Class<T> r2) {
        Serializable r0 = (Serializable) r2.getAnnotation(Serializable.class);
        if (r0 == null) goto L10;
        if (Intrinsics.c(kotlin.jvm.internal.z.b(r0.with()), kotlin.jvm.internal.z.b(PolymorphicSerializer.class)) == true) goto L10;
        return null;
    L10:
        return new PolymorphicSerializer(kotlin.jvm.a.c(r2));
    }

    private static final <T> kotlinx.serialization.c<T> h(Class<?> r5, kotlinx.serialization.c<Object>... r6) {
        Object r7 = a(r5);
        if (r7 != null) goto L30;
        return null;
    L30:
        int r2 = 0;
        if (r6.length != 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        Class[] r3 = new Class[0];     // Catch: InvocationTargetException -> L19 NoSuchMethodException -> L29
    L15:
        Object r8 = r7.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(r3, r3.length)).invoke(r7, Arrays.copyOf(r6, r6.length));     // Catch: InvocationTargetException -> L19 NoSuchMethodException -> L29
        if ((r8 instanceof kotlinx.serialization.c) == false) goto L28;
        goto L34
    L33:
        return (kotlinx.serialization.c) r8;
    L28:
        return null;
    L11:
        int r4 = r6.length;     // Catch: InvocationTargetException -> L19 NoSuchMethodException -> L29
        Class[] r9 = new Class[r4];     // Catch: InvocationTargetException -> L19 NoSuchMethodException -> L29
    L12:
        if (r2 >= r4) goto L14;
        r9[r2] = kotlinx.serialization.c.class;     // Catch: InvocationTargetException -> L19 NoSuchMethodException -> L29
        r2 = r2 + 1;     // Catch: InvocationTargetException -> L19 NoSuchMethodException -> L29
        goto L12
    L14:
        r3 = r9;
        goto L15
    L8:
        r1 = false;
    L19:
        e = move-exception;
        Throwable r10 = e.getCause();
        if (r10 == null) goto L27;
        String r11 = r10.getMessage();
        if (r11 != null) goto L26;
        r11 = e.getMessage();
    L26:
        throw new InvocationTargetException(r10, r11);
    L27:
        throw e;
    L34:
        return null;
    }

    public static final boolean i(@NotNull Object r1, @NotNull kotlin.reflect.c<?> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "kclass");
        return kotlin.jvm.a.b(r2).isInstance(r1);
    }

    private static final <T> boolean j(Class<T> r1) {
        if (r1.getAnnotation(Serializable.class) == null) goto L5;
    L7:
        return false;
    L5:
        if (r1.getAnnotation(Polymorphic.class) != null) goto L7;
        return true;
    }

    private static final <T> boolean k(Class<T> r2) {
        if (r2.getAnnotation(Polymorphic.class) == null) goto L5;
        return true;
    L5:
        Serializable r3 = (Serializable) r2.getAnnotation(Serializable.class);
        if (r3 != null) goto L8;
        return false;
    L8:
        if (Intrinsics.c(kotlin.jvm.internal.z.b(r3.with()), kotlin.jvm.internal.z.b(PolymorphicSerializer.class)) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static final boolean l(@NotNull kotlin.reflect.c<Object> r1) {
        Intrinsics.checkNotNullParameter(r1, "rootClass");
        return kotlin.jvm.a.a(r1).isArray();
    }

    @NotNull
    public static final Void m(@NotNull kotlin.reflect.c<?> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        j1.d(r1);
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T, E extends T> E[] n(@NotNull ArrayList<E> r1, @NotNull kotlin.reflect.c<T> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "eClass");
        Object r3 = Array.newInstance(kotlin.jvm.a.a(r2), r1.size());
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        E[] r4 = (E[]) r1.toArray((Object[]) r3);
        Intrinsics.checkNotNullExpressionValue(r4, "toArray(java.lang.reflec….java, size) as Array<E>)");
        return r4;
    }
}
