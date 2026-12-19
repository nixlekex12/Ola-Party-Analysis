package com.pgl.ssdk;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class I {
    private static final Map<Class<?>, Class<?>> a = null;

    public static class a<T> {
        public final Class<? extends T> a;
        public final T b;
    }

    static {
        HashMap r0 = new HashMap();
        a = r0;
        Class r1 = Boolean.TYPE;
        r0.put(Boolean.class, r1);
        r0.put(Byte.class, Byte.TYPE);
        r0.put(Character.class, Character.TYPE);
        r0.put(Short.class, Short.TYPE);
        Class r2 = Integer.TYPE;
        r0.put(Integer.class, r2);
        Class r3 = Float.TYPE;
        r0.put(Float.class, r3);
        Class r4 = Long.TYPE;
        r0.put(Long.class, r4);
        r0.put(Double.class, Double.TYPE);
        r0.put(r1, r1);
        Class r5 = Byte.TYPE;
        r0.put(r5, r5);
        Class r6 = Character.TYPE;
        r0.put(r6, r6);
        Class r7 = Short.TYPE;
        r0.put(r7, r7);
        r0.put(r2, r2);
        r0.put(r3, r3);
        r0.put(r4, r4);
        Class r8 = Double.TYPE;
        r0.put(r8, r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Method a(Class<?> r11, String r12, Class... r13) throws NoSuchMethodException, SecurityException {
        Method[] r0 = r11.getDeclaredMethods();
        if (r12 == null) goto L47;
        int r1 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L36;
        Method r5 = r0[r3];
        if (r5.getName().equals(r12) == false) goto L35;
        Class<?>[] r6 = r5.getParameterTypes();
        if (r6 != 0) goto L15;
        if (r13 != null) goto L13;
    L32:
        boolean r7 = true;
    L34:
        if (r7 == false) goto L35;
    L37:
        if (r5 == null) goto L39;
        r5.setAccessible(true);
        return r5;
    L39:
        if (r11.getSuperclass() == null) goto L43;
        return a(r11.getSuperclass(), r12, r13);
    L43:
        throw new NoSuchMethodException();
    L13:
        if (r13.length == 0) goto L32;
    L33:
        r7 = false;
        goto L34
    L15:
        if (r13 != null) goto L20;
        if (r6.length != 0) goto L33;
    L20:
        if (r6.length != r13.length) goto L33;
        int r8 = 0;
    L23:
        if (r8 >= r6.length) goto L32;
        if (r6[r8].isAssignableFrom(r13[r8]) == true) goto L31;
        Map<Class<?>, Class<?>> r9 = a;
        if (r9.containsKey(r6[r8]) == false) goto L33;
        if (r9.get(r6[r8]).equals(r9.get(r13[r8])) == false) goto L33;
    L31:
        r8 = r8 + 1;
    L35:
        r3 = r3 + 1;
        goto L6
    L36:
        r5 = null;
        goto L37
    L47:
        throw new NullPointerException("Method name must not be null.");
    }

    public static void a(Class<?> r6, String r7, Object... r8) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        int r0 = 0;
        if (r8 != null) goto L5;
    L19:
        Class[] r2 = null;
    L20:
        Method r9 = a(r6, r7, r2);
        if (r8 != null) goto L23;
    L34:
        Object[] r10 = null;
    L35:
        r9.invoke(null, r10);
        return;
    L23:
        if (r8.length <= 0) goto L34;
        r10 = new Object[r8.length];
    L26:
        if (r0 >= r8.length) goto L35;
        Object r3 = r8[r0];
        if (r3 != null) goto L30;
    L32:
        r10[r0] = r3;
    L33:
        r0 = r0 + 1;
        goto L26
    L30:
        if ((r3 instanceof a) == false) goto L32;
        r10[r0] = ((a) r3).b;
        goto L33
    L5:
        if (r8.length <= 0) goto L19;
        r2 = new Class[r8.length];
        int r4 = 0;
    L8:
        if (r4 >= r8.length) goto L20;
        Object r5 = r8[r4];
        if (r5 != null) goto L12;
    L14:
        if (r5 != null) goto L16;
        Class<?> r11 = null;
    L17:
        r2[r4] = r11;
    L18:
        r4 = r4 + 1;
        goto L8
    L16:
        r11 = r5.getClass();
        goto L17
    L12:
        if ((r5 instanceof a) == false) goto L14;
        r2[r4] = ((a) r5).a;
        goto L18
    }

    public static void a(String r0, String r1, Object... r2) {
        a(Class.forName(r0), r1, r2);     // Catch: Exception -> L4
        return;
    }
}
