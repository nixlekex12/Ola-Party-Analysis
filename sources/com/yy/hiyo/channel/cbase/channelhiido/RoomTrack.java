package com.yy.hiyo.channel.cbase.channelhiido;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.facebook.ads.AdError;
import com.huawei.hms.push.HmsMessageService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.thirdreport.h;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.yylite.commonbase.hiido.i;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final enum RoomTrack extends Enum<RoomTrack> {
    private static final /* synthetic */ RoomTrack[] $VALUES = null;
    public static final RoomTrack INSTANCE = null;
    private Map<String, com.yy.hiyo.channel.module.recommend.base.channelhiido.a> attentionMap;
    private Map<String, com.yy.hiyo.channel.module.recommend.base.channelhiido.a> ktvMap;
    private Map<String, com.yy.hiyo.channel.module.recommend.base.channelhiido.a> mKtvListMap;
    private Map<String, com.yy.hiyo.channel.module.recommend.base.channelhiido.a> mNearbyListMap;
    private Map<String, com.yy.hiyo.channel.module.recommend.base.channelhiido.a> mNearbyMap;
    private Map<String, com.yy.hiyo.channel.module.recommend.base.channelhiido.a> mOpearListMap;
    private Map<String, com.yy.hiyo.channel.module.recommend.base.channelhiido.a> map;
    private Map<String, com.yy.hiyo.channel.module.recommend.base.channelhiido.a> opearMap;

    static {
        RoomTrack r0 = new RoomTrack("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new RoomTrack[]{r0};
    }

    private RoomTrack(String r1, int r2) {
        super(r1, r2);
        this.map = new ConcurrentHashMap();
        this.attentionMap = new ConcurrentHashMap();
        this.ktvMap = new ConcurrentHashMap();
        this.opearMap = new ConcurrentHashMap();
        this.mNearbyMap = new ConcurrentHashMap();
        this.mKtvListMap = new ConcurrentHashMap();
        this.mOpearListMap = new ConcurrentHashMap();
        this.mNearbyListMap = new ConcurrentHashMap();
    }

    private com.yy.yylite.commonbase.hiido.a event() {
        return com.yy.hiyo.channel.base.hiido.a.a.h();
    }

    private com.yy.yylite.commonbase.hiido.a event(String r2) {
        return com.yy.hiyo.channel.base.hiido.a.a.i(r2);
    }

    private void report(com.yy.yylite.commonbase.hiido.a r1) {
        i.O(r1);
    }

    private void reportRoomListGuideClose(int r4) {
        i.O(event().p("function_id", "guide_fin_close").p("guide_fin_close_type", "" + r4));
    }

    public static String urlEncoderContent(String r3) {
        return URLEncoder.encode(r3, "UTF-8");
    L4:
        e = move-exception;
        m.l("RoomTrack", "urlEncoderContent e=%s", new Object[]{e.toString()});
        return r3;
    }

    public static RoomTrack valueOf(String r1) {
        return (RoomTrack) Enum.valueOf(RoomTrack.class, r1);
    }

    public static RoomTrack[] values() {
        return (RoomTrack[]) $VALUES.clone();
    }

    public void anchorListAddNewClick() {
        i.P(event().p("function_id", "anchorlist_add_newmember_click"));
    }

    public void anchorListDeleteClick() {
        i.P(event().p("function_id", "anchorlist_delete_click"));
    }

    public void anchorListEditClick() {
        i.P(event().p("function_id", "anchorlist_edit_click"));
    }

    public void anchorListEnterClick() {
        i.P(event().p("function_id", "anchorlist_enter_click"));
    }

    public void anchorListRuleClick() {
        i.P(event().p("function_id", "anchorlist_rule_click"));
    }

    public void anchorListSearchAddMemberClick() {
        i.P(event().p("function_id", "anchorlist_searchmember_add_member_click"));
    }

    public void anchorListSearchClick() {
        i.P(event().p("function_id", "anchorlist_searchmember_click"));
    }

    public void calculatorInstructionShow(String r4) {
        report(event().p("function_id", "cal_instr_pop_click").p("room_id", r4));
    }

    public void calculatorPopCloseClick(String r4) {
        report(event().p("function_id", "cal_pop_turnoff_but_click").p("room_id", r4));
    }

    public void calculatorPopResetClick(String r4) {
        report(event().p("function_id", "cal_pop_reset_but_click").p("room_id", r4));
    }

    public void calculatorPopShow(String r4) {
        report(event().p("function_id", "cal_pop_show").p("room_id", r4));
    }

    public void calculatorRankHelpClick(String r4) {
        report(event().p("function_id", "cal_instr_pop_ques_click").p("room_id", r4));
    }

    public void calculatorRankShow(String r4, String r5, String r6) {
        report(event().p("function_id", "charm_cal_list_show").p("room_id", r4).p("if_detail", r5).p("charm", r6));
    }

    public void changeGameClick(String r10, String r11, String r12) {
        if (p1.E(r10) == false) goto L9;
        com.yy.yylite.commonbase.hiido.a r13 = event("20028823").p("room_id", r10);
        if (r12 != null) goto L8;
        r12 = "";
    L8:
        com.yy.yylite.commonbase.hiido.a r14 = r13.p("now_gid", r12).p("gid", r11).p("function_id", "change_game_click").p("user_role", "");
    L14:
        i.O(r14);
        return;
    L9:
        int r0 = getUserRole(r10);
        com.yy.yylite.commonbase.hiido.a r15 = event("20028823").p("room_id", r10);
        if (r12 != null) goto L13;
        r12 = "";
    L13:
        r14 = r15.p("now_gid", r12).p("gid", r11).p("function_id", "change_game_click").p("user_role", String.valueOf(r0));
        goto L14
    }

    public void channelCreateClickReport() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_switch_panel_creat_click"));
    }

    public void channelInvitePanelShow() {
        i.P(event().p("function_id", "private_channel_invite_panel_show"));
    }

    public void channelModelClickReport() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_channel_switch_click"));
    }

    public void channelModelItemClickReport() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_switch_panel_click"));
    }

    public void channelModelShowReport() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_channel_switch_show"));
    }

    public void channelSlide() {
        i.P(event().p("function_id", "channel_list_slide"));
    }

    public void channelSwipe(boolean r4, String r5, String r6, int r7) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_content_slide");
        if (r4 == false) goto L5;
        String r8 = "2";
    L6:
        i.O(r0.p("slide_direction", r8).p("room_id_1 ", r5).p("room_id_2", r6).p("slide_times", r7 + ""));
        return;
    L5:
        r8 = "1";
        goto L6
    }

    public void clickLock(String r4) {
        i.O(event().p("function_id", "right_up_lock_but_click").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void clickLockOk(String r5) {
        i.O(event().p("function_id", "room_lock_pop_ok_click").p("room_id", r5).p("user_role", String.valueOf(getUserRole(r5))).p("gid", getPluginId(r5)).p("gid", getPluginId(r5)).p("user_role", String.valueOf(getUserRole(r5))));
    }

    public void clickSaveNotice(String r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r0 = event("20032441").p("function_id", "notice_save_click");
        if (r5 == false) goto L5;
        String r6 = "1";
    L6:
        i.O(r0.p("if_notify_partners", r6).p("room_id", r4));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public void clickUnlock(String r5) {
        i.O(event().p("function_id", "right_up_unlock_but_click").p("room_id", r5).p("user_role", String.valueOf(getUserRole(r5))).p("gid", getPluginId(r5)).p("gid", getPluginId(r5)).p("user_role", String.valueOf(getUserRole(r5))));
    }

    public void clickUnlockOk(String r4) {
        i.O(event().p("function_id", "room_unlock_pop_ok_click").p("room_id", r4).p("user_role", String.valueOf(getUserRole(r4))).p("gid", getPluginId(r4)));
    }

    public void clickUserLockCancel(String r5) {
        int r0 = getUserRole(r5);
        i.O(event().p("function_id", "code_pop_cancel_click").p("room_id", r5).p("gid", getPluginId(r5)).p("user_role", String.valueOf(r0)));
    }

    public void clickUserLockEnter(String r5) {
        int r0 = getUserRole(r5);
        i.O(event().p("function_id", "code_pop_enter_click").p("room_id", r5).p("gid", getPluginId(r5)).p("user_role", String.valueOf(r0)));
    }

    public void closeMyChannelPage() {
        i.P(event().p("function_id", "cancel_click"));
    }

    public void createTabShow() {
        i.P(event().p("function_id", "channel_create_show"));
    }

    public void createdPageShow() {
        i.P(event().p("function_id", "broadcast_select_show"));
    }

    public void enterChannelClick(String r4) {
        i.P(event().p("function_id", "channel_enter_click").p("room_id", r4));
    }

    public void enterLiveClick() {
        i.P(event().p("function_id", "live_enter_click"));
    }

    public void enterPartyClick() {
        i.P(event().p("function_id", "party_enter_click"));
    }

    public void fullScreenClick(String r3, String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129245").p("room_screen_status", r4).p("function_id", "full_screen_web_click").p("activity_id", r3));
    }

    public String getPluginId(j r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.R2() == null) goto L16;
        ChannelPluginData r4 = r3.R2().yf();
        if (r4 != null) goto L11;
        return "";
    L11:
        if (r4.getPluginId() != null) goto L14;
        return "";
    L14:
        return r4.getPluginId();
    L16:
        return "";
    }

    public String getPluginId(String r3) {
        return getPluginId(((l) ServiceManagerProxy.d().U(l.class)).tm(r3));
    }

    public com.yy.yylite.commonbase.hiido.a getReportAgreementCancelClickEvent() {
        return event().p("function_id", "agreement_cancel_click");
    }

    public com.yy.yylite.commonbase.hiido.a getReportAgreementOKClickEvent() {
        return event().p("function_id", "agreement_ok_click");
    }

    public com.yy.yylite.commonbase.hiido.a getReportAgreementShowEvent() {
        return event().p("function_id", "agreement_show");
    }

    public int getUserRole(String r3) {
        j r4 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r3);
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.t3().d4();
    }

    public void giftContributionClick(String r4) {
        report(event().p("function_id", "room_list_but_click").p("room_id", r4));
    }

    public void giftContributionShow(String r4) {
        report(event().p("function_id", "room_list_but_show").p("room_id", r4));
    }

    public void groupThemeClick(String r4, String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_theme_click").p("themeone_id", r4).p("themetwo_id", r5));
    }

    public void halfWebClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129245").p("function_id", "half_size_pg_click").p("activity_id", r4));
    }

    public void halfWebShow(String r4, String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129245").p("function_id", "half_size_pg_show").p("activity_id", r4).p("show_source", r5));
    }

    public boolean isFamily(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return false;
    L5:
        j r5 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r4);
        if (r5 != null) goto L8;
        return false;
    L8:
        ChannelDetailInfo r6 = r5.x().a1();
        if (r6 != null) goto L12;
        return false;
    L12:
        return r6.baseInfo.isFamily();
    }

    public void leftUpClick(String r5, String r6) {
        int r0 = getUserRole(r5);
        report(event().p("function_id", "room_left_up_click").p("room_id", r5).p("user_role", String.valueOf(r0)).p("gid", r6));
    }

    public void miniClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129469").p("function_id", "invite_page_room_click").p("room_id", r4));
    }

    public void moreCalculatorClick(String r4, String r5) {
        report(event().p("function_id", "cal_but_click").p("room_id", r4).p("switch_type", r5));
    }

    public void msgBubbleClick() {
        i.P(event().p("function_id", "message_bubble_click"));
    }

    public void msgBubbleShow() {
        i.P(event().p("function_id", "message_bubble_show"));
    }

    public void oldUserChannelCreateClick() {
        i.P(event().p("function_id", "old_user_channel_create_click"));
    }

    public void onChannelTemplateDescriptionDialogDismiss() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_enter_channel_im"));
    }

    public void onChosenGroupBg(String r4, String r5) {
        i.O(event("20028823").p("function_id", "group_backgroud_sure_click").p("create_uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", r4).p("background_url", r5));
    }

    public void onCreateChannelPageNextClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_next_click"));
    }

    public void onCreateChannelTemplateItemClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_mode_click").p("template_channel_ids", r4));
    }

    public void onCreateRoomShareClick(String r4, String r5) {
        i.O(event("20028823").p("function_id", "creat_room_share_click").p("target_share", r4).p("room_type", r5));
    }

    public void onEnterVoiceRoom(String r20, String r21, String r22, String r23, String r24, String r25, Boolean r26, String r27, String r28, String r29, String r30, String r31, String r32, j1 r33, Long r34, String r35, int r36, String r37, String r38, EntryInfo r39, int r40, boolean r41, String r42, Map<String, String> r43) {
        com.yy.yylite.commonbase.hiido.a r6 = event().p("function_id", "enter_room").p("enter_room_type", r20).p("start_time", r22).p("room_id", r23).p("gid", r24).p("if_code", r27).p("if_city_channel", r28).p("if_official_channel", r29).p("user_role", String.valueOf(getUserRole(r23))).p("session_id", r30).p("if_location_info", r32).p("numbers", r34.toString()).p("mic_uid", r35).p("token", r37).p("mic_nums", String.valueOf(r36)).p("room_cover", r42).p("room_distribute_type", String.valueOf(r40));
        if (p1.G(r21) == false) goto L5;
        r6.p("enter_room_push", r21);
    L5:
        String r8 = "0";
        if (r33 == null) goto L43;
        boolean r11 = true;
        boolean r10 = !TextUtils.equals(r33.j(), "1");
        if (r33.h() > 2000) goto L10;
    L12:
        r11 = false;
    L13:
        com.yy.yylite.commonbase.hiido.a r12 = r6.p("num_id", r33.n()).p("row_id", r33.b()).p("line_id", r33.q()).p("tab_id", r33.u()).p("module_id", r33.i()).p("room_model", r33.p());
        String r15 = "2";
        if (r33.z() == false) goto L16;
        String r14 = "1";
    L17:
        com.yy.yylite.commonbase.hiido.a r7 = r12.p("guide_tag_id", r14);
        if (r33.A() == false) goto L20;
        String r13 = String.valueOf(r33.c());
    L21:
        com.yy.yylite.commonbase.hiido.a r3 = r7.p("content_type_id", r13).p("page_level_id", r33.l()).p("channel_class_type", r33.v()).p(HmsMessageService.SUBJECT_ID, r33.t()).p("tag_id", r33.w()).p("radio_model", r33.o()).p("room_cover", r33.d()).p("live_type", r33.a()).p("turn_info", r33.e()).p("server_module_id", r33.s()).p("party_enter_source", r33.m()).p("first_level_tab", r33.f()).p("second_level_tab", r33.r()).p("icon_style", r33.g()).p("nation_code", r33.k());
        if (r10 == false) goto L24;
        String r9 = "row_num_s";
    L25:
        com.yy.yylite.commonbase.hiido.a r4 = r3.p(r9, r33.q());
        if (r10 == false) goto L28;
        String r16 = "column_num_s";
    L29:
        com.yy.yylite.commonbase.hiido.a r5 = r4.p(r16, r33.b()).p("module_type", r33.j());
        if (r33.y() == false) goto L32;
        String r17 = "1";
    L33:
        com.yy.yylite.commonbase.hiido.a r18 = r5.p("is_cool_start", r17);
        if (r11 == true) goto L37;
        r15 = "1";
    L37:
        com.yy.yylite.commonbase.hiido.a r19 = r18.p("room_tag_type", r15);
        if (r11 == false) goto L40;
        String r44 = String.valueOf(r33.h() - AdError.SERVER_ERROR_CODE);
    L41:
        r19.p("room_level_tag", r44);
        goto L43
    L40:
        r44 = "0";
        goto L41
    L32:
        r17 = "0";
        goto L33
    L28:
        r16 = "column_num";
        goto L29
    L24:
        r9 = "row_num";
        goto L25
    L20:
        r13 = "";
        goto L21
    L16:
        r14 = "2";
        goto L17
    L10:
        if (r33.h() > 2200) goto L12;
    L43:
        if (r.e(r25) == true) goto L45;
        r6.p("follow_uid", r25);
    L45:
        if (r26 == null) goto L48;
        r6.p("if_guide_fin", "" + r26);
    L48:
        if (p1.G(r31) == false) goto L51;
        r6.p("if_slither", r31);
    L51:
        if (p1.G(r38) == false) goto L53;
        String r0 = r38;
    L87:
        int r1 = Integer.parseInt(r20);     // Catch: NumberFormatException -> L66
        if (r1 != 6) goto L57;
        String r2 = "push_source_6";
    L62:
        r6.p(r2, r0);     // Catch: NumberFormatException -> L66
    L68:
        String r45 = "-1";
        if (r39 == null) goto L78;
        String r46 = String.valueOf(r39.getFirstEntType().getValue());
        if (r39.getSecondEntType() == null) goto L73;
        String r47 = r39.getSecondEntType();
    L75:
        if (r39.getThirdEntType() == null) goto L77;
        r45 = r39.getThirdEntType();
    L77:
        String r48 = r45;
        r45 = r46;
    L79:
        r6.p("first_ent_type", r45);
        r6.p("second_ent_type", r47);
        r6.p("third_ent_type", r48);
        if (r41 == false) goto L82;
        r8 = "1";
    L82:
        r6.p("if_screen", r8);
        if (r43 == null) goto L85;
        r6.q(r43);
    L85:
        i.O(r6);
        return;
    L73:
        r47 = "-1";
        goto L75
    L78:
        r48 = "-1";
        r47 = r48;
        goto L79
    L57:
        if (r1 != 13) goto L59;
        r2 = "show_source_13";
        goto L62
    L59:
        if (r1 != 14) goto L68;
        r2 = "push_source_14";
    L66:
        e = move-exception;
        m.c("RoomTrack", "reportEvent onEnterVoiceRoom", e, new Object[0]);
        goto L68
    L53:
        r0 = "0";
        goto L87
    }

    public void onFaceEntranceClick(String r4) {
        i.O(event().p("function_id", "emoticon_enter_click").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void onFaceItemClick(String r4, String r5, String r6) {
        i.O(event().p("function_id", "emoticon_click").p("room_id", r4).p("emoticon_big_type", r6).p("gid", getPluginId(r4)).p("picture_send_enter", "1").p("user_role", String.valueOf(getUserRole(r4))).p("emoticon_type", r5));
    }

    public void onGroupBgEnterClick(String r4) {
        i.O(event("20028823").p("function_id", "group_backgroud_enter_click").p("create_uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", r4));
    }

    public void onInviteFriendClick(String r4, String r5, String r6, String r7, int r8) {
        com.yy.yylite.commonbase.hiido.a r9 = event().p("function_id", "room_invite_click").p("room_id", r4).p("user_type", r5).p("invite_id", r6).p("app_type", r7);
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r10 = "1";
    L6:
        i.O(r9.p("mode_key", r10).p("gid", getPluginId(r4)).p("user_role", getUserRole(r4) + "").p("list_source", String.valueOf(r8)).p("share_location", a.a.h0()).p("isFamily", String.valueOf(isFamily(r4))));
        return;
    L5:
        r10 = "2";
        goto L6
    }

    public void onKtvBeautyModified() {
        i.O(event("20028823").p("function_id", "ktv_beauty_click"));
    }

    public void onKtvFilterClicked(int r4) {
        i.O(event("20028823").p("function_id", "ktv_filter_mode_click").p("filter_type", String.valueOf(r4)));
    }

    public void onKtvFilterDragged() {
        i.O(event("20028823").p("function_id", "ktv_filter_click"));
    }

    public void onKtvQuickGiftClick(int r4) {
        i.O(event("20028823").p("function_id", "ktv_quick_send_gift_click").p("gift_id", String.valueOf(r4)));
    }

    public void onKtvSwipe(boolean r3) {
        if (r3 == false) goto L4;
        String r4 = "ktv_slice_right";
    L5:
        i.O(event("20028823").p("function_id", r4));
        return;
    L4:
        r4 = "ktv_slice_left";
        goto L5
    }

    public void onKtvThinModified() {
        i.O(event("20028823").p("function_id", "ktv_face_lift_click"));
    }

    public void onLatentFollowFriendClick(String r6, com.yy.appbase.invite.a r7) {
        if (r7.a.h() != 11) goto L12;
        long r0 = r7.a.e();
        if (r0 != 0) goto L7;
        return;
    L7:
        if (r0 != 1) goto L9;
        String r8 = "2";
    L10:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129334").p("function_id", "potential_follow_player_follow_click").p("gid", r6).p("label_type", r8));
        return;
    L9:
        r8 = "1";
        goto L10
    }

    public void onLatentFollowFriendShow(String r6, com.yy.appbase.invite.a r7) {
        if (r7.a.h() != 11) goto L12;
        long r0 = r7.a.e();
        if (r0 != 0) goto L7;
        return;
    L7:
        if (r0 != 1) goto L9;
        String r8 = "2";
    L10:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129334").p("function_id", "potential_follow_player_show").p("gid", r6).p("label_type", r8));
        return;
    L9:
        r8 = "1";
        goto L10
    }

    public void onLatentInviteFriendClick(String r6, com.yy.appbase.invite.a r7) {
        if (r7.a.h() != 11) goto L12;
        long r0 = r7.a.e();
        if (r0 != 0) goto L7;
        return;
    L7:
        if (r0 != 1) goto L9;
        String r8 = "2";
    L10:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129334").p("function_id", "potential_follow_player_invite_click").p("gid", r6).p("label_type", r8));
        return;
    L9:
        r8 = "1";
        goto L10
    }

    public void onMultiVideoRoomAudienceClickPeoloeNum(String r4) {
        i.O(event().d("20045525").p("function_id", "multiple_video_audience_entry_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", r4));
    }

    public void onReportClick(String r4, String r5, String r6) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "report_click").p("room_id", r4).p("report_type", r5).p("gid", r6));
    }

    public void onResetGroupBg(String r4) {
        i.O(event("20028823").p("function_id", "group_reset_backgroud_click").p("create_uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", r4));
    }

    public void onResetGroupBgCancel(String r4) {
        i.O(event("20028823").p("function_id", "group_reset_backgroud_cancel_click").p("create_uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", r4));
    }

    public void onResetGroupBgConfirm(String r4) {
        i.O(event("20028823").p("function_id", "group_reset_backgroud_sure_click").p("create_uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", r4));
    }

    public void onSelectBgImg(String r4) {
        i.O(event("20028823").p("function_id", "group_backgroud_select_click").p("create_uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", r4));
    }

    public void onShareGuideMsgClick(String r4) {
        i.O(event("20028823").p("function_id", "share_guide_click").p("user_type", r4));
    }

    public void onShareGuideMsgShow(String r4) {
        i.O(event("20028823").p("function_id", "share_guide_show").p("user_type", r4));
    }

    public void onVoiceChatProfileCardAnimShow(boolean r4) {
        i.O(event().p("function_id", "picture_head_con_show").p("is_self", String.valueOf(r4)));
    }

    public void onVoiceRoomClickCloseMic(String r4, String r5, String r6) {
        i.O(event().p("function_id", "close_voice_click").p("room_id", r4).p("close_voice_type", r5).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))).p("token", r6));
    }

    public void onVoiceRoomClickInput(String r4, String r5) {
        i.O(event().p("function_id", "room_input_click").p("room_id", r4).p("user_type", r5).p("gid", getPluginId(r4)));
    }

    public void onVoiceRoomClickOpenMic(String r4, String r5, String r6) {
        i.O(event().p("function_id", "open_voice_click").p("room_id", r4).p("open_voice_type", r5).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))).p("token", r6));
    }

    public void onVoiceRoomClickPeoloeNum(String r4, String r5) {
        i.O(event().p("function_id", "room_number_click").p("room_id", r4).p("user_type", r5).p("gid", getPluginId(r4)));
    }

    public void onVoiceRoomCreateCancelClick() {
        i.O(event().p("function_id", "new_cancel_click"));
    }

    public void onVoiceRoomCreateLabelClick(String r4, String r5, String r6) {
        i.O(event().p("function_id", "room_label_click").p("edit_room_type", r4).p("room_id", r5).p("label_id", r6));
    }

    public void onVoiceRoomCreateOkClick(String r4, String r5) {
        i.O(event().p("function_id", "room_ok_click").p("room_id", r4).p("label_id", r5));
    }

    public void onVoiceRoomHistoryListBacklick() {
        i.O(event().p("function_id", "history_back_click"));
    }

    public void onVoiceRoomHistoryListDeleteCancel() {
        i.O(event().p("function_id", "history_delete_cancel_click"));
    }

    public void onVoiceRoomHistoryListDeleteClick() {
        i.O(event().p("function_id", "history_delete_click"));
    }

    public void onVoiceRoomHistoryListDeleteDialogShow() {
        i.O(event().p("function_id", "history_delete_show"));
    }

    public void onVoiceRoomHistoryListDeleteSure() {
        i.O(event().p("function_id", "history_delete_sure_click"));
    }

    public void onVoiceRoomMusicEnterClick(String r5, String r6) {
        int r0 = getUserRole(r5);
        i.O(event().p("function_id", "music_enter_click").p("room_id", r5).p("gid", r6).p("user_role", String.valueOf(r0)));
    }

    public void onVoiceRoomOwnerInviteListShow(String r4, String r5, int r6) {
        i.O(event().p("function_id", "host_list_show").p("room_id", r4).p("room_model", r5).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))).p("list_source", String.valueOf(r6)).p("share_location", a.a.h0()));
    }

    public void openVoiceTime(@NonNull String r4, @NonNull String r5, @NonNull String r6, @NonNull String r7, @NonNull String r8, @NonNull String r9) {
        i.O(event("20028823").p("function_id", "open_voice_time").p("gid", r5).p("room_id", r4).p("tab_id", r7).p("enter_room_type", r6).p("remain_time", r8).p("token", r9));
    }

    public void otherOnMyMicClickEnterReport() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_running_popup_enter_click"));
    }

    public void otherOnMyMicClickOtherRoomReport() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_running_popup_other_click"));
    }

    public void otherOnMyMicShowReport() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_running_popup_show"));
    }

    public void partyCreateShow() {
        i.P(event().p("function_id", "old_user_channel_create_show"));
    }

    public void pictureClick(String r4, String r5, boolean r6, String r7, boolean r8, long r9) {
        com.yy.yylite.commonbase.hiido.a r10 = event("20028823").p("room_id", r4).p("function_id", "picture_click").p("user_type", r5);
        String r0 = "1";
        if (r6 == false) goto L5;
        String r11 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("isSelf", r11).p("picture_enter_type", "" + r7).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4)));
        if (r8 == true) goto L10;
        r0 = "2";
    L10:
        i.O(r12.p("radio_model", r0).p("picture_uid", String.valueOf(r9)));
        return;
    L5:
        r11 = "0";
        goto L6
    }

    public void privilegeClick(long r4, int r6, boolean r7) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60129245").p("function_id", "privilege_center_bubble_click").p("activity_id", r4 + "");
        if (r7 == false) goto L5;
        String r8 = "1";
    L6:
        i.O(r5.p("is_video", r8).p("room_type", r6 + ""));
        return;
    L5:
        r8 = "0";
        goto L6
    }

    public void privilegeShow(long r4, int r6, boolean r7) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60129245").p("function_id", "privilege_center_bubble_show").p("activity_id", r4 + "");
        if (r7 == false) goto L5;
        String r8 = "1";
    L6:
        i.O(r5.p("is_video", r8).p("room_type", r6 + ""));
        return;
    L5:
        r8 = "0";
        goto L6
    }

    public void reportAIDenoise(String r4) {
        report(event().p("function_id", "ai_denoise").p("room_id", r4));
    }

    public void reportAggSubjectClick() {
        report(event().p("function_id", "agg_subject_click"));
    }

    public void reportAggTipsClick() {
        report(event().p("function_id", "agg_tips_click"));
    }

    public void reportAggTipsShow() {
        report(event().p("function_id", "agg_tips_show"));
    }

    public void reportAtListClick(String r4, String r5) {
        report(event().p("function_id", "input_at_click").p("room_id", r4).p("user_role", r5));
    }

    public void reportAtListShow(String r4, String r5) {
        report(event().p("function_id", "at_list_show").p("room_id", r4).p("user_role", r5));
    }

    public void reportAtPeopleClick(String r4, String r5, String r6) {
        report(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "at_people_click").p("room_id", r4).p("at_uid", r5).p("at_people_enter", r6));
    }

    public void reportBroadcastClick(String r4, String r5, String r6) {
        i.O(event().p("function_id", "broadcast_click").p("room_id", r4).p("broadcast_type", r5).p("game_id", r6));
    }

    public void reportBroadcastShow(String r4, String r5, String r6, String r7) {
        i.O(event().p("function_id", "broadcast_show").p("room_id", r4).p("broadcast_type", r5).p("broadcast_source", r6).p("game_id", r7));
    }

    public void reportCalculatorMoreClick() {
        report(event().p("function_id", "tool_more_red_click"));
    }

    public void reportCalculatorMoreShow() {
        report(event().p("function_id", "tool_more_red_show"));
    }

    public void reportCalculatorUpRedClick() {
        report(event().p("function_id", "cal_up_red_click"));
    }

    public void reportCalculatorUpRedShow() {
        report(event().p("function_id", "cal_up_red_show"));
    }

    public void reportCancelSelectClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "cancel_select_click"));
    }

    public void reportChannelShow() {
        h.a.f(new ThirdTrackEvent(ThirdTrackEvent.j));
    }

    public void reportCharmValueClick(String r4) {
        report(event().p("function_id", "picture_head_charm_but_click").p("room_id", r4));
    }

    public void reportCopyLinkInviteClick(String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "copy_but_click").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4)));
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r0 = "1";
    L6:
        i.O(r5.p("mode_key", r0).p("share_location", a.a.h0()));
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public void reportCourseEnterClick(String r4) {
        report(event().p("function_id", "course_enter_click").p("room_id", r4));
    }

    public void reportCourseEnterShow(String r4) {
        report(event().p("function_id", "course_enter_show").p("room_id", r4));
    }

    public void reportCreateFamilyShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_pg_show"));
    }

    public void reportFollowGuideClick(String r4, String r5) {
        report(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "follow_guide_click").p("room_id", r4).p("follow_uid", r5));
    }

    public void reportFollowGuideFailShow(String r4, String r5) {
        report(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "follow_guide_fail_show").p("room_id", r4).p("follow_uid", r5));
    }

    public void reportFollowGuideShow(String r4, String r5) {
        report(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "follow_guide_show").p("room_id", r4).p("follow_uid", r5));
    }

    public void reportFollowGuideSuccShow(String r4, String r5) {
        report(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "follow_guide_succ_show").p("room_id", r4).p("follow_uid", r5));
    }

    public void reportGameRuleBtnClick(String r4) {
        report(event().p("function_id", "game_rule_but_click").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void reportGameRulePanelShow(String r4) {
        report(event().p("function_id", "game_rule_panel_show").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void reportGangUpInviteClick(String r4) {
        report(event().p("function_id", "gang_up_invite_click").p("room_id", r4));
    }

    public void reportInviteOfflineClick(String r4, long r5) {
        i.O(event().p("function_id", "remind_but_click").p("room_id", r4).p("other_uid", "" + r5).p("share_location", a.a.h0()));
    }

    public void reportLiveShow() {
        h.a.f(new ThirdTrackEvent(ThirdTrackEvent.k));
    }

    public void reportMoveClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_click"));
    }

    public void reportMoveEnterClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_enter_show"));
    }

    public void reportMoveEnterShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_enter_show"));
    }

    public void reportMoveFailPopLaterClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_fail_pop_later_click"));
    }

    public void reportMoveFailPopRetryClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_fail_pop_retry_click"));
    }

    public void reportMoveFailShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_fali_show"));
    }

    public void reportMovePopShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_pop_show"));
    }

    public void reportMoveSuccDocShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_succ_doc_show"));
    }

    public void reportMoveSuccShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "move_succ_show"));
    }

    public void reportNewChannelClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_click").p("new_base_channel_source", r4));
    }

    public void reportNewChannelPageShow(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_pg_show");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("create_time_type", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void reportNewChannelPicClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_pg_pic_click"));
    }

    public void reportNewChannelSuccess(String r4, String r5, String r6, String r7, String r8) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_succ").p("room_id", r4).p("tag_id", r5).p("create_uid", r6).p("new_base_channel_source", r7).p("themeone_id", r8).p("create_group_time", String.valueOf(System.currentTimeMillis())));
    }

    public void reportNewChannelSuccess(String r4, String r5, String r6, String r7, String r8, boolean r9) {
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_base_succ").p("room_id", r4).p("tag_id", r5).p("create_uid", r6).p("new_base_channel_source", r7).p("themeone_id", r8).p("create_group_time", String.valueOf(System.currentTimeMillis()));
        if (r9 == false) goto L5;
        String r11 = "1";
    L6:
        i.O(r10.p("create_time_type", r11));
        return;
    L5:
        r11 = "2";
        goto L6
    }

    public void reportNewRoomClick(int r4, String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_voice_click").p("new_voice_channel_source", String.valueOf(r4)).p("user_role", r5));
    }

    public void reportNewRoomPageShow(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_voice_pg_show");
    L6:
        i.O(r6);
        return;
    L5:
        r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_voice_pg_show").p("user_role", r5);
        goto L6
    }

    public void reportNewRoomPgLabelClick(String r8, String r9, String r10, boolean r11) {
        if (r.e(r8) == false) goto L5;
        return;
    L5:
        if (r11 == false) goto L7;
        String r12 = "1";
    L9:
        if (r.e(r9) == false) goto L11;
        com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_voice_pg_label_click").p("new_voice_channel_source", r8);
    L12:
        i.O(r13.p("label_id", r10).p("reminder_show", r12));
        return;
    L11:
        r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_voice_pg_label_click").p("new_voice_channel_source", r8).p("user_role", r9);
        goto L12
    L7:
        r12 = "0";
        goto L9
    }

    public void reportNewRoomSuccess(String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13) {
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_voice_succ").p("new_voice_channel_source", r4).p("voice_type", r8).p("room_id", r5).p("room_title", r6).p("label_id", r7).p("user_role", r10).p("create_group_time", r9).p("gid", r11).p("activity_id", r12);
        if (r13.isEmpty() == true) goto L5;
        r14.p("intercept_switch_status", r13);
    L5:
        i.O(r14);
    }

    public void reportPlatformInviteClick(String r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "invite_app_but_click").p("room_id", r4).p("app_type", String.valueOf(r5)).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4)));
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r0 = "1";
    L6:
        i.O(r6.p("mode_key", r0).p("share_location", a.a.h0()).p("isFamily", String.valueOf(isFamily(r4))));
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public void reportPopBlankClick(String r4) {
        report(event().p("function_id", "report_pop_blank_click").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void reportPopBlockClick(String r4) {
        report(event().p("function_id", "report_pop_block_click").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void reportPopShow(String r4) {
        report(event().p("function_id", "report_pop_show").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void reportProfileCardPayLevelClick(boolean r3) {
        com.yy.yylite.commonbase.hiido.a r0 = event();
        if (r3 == false) goto L5;
        String r4 = "card_mypage_click";
    L6:
        report(r0.p("function_id", r4));
        return;
    L5:
        r4 = "card_otherspage_click";
        goto L6
    }

    public void reportQuickClick(String r4, String r5, String r6) {
        report(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "quick_click").p("room_id", r4).p("room_type", r5).p("quick_phrase_id", r6));
    }

    public void reportQuickEnterClick(String r4, String r5) {
        report(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "quick_enter_click").p("room_id", r4).p("room_type", r5));
    }

    public void reportQuickPanelShow(String r4, String r5) {
        report(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "quick_panel_show").p("room_id", r4).p("room_type", r5));
    }

    public void reportRadioAudio() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_show_radio_click"));
    }

    public void reportRadioVideo() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_show_vedio_click"));
    }

    public void reportRichPeopleClick() {
        i.O(event().p("function_id", "rich_people_click"));
    }

    public void reportRoomPanelShow(String r5, String r6) {
        int r0 = getUserRole(r5);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("mode_key", String.valueOf(2)).p("function_id", "game_pan_show").p("room_id", r5).p("gid", r6).p("user_role", String.valueOf(r0)));
    }

    public void reportRouBtnClick(String r5) {
        int r0 = getUserRole(r5);
        i.O(event().p("function_id", "rou_but_click").p("user_role", String.valueOf(r0)).p("gid", getPluginId(r5)));
    }

    public void reportRouGoButClick(String r5) {
        int r0 = getUserRole(r5);
        i.O(event().p("function_id", "rou_go_but_click").p("user_role", String.valueOf(r0)).p("gid", getPluginId(r5)));
    }

    public void reportRouShow(String r5) {
        int r0 = getUserRole(r5);
        i.O(event().p("function_id", "rou_show").p("user_role", String.valueOf(r0)).p("gid", getPluginId(r5)));
    }

    public void reportSamecityDefaultLocalClick() {
        report(event().p("function_id", "default_local_click"));
    }

    public void reportSamecityGeographyShow() {
        report(event().p("function_id", "geography_pg_show"));
    }

    public void reportSamecityLocalChangeUp() {
        report(event().p("function_id", "local_change_up"));
    }

    public void reportSamecityLocationGuideClick(String r4, String r5) {
        report(event().p("function_id", "get_local_click").p("room_id", r4).p("user_role", r5));
    }

    public void reportSamecityLocationGuideShow(String r4, String r5) {
        report(event().p("function_id", "get_local_guide_show").p("room_id", r4).p("user_role", r5));
    }

    public void reportSamecityLocationNextClick() {
        report(event().p("function_id", "geography_pg_next_click"));
    }

    public void reportSamecitySearchClick() {
        report(event().p("function_id", "search_local_click"));
    }

    public void reportSamecitySearchResultBack(String r4) {
        report(event().p("function_id", "search_local_result_back").p("result_type", r4));
    }

    public void reportSecureScreenButton(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screenshot_interception_button_operate");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("screenshot_interception_operate_type", r5));
        return;
    L5:
        r5 = "3";
        goto L6
    }

    public void reportThemeChangeEvent(String r1, String r2) {
    }

    public void reportTurnTableCloseEvent(String r5, String r6) {
        int r0 = getUserRole(r6);
        com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("mode_key", String.valueOf(2)).p("function_id", "rou_close_but_click").p("user_role", String.valueOf(r0)).p("gid", getPluginId(r6)).p("role_type", r5);
        m.o();
    }

    public void reportVoiceTypeClick(String r6, String r7) {
        if (r.e(r6) == false) goto L6;
        return;
    L6:
        if (r.e(r7) == false) goto L8;
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_type_click").p("voice_type", r6);
    L9:
        i.O(r8);
        return;
    L8:
        r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_type_click").p("voice_type", r6).p("user_role", r7);
        goto L9
    }

    public void roomGameClick(String r4) {
        int r0 = getUserRole(r4);
        i.O(event("20028823").p("room_id", r4).p("user_type", "1").p("function_id", "room_game_click").p("user_role", String.valueOf(r0)));
    }

    public void roomRightBottomActClick(String r5, long r6, String r8) {
        m.o();
        i.O(event("20028823").p("function_id", "room_right_act_click").p("room_id", r5).p("active_id", "" + r6).p("act_url", r8).p("gid", getPluginId(r5)));
    }

    public void roomRightBottomActShow(String r4, long r5, String r7, boolean r8, boolean r9) {
        m.o();
        com.yy.yylite.commonbase.hiido.a r6 = event("20028823").p("function_id", "room_right_act_show").p("room_id", r4).p("active_id", "" + r5).p("act_url", r7).p("gid", getPluginId(r4));
        String r10 = "1";
        if (r8 == false) goto L5;
        String r11 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r12 = r6.p("if_family", r11);
        if (r9 == false) goto L9;
        r10 = "2";
    L9:
        i.O(r12.p("Family_room_type", r10));
        return;
    L5:
        r11 = "0";
        goto L6
    }

    public void roomSpeakSuccess(String r11, String r12, String r13) {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        boolean r1 = false;
        if (r0 == null) goto L7;
        j r2 = r0.tm(r11);
        if (r2 == null) goto L7;
        r1 = r2.R2().yf().isParty3D();
        boolean r3 = r2.t3().S1();
        boolean r4 = r2.T2().W8();
    L9:
        if (r1 == false) goto L16;
        if (r3 == false) goto L12;
        String r5 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.a r14 = event("20028823").p("room_id", r11).p("function_id", "room_speak_success").p("gid", getPluginId(r11)).p("member_type", r5);
    L17:
        i.O(r14.p("room_speak", r12).p("uid", r13));
        return;
    L12:
        if (r4 == false) goto L14;
        r5 = "2";
        goto L15
    L14:
        r5 = "3";
        goto L15
    L16:
        r14 = event("20028823").p("room_id", r11).p("function_id", "room_speak_success").p("gid", getPluginId(r11));
    L7:
        r4 = false;
        r3 = false;
        goto L9
    }

    public void saveNoticeFailed(String r4, String r5) {
        i.O(event("20032441").p("function_id", "notice_save_fail").p("room_id", r4).p("fail_type", r5));
    }

    public void saveNoticeSuccess(String r4) {
        i.O(event("20032441").p("function_id", "notice_save_succ").p("room_id", r4));
    }

    public void showLock(String r5) {
        i.O(event().p("function_id", "room_lock_pop_show").p("room_id", r5).p("user_role", String.valueOf(getUserRole(r5))).p("gid", getPluginId(r5)).p("gid", getPluginId(r5)).p("user_role", String.valueOf(getUserRole(r5))));
    }

    public void showNoticePanel(String r4, int r5) {
        i.O(event("20032441").p("function_id", "notice_pop_show").p("room_id", r4).p("user_type", String.valueOf(r5)));
    }

    public void showUnlock(String r5) {
        i.O(event().p("function_id", "room_unlock_pop_show").p("room_id", r5).p("user_role", String.valueOf(getUserRole(r5))).p("gid", getPluginId(r5)).p("gid", getPluginId(r5)).p("user_role", String.valueOf(getUserRole(r5))));
    }

    public void showUserLock(String r5) {
        int r0 = getUserRole(r5);
        i.O(event().p("function_id", "room_code_pop_show").p("room_id", r5).p("gid", getPluginId(r5)).p("user_role", String.valueOf(r0)));
    }

    public void showUserLockError(String r5) {
        int r0 = getUserRole(r5);
        i.O(event().p("function_id", "code_error_show").p("room_id", r5).p("gid", getPluginId(r5)).p("user_role", String.valueOf(r0)));
    }

    public void smallIconAvatarClick(String r4, String r5) {
        report(event().p("function_id", "room_small_window_click").p("room_id", r4).p("gid", r5));
    }

    public void smallIconClick(String r4) {
        report(event().p("function_id", "room_small_icon_click").p("room_id", r4));
    }

    public void smallIconCloseClick(String r4) {
        report(event().p("function_id", "room_small_icon_x_click").p("room_id", r4));
    }

    public void smallIconCloseNewClick(String r4, String r5) {
        report(event().p("function_id", "room_small_window_close").p("room_id", r4).p("gid", r5));
    }

    public void smallIconShowMiniView(String r4, String r5) {
        report(event().p("function_id", "room_small_window_show").p("room_id", r4).p("gid", r5));
    }

    public void speakVoiceTime(@NonNull String r4, @NonNull String r5, @NonNull String r6, @NonNull String r7, @NonNull String r8, @NonNull String r9) {
        i.O(event("20028823").p("function_id", "speak_voice_time").p("gid", r5).p("room_id", r4).p("tab_id", r7).p("enter_room_type", r6).p("remain_time", r8).p("token", r9));
    }
}
