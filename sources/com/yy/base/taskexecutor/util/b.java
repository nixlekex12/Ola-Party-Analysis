package com.yy.base.taskexecutor.util;

import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static Object a(Object r3, String r4) {
        Field r5 = r3.getClass().getDeclaredField(r4);     // Catch: Exception -> L5 Throwable -> L7
        r5.setAccessible(true);     // Catch: Exception -> L5 Throwable -> L7
        return r5.get(r3);
    L7:
        e = move-exception;
        Log.e("ReflectionHelper", "Empty Catch on getFieldValue", e);
        return null;
    }

    public static Object b(Object r1, String r2, Class[] r3, Object[] r4) {
        return r1.getClass().getMethod(r2, r3).invoke(r1, r4);
    L4:
        e = move-exception;
        Log.e("ReflectionHelper", "Empty Catch on invokeObjectMethod", e);
        return null;
    }
}
