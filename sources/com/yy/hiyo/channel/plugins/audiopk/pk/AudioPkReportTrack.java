package com.yy.hiyo.channel.plugins.audiopk.pk;

import com.yy.yylite.commonbase.hiido.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioPkReportTrack {

    @NotNull
    public static final AudioPkReportTrack a = null;
    private static long b;

    @NotNull
    private static String c;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface DealType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface MatchState {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface NoticeState {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface PkResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface RelationType {
    }

    static {
        a = new AudioPkReportTrack();
        c = "";
    }

    private AudioPkReportTrack() {
    }

    private final com.yy.yylite.commonbase.hiido.a q() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60087615");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a r() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID_2)");
        return r0;
    }

    private final void u(com.yy.yylite.commonbase.hiido.a r2, String r3) {
        i.O(r2.p("function_id", r3));
    }

    public final void A(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "resultType");
        com.yy.yylite.commonbase.hiido.a r4 = q().p("result_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"result_type\", resultType)");
        u(r4, "pk_result_popups_show");
    }

    public final void B(@NotNull String r2, long r3, @NotNull String r5, long r6, long r8) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r5, "matchState");
        com.yy.yylite.commonbase.hiido.a r4 = q().p("match_time", String.valueOf(r3)).p("match_state", r5).p("owner_id", String.valueOf(r6)).p("room_id", r2).p("other_uid", String.valueOf(r8));
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put…\"other_uid\", \"$otherUid\")");
        u(r4, "pk_match_waiting");
    }

    public final void a(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_setting_panel_punish_click");
    }

    public final void b(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_pk_match_waiting_panel_close_click");
    }

    public final void c(@NotNull String r2, long r3, long r5, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r7, "relationType");
        com.yy.yylite.commonbase.hiido.a r4 = q().p("owner_id", String.valueOf(r3)).p("room_id", r2).p("relation_type", r7).p("other_uid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put…\"other_uid\", \"$otherUid\")");
        u(r4, "pk_friend_invite_click");
    }

    public final void d(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = q().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put…       .put(ROOM_ID, cid)");
        u(r4, "pk_random_match_click");
    }

    public final void e() {
        u(q(), "pk_boost_btn_click");
    }

    public final void f() {
        u(q(), "popups_surrender_click");
    }

    public final void g(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r6 = q().p("invite_btn_type", r3).p("owner_id", String.valueOf(r5)).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n            .put…       .put(ROOM_ID, cid)");
        u(r6, "pk_invite_deal_click");
    }

    public final void h(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_settings_panel_anchor_choose_click");
    }

    public final void i(@NotNull String r3, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r6, "noticeState");
        com.yy.yylite.commonbase.hiido.a r5 = r().p("notice_state", r6).p("owner_id", String.valueOf(r4)).p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r5, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r5, "chat_settings_panel_initiate_notice_click");
    }

    public final void j(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_settings_panel_roomsearch_click");
    }

    public final void k(@NotNull String r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r5, "otherCid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2).p("target_room_id", r5);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…arget_room_id\", otherCid)");
        u(r4, "chat_settings_panel_usersearch_initiate_click");
    }

    public final void l(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_settings_panel_search_enter_click");
    }

    public final void m(@NotNull String r2, long r3, long r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2).p("choose_time", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…ose_time\", \"$timeLength\")");
        u(r4, "chat_settings_panel_time_confirm_click");
    }

    public final void n(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_settings_panel_time_set_click");
    }

    public final void o(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_settings_panel_usersearch_click");
    }

    public final void p(@NotNull String r2, long r3, long r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2).p("other_uid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…\"other_uid\", \"$otherUid\")");
        u(r4, "chat_settings_panel_usersearch_initiate_click");
    }

    @NotNull
    public final String s() {
        return c;
    }

    public final long t() {
        return b;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        c = r2;
    }

    public final void w(long r1) {
        b = r1;
    }

    public final void x(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "pkEnterTimes");
        Intrinsics.checkNotNullParameter(r4, "pkSwitchTimes");
        com.yy.yylite.commonbase.hiido.a r5 = q().p("pk_enter_times", r3).p("pk_switch_times", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…ch_times\", pkSwitchTimes)");
        u(r5, "pk_page_show");
    }

    public final void y(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_pk_match_waiting_panel_show");
    }

    public final void z(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = r().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event2()\n            .pu…       .put(ROOM_ID, cid)");
        u(r4, "chat_pk_get_initiate_popups_show");
    }
}
