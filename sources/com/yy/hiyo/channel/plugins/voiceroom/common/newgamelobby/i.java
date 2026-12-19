package com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.y;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    private final String b(String r2) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L13;
        com.yy.hiyo.channel.base.service.j r3 = r0.tm(r2);
        if (r3 == null) goto L13;
        y r4 = r3.x();
        if (r4 == null) goto L13;
        ChannelDetailInfo r5 = r4.a1();
        if (r5 == null) goto L13;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L13;
        Integer r7 = Integer.valueOf(r6.firstType);
    L15:
        return String.valueOf(r7);
    L13:
        r7 = null;
        goto L15
    }

    public final void c(@Nullable String r4, int r5) {
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", "Team_game_module_show").p("room_id", r4).p("themeone_id", b(r4)).p("themetwo_id", b(r4)).p("Number_of_shows", String.valueOf(r5)));
    }

    public final void d(@Nullable String r4, int r5) {
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", "Team_game_list_page_show").p("room_id", r4).p("themeone_id", b(r4)).p("themetwo_id", b(r4)).p("Number_of_shows", String.valueOf(r5)));
    }

    public final void e(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", "Team_game_more_click").p("room_id", r4).p("themeone_id", b(r4)).p("themetwo_id", b(r4)));
    }

    public final void f(@Nullable String r4, @NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "source");
        com.yy.yylite.commonbase.hiido.a r7 = a("20028823").p("function_id", "Team_game_leaderboard_Click").p("room_id", r4).p("themeone_id", b(r4)).p("themetwo_id", b(r4));
        if (r6 == false) goto L5;
        String r8 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("if_family", r8).p("Team_game_show_source", r5));
        return;
    L5:
        r8 = "0";
        goto L6
    }
}
