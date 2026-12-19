package com.yy.hiyo.channel.component.bottombar.v2;

import android.view.View;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$MicType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface y extends com.yy.hiyo.channel.component.bottombar.f {

    public static final class a {
        @Nullable
        public static View a(@NotNull y r0) {
            return com.yy.hiyo.channel.component.bottombar.f.a.b(r0);
        }

        @Nullable
        public static RecycleImageView b(@NotNull y r0) {
            return com.yy.hiyo.channel.component.bottombar.f.a.f(r0);
        }

        public static int c(@NotNull y r0) {
            return com.yy.hiyo.channel.component.bottombar.f.a.h(r0);
        }

        public static void d(@NotNull y r0, int r1) {
            com.yy.hiyo.channel.component.bottombar.f.a.r(r0, r1);
        }

        public static void e(@NotNull y r0, int r1) {
            com.yy.hiyo.channel.component.bottombar.f.a.s(r0, r1);
        }

        public static void f(@NotNull y r0, int r1) {
            com.yy.hiyo.channel.component.bottombar.f.a.u(r0, r1);
        }

        public static void g(@NotNull y r0, boolean r1) {
            com.yy.hiyo.channel.component.bottombar.f.a.B(r0, r1);
        }

        public static void h(@NotNull y r0, @Nullable List<String> r1, @Nullable List<String> r2, int r3, int r4) {
            com.yy.hiyo.channel.component.bottombar.f.a.F(r0, r1, r2, r3, r4);
        }

        public static void i(@NotNull y r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "text");
            com.yy.hiyo.channel.component.bottombar.f.a.N(r1, r2);
        }

        public static void j(@NotNull y r0, boolean r1) {
            com.yy.hiyo.channel.component.bottombar.f.a.O(r0, r1);
        }

        public static void k(@NotNull y r1, @NotNull BottomMvp$MicType r2) {
            Intrinsics.checkNotNullParameter(r2, "micType");
            com.yy.hiyo.channel.component.bottombar.f.a.Q(r1, r2);
        }
    }
}
