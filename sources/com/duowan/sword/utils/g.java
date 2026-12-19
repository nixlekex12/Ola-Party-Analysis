package com.duowan.sword.utils;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    public static <T> T a(Class<?> r1, String r2, Object r3) throws Exception {
        return (T) new f(r1, r2).a(r3);
    }

    public static Method b(Object r2, String r3, Class<?>... r4) {
        if (Build.VERSION.SDK_INT > 29) goto L5;
        boolean r0 = true;
    L7:
        return c(r2, r0, r3, r4);
    L5:
        r0 = false;
        goto L7
    }

    public static Method c(Object r8, boolean r9, String r10, Class<?>... r11) {
        if (r9 == false) goto L16;
        Method r12 = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", new Class[]{String.class, Class[].class}).invoke(r8.getClass(), new Object[]{r10, r11});     // Catch: Exception -> L6
        r12.setAccessible(true);     // Catch: Exception -> L6
        return r12;
    L6:
        e = move-exception;
        String r13 = String.format(e.toString() + ", isHard=%s\n%s", new Object[]{Boolean.TRUE, m.a.b(e)});
    L12:
        Log.e("Sword.ReflectUtils", r13);
        return null;
    L16:
        Method r14 = r8.getClass().getDeclaredMethod(r10, r11);     // Catch: Exception -> L10
        r14.setAccessible(true);     // Catch: Exception -> L10
        return r14;
    L10:
        e = move-exception;
        r13 = String.format(e.toString() + ", isHard=%s\n%s", new Object[]{Boolean.FALSE, m.a.b(e)});
        goto L12
    }

    public static <T> T d(Object r1, String r2, T r3) {
        return (T) e(r1, r2, r3, true);
    }

    public static <T> T e(Object r7, String r8, T r9, boolean r10) {
        if (r7 != null) goto L5;
        return r9;
    L5:
        if (r10 == false) goto L18;
        Field r11 = (Field) Class.class.getDeclaredMethod("getDeclaredField", new Class[]{String.class}).invoke(r7.getClass(), new Object[]{r8});     // Catch: Exception -> L8
        r11.setAccessible(true);     // Catch: Exception -> L8
        return (T) r11.get(r7);
    L8:
        e = move-exception;
        String r12 = String.format(e.toString() + ", isHard=%s\n%s", new Object[]{Boolean.TRUE, m.a.b(e)});
    L14:
        Log.e("Sword.ReflectUtils", r12);
        return r9;
    L18:
        Field r13 = r7.getClass().getDeclaredField(r8);     // Catch: Exception -> L12
        r13.setAccessible(true);     // Catch: Exception -> L12
        return (T) r13.get(r7);
    L12:
        e = move-exception;
        r12 = String.format(e.toString() + "isHard=%s\n%s", new Object[]{Boolean.FALSE, m.a.b(e)});
        goto L14
    }
}
