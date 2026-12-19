package com.huawei.hms.framework.common;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;

/* JADX INFO: loaded from: classes4.dex */
public class ReflectionUtils {
    private static final String TAG = "ReflectionUtils";

    public ReflectionUtils() {
    }

    public static boolean checkCompatible(String r1) {
        tryLoadClass(r1);     // Catch: Exception -> L5
        return true;
    L5:
        Logger.w(TAG, r1 + "ClassNotFoundException");
        return false;
    }

    public static boolean checkCompatible(String r3, String r4, Class<?>... r5) {
        if (r3 == null) goto L8;
        if (r4 == null) goto L8;
        Class.forName(r3).getDeclaredMethod(r4, r5);     // Catch: Exception -> L10 RuntimeException -> L11
        Logger.v(TAG, "has method : " + r4);     // Catch: Exception -> L10 RuntimeException -> L11
        return true;
    L8:
        Logger.w(TAG, "targetClass is  null or name is null:");     // Catch: Exception -> L10 RuntimeException -> L11
        return false;
    L11:
        String r6 = r3 + " RuntimeException";
    L12:
        Logger.w(TAG, r6);
        return false;
    L10:
        r6 = r4 + " NoSuchMethodException";
        goto L12
    }

    private static Class<?> getClass(String r1) {
        if (r1 != null) goto L8;
        return null;
    L8:
        return Class.forName(r1);
    L7:
        return null;
    }

    public static Field getField(Object r3, String r4) {
        if (r3 != null) goto L5;
    L17:
        return null;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L17;
        final Field r5 = r3.getClass().getDeclaredField(r4);     // Catch: SecurityException -> L10 NoSuchFieldException -> L12 IllegalArgumentException -> L14
        AccessController.doPrivileged(new AnonymousClass2(r5));     // Catch: SecurityException -> L10 NoSuchFieldException -> L12 IllegalArgumentException -> L14
        return r5;
    L14:
        e = e;
        String r6 = "Exception in getField :: IllegalArgumentException:";
    L16:
        Logger.e(TAG, r6, e);
    L12:
        e = e;
        r6 = "Exception in getField :: NoSuchFieldException:";
    L10:
        e = e;
        r6 = "not security int method getField,SecurityException:";
        goto L16
    }

