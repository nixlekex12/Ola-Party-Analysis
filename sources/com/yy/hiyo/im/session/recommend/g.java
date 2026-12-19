package com.yy.hiyo.im.session.recommend;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    public final void a() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_discoverygroup_click").p("discoverd_group_source", String.valueOf(DiscoveryChannelParams.From.IM_SESSION.getIndex())));
    }

    public final void b() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_discoverygroup_show").p("discoverd_group_source", "4"));
    }

    public final void c() {
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, "14"));
    }

    public final void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "groupType");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_press_click").p("message_group_type", "3").p("message_press_type_detail", "1").p("message_group_type_detail", r4));
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "groupType");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_press").p("message_group_type", "3").p("message_group_type_detail", r4));
    }

    public final void f() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "14"));
    }

    public final void g(@NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r8, "token");
        Intrinsics.checkNotNullParameter(r9, "type");
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_recommend_click").p("gid", r6).p("room_id", r7).p("token", r8).p("recommend_reason", r9);
        if (r10 == false) goto L5;
        String r12 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("is_cool_start", r12));
        return;
    L5:
        r12 = "0";
        goto L6
    }

    public final void h(@NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r8, "token");
        Intrinsics.checkNotNullParameter(r9, "type");
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_recommend_show").p("gid", r6).p("room_id", r7).p("token", r8).p("recommend_reason", r9);
        if (r10 == false) goto L5;
        String r12 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("is_cool_start", r12));
        return;
    L5:
        r12 = "0";
        goto L6
    }
}
