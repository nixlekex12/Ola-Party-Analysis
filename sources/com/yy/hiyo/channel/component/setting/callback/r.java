package com.yy.hiyo.channel.component.setting.callback;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface r {

    public static final class a {
        @NotNull
        public static String a(@NotNull r r0) {
            return "";
        }

        public static int b(@NotNull r r0) {
            return -1;
        }

        public static boolean c(@NotNull r r0) {
            return false;
        }

        public static boolean d(@NotNull r r0) {
            return false;
        }

        public static boolean e(@NotNull r r0, @Nullable Long r1) {
            return false;
        }

        public static void f(@NotNull r r0, int r1) {
        }

        public static void g(@NotNull r r0, int r1) {
        }

        public static void h(@NotNull r r0, int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4) {
        }

        public static void i(@NotNull r r0, int r1, int r2) {
        }

        public static void j(@NotNull r r0, int r1, @NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
        }
    }

    void C5(int r1);

    boolean J();

    void K3(int r1, int r2);

    void Z2(int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4);

    void Za(int r1);

    boolean d1(@Nullable Long r1);

    void ea(int r1, @NotNull View r2);

    @NotNull
    String getCurrentSearchKey();

    int getMyRole();

    boolean v3();
}
