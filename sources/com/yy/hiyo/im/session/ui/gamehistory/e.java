package com.yy.hiyo.im.session.ui.gamehistory;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    public final void a(@NotNull com.yy.hiyo.im.session.base.data.e r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").e("list_avatar_click").p("user_status", "1").p("gid", r4.a()).p("act_id", String.valueOf(r4.e().uid)).p("room_id", r4.c()));
    }

    public final void b() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_enter_type", "53"));
    }

    public final void c(@NotNull com.yy.hiyo.im.session.base.data.e r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").e("often_play_invite").p("user_status", "1").p("gid", r4.a()).p("act_id", String.valueOf(r4.e().uid)).p("room_id", r4.c()));
    }

    public final void d() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").e("game_list_show"));
    }

    public final void e() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_click").p("follow_enter_type", "53"));
    }
}
