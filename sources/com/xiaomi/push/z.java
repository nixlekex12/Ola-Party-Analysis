package com.xiaomi.push;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class z {
    private static final Map<Class<?>, Class<?>> a = null;

    public static class a<T> {
        public final Class<? extends T> a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final T f793a;
    }

    static {
        HashMap r0 = new HashMap();
        a = r0;
        Class r2 = Boolean.TYPE;
        r0.put(Boolean.class, r2);
        r0.put(Byte.class, Byte.TYPE);
        r0.put(Character.class, Character.TYPE);
        r0.put(Short.class, Short.TYPE);
        Class r3 = Integer.TYPE;
        r0.put(Integer.class, r3);
        Class r4 = Float.TYPE;
        r0.put(Float.class, r4);
        Class r5 = Long.TYPE;
        r0.put(Long.class, r5);
        r0.put(Double.class, Double.TYPE);
        r0.put(r2, r2);
        Class r1 = Byte.TYPE;
        r0.put(r1, r1);
        Class r6 = Character.TYPE;
        r0.put(r6, r6);
        Class r7 = Short.TYPE;
        r0.put(r7, r7);
        r0.put(r3, r3);
        r0.put(r4, r4);
        r0.put(r5, r5);
        Class r8 = Double.TYPE;
        r0.put(r8, r8);
    }

    public static <T> T a(Class<? extends Object> r2, Object r3, String r4) {
        Field r0 = null;
    L4:
        if (r0 != null) goto L12;
        r0 = r2.getDeclaredField(r4);     // Catch: NoSuchFieldException -> L7
        r0.setAccessible(true);     // Catch: NoSuchFieldException -> L7
    L8:
        if (r2 != null) goto L4;
        throw new NoSuchFieldException();
    L7:
        r2 = r2.getSuperclass();
        goto L8
    L12:
        r0.setAccessible(true);
        return (T) r0.get(r3);
    }

    public static <T> T a(Class<? extends Object> r4, String r5) {
        return (T) a(r4, null, r5);
    L5:
        e = move-exception;
        StringBuilder r2 = new StringBuilder();
        r2.append("Meet exception when call getStaticField '");
        r2.append(r5);
        r2.append("' in ");
        if (r4 == null) goto L9;
        String r6 = r4.getSimpleName();
    L10:
        r2.append(r6);
        r2.append(", ");
        r2.append(e);
        Log.w("JavaCalls", r2.toString());
        return null;
    L9:
        r6 = "";
        goto L10
    }

    public static <T> T a(Class<?> r1, String r2, Object... r3) {
        return (T) a(r1, r2, a(r3)).invoke(null, m705a(r3));
    }

    public static <T> T a(Object r3, String r4) {
        return (T) a(r3.getClass(), r3, r4);
    L4:
        e = move-exception;
        Log.w("JavaCalls", "Meet exception when call getField '" + r4 + "' in " + r3 + ", " + e);
        return null;
    }

    public static <T> T a(Object r2, String r3, Object... r4) {
        return (T) b(r2, r3, r4);
    L4:
        e = move-exception;
        Log.w("JavaCalls", "Meet exception when call Method '" + r3 + "' in " + r2 + ", " + e);
        return null;
    }

    public static <T> T a(String r4, String r5) {
        return (T) a(com.xiaomi.channel.commonutils.android.j.a(null, r4), null, r5);
    L5:
        e = move-exception;
        Log.w("JavaCalls", "Meet exception when call getStaticField '" + r5 + "' in " + r4 + ", " + e);
        return null;
    }

    public static <T> T a(String r3, String r4, Object... r5) {
        return (T) a(com.xiaomi.channel.commonutils.android.j.a(null, r3), r4, r5);
    L5:
        e = move-exception;
        Log.w("JavaCalls", "Meet exception when call Method '" + r4 + "' in " + r3 + ", " + e);
        return null;
    }

    private static Method a(Class<?> r1, String r2, Class<?>... r3) {
        Method r0 = a(r1.getDeclaredMethods(), r2, r3);
        if (r0 == null) goto L5;
        r0.setAccessible(true);
        return r0;
    L5:
        if (r1.getSuperclass() == null) goto L9;
        return a(r1.getSuperclass(), r2, r3);
    L9:
        throw new NoSuchMethodException();
    }

    private static Method a(Method[] r4, String r5, Class<?>[] r6) {
        if (r5 == null) goto L14;
        int r0 = r4.length;
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L11;
        Method r2 = r4[r1];
        if (r2.getName().equals(r5) == false) goto L10;
        if (a(r2.getParameterTypes(), r6) == false) goto L10;
        return r2;
    L10:
        r1 = r1 + 1;
        goto L4
    L11:
        return null;
    L14:
        throw new NullPointerException("Method name must not be null.");
    }

    public static void a(Object r2, String r3, Object r4) {
        b(r2, r3, r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.w("JavaCalls", "Meet exception when call setField '" + r3 + "' in " + r2 + ", " + e);
    }

    private static boolean a(Class<?>[] r6, Class<?>[] r7) {
        if (r6 != null) goto L10;
        if (r7 != null) goto L6;
        return true;
    L6:
        if (r7.length == 0) goto L40;
        return false;
    L40:
        return true;
    L10:
        if (r7 != null) goto L17;
        if (r6.length == 0) goto L41;
        return false;
    L41:
        return true;
    L17:
        if (r6.length == r7.length) goto L19;
        return false;
    L19:
        int r2 = 0;
    L21:
        if (r2 >= r6.length) goto L32;
        Class<?> r3 = r7[r2];
        if (r3 == null) goto L31;
        if (r6[r2].isAssignableFrom(r3) == true) goto L31;
        Map<Class<?>, Class<?>> r4 = a;
        if (r4.containsKey(r6[r2]) == false) goto L30;
        if (r4.get(r6[r2]).equals(r4.get(r7[r2])) == true) goto L31;
    L30:
        return false;
    L31:
        r2 = r2 + 1;
        goto L21
    L32:
        return true;
    }

    private static Class<?>[] a(Object... r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r5.length <= 0) goto L25;
        Class<?>[] r1 = new Class[r5.length];
        int r2 = 0;
    L8:
        if (r2 >= r5.length) goto L20;
        Object r3 = r5[r2];
        if (r3 != null) goto L12;
    L14:
        if (r3 != null) goto L16;
        Class<?> r4 = null;
    L17:
        r1[r2] = r4;
    L18:
        r2 = r2 + 1;
        goto L8
    L16:
        r4 = r3.getClass();
        goto L17
    L12:
        if ((r3 instanceof a) == false) goto L14;
        r1[r2] = ((a) r3).a;
        goto L18
    L20:
        return r1;
    L25:
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static Object[] m705a(Object... r4) {
        if (r4 != null) goto L4;
    L15:
        return null;
    L4:
        if (r4.length <= 0) goto L15;
        Object[] r0 = new Object[r4.length];
        int r1 = 0;
    L7:
        if (r1 >= r4.length) goto L20;
        Object r2 = r4[r1];
        if (r2 != null) goto L11;
    L13:
        r0[r1] = r2;
    L14:
        r1 = r1 + 1;
        goto L7
    L11:
        if ((r2 instanceof a) == false) goto L13;
        r0[r1] = ((a) r2).f793a;
        goto L14
    L20:
        return r0;
    }

    public static <T> T b(Object r2, String r3, Object... r4) {
        return (T) a(r2.getClass(), r3, a(r4)).invoke(r2, m705a(r4));
    }

    public static void b(Object r2, String r3, Object r4) {
        Class<?> r0 = r2.getClass();
        Field r1 = null;
    L3:
        if (r1 != null) goto L11;
        r1 = r0.getDeclaredField(r3);     // Catch: NoSuchFieldException -> L6
    L7:
        if (r0 != null) goto L3;
        throw new NoSuchFieldException();
    L6:
        r0 = r0.getSuperclass();
        goto L7
    L11:
        r1.setAccessible(true);
        r1.set(r2, r4);
    }
}
