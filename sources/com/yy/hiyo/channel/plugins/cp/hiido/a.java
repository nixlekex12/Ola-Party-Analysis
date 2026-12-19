package com.yy.hiyo.channel.plugins.cp.hiido;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129483").p("function_id", "cp_upgrade_btn_click").p("status", String.valueOf(r4)));
    }

    public final void b(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "source");
        Intrinsics.checkNotNullParameter(r7, "name");
        Intrinsics.checkNotNullParameter(r8, "btnName");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131555").p("function_id", "popup_btn_click").p("gid", r5).p("show_source", r6).p("popup_name", r7).p("btn_name", r8));
    }

    public final void c(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "source");
        Intrinsics.checkNotNullParameter(r7, "name");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131555").p("function_id", "popup_show").p("gid", r5).p("show_source", r6).p("popup_name", r7));
    }

    public final void d(long r4, long r6) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129483").p("function_id", "cp_panel_show").p("uid", String.valueOf(r4)).p("cp_uid", String.valueOf(r6)));
    }
}
