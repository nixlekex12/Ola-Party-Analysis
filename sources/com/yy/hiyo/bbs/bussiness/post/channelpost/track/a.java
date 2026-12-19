package com.yy.hiyo.bbs.bussiness.post.channelpost.track;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final void t(com.yy.yylite.commonbase.hiido.a r1) {
        i.O(r1);
    }

    public final void a(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "hasRedDot");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r6 = j("20036879").p("function_id", "group_zone_msg_list_entrance_click").p("red_pot_display_type", r4).p("room_id", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r6);
    }

    public final void b(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "hasRedDot");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r6 = j("20036879").p("function_id", "group_zone_msg_list_entrance_show").p("red_pot_display_type", r4).p("room_id", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r6);
    }

    public final void c(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "onlyChannlPost");
        Intrinsics.checkNotNullParameter(r5, "syncToSquare");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r7 = j("20036879").p("function_id", "post_posting_success").p("only_post_zone", r4).p("Sync_to_square", r5).p("room_id", r6);
        Intrinsics.checkNotNullExpressionValue(r7, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r7);
    }

    public final void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r5 = j("20036879").p("function_id", "group_zone_setting_entranc_btn_click").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r5);
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r5 = j("20036879").p("function_id", "group_zone_setting_close").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r5);
    }

    public final void f(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "postPerm");
        Intrinsics.checkNotNullParameter(r5, "topPerm");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r7 = j("20036879").p("function_id", "group_zone_setting_success").p("setting_post_type", r4).p("setting_manage_type", r5).p("room_id", r6);
        Intrinsics.checkNotNullExpressionValue(r7, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r7);
    }

    public final void g(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r5 = j("20036879").p("function_id", "group_zone_setting_entrance_btn_show").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r5);
    }

    public final void h() {
        com.yy.yylite.commonbase.hiido.a r0 = j("20036879").p("function_id", "group_zone_featured_tab_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…zone_featured_tab_click\")");
        t(r0);
    }

    public final void i() {
        com.yy.yylite.commonbase.hiido.a r0 = j("20036879").p("function_id", "group_zone_featured_tab_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…_zone_featured_tab_show\")");
        t(r0);
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a j(@Nullable String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(id)");
        return r3;
    }

    public final void k(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r5 = j("20036879").p("function_id", "txt_manage_hint_close").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r5);
    }

    public final void l(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r5 = j("20036879").p("function_id", "txt_manage_hint_show").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r5);
    }

    public final void m(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r6 = j("20036879").p("function_id", "group_zone_manage_entranc_btn_click").p("post_manage_entrance_source", r4).p("room_id", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r6);
    }

    public final void n(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r5 = j("20036879").p("function_id", "txt_no_post_hint_btn_click").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r5);
    }

    public final void o(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r5 = j("20036879").p("function_id", "txt_no_post_hint_show").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r5);
    }

    public final void p(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "operType");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r6 = j("20036879").p("function_id", "group_zone_manage_btn_click").p("post_manage_type", r4).p("room_id", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event(\"20036879\").put(FU…put(\"room_id\", channelId)");
        t(r6);
    }

    public final void q(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "operType");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r6, "postId");
        com.yy.yylite.commonbase.hiido.a r7 = j("20036879").p("function_id", "group_zone_manage_btn_success").p("post_manage_type", r4).p("room_id", r5).p("post_id", r6);
        Intrinsics.checkNotNullExpressionValue(r7, "event(\"20036879\").put(FU…  .put(\"post_id\", postId)");
        t(r7);
    }

    public final void r() {
        com.yy.yylite.commonbase.hiido.a r0 = j("20036879").p("function_id", "group_zone_posr_tab_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…oup_zone_posr_tab_click\")");
        t(r0);
    }

    public final void s() {
        com.yy.yylite.commonbase.hiido.a r0 = j("20036879").p("function_id", "group_zone_post_tab_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…roup_zone_post_tab_show\")");
        t(r0);
    }
}