    public static Object getFieldObj(Object r3, String r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r4) == false) goto L20;
        return null;
    L20:
        final Field r5 = r3.getClass().getDeclaredField(r4);     // Catch: SecurityException -> L10 NoSuchFieldException -> L12 IllegalArgumentException -> L14 IllegalAccessException -> L16
        AccessController.doPrivileged(new AnonymousClass1(r5));     // Catch: SecurityException -> L10 NoSuchFieldException -> L12 IllegalArgumentException -> L14 IllegalAccessException -> L16
    L24:
        return r5.get(r3);
    L16:
        e = e;
        String r6 = "Exception in getFieldObj :: IllegalAccessException:";
    L18:
        Logger.e(TAG, r6, e);
        return null;
    L14:
        e = e;
        r6 = "Exception in getFieldObj :: IllegalArgumentException:";
    L12:
        e = e;
        r6 = "Exception in getFieldObj :: NoSuchFieldException:";
    L10:
        e = e;
        r6 = "not security int method getFieldObj,SecurityException:";
        goto L18
    }

    public static Method getMethod(Class<?> r2, String r3, Class<?>... r4) {
        if (r2 == null) goto L14;
        if (r3 == null) goto L14;
        return r2.getDeclaredMethod(r3, r4);
    L8:
        e = e;
        String r5 = "NoSuchMethodException:";
    L12:
        Logger.e(TAG, r5, e);
        return null;
    L10:
        e = e;
        r5 = "SecurityException:";
    L14:
        Logger.w(TAG, "targetClass is  null pr name is null:");
        return null;
    }

    public static Object getStaticFieldObj(String r3, String r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Class<?> r5 = getClass(r3);
        if (r5 != null) goto L8;
        return null;
    L8:
        if (TextUtils.isEmpty(r4) == true) goto L25;
        final Field r6 = r5.getDeclaredField(r4);     // Catch: SecurityException -> L12 NoSuchFieldException -> L14 IllegalArgumentException -> L16 IllegalAccessException -> L18
        AccessController.doPrivileged(new AnonymousClass3(r6));     // Catch: SecurityException -> L12 NoSuchFieldException -> L14 IllegalArgumentException -> L16 IllegalAccessException -> L18
    L26:
        return r6.get(r5);
    L18:
        e = e;
        String r7 = "Exception in getFieldObj :: IllegalAccessException:";
    L20:
        Logger.e(TAG, r7, e);
        return null;
    L16:
        e = e;
        r7 = "Exception in getFieldObj :: IllegalArgumentException:";
    L14:
        e = e;
        r7 = "Exception in getFieldObj :: NoSuchFieldException:";
    L12:
        e = e;
        r7 = "not security int method getStaticFieldObj,SecurityException:";
        goto L20
    L25:
        return null;
    }

    private static Object invoke(Object r2, Method r3, Object... r4) throws UnsupportedOperationException {
        if (r3 != null) goto L13;
        return null;
    L13:
        return r3.invoke(r2, r4);
    L9:
        e = e;
        String r5 = "RuntimeException in invoke:";
    L11:
        Logger.e(TAG, r5, e);
        return null;
    L7:
        e = e;
        r5 = "Exception in invoke:";
        goto L11
    }

    public static Object invokeStaticMethod(String r0, String r1, Class<?>[] r2, Object... r3) {
        Method r4 = getMethod(getClass(r0), r1, r2);
        if (r4 != null) goto L6;
        return null;
    L6:
        return invoke(null, r4, r3);
    }

    public static Object invokeStaticMethod(String r5, String r6, Object... r7) {
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r7 == null) goto L9;
        int r1 = r7.length;
        Class[] r2 = new Class[r1];
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L10;
        setClassType(r2, r7[r3], r3);
        r3 = r3 + 1;
    L10:
        Method r8 = getMethod(getClass(r5), r6, r2);
        if (r8 != null) goto L14;
        return null;
    L14:
        return invoke(null, r8, r7);
    L9:
        r2 = null;
        goto L10
    }

    private static void setClassType(Class<?>[] r1, Object r2, int r3) {
        if ((r2 instanceof Integer) == false) goto L6;
        r1[r3] = Integer.TYPE;
        return;
    L6:
        if ((r2 instanceof Long) == false) goto L9;
        r1[r3] = Long.TYPE;
        return;
    L9:
        if ((r2 instanceof Double) == false) goto L12;
        r1[r3] = Double.TYPE;
        return;
    L12:
        if ((r2 instanceof Float) == false) goto L15;
        r1[r3] = Float.TYPE;
        return;
    L15:
        if ((r2 instanceof Boolean) == false) goto L18;
        r1[r3] = Boolean.TYPE;
        return;
    L18:
        if ((r2 instanceof Character) == false) goto L21;
        r1[r3] = Character.TYPE;
        return;
    L21:
        if ((r2 instanceof Byte) == false) goto L24;
        r1[r3] = Byte.TYPE;
        return;
    L24:
        if ((r2 instanceof Void) == false) goto L27;
        r1[r3] = Void.TYPE;
        return;
    L27:
        if ((r2 instanceof Short) == false) goto L29;
        r1[r3] = Short.TYPE;
        return;
    L29:
        r1[r3] = r2.getClass();
    }

    private static void tryLoadClass(String r1) throws ClassNotFoundException {
        ClassLoader r0 = ReflectionUtils.class.getClassLoader();
        if (r0 == null) goto L7;
        r0.loadClass(r1);
        return;
    L7:
        throw new ClassNotFoundException("not found classloader");
    }
}
