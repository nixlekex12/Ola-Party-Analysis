package com.yy.hiyo.channel.component.seat;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;

/* JADX INFO: loaded from: classes6.dex */
public final enum SeatTrack extends Enum<SeatTrack> {
    private static final /* synthetic */ SeatTrack[] $VALUES = null;
    public static final SeatTrack INSTANCE = null;

    static {
        SeatTrack r0 = new SeatTrack("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new SeatTrack[]{r0};
    }

    private SeatTrack(String r1, int r2) {
        super(r1, r2);
    }

    private com.yy.yylite.commonbase.hiido.a event(String r3) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r3).p("mode_key", String.valueOf(2));
    }

    private String getPluginId(com.yy.hiyo.channel.base.service.j r3) {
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

    private String getPluginId(String r3) {
        return getPluginId(((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r3));
    }

    private int getUserRole(String r3) {
        com.yy.hiyo.channel.base.service.j r4 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r3);
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.t3().d4();
    }

    public static SeatTrack valueOf(String r1) {
        return (SeatTrack) Enum.valueOf(SeatTrack.class, r1);
    }

    public static SeatTrack[] values() {
        return (SeatTrack[]) $VALUES.clone();
    }

    public void calculatorCharmClick(String r3, String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r3).p("function_id", "charm_cal_but_click").p("uid_chosen", r4).p("charm", r5));
    }

    public void cancelReadyClick(String r3, String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r3).p("gid", r4).p("function_id", "voice_cancel_ready_click").p("user_role", String.valueOf(getUserRole(r3))));
    }

    public void closeVoiceClick(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("function_id", "close_voice_click").p("room_id", r4).p("close_voice_type", r5).p("user_role", String.valueOf(getUserRole(r4))).p("gid", getPluginId(r4)));
    }

    public void downInviteNoClick(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r4).p("function_id", "down_invite_no_click").p("gid", getPluginId(r4)));
    }

    public void downInviteShow(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r4).p("function_id", "down_invite_show").p("gid", getPluginId(r4)));
    }

    public void downInviteYesClick(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r4).p("function_id", "down_invite_yes_click").p("gid", getPluginId(r4)));
    }

    public void downJoinClick(String r3, String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r3).p("gid", r4).p("function_id", "down_join_click").p("user_role", String.valueOf(getUserRole(r3))));
    }

    public void downVoiceClick(String r5, String r6) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r5).p("function_id", "down_voice_click").p("end_time", "" + System.currentTimeMillis()).p("down_voice_type", r6).p("user_role", String.valueOf(getUserRole(r5))).p("gid", getPluginId(r5)));
    }

    public void hostBlankClick(String r5) {
        int r0 = getUserRole(r5);
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r5).p("function_id", "host_blank_click").p("gid", getPluginId(r5)).p("user_role", String.valueOf(r0)));
    }

    public void hostLockClick(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r4).p("function_id", "host_lock_click").p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void noVoicePermissionShow(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("function_id", "no_voice_permission_show").p("room_id", r4).p("gid", getPluginId(r4)));
    }

    public void onHostClickInvite(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r4).p("function_id", "host_lock_pop_invite").p("user_role", String.valueOf(getUserRole(r4))).p("gid", r5));
    }

    public void onHostClickLeaveAndLock(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r4).p("function_id", "host_leave_lock_click").p("gid", r5).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void onHostClickUnlock(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r4).p("function_id", "host_lock_pop_unlock").p("user_role", String.valueOf(getUserRole(r4))).p("gid", r5));
    }

    public void openVoiceClick(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("function_id", "open_voice_click").p("room_id", r4).p("open_voice_type", r5).p("user_role", String.valueOf(getUserRole(r4))).p("gid", getPluginId(r4)));
    }

    public void panelCloseClick(String r3, String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r3).p("gid", r4).p("function_id", "panel_close_game_click").p("user_role", String.valueOf(getUserRole(r3))));
    }

    public void reportGameRuleBtnClick(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("function_id", "game_rule_but_click").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void reportGameRulePanelShow(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("function_id", "game_rule_panel_show").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void reportInviteTakeSeatOkClick(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("function_id", "party_invite_take_seat_ok_click").p("gid", r4).p("room_id", r5));
    }

    public void reportInviteTakeSeatPop(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("function_id", "party_invite_take_seat_pop").p("gid", r4).p("room_id", r5));
    }

    public void reportInviteTakeSeatRejectClick(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("function_id", "party_invite_take_seat_reject_click").p("gid", r4).p("room_id", r5));
    }

    public void reportInviteTakeSeatSwitch(int r4, String r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r7 = event("20028823").p("function_id", "party_invite_take_seat_switch").p("gid", getPluginId(r5)).p("user_role", r4 + "");
        if (r6 == false) goto L5;
        String r8 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("take_seat_switch", r8));
        return;
    L5:
        r8 = "1";
        goto L6
    }

    public void startGameClick(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r4).p("gid", r5).p("start_time", System.currentTimeMillis() + "").p("function_id", "start_game_click").p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void upReadyClick(String r3, String r4) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r3).p("gid", r4).p("function_id", "up_ready_click").p("user_role", String.valueOf(getUserRole(r3))));
    }

    public void upVoiceClick(String r5, String r6, String r7) {
        com.yy.yylite.commonbase.hiido.i.O(event("20028823").p("room_id", r5).p("function_id", "up_voice_click").p("start_time", "" + System.currentTimeMillis()).p("up_voice_type", r6).p("token", r7).p("user_role", String.valueOf(getUserRole(r5))).p("gid", getPluginId(r5)));
    }
}
