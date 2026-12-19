package com.yy.base.event.core.helper;

import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static boolean a(Class<?> r2) {
        if (r2 != null) goto L5;
        return true;
    L5:
        String r3 = r2.getName();
        if (r3.startsWith("android.") == false) goto L8;
        return true;
    L8:
        if (r3.startsWith("java.") == false) goto L10;
        return true;
    L10:
        if (r3.startsWith("javax.") == false) goto L12;
        return true;
    L12:
        if (r3.startsWith("androidx.") == true) goto L19;
        return false;
    L19:
        return true;
    }

    private static boolean b(Field r1) {
        if ((r1.getModifiers() & 1288) == 0) goto L5;
    L8:
        return true;
    L5:
        if (r1.isSynthetic() == true) goto L8;
        return false;
    }

    private static boolean c(Method r1) {
        if ((r1.getModifiers() & 1288) == 0) goto L5;
    L10:
        return true;
    L5:
        if (r1.isBridge() == true) goto L10;
        if (r1.isSynthetic() == true) goto L10;
        return false;
    }

    public static List<Field> d(Class<?> r5) {
        return f(r5);
    L4:
        e = move-exception;
        int r1 = 0;
        m.d("FrameWork_Event", "getExcludeSystemFields error clazz : " + r5.getName() + " exception : " + e.toString(), new Object[0]);
        ArrayList r0 = new ArrayList();
        Field[] r6 = r5.getDeclaredFields();
        int r2 = r6.length;
    L6:
        if (r1 >= r2) goto L11;
        Field r3 = r6[r1];
        if (b(r3) == true) goto L10;
        r0.add(r3);
    L10:
        r1 = r1 + 1;
        goto L6
    L11:
        return r0;
    }

    public static List<Method> e(Class<?> r5) {
        return g(r5);
    L4:
        e = move-exception;
        int r1 = 0;
        m.d("FrameWork_Event", "getExcludeSystemMethods error clazz : " + r5.getName() + " exception : " + e.toString(), new Object[0]);
        ArrayList r0 = new ArrayList();
        Method[] r6 = r5.getDeclaredMethods();
        int r2 = r6.length;
    L6:
        if (r1 >= r2) goto L11;
        Method r3 = r6[r1];
        if (c(r3) == true) goto L10;
        r0.add(r3);
    L10:
        r1 = r1 + 1;
        goto L6
    L11:
        return r0;
    }

    private static List<Field> f(Class<?> r6) {
        ArrayList r0 = new ArrayList();
    L4:
        if (a(r6) == true) goto L5;
        Field[] r1 = r6.getDeclaredFields();
        int r2 = r1.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L13;
        Field r4 = r1[r3];
        if (b(r4) == true) goto L12;
        r0.add(r4);
    L12:
        r3 = r3 + 1;
        goto L7
    L13:
        r6 = r6.getSuperclass();
        goto L4
    L5:
        return r0;
    }

    private static List<Method> g(@NonNull Class<?> r6) {
        ArrayList r0 = new ArrayList();
    L4:
        if (a(r6) == true) goto L5;
        Method[] r1 = r6.getDeclaredMethods();
        int r2 = r1.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L13;
        Method r4 = r1[r3];
        if (c(r4) == true) goto L12;
        r0.add(r4);
    L12:
        r3 = r3 + 1;
        goto L7
    L13:
        r6 = r6.getSuperclass();
        goto L4
    L5:
        return r0;
    }
}
