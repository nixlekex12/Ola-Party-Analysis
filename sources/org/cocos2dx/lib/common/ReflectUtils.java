package org.cocos2dx.lib.common;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes12.dex */
public class ReflectUtils {
    public ReflectUtils() {
    }

    public static Object getField(String r2, Object r3, String r4) {
        if (r2 == null) goto L16;
        if (r2.equals("") == true) goto L16;
        if (r4 == null) goto L14;
        if (r4.equals("") == true) goto L14;
        Field r5 = Class.forName(r2).getDeclaredField(r4);     // Catch: Exception -> L10
        r5.setAccessible(true);     // Catch: Exception -> L10
        return r5.get(r3);
    L10:
        e = move-exception;
        e.printStackTrace();
        return null;
    L14:
        throw new IllegalArgumentException("fieldName 不能为空");
    L16:
        throw new IllegalArgumentException("className 不能为空");
    }

    public static Object getInstance(String r5, Object... r6) {
        if (r5 == null) goto L18;
        if (r5.equals("") == true) goto L18;
        Class<?> r7 = Class.forName(r5);     // Catch: Exception -> L14
        int r1 = 0;
        if (r6 == null) goto L12;
        int r2 = r6.length;     // Catch: Exception -> L14
        Class<?>[] r3 = new Class[r2];     // Catch: Exception -> L14
    L8:
        if (r1 >= r2) goto L10;
        r3[r1] = r6[r1].getClass();     // Catch: Exception -> L14
        r1 = r1 + 1;     // Catch: Exception -> L14
        goto L8
    L10:
        Constructor<?> r8 = r7.getDeclaredConstructor(r3);     // Catch: Exception -> L14
        r8.setAccessible(true);     // Catch: Exception -> L14
        return r8.newInstance(r6);
    L12:
        Constructor<?> r9 = r7.getDeclaredConstructor(new Class[0]);     // Catch: Exception -> L14
        r9.setAccessible(true);     // Catch: Exception -> L14
        return r9.newInstance(new Object[0]);
    L14:
        e = move-exception;
        e.printStackTrace();
        return null;
    L18:
        throw new IllegalArgumentException("className 不能为空");
    }

    public static Method getMethod(String r2, String r3, Class... r4) {
        if (r2 == null) goto L16;
        if (r2.equals("") == true) goto L16;
        if (r3 == null) goto L14;
        if (r3.equals("") == true) goto L14;
        return Class.forName(r2).getDeclaredMethod(r3, r4);
    L10:
        e = move-exception;
        e.printStackTrace();
        return null;
    L14:
        throw new IllegalArgumentException("methodName不能为空");
    L16:
        throw new IllegalArgumentException("className 不能为空");
    }

    public static Object invoke(String r5, Object r6, String r7, Object... r8) {
        if (r5 == null) goto L23;
        if (r5.equals("") == true) goto L23;
        if (r7 == null) goto L21;
        if (r7.equals("") == true) goto L21;
        Class<?> r9 = Class.forName(r5);     // Catch: Exception -> L17
        int r1 = 0;
        if (r8 == null) goto L15;
        int r2 = r8.length;     // Catch: Exception -> L17
        Class<?>[] r3 = new Class[r2];     // Catch: Exception -> L17
    L11:
        if (r1 >= r2) goto L13;
        r3[r1] = r8[r1].getClass();     // Catch: Exception -> L17
        r1 = r1 + 1;     // Catch: Exception -> L17
        goto L11
    L13:
        Method r10 = r9.getDeclaredMethod(r7, r3);     // Catch: Exception -> L17
        r10.setAccessible(true);     // Catch: Exception -> L17
        return r10.invoke(r6, r8);
    L15:
        Method r11 = r9.getDeclaredMethod(r7, new Class[0]);     // Catch: Exception -> L17
        r11.setAccessible(true);     // Catch: Exception -> L17
        return r11.invoke(r6, new Object[0]);
    L17:
        e = move-exception;
        e.printStackTrace();
        return null;
    L21:
        throw new IllegalArgumentException("methodName不能为空");
    L23:
        throw new IllegalArgumentException("className 不能为空");
    }

    public static Object invokeMethod(Object r1, Method r2, Object... r3) {
        if (r2 == null) goto L10;
        r2.setAccessible(true);
        return r2.invoke(r1, r3);
    L6:
        e = move-exception;
        e.printStackTrace();
        return null;
    L10:
        throw new IllegalArgumentException("method 不能为空");
    }

    public static void setField(String r2, Object r3, String r4, Object r5) {
        if (r2 == null) goto L16;
        if (r2.equals("") == true) goto L16;
        if (r4 == null) goto L14;
        if (r4.equals("") == true) goto L14;
        Field r6 = Class.forName(r2).getDeclaredField(r4);     // Catch: Exception -> L10
        r6.setAccessible(true);     // Catch: Exception -> L10
        r6.set(r3, r5);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        throw new IllegalArgumentException("fieldName 不能为空");
    L16:
        throw new IllegalArgumentException("className 不能为空");
    }
}
