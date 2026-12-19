package com.facebook.appevents.iap;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class m {

    @NotNull
    public static final m a = null;

    static {
        a = new m();
    }

    private m() {
    }

    @JvmStatic
    @Nullable
    public static final Class<?> a(@NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(m.class) == false) goto L12;
        return null;
    L12:
        Intrinsics.checkNotNullParameter(r3, "className");     // Catch: Throwable -> L8
        return Class.forName(r3);
    L15:
        return null;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, m.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Class<?> b(@NotNull Context r3, @NotNull String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(m.class) == false) goto L12;
        return null;
    L12:
        Intrinsics.checkNotNullParameter(r3, "context");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r4, "className");     // Catch: Throwable -> L9
        return r3.getClassLoader().loadClass(r4);
    L8:
        return null;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, m.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method c(@NotNull Class<?> r3, @NotNull String r4, @NotNull Class<?>... r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(m.class) == false) goto L12;
        return null;
    L12:
        Intrinsics.checkNotNullParameter(r3, "clazz");     // Catch: Throwable -> L8
        Intrinsics.checkNotNullParameter(r4, "methodName");     // Catch: Throwable -> L8
        Intrinsics.checkNotNullParameter(r5, "args");     // Catch: Throwable -> L8
        return r3.getDeclaredMethod(r4, (Class[]) Arrays.copyOf(r5, r5.length));
    L15:
        return null;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, m.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method d(@NotNull Class<?> r3, @NotNull String r4, @NotNull Class<?>... r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(m.class) == false) goto L12;
        return null;
    L12:
        Intrinsics.checkNotNullParameter(r3, "clazz");     // Catch: Throwable -> L8
        Intrinsics.checkNotNullParameter(r4, "methodName");     // Catch: Throwable -> L8
        Intrinsics.checkNotNullParameter(r5, "args");     // Catch: Throwable -> L8
        return r3.getMethod(r4, (Class[]) Arrays.copyOf(r5, r5.length));
    L15:
        return null;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, m.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Object e(@NotNull Class<?> r3, @NotNull Method r4, @Nullable Object r5, @NotNull Object... r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(m.class) == false) goto L14;
        return null;
    L14:
        Intrinsics.checkNotNullParameter(r3, "clazz");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullParameter(r4, "method");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullParameter(r6, "args");     // Catch: Throwable -> L11
        if (r5 == null) goto L16;
        r5 = r3.cast(r5);     // Catch: Throwable -> L11
    L16:
        return r4.invoke(r5, Arrays.copyOf(r6, r6.length));
    L10:
        return null;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, m.class);
        return null;
    }
}
