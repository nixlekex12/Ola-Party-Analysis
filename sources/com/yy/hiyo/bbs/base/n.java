package com.yy.hiyo.bbs.base;

import com.yy.hiyo.bbs.base.bean.a1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface n extends com.yy.appbase.recommend.base.a {

    public static final class a {
        public static void a(@NotNull n r0) {
            com.yy.appbase.recommend.base.a.C0758a.a(r0);
        }

        public static void b(@NotNull n r0, long r1) {
            com.yy.appbase.recommend.base.a.C0758a.b(r0, r1);
        }

        public static void c(@NotNull n r0) {
            com.yy.appbase.recommend.base.a.C0758a.c(r0);
        }

        public static void d(@NotNull n r0, @Nullable Object r1) {
            com.yy.appbase.recommend.base.a.C0758a.d(r0, r1);
        }

        public static void e(@NotNull n r0) {
            com.yy.appbase.recommend.base.a.C0758a.f(r0);
        }

        public static void f(@NotNull n r1, @NotNull com.yy.appbase.recommend.base.b r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            com.yy.appbase.recommend.base.a.C0758a.h(r1, r2);
        }

        public static void g(@NotNull n r0, int r1) {
            com.yy.appbase.recommend.base.a.C0758a.i(r0, r1);
        }

        public static void h(@NotNull n r0, @Nullable String r1) {
            com.yy.appbase.recommend.base.a.C0758a.j(r0, r1);
        }
    }

    @Nullable
    a1 getCurrTopic();

    void setSquareToTargetTopicTab(@NotNull String r1);
}
