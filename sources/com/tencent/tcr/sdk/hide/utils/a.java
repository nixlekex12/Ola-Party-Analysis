package com.tencent.tcr.sdk.hide.utils;

import com.tencent.component.utils.d;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static Object a(Class<?> r3, String r4, Object r5, int r6) {
        Field r0 = a(r3, r4, r6);     // Catch: Throwable -> L4
        r0.setAccessible(true);     // Catch: Throwable -> L4
        return r0.get(r5);
    L4:
        th = move-exception;
        d.l("ReflectUtils", "fail to get " + r4 + " of " + r3 + " with " + r5 + " and scope " + r6 + " because " + th.getMessage() + " cause:" + th.getCause());
        return null;
    }

    public static Object a(String r7, String r8, Object r9, Object[] r10, int r11, ClassLoader r12) {
        if (r10 != null) goto L4;
    L12:
        Class[] r13 = null;
    L14:
        return a(r7, r8, r13, null, r10, r11, r12);
    L4:
        if (r10.length <= 0) goto L12;
        r13 = new Class[r10.length];
        int r0 = r10.length;
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r1 >= r0) goto L14;
        Object r3 = r10[r1];
        if (r3 == null) goto L11;
        r13[r2] = r3.getClass();
        r1 = r1 + 1;
        r2 = r2 + 1;
        goto L6
    L11:
        throw new IllegalArgumentException("Null argument is not permitted for automatic argument class type assumption.");
    }

    public static Object a(String r8, String r9, Class<?>[] r10, Object r11, Object[] r12, int r13, ClassLoader r14) {
        Class<?> r15 = Class.forName(r8, true, r14);     // Catch: Throwable -> L12
        Method r16 = a(r15, r9, r10, r13);     // Catch: Throwable -> L6 InvocationTargetException -> L8
        r16.setAccessible(true);     // Catch: Throwable -> L6 InvocationTargetException -> L8
    L19:
        return r16.invoke(r11, r12);
    L8:
        e = move-exception;
        StringBuilder r17 = new StringBuilder();
        r17.append("fail to invoke method ");
        r17.append(r9);
        r17.append(" of ");
        r17.append(r15);
        r17.append(" with scope ");
        r17.append(r13);
        r17.append(" because ");
        r17.append(e.getMessage());
        r17.append(" cause:");
        r17.append(e.getCause());
        r17.append(" target message:");
        r17.append(e.getTargetException().getMessage());
        r17.append(" target cause:");
        Throwable r18 = e.getTargetException().getCause();
    L10:
        r17.append(r18);
        d.l("ReflectUtils", r17.toString());
        return null;
    L6:
        th = move-exception;
        r17 = new StringBuilder();
        r17.append("fail to invoke method ");
        r17.append(r9);
        r17.append(" of ");
        r17.append(r15);
        r17.append(" with scope ");
        r17.append(r13);
        r17.append(" because ");
        r17.append(th.getMessage());
        r17.append(" cause:");
        r18 = th.getCause();
    L12:
        th = move-exception;
        d.l("ReflectUtils", "fail to invoke method " + r9 + " of " + r8 + " because " + th.getMessage() + " cause:" + th.getCause());
        return null;
    }

    public static Field a(Class<?> r4, String r5, int r6) {
        if (r6 == 1) goto L16;
        if (r6 == 2) goto L15;
        d.b("ReflectUtils", "fail to get field because no defined scope " + r6);     // Catch: Throwable -> L10
    L12:
        return null;
    L15:
        return r4.getDeclaredField(r5);
    L16:
        return r4.getField(r5);
    L10:
        th = move-exception;
        d.l("ReflectUtils", "fail to get field " + r5 + " of " + r4 + " with scope " + r6 + " because " + th.getMessage() + " cause:" + th.getCause());
        goto L12
    }

    public static Method a(Class<?> r3, String r4, Class<?>[] r5, int r6) {
        if (r6 == 1) goto L16;
        if (r6 == 2) goto L15;
        d.b("ReflectUtils", "fail to get method because no defined scope " + r6);     // Catch: Throwable -> L10
    L12:
        return null;
    L15:
        return r3.getDeclaredMethod(r4, r5);
    L16:
        return r3.getMethod(r4, r5);
    L10:
        th = move-exception;
        d.l("ReflectUtils", "fail to get method " + r4 + " of " + r3 + " with scope " + r6 + " because " + th.getMessage() + " cause:" + th.getCause());
        goto L12
    }

    public static boolean a(String r7, String r8, Object r9, Object r10, int r11, ClassLoader r12) {
        Class<?> r13 = Class.forName(r7, true, r12);     // Catch: Throwable -> L9
        Field r14 = a(r13, r8, r11);     // Catch: Throwable -> L6
        r14.setAccessible(true);     // Catch: Throwable -> L6
        r14.set(r9, r10);     // Catch: Throwable -> L6
        return true;
    L6:
        th = move-exception;
        d.l("ReflectUtils", "fail to set field " + r8 + " of " + r13 + " with " + r9 + " and scope " + r11 + " because " + th.getMessage() + " cause:" + th.getCause());
        return false;
    L9:
        th = move-exception;
        d.l("ReflectUtils", "fail to set field " + r8 + " of " + r7 + " because " + th.getMessage() + " cause:" + th.getCause());
        return false;
    }
}
