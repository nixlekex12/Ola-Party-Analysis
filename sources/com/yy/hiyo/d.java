package com.yy.hiyo;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.os.Build;
import com.yy.base.logger.m;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final d a = null;
    private static volatile boolean b;

    @SourceDebugExtension
    private static final class a implements InvocationHandler {

        @NotNull
        private final Object a;

        public a(@NotNull Object r2) {
            Intrinsics.checkNotNullParameter(r2, "instance");
            this.a = r2;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@Nullable Object r5, @NotNull Method r6, @Nullable Object[] r7) {
            Intrinsics.checkNotNullParameter(r6, "method");
            if (Intrinsics.c(r6.getName(), "isTopOfTask") == false) goto L14;
            boolean r0 = true;
            Object r2 = this.a;     // Catch: Exception -> L10
            if (r7 != null) goto L8;
            r7 = new Object[0];     // Catch: Exception -> L10
        L8:
            Object r8 = r6.invoke(r2, Arrays.copyOf(r7, r7.length));     // Catch: Exception -> L10
            Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Boolean");     // Catch: Exception -> L10
            boolean r9 = ((Boolean) r8).booleanValue();     // Catch: Exception -> L10
            m.l("IActivityManagerHook", "isTopOfTask() invoke success， result: %s", new Object[]{Boolean.valueOf(r9)});     // Catch: Exception -> L10
            r0 = r9;
        L13:
            return Boolean.valueOf(r0);
        L10:
            e = move-exception;
            m.c("IActivityManagerHook", "isTopOfTask() invoke exception", e, new Object[0]);
            goto L13
        L14:
            Object r10 = this.a;
            if (r7 != null) goto L18;
            r7 = new Object[0];
        L18:
            return r6.invoke(r10, Arrays.copyOf(r7, r7.length));
        }
    }

    static {
        a = new d();
    }

    private d() {
    }

    @SuppressLint({"PrivateApi"})
    public final void a() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 26) goto L5;
        return;
    L5:
        if (r0 <= 28) goto L8;
        return;
    L8:
        if (b == false) goto L10;
        return;
    L10:
        b = true;
        m.l("IActivityManagerHook", "IActivityManager hook ...", new Object[0]);
        Class<?> r2 = Class.forName("android.util.Singleton");     // Catch: Throwable -> L27
        Field[] r4 = ActivityManager.class.getDeclaredFields();     // Catch: Throwable -> L27
        Intrinsics.checkNotNullExpressionValue(r4, "ActivityManager::class.java.declaredFields");     // Catch: Throwable -> L27
        int r5 = r4.length;     // Catch: Throwable -> L27
        int r6 = 0;
    L12:
        Object r7 = null;
        if (r6 >= r5) goto L18;
        Field r8 = r4[r6];     // Catch: Throwable -> L27
        if (Intrinsics.c(r8.getType(), r2) == true) goto L16;
        r6 = r6 + 1;     // Catch: Throwable -> L27
        goto L12
    L16:
        r8.setAccessible(true);     // Catch: Throwable -> L27
        r7 = r8.get(null);     // Catch: Throwable -> L27
    L18:
        if (r7 != null) goto L21;
        m.w("IActivityManagerHook", "Not found IActivityManagerSingleton field in class ActivityManager.", new Object[0]);     // Catch: Throwable -> L27
        return;
    L21:
        Field r3 = r2.getDeclaredField("mInstance");     // Catch: Throwable -> L27
        r3.setAccessible(true);     // Catch: Throwable -> L27
        Object r9 = r3.get(r7);     // Catch: Throwable -> L27
        if (r9 != null) goto L25;
        m.w("IActivityManagerHook", "Not found IActivityManager instance.", new Object[0]);     // Catch: Throwable -> L27
        return;
    L25:
        a r10 = new a(r9);     // Catch: Throwable -> L27
        Class<?> r11 = Class.forName("android.app.IActivityManager");     // Catch: Throwable -> L27
        r3.set(r7, Proxy.newProxyInstance(r11.getClassLoader(), new Class[]{r11}, r10));     // Catch: Throwable -> L27
        m.l("IActivityManagerHook", "IActivityManager hook success.", new Object[0]);     // Catch: Throwable -> L27
        return;
    L27:
        th = move-exception;
        m.c("IActivityManagerHook", "IActivityManager hook fail", th, new Object[0]);
    }
}
