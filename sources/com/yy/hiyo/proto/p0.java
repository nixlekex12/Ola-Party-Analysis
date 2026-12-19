package com.yy.hiyo.proto;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class p0 {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <T extends l> T a(@NotNull Class<T> r2) {
            Intrinsics.checkNotNullParameter(r2, "clazz");
            T r3 = r2.newInstance();
            Intrinsics.f(r3, "null cannot be cast to non-null type T of com.yy.hiyo.proto.RpcService.Companion.create");
            return r3;
        }
    }

    static {
        a = new a(null);
    }

    @JvmStatic
    @NotNull
    public static final <T extends l> T a(@NotNull Class<T> r1) {
        return (T) a.a(r1);
    }
}
