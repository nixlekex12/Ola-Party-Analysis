package com.yy.hiyo.gamelist.home.presenter.collect;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final void a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "icon_menu_auto_show").p("gid", r5));
    }

    public final void b(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "icon_menu_show").p("gid", r5));
    }

    public final void c(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "collect_game_guidevideo_finish").p("gid", r5));
    }
}
