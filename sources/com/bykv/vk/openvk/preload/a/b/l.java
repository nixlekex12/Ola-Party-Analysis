package com.bykv.vk.openvk.preload.a.b;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public l() {
    }

    public static l a() {
        Class<?> r4 = Class.forName("sun.misc.Unsafe");     // Catch: Exception -> L5
        Field r5 = r4.getDeclaredField("theUnsafe");     // Catch: Exception -> L5
        r5.setAccessible(true);     // Catch: Exception -> L5
        final Object r6 = r5.get(null);     // Catch: Exception -> L5
        final Method r7 = r4.getMethod("allocateInstance", new Class[]{Class.class});     // Catch: Exception -> L5
        return new AnonymousClass1(r7, r6);
    L14:
        Method r8 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", new Class[]{Class.class});     // Catch: Exception -> L8
        r8.setAccessible(true);     // Catch: Exception -> L8
        final int r1 = ((Integer) r8.invoke(null, new Object[]{Object.class})).intValue();     // Catch: Exception -> L8
        final Method r9 = ObjectStreamClass.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Integer.TYPE});     // Catch: Exception -> L8
        r9.setAccessible(true);     // Catch: Exception -> L8
        return new AnonymousClass2(r9, r1);
    L8:
        final Method r0 = ObjectInputStream.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Class.class});     // Catch: Exception -> L10
        r0.setAccessible(true);     // Catch: Exception -> L10
        return new AnonymousClass3(r0);
    L11:
        return new AnonymousClass4();
    }

    static void b(Class<?> r3) {
        int r0 = r3.getModifiers();
        if (Modifier.isInterface(r0) == true) goto L10;
        if (Modifier.isAbstract(r0) == true) goto L8;
        return;
    L8:
        throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + r3.getName());
    L10:
        throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + r3.getName());
    }

    public abstract <T> T a(Class<T> r1) throws Exception;
}
