package org.chromium.support_lib_boundary.util;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;

/* JADX INFO: loaded from: classes11.dex */
public class a {

    /* JADX INFO: renamed from: org.chromium.support_lib_boundary.util.a$a, reason: collision with other inner class name */
    @RequiresApi
    private static class C2827a implements InvocationHandler {
        private final Object a;

        public C2827a(@NonNull Object r1) {
            this.a = r1;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object r3, Method r4, Object[] r5) throws Throwable {
            return a.d(r4, this.a.getClass().getClassLoader()).invoke(this.a, r5);
        L8:
            e = move-exception;
            throw e.getTargetException();
        L5:
            e = move-exception;
            throw new RuntimeException("Reflection failed for method " + r4, e);
        }
    }

    static {
    }

    public a() {
    }

    @Nullable
    public static <T> T a(@NonNull Class<T> r3, @Nullable InvocationHandler r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        return r3.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{r3}, r4));
    }

    public static boolean b(Collection<String> r1, String r2) {
        if (r1.contains(r2) == false) goto L5;
    L10:
        return true;
    L5:
        if (e() == true) goto L7;
    L9:
        return false;
    L7:
        if (r1.contains(r2 + ":dev") == false) goto L9;
        goto L9
    }

    @Nullable
    @RequiresApi
    public static InvocationHandler c(@Nullable Object r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new C2827a(r1);
    }

    public static Method d(Method r2, ClassLoader r3) throws ClassNotFoundException, NoSuchMethodException {
        Class<?> r4 = Class.forName(r2.getDeclaringClass().getName(), true, r3);
        Class<?>[] r0 = r2.getParameterTypes();
        return r4.getDeclaredMethod(r2.getName(), r0);
    }

    private static boolean e() {
        String r0 = Build.TYPE;
        if ("eng".equals(r0) == false) goto L5;
    L8:
        return true;
    L5:
        if ("userdebug".equals(r0) == true) goto L8;
        return false;
    }
}
