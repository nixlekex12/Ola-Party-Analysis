package com.yy.hiyo.channel.module.recommend.v3.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.yy.appbase.recommend.base.a {

    public static final class a {
        public static void a(@NotNull b r0, @Nullable Object r1) {
            com.yy.appbase.recommend.base.a.C0758a.d(r0, r1);
        }

        public static void b(@NotNull b r1, @NotNull com.yy.appbase.recommend.base.b r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            com.yy.appbase.recommend.base.a.C0758a.h(r1, r2);
        }

        public static void c(@NotNull b r0, int r1) {
            com.yy.appbase.recommend.base.a.C0758a.i(r0, r1);
        }

        public static void d(@NotNull b r0, @Nullable String r1) {
            com.yy.appbase.recommend.base.a.C0758a.j(r0, r1);
        }
    }

    @NotNull
    String getName();

    int getType();

    void setFollowCallback(@NotNull com.yy.hiyo.channel.module.recommend.v3.base.a r1);
}
