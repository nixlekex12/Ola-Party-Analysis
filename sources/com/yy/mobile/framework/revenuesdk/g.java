package com.yy.mobile.framework.revenuesdk;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class g {

    @NotNull
    public static final a a = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final <T> T a(@NotNull Class<T> r31, int r32, int r33, @NotNull String r34, @NotNull String r35, @NotNull String r36, @NotNull String r37, boolean r38, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.data.c r39, @NotNull Context r40, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r41, @NotNull d r42) {
            Intrinsics.checkNotNullParameter(r31, "clazz");
            Intrinsics.checkNotNullParameter(r34, "country");
            Intrinsics.checkNotNullParameter(r35, "clientVer");
            Intrinsics.checkNotNullParameter(r36, "serviceName");
            Intrinsics.checkNotNullParameter(r37, "functionName");
            Intrinsics.checkNotNullParameter(r39, "iDataSender");
            Intrinsics.checkNotNullParameter(r40, "context");
            Intrinsics.checkNotNullParameter(r42, "config");
            String r11 = r31.getCanonicalName() + "$$Binder";     // Catch: Exception -> L5
            ClassLoader r8 = r31.getClassLoader();     // Catch: Exception -> L5
            Intrinsics.e(r8);     // Catch: Exception -> L5
            Class<?> r9 = r8.loadClass(r11);     // Catch: Exception -> L5
            Class<?> r14 = Integer.TYPE;     // Catch: Exception -> L5
            Class<?> r19 = Boolean.TYPE;     // Catch: Exception -> L5
            return (T) r9.getMethod("coCreateInstance", new Class[]{r14, r14, String.class, String.class, String.class, String.class, r19, com.yy.mobile.framework.revenuesdk.baseapi.data.c.class, Context.class, com.yy.mobile.framework.revenuesdk.baseapi.reporter.b.class, com.yy.mobile.framework.revenuesdk.payapi.g.class, com.yy.mobile.framework.revenuesdk.baseapi.config.a.class, String.class, r19, com.yy.mobile.framework.revenuesdk.baseapi.reporter.c.class, r19, r19}).invoke(null, new Object[]{Integer.valueOf(r32), Integer.valueOf(r33), r34, r35, r36, r37, Boolean.valueOf(r38), r39, r40, r41, r42.E(), r42.z(), r42.B(), Boolean.valueOf(r42.I()), r42.D(), Boolean.valueOf(r42.H()), Boolean.valueOf(r42.J())});
        L5:
            e = move-exception;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("ServiceInstanceCreator", "newInstance Service fail, " + e, new Object[0]);
            return null;
        }
    }

    static {
        a = new a(null);
    }
}
