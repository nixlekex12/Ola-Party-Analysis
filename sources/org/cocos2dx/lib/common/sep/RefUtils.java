package org.cocos2dx.lib.common.sep;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes12.dex */
public class RefUtils {
    public RefUtils() {
    }

    public static Object getFieldValue(Object r3, String r4) {
        Field r5 = r3.getClass().getDeclaredField(r4);     // Catch: Exception -> L5 Throwable -> L7
        r5.setAccessible(true);     // Catch: Exception -> L5 Throwable -> L7
        return r5.get(r3);
    L7:
        e = move-exception;
        Log.e("RefUtils", "Empty Catch on getFieldValue", e);
        return null;
    }

    public static Field getFiled(Class<?> r1, String r2) {
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.getDeclaredField(r2);
    L7:
        return null;
    }

    public static Method getMethod(Class r0, String r1, Class[] r2) {
        return r0.getDeclaredMethod(r1, r2);
    L4:
        return null;
    }

    public static Object invoke(Object r1, String r2, Class[] r3, Object[] r4) {
        Method r5 = getMethod(r1.getClass(), r2, r3);     // Catch: Exception -> L4
        r5.setAccessible(true);     // Catch: Exception -> L4
        return r5.invoke(r1, r4);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
