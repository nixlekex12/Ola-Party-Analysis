package com.yy.hiyo.channel.component.setting.callback;

import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface s {

    public static final class a {
        @NotNull
        public static List<com.yy.hiyo.channel.component.setting.data.i> a(@NotNull s r0) {
            return new ArrayList();
        }

        public static int b(@NotNull s r0) {
            return -1;
        }

        public static boolean c(@NotNull s r0) {
            return false;
        }

        public static boolean d(@NotNull s r0, @Nullable Long r1) {
            return false;
        }

        public static void e(@NotNull s r0, int r1, @NotNull com.yy.hiyo.channel.component.setting.data.i r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "item");
        }

        public static void f(@NotNull s r0, boolean r1) {
        }

        public static void g(@NotNull s r0, long r1, int r3) {
        }

        public static void h(@NotNull s r0) {
        }

        public static void i(@NotNull s r0, int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4) {
        }

        public static void j(@NotNull s r0, int r1, @NotNull IGroupItem<?> r2, @NotNull View r3) {
            Intrinsics.checkNotNullParameter(r2, "item");
            Intrinsics.checkNotNullParameter(r3, "itemView");
        }

        public static void k(@NotNull s r0) {
        }

        public static void l(@NotNull s r0) {
        }
    }

    void B9();

    boolean J();

    @NotNull
    List<com.yy.hiyo.channel.component.setting.data.i> Nw();

    void R(@NotNull String r1);

    void X();

    void Z2(int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4);

    boolean d1(@Nullable Long r1);

    void dc(int r1, @NotNull IGroupItem<?> r2, @NotNull View r3);

    /* JADX INFO: renamed from: do, reason: not valid java name */
    void mo758do(int r1, @NotNull com.yy.hiyo.channel.component.setting.data.i r2, boolean r3);

    @Nullable
    DefaultWindow getCurWindow();

    int getMyRole();

    void h8(int r1, @NotNull IGroupItem<?> r2);

    void ls(long r1, int r3);

    void onBack();

    void qo(boolean r1);

    void t1();

    void tM();
}
