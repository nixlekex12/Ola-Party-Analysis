package com.yy.im.module.room.refactor.viewmodel;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.module.room.utils.NoSocialGuideHandler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class HiidoReportVM extends IMViewModel {

    @NotNull
    private String f;
    private int g;

    @NotNull
    private String h;

    public HiidoReportVM() {
        this.f = "";
        this.g = -1;
        this.h = "1";
    }

    public static /* synthetic */ void Nf(HiidoReportVM r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.Mf(r1, r2);
    }

    public static /* synthetic */ void Pf(HiidoReportVM r7, String r8, GameInfo r9, String r10, int r11, int r12, boolean r13, int r14, Object r15) {
        if ((r14 & 32) == 0) goto L5;
        boolean r6 = false;
    L6:
        r7.Of(r8, r9, r10, r11, r12, r6);
        return;
    L5:
        r6 = r13;
        goto L6
    }

    private final String jf() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(com.yy.base.env.l.l());
        if (r0 == null) goto L9;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        String r2 = Integer.valueOf(r1.d4()).toString();
        if (r2 == null) goto L9;
        return r2;
    L9:
        return "";
    }

    private final String kf(int r2) {
        if (r2 != 1) goto L5;
        return "6";
    L5:
        if (r2 != 4) goto L7;
        return "9";
    L7:
        if (r2 != 7) goto L9;
        return "4";
    L9:
        if (r2 == 9) goto L16;
        switch(r2) {
            case 13: goto L15;
            case 14: goto L14;
            case 15: goto L13;
            case 16: goto L12;
            default: goto L11;
        };
    L11:
        return "0";
    L12:
        return "8";
    L13:
        return "7";
    L14:
        return "3";
    L15:
        return "2";
    L16:
        return "5";
    }

    public static /* synthetic */ void kg(HiidoReportVM r0, int r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.jg(r1, r2);
    }

    public final void Af() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_emoji_show").p("act_uid", String.valueOf(Ye())).p("scene_source", String.valueOf(getMvpContext().Q().n())));
    }

    public final void Bf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043577").p("function_id", "mg_delete_click"));
    }

    public final void Cf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("function_id", "im_click").p("gid", r4).p("token", ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode()));
    }

    public final void Df(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_emoji_click").p("act_uid", String.valueOf(Ye())).p("scene_source", String.valueOf(getMvpContext().Q().n())).p("emoji_id", String.valueOf(r4 + 1)));
    }

    public final void Ef(boolean r10, @Nullable String r11, int r12) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_invite_click").p("gid", r11);
        if (SystemUtils.r(Ye()) == false) goto L5;
        String r3 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("invite_type", r3).p("act_uid", String.valueOf(Ye()));
        if (r10 == false) goto L9;
        String r13 = "1";
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("if_download", r13).p("precipitation_source", String.valueOf(r12)));
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_image_invite_click").p("gid", r11);
        if (SystemUtils.r(Ye()) == false) goto L13;
        String r15 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("is_ai", r15).p("invite_type", "1").p("is_self", "2"));
        return;
    L13:
        r15 = "2";
        goto L14
    L9:
        r13 = "0";
        goto L10
    L5:
        r3 = "1";
        goto L6
    }

    public final void Ff() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "head_click").p("act_uid", String.valueOf(Ye())));
    }

    public final void Gf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "photo_ent").p("act_uid", String.valueOf(Ye())));
    }

    public final void Ha() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_but_slither").p("scene_type", "1"));
    }

    public final void Hf(int r12, int r13) {
        if (r12 != 1) goto L5;
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_ok").p(RemoteMessageConst.MSGTYPE, "im_pk_game").p("location", "3").p("push_uid", String.valueOf(Ye()));
        String r0 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("user_type", r0).p("source", String.valueOf(r13)));
        return;
    L5:
        if (r12 != 2) goto L11;
        r14 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_ok").p(RemoteMessageConst.MSGTYPE, "im_pk_game").p("location", "3").p("push_uid", String.valueOf(Ye()));
        r0 = "2";
        goto L9
    }

    public final void If() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043577").p("function_id", "mg_delete_pop_cancel_click"));
    }

    public final void Jf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043577").p("function_id", "mg_delete_pop_delete_click"));
    }

    public final void Kf(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_post_card_click").p("act_uid", String.valueOf(Ye()));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("recommend_post_id", r4));
    }

    public final void Lf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043577").p("function_id", "mg_recall_click"));
    }

    public final void Mf(@Nullable String r4, @Nullable String r5) {
        com.yy.im.utils.c.a(null, r4, Ye(), r5);
    }

    public final void Of(@Nullable String r4, @Nullable GameInfo r5, @Nullable String r6, int r7, int r8, boolean r9) {
        if (r5 != null) goto L4;
        return;
    L4:
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", r4).p("act_uid", String.valueOf(Ye()));
        String r0 = "2";
        if (SystemUtils.r(Ye()) == false) goto L7;
        String r11 = "2";
    L8:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("invite_type", r11).p("pk_source", String.valueOf(r7)).p("precipitation_source", String.valueOf(r8));
        if (r9 == true) goto L12;
        r0 = "1";
    L12:
        com.yy.yylite.commonbase.hiido.a r13 = r12.p("cancel_type", r0);
        r13.p("gid", r5.getGid());
        com.yy.yylite.commonbase.hiido.i.O(r13);
        return;
    L7:
        r11 = "1";
        goto L8
    }

    public final void Qf(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131006").p("function_id", "im_pg_master_invite_game_success_report").p("send_type", String.valueOf(r4)));
    }

    public final void Rf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "follow_supernatant_click"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_uid", "" + Ye()).p("follow_enter_type", "15"));
    }

    public final void Sf(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "teamup_datacard_send_enter_click").p("opposite_uid", r4));
    }

    public final void Tf(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "teamup_datacard_send_enter_show").p("opposite_uid", r4));
    }

    public final void Uf(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "teamup_invite_click").p("gid", r4));
    }

    public final void Vf(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "teamup_datacard_show").p("gid", r4));
    }

    public final void Wf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "tips_click").p("act_uid", String.valueOf(Ye())));
    }

    public final void Xf(@Nullable String r6, @Nullable String r7) {
        int r0 = com.yy.im.module.room.utils.d.a(r6);
        if (r0 != 1) goto L5;
        jg(5, r7);
        com.yy.appbase.thirdreport.h r8 = com.yy.appbase.thirdreport.h.a;
        ThirdTrackEvent r9 = new ThirdTrackEvent().a("emoji");
    L18:
        r8.f(r9);
        return;
    L5:
        if (r0 != 2) goto L7;
        jg(1, r7);
        if (p1.k(r6, this.f) == true) goto L14;
    L16:
        r8 = com.yy.appbase.thirdreport.h.a;
        ThirdTrackEvent r10 = new ThirdTrackEvent();
    L10:
        r9 = r10.a("speak");
        goto L18
    L14:
        if (this.g == (-1)) goto L16;
        this.f = "";
        this.g = -1;
        goto L16
    L7:
        if (r0 != 3) goto L20;
        jg(11, r7);
        r8 = com.yy.appbase.thirdreport.h.a;
        r8.f(new ThirdTrackEvent().a("emoji"));
        r10 = new ThirdTrackEvent();
        goto L10
    }

    public final void Yf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_voice_stop_click").p("scene_type", "1"));
    }

    public final void Zf() {
        com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "score_pop_pk_click");
    }

    public final void ag(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "words");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").e("IM_prologue_click").p("IM_prologue_words", r3));
    }

    public final void bf(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "state");
        Intrinsics.checkNotNullParameter(r5, "targetId");
        Intrinsics.checkNotNullParameter(r6, "remaining");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "message_box_click").p("upgrade_state", r4).p("ai_character", r5).p("message_remain", r6));
    }

    public final void bg(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "words");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").e("IM_prologue_show").p("IM_prologue_words", r3));
    }

    public final void cf(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028009").p("function_id", "IM_private_block_click").p("message_enter", String.valueOf(getMvpContext().Q().o())).p("message_match_type", String.valueOf(getMvpContext().Q().m())).p("act_uid", String.valueOf(Ye())).p("source", this.h);
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("state", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void cg() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "show").p(RemoteMessageConst.MSGTYPE, "push_grant").p("location", "3"));
    }

    public final void df() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028009").p("function_id", "IM_private_block_double_click").p("message_enter", String.valueOf(getMvpContext().Q().o())).p("message_match_type", String.valueOf(getMvpContext().Q().m())).p("act_uid", String.valueOf(Ye())).p("source", this.h));
    }

    public final void dg(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_invite_cancel_click").p("gid", r5));
    }

    public final void ef(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "10").p("gid", r5).p("act_uid", String.valueOf(r6)));
    }

    public final void eg() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028009").p("function_id", "IM_private_report_click").p("message_enter", String.valueOf(getMvpContext().Q().o())).p("message_match_type", String.valueOf(getMvpContext().Q().m())).p("act_uid", String.valueOf(Ye())).p("source", this.h));
    }

    public final void ff() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "IM_private_follow_click").p("message_enter", String.valueOf(getMvpContext().Q().o())).p("message_match_type", String.valueOf(getMvpContext().Q().m())).p("act_uid", String.valueOf(Ye())).p("source", this.h);
        if (getMvpContext().Q().A() == false) goto L5;
        String r1 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("location_type", r1);
        if (getMvpContext().Q().A() == false) goto L9;
        String r3 = jf();
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r2.p("identity", r3));
        return;
    L9:
        r3 = "";
        goto L10
    L5:
        r1 = "1";
        goto L6
    }

    public final void fg() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_click").p("content_type", "1"));
    }

    public final void gf() {
        String r1 = "";
        if (getMvpContext().Q().o() != 2) goto L5;
        String r0 = "playwithfriends";
    L6:
        int r2 = getMvpContext().Q().s();
        if (r2 == 0) goto L11;
        if (r2 != 1) goto L12;
        r1 = "2";
    L12:
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_enter_click");
        if ((!kotlin.text.h.C(r0)) == false) goto L16;
        r3.p("referer", r0);
    L16:
        if ((!kotlin.text.h.C(r1)) == false) goto L18;
        r3.p("game_tab", r1);
    L18:
        com.yy.yylite.commonbase.hiido.i.O(r3);
        return;
    L11:
        r1 = "1";
        goto L12
    L5:
        r0 = "";
        goto L6
    }

    public final void gg(@NotNull com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "mRoomSlot");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("act_uid", String.valueOf(Ye()));
        if (r4.a.mMyStatus.isMicOpen() == false) goto L5;
        String r6 = "1";
    L6:
        r0.p("out_mic_state", r6);
        r0.p("enter_mic_state", String.valueOf(r5));
        com.yy.yylite.commonbase.hiido.i.O(r0);
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public final void hf(boolean r9, @NotNull GameInfo r10, int r11, int r12, int r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r10, "gameInfo");
        if (r9 == false) goto L5;
        String r15 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_content_click").p("gid", r10.getGid()).p("row_id", String.valueOf(r12)).p("line_id", String.valueOf(r11)).p("if_download", r15));
        StringBuilder r16 = new StringBuilder();
        r16.append(r10.gid);
        r16.append(":");
        if (r14 == false) goto L9;
        r16.append("1");
    L10:
        r16.append(":");
        r16.append(String.valueOf(r12));
        r16.append(":");
        r16.append(String.valueOf(r11));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "pk_game").p("act_uid", String.valueOf(Ye())).p("gid", r10.getGid()).p("pk_source", String.valueOf(r13)).p("gid_type", r16.toString()));
        return;
    L9:
        r16.append("2");
        goto L10
    L5:
        r15 = "2";
        goto L6
    }

    public final void hg(long r4) {
        if (r4 == 0) goto L6;
        long r5 = Math.abs((System.currentTimeMillis() - r4) / ((long) 1000));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "cancel_voice").p("voice_time", String.valueOf(r5)).p("act_uid", String.valueOf(Ye())));
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m809if() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_enter_show"));
    }

    public final void ig(@NotNull NoSocialGuideHandler.c r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        int r0 = r8.a();
        if (r0 == 1) goto L38;
        String r6 = "";
        if (r0 == 2) goto L27;
        if (r0 != 3) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20023799");
        String r2 = "hi_emoji_show";
    L39:
        com.yy.yylite.commonbase.hiido.a r9 = r1.p("function_id", r2).p("act_uid", String.valueOf(r8.d())).p("scene_source", String.valueOf(getMvpContext().Q().n()));
    L40:
        com.yy.yylite.commonbase.hiido.i.O(r9);
        return;
    L9:
        if (r0 == 4) goto L15;
        if (r0 != 5) goto L42;
        r1 = com.yy.yylite.commonbase.hiido.a.o().d("20023799");
        r2 = "hi_emoji_close";
        goto L39
    L42:
        return;
    L15:
        if (r8.b() == null) goto L18;
        this.g = CommonExtensionsKt.o(r8.b());
    L18:
        if (r8.c() == null) goto L24;
        String r3 = r8.c();
        if (r3 == null) goto L23;
        r6 = r3;
    L23:
        this.f = r6;
    L24:
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "hi_emoji_click").p("act_uid", String.valueOf(r8.d())).p("scene_source", String.valueOf(getMvpContext().Q().n()));
        String r10 = String.valueOf(r8.b());
        String r5 = "emoji_id";
    L37:
        r9 = r4.p(r5, r10);
        goto L40
    L27:
        if (r8.b() == null) goto L30;
        this.g = CommonExtensionsKt.o(r8.b());
    L30:
        if (r8.c() == null) goto L36;
        String r7 = r8.c();
        if (r7 == null) goto L35;
        r6 = r7;
    L35:
        this.f = r6;
    L36:
        r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "hi_btn_click").p("act_uid", String.valueOf(r8.d())).p("scene_source", String.valueOf(getMvpContext().Q().n()));
        r10 = String.valueOf(r8.b());
        r5 = "msg_id";
        goto L37
    L38:
        r1 = com.yy.yylite.commonbase.hiido.a.o().d("20023799");
        r2 = "hi_btn_show";
        goto L39
    }

    public final void jg(int r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "send_message").p(RemoteMessageConst.MSGTYPE, String.valueOf(r4)).p("act_uid", String.valueOf(Ye())).p("message_match_type", String.valueOf(getMvpContext().Q().m()));
        if (getMvpContext().Q().A() == false) goto L5;
        String r0 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("location_type", r0);
        if (getMvpContext().Q().A() == false) goto L9;
        String r1 = jf();
    L10:
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("identity", r1);
        if (r5 != null) goto L13;
    L18:
        com.yy.yylite.commonbase.hiido.i.O(r8);
        return;
    L13:
        if (r5.length() != 0) goto L15;
        boolean r2 = true;
    L16:
        if (r2 == true) goto L18;
        r8.p("referer", r5);
        goto L18
    L15:
        r2 = false;
        goto L16
    L9:
        r1 = "";
        goto L10
    L5:
        r0 = "1";
        goto L6
    }

    public final void lf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045131").p("function_id", "channel_tenor_emotion_click").p("scene_type", "1").p("emotion_url", r4));
    }

    public final void lg(int r13, @Nullable GameMessageModel r14) {
        int r1 = -1;
        if (r13 != 1) goto L5;
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_miss").p(RemoteMessageConst.MSGTYPE, "im_pk_game").p("location", "3").p("push_uid", String.valueOf(Ye())).p("user_type", "1");
        if (r14 == null) goto L13;
    L12:
        r1 = r14.getSource();
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r15.p("source", String.valueOf(r1)));
        return;
    L5:
        if (r13 != 2) goto L15;
        r15 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_miss").p(RemoteMessageConst.MSGTYPE, "im_pk_game").p("location", "3").p("push_uid", String.valueOf(Ye())).p("user_type", "2");
        if (r14 == null) goto L13;
    }

    public final void mf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131780").e("gift_entry_click"));
    }

    public final void mg() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "follow_supernatant_show"));
    }

    public final void nf(@NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_invite_cancel_click").p("gid", r4.gid));
    }

    public final void ng() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045131").p("function_id", "channel_tenor_enter_click").p("scene_type", "1"));
    }

    public final void og(long r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_but_click").p("scene_type", "1").p("remain_time", r4 + ""));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("200-023781").p("function_id", "show").p("message_enter", String.valueOf(getMvpContext().Q().o())));
        if (getMvpContext().Q().o() == 6) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "show").p("last_1_source", kf(getMvpContext().Q().o())).p("act_uid", String.valueOf(Ye())));
    L5:
        RelationInfo r0 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(Ye());
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "IM_private_page_show").p("message_enter", String.valueOf(getMvpContext().Q().o())).p("message_match_type", String.valueOf(getMvpContext().Q().m())).p("act_uid", String.valueOf(Ye())).p("follow_type", String.valueOf(r0.getRelation().getValue()));
        if (getMvpContext().Q().A() == false) goto L8;
        String r2 = "2";
    L9:
        com.yy.yylite.commonbase.hiido.a r3 = r1.p("location_type", r2);
        if (getMvpContext().Q().A() == false) goto L12;
        String r4 = jf();
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r3.p("identity", r4));
        return;
    L12:
        r4 = "";
        goto L13
    L8:
        r2 = "1";
        goto L9
    }

    public final void pf(@NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_invite_join_click").p("gid", r4.gid);
        if (SystemUtils.r(Ye()) == false) goto L5;
        String r0 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("is_ai", r0));
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public final void qf(@NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_invite_no_click").p("gid", r4.gid);
        if (SystemUtils.r(Ye()) == false) goto L5;
        String r0 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("is_ai", r0));
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public final void rf(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "4").p("gid", r5));
    }

    public final void sf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "message_chat_notfriendtoast_follow").p("act_uid", String.valueOf(Ye())).p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public final void tf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "message_chat_not_friend_show").p("act_uid", String.valueOf(Ye())).p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public final void uf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "IM_private_profile_avatar_click").p("message_enter", String.valueOf(getMvpContext().Q().o())).p("act_uid", String.valueOf(Ye())));
    }

    public final void vf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "IM_private_profile_attraction_click").p("message_enter", String.valueOf(getMvpContext().Q().o())).p("act_uid", String.valueOf(Ye())));
    }

    public final void wf(@Nullable List<Integer> r4, @Nullable List<String> r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "appeals");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "IM_private_profile_show").p("message_enter", String.valueOf(getMvpContext().Q().o())).p("message_match_type", String.valueOf(getMvpContext().Q().m())).p("act_uid", String.valueOf(Ye()));
        String r1 = "";
        if (r4 == null) goto L6;
        String r7 = r4.toString();
        if (r7 == null) goto L6;
    L7:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("user_label", r7).p("attrection", r6);
        if (r5 == null) goto L13;
        String r9 = r5.toString();
        if (r9 == null) goto L13;
        r1 = r9;
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("topic_recommend", r1));
        return;
    L6:
        r7 = "";
        goto L7
    }

    public final void xf() {
        com.yy.appbase.thirdreport.h r0 = com.yy.appbase.thirdreport.h.a;
        r0.f(new ThirdTrackEvent().a("send_message"));
        r0.f(new ThirdTrackEvent().a("IM_Send_Message"));
    }

    public final void yf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_bbs_click"));
    }

    public final void zf() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_card_close").p("act_uid", String.valueOf(Ye())).p("scene_source", String.valueOf(getMvpContext().Q().n())));
    }
}
