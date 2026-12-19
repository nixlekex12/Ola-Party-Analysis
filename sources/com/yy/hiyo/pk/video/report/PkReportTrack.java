package com.yy.hiyo.pk.video.report;

import com.yy.yylite.commonbase.hiido.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PkReportTrack {

    @NotNull
    public static final PkReportTrack a = null;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface NoticeState {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface Type {
    }

    static {
        a = new PkReportTrack();
    }

    private PkReportTrack() {
    }

    private final void T(com.yy.yylite.commonbase.hiido.a r2, String r3) {
        i.O(r2.p("function_id", r3));
    }

    private final com.yy.yylite.commonbase.hiido.a x() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    public void A(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "settings_panel_initiate_sending");
    }

    public void B(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "pk_initiate_success");
    }

    public void C(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "pk_initiate_timeout");
    }

    public void D(int r3, int r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r6 = x().p("pk_results", String.valueOf(r3)).p("pk_scores", String.valueOf(r4)).p("other_pk_scores", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n                …otherPkScores.toString())");
        T(r6, "pk_end");
    }

    public final void E(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.a r6 = x().p("round_id", r3).p("room_id", r4).p("owner_id", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n                …\"owner_id\", \"$anchorUid\")");
        T(r6, "pkstreaks_enter_click");
    }

    public void F() {
        T(x(), "pk_punishment_end");
    }

    public final void G(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "punishment");
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2)).p("punish_content", r4);
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\",…ish_content\", punishment)");
        T(r3, "quick_pk_receive_click");
    }

    public final void H(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "punishment");
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2)).p("punish_content", r4);
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\",…ish_content\", punishment)");
        T(r3, "quick_pk_invitation_receive");
    }

    public final void I(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "quick_pk_invitation_click");
    }

    public final void J(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "quick_pk_receive_invitation");
    }

    public final void K(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "quick_pk_other_refused");
    }

    public final void L(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "quick_pk_refuse_click");
    }

    public final void M(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "quick_pk_invitation_sending");
    }

    public final void N(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "quick_pk_timeout_not_accepted");
    }

    public final void O() {
        T(x(), "pk_punishment_content_edit");
    }

    public final void P() {
        T(x(), "pk_punishment_content_refresh");
    }

    public void Q(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "pk_initiate_receive");
    }

    public void R() {
        T(x(), "settings_panel_punishment_refresh");
    }

    public void S(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "pk_initiate_refused");
    }

    public void U(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r6 = x().p("round_id", r3).p("room_id", r4).p("room_type", "6").p("owner_id", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n                …\"owner_id\", \"$anchorUid\")");
        T(r6, "addition_gift_effect");
    }

    public void V(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r6 = x().p("round_id", r3).p("room_id", r4).p("room_type", "6").p("owner_id", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n                …\"owner_id\", \"$anchorUid\")");
        T(r6, "addition_gift_send_guide_show");
    }

    public void W() {
        T(x(), "settings_panel_punishment_input");
    }

    public void X(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "pk_match_waiting_panel_show");
    }

    public void Y(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("pk_grade", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                .put(\"pk_grade\", \"$stage\")");
        T(r3, "pk_help_page_show");
    }

    public void Z(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("pk_grade", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                .put(\"pk_grade\", \"$stage\")");
        T(r3, "pk_record_page_show");
    }

    public void a(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "otherCid");
        Intrinsics.checkNotNullParameter(r5, "punishText");
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2)).p("other_channel_id", r4).p("punish_content", r5);
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                …ish_content\", punishText)");
        T(r3, "pk_initiated_receive_click");
    }

    public void a0(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("pk_grade", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                .put(\"pk_grade\", \"$stage\")");
        T(r3, "pk_reward_page_show");
    }

    public void b(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "hostType");
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2)).p("host_type", r4);
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                …ut(\"host_type\", hostType)");
        T(r3, "pk_mode_attention_click");
    }

    public void b0(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "pk_get_initiate_popups_show");
    }

    public void c(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "pk_match_waiting_panel_close_click");
    }

    public void c0(int r3, @NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "users");
        com.yy.yylite.commonbase.hiido.a r6 = x().p("number_user_lists", String.valueOf(r3));
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r6.p("pk_source", r7).p("user_list_details", r4);
        Intrinsics.checkNotNullExpressionValue(r8, "event()\n                …ser_list_details\", users)");
        T(r8, "pk_settings_panel_show");
        return;
    L5:
        r7 = "0";
        goto L6
    }

    public void d(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r6 = x().p("round_id", r3).p("room_id", r4).p("room_type", "6").p("owner_id", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n                …\"owner_id\", \"$anchorUid\")");
        T(r6, "addition_gift_send_btn_click");
    }

    public void d0(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "otherCid");
        Intrinsics.checkNotNullParameter(r5, "punishText");
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2)).p("other_channel_id", r4).p("punish_content", r5);
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                …ish_content\", punishText)");
        T(r3, "start_pk_connection_mode");
    }

    public void e(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("pk_grade", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                .put(\"pk_grade\", \"$stage\")");
        T(r3, "help_click");
    }

    public void f(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("pk_grade", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                .put(\"pk_grade\", \"$stage\")");
        T(r3, "pk_record_entra_click");
    }

    public void g(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("pk_grade", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                .put(\"pk_grade\", \"$stage\")");
        T(r3, "pk_ranking_entra_click");
    }

    public void h(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("pk_grade", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                .put(\"pk_grade\", \"$stage\")");
        T(r3, "pk_reward_entra_click");
    }

    public void i(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "pk_get_initiate_popups_confirm_click");
    }

    public void j(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "pk_get_initiate_popups_overtime");
    }

    public void k(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "pk_get_initiate_popups_refuse_click");
    }

    public void l(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "listType");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("list_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …ut(\"list_type\", listType)");
        T(r4, "quick_pk_toff_list");
    }

    public void m(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"other_uid\", \"$otherUid\")");
        T(r3, "pk_initiated_refuse_click");
    }

    public void n(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "settings_panel_anchor_choose_click");
    }

    public void o(@NotNull String r3, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r6, "noticeState");
        com.yy.yylite.commonbase.hiido.a r5 = x().p("notice_state", r6).p("owner_id", String.valueOf(r4)).p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n                …       .put(ROOM_ID, cid)");
        T(r5, "settings_panel_initiate_notice_click");
    }

    public void p(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "settings_panel_match_click");
    }

    public final void q(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "pk_setting_panel_guildhouse_click");
    }

    public void r(@NotNull String r2, long r3, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3));
        if (r5 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r4.p("pk_source", r6).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …       .put(ROOM_ID, cid)");
        T(r7, "settings_panel_search_click");
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public void s(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "settings_panel_search_result_show");
    }

    public void t(@NotNull String r3, long r4, long r6, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = x().p("country_id", r8).p("other_uid", String.valueOf(r6)).p("owner_id", String.valueOf(r4)).p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n                …       .put(ROOM_ID, cid)");
        T(r5, "settings_panel_search_initiate_click");
    }

    public void u(@NotNull String r2, long r3, long r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2).p("choose_time", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …ose_time\", \"$timeLength\")");
        T(r4, "settings_panel_time_confirm_click");
    }

    public void v(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = x().p("owner_id", String.valueOf(r3)).p("room_id", r2);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n                …       .put(ROOM_ID, cid)");
        T(r4, "settings_panel_time_set_click");
    }

    public void w() {
        T(x(), "disconnect_pk_button_click");
    }

    public void y() {
        T(x(), "initiate_pk_button_click");
    }

    public void z(long r2, long r4, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        com.yy.yylite.commonbase.hiido.a r3 = x().p("other_uid", String.valueOf(r2)).p("owner_id", String.valueOf(r4)).p("pk_source", String.valueOf(r7)).p("room_id", r6);
        Intrinsics.checkNotNullExpressionValue(r3, "event()\n                …       .put(ROOM_ID, cid)");
        T(r3, "settings_panel_initiate_click");
    }
}
