package com.yy.hiyo.game.framework.download;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    @NotNull
    public static final o a = null;

    static {
        a = new o();
    }

    private o() {
    }

    public final void a(@NotNull String r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        Intrinsics.checkNotNullParameter(r5, "version");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045913").p("function_id", "game_preload_hit").p("gid", r4).p("pkg_ver", r5).p("code", String.valueOf(r6)));
    }

    public final void b(@NotNull String r4, @NotNull String r5, boolean r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        Intrinsics.checkNotNullParameter(r5, "version");
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20045913").p("function_id", "game_load_list_not_started").p("gid", r4).p("pkg_ver", r5);
        String r9 = "1";
        if (r6 == false) goto L5;
        String r10 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r11 = r8.p("is_first_publish", r10);
        if (r7 == true) goto L10;
        r9 = "0";
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("game_pkg_exist", r9));
        return;
    L5:
        r10 = "0";
        goto L6
    }

    public final void c(@NotNull String r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        Intrinsics.checkNotNullParameter(r5, "version");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045913").p("function_id", "game_preload_completed").p("gid", r4).p("pkg_ver", r5).p("code", String.valueOf(r6)));
    }

    public final void d(long r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045913").p("function_id", "fetch_preload_config").p("code", String.valueOf(r4)));
    }

    public final void e(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        Intrinsics.checkNotNullParameter(r5, "version");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045913").p("function_id", "game_preload_started").p("gid", r4).p("pkg_ver", r5));
    }
}
