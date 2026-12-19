package com.yy.hiyo.channel.plugins.radio.lunmic.utils;

import biz.ChannelCarouselType;
import com.yy.appbase.account.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.plugins.radio.lunmic.service.c;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicReportTrack {

    @NotNull
    public static final LoopMicReportTrack a = null;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface UserRole {
    }

    static {
        a = new LoopMicReportTrack();
    }

    private LoopMicReportTrack() {
    }

    private final void H(com.yy.yylite.commonbase.hiido.a r2, String r3) {
        i.O(r2.p("function_id", r3));
    }

    private final com.yy.yylite.commonbase.hiido.a i() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    private final j j(String r2) {
        return ((l) ServiceManagerProxy.getService(l.class)).tm(r2);
    }

    private final int k(j r1) {
        if (r1 == null) goto L11;
        y r2 = r1.x();
        if (r2 == null) goto L11;
        ChannelDetailInfo r3 = r2.a1();
        if (r3 == null) goto L11;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L11;
        return r4.carouselType;
    L11:
        return ChannelCarouselType.CCT_NONE.getValue();
    }

    private final String l(j r4) {
        if (r4.t3().S1() == false) goto L6;
        return "1";
    L6:
        if (r4.t3().O(b.n()) == false) goto L9;
        return "2";
    L9:
        if (r4.t3().N() == true) goto L14;
        c r0 = (c) ServiceManagerProxy.getService(c.class);
        String r5 = r4.e();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.channelId");
        if (r0.W2(r5).isHasPermission() == true) goto L14;
        return "4";
    L14:
        return "3";
    }

    public final void A(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_waiting_delete_click");
    }

    public final void B(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_waiting_join_click");
    }

    public final void C(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_waiting_quit_click");
    }

    public final void D(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_waiting_reorder_click");
    }

    public final void E(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_waiting_reorder_done_click");
    }

    public final void F(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_waiting_reorder_drag_click");
    }

    public final void G(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_waiting_show");
    }

    public final void I(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(j(r4)))).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_schedule_select_click");
    }

    public final void J(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(j(r4)))).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_schedule_add_click");
    }

    public final void K(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(j(r4)))).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_schedule_date_click");
    }

    public final void L(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(j(r4)))).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_schedule_delete_anchor_click");
    }

    public final void M(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(j(r4)))).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_schedule_edit_anchor_click");
    }

    public final void N(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(j(r4)))).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_schedule_next_click");
    }

    public final void O(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(j(r4)))).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_schedule_show");
    }

    public final void P(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(j(r4)))).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_schedule_time_click");
    }

    public final void a(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("room_id", r4.e());
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…OM_ID, channel.channelId)");
        H(r5, "turn_info_edit_notify_click");
    }

    public final void b(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("room_id", r4.e());
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…OM_ID, channel.channelId)");
        H(r5, "turn_info_more_click");
    }

    public final void c(long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("live_type", String.valueOf(k(j(r6))));
        r0.put("anchor_uid", String.valueOf(r4));
        com.yy.hiyo.channel.base.hiido.b.h(r4, r6, 44, r0);
    }

    public final void d(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("room_id", r4.e());
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…OM_ID, channel.channelId)");
        H(r5, "turn_info_room_follow_click");
    }

    public final void e(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("room_id", r4.e());
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…OM_ID, channel.channelId)");
        H(r5, "turn_info_room_unfollow_click");
    }

    public final void f(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("room_id", r4.e());
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…OM_ID, channel.channelId)");
        H(r5, "turn_info_edit_schedule_click");
    }

    public final void g(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("room_id", r4.e());
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…OM_ID, channel.channelId)");
        H(r5, "turn_room_info_card_show");
    }

    public final void h(@NotNull j r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r6 = i().p("live_type", String.valueOf(k(r4))).p("room_id", r4.e()).p("anchor_uid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n            .put…CHOR_UID, uid.toString())");
        H(r6, "turn_info_avatar_click");
    }

    public final void m(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_anchor_off");
    }

    public final void n(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_anchor_on");
    }

    public final void o(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_auditionroom_filter_click");
    }

    public final void p(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_auditionroom_live_click");
    }

    public final void q(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_auditionroom_mask_click");
    }

    public final void r(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_enter_anchor_off");
    }

    public final void s(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_enter_anchor_on");
    }

    public final void t(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_notice_edit_done");
    }

    public final void u(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_notice_show");
    }

    public final void v(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(r3)).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_room_follow_show");
    }

    public final void w(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(r3)).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…       .put(ROOM_ID, cid)");
        H(r5, "turn_room_follow_show");
    }

    public final void x(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_roomtitle_click");
    }

    public final void y(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_roomtitle_show");
    }

    public final void z(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r5 = i().p("live_type", String.valueOf(k(r4))).p("officialhouse_user_role", l(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…tReportUserRole(channel))");
        H(r5, "officialhouse_waiting_auditionroom_click");
    }
}
