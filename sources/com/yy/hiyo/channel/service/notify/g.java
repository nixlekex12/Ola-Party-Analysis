package com.yy.hiyo.channel.service.notify;

import android.text.TextUtils;
import biz.ChannelRoleType;
import biz.PluginInfo;
import biz.SeatUser;
import biz.UserInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.bean.q0;
import com.yy.hiyo.channel.base.bean.t0;
import com.yy.hiyo.channel.base.bean.u0;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.EnterUserInfo;
import net.ihago.channel.srv.mgr.LoadPluginReason;
import net.ihago.channel.srv.mgr.Notify;
import net.ihago.channel.srv.mgr.NotifyARGift;
import net.ihago.channel.srv.mgr.NotifyBanned;
import net.ihago.channel.srv.mgr.NotifyBgMusic;
import net.ihago.channel.srv.mgr.NotifyChangeJoinMode;
import net.ihago.channel.srv.mgr.NotifyChangeSeat;
import net.ihago.channel.srv.mgr.NotifyChannelBanned;
import net.ihago.channel.srv.mgr.NotifyChannelLock;
import net.ihago.channel.srv.mgr.NotifyChannelUpgrade;
import net.ihago.channel.srv.mgr.NotifyEnter;
import net.ihago.channel.srv.mgr.NotifyForbidAgeOpenCamera;
import net.ihago.channel.srv.mgr.NotifyFreeSitdownApply;
import net.ihago.channel.srv.mgr.NotifyKTVStatus;
import net.ihago.channel.srv.mgr.NotifyKickOff;
import net.ihago.channel.srv.mgr.NotifyLeave;
import net.ihago.channel.srv.mgr.NotifyLoadPlugin;
import net.ihago.channel.srv.mgr.NotifyLockAllSeats;
import net.ihago.channel.srv.mgr.NotifyLockSeat;
import net.ihago.channel.srv.mgr.NotifyNewBackground;
import net.ihago.channel.srv.mgr.NotifyOnlines;
import net.ihago.channel.srv.mgr.NotifyOnlinesDisplay;
import net.ihago.channel.srv.mgr.NotifyOpenVoiceChat;
import net.ihago.channel.srv.mgr.NotifyRadioStation;
import net.ihago.channel.srv.mgr.NotifyReady;
import net.ihago.channel.srv.mgr.NotifyRemindPlayerEnter;
import net.ihago.channel.srv.mgr.NotifyRoomAnchorTextMsg;
import net.ihago.channel.srv.mgr.NotifySeat;
import net.ihago.channel.srv.mgr.NotifySetBackground;
import net.ihago.channel.srv.mgr.NotifySetMic;
import net.ihago.channel.srv.mgr.NotifySetVideo;
import net.ihago.channel.srv.mgr.NotifySitDown;
import net.ihago.channel.srv.mgr.NotifySitDownPlzAccept;
import net.ihago.channel.srv.mgr.NotifySitdownPlz;
import net.ihago.channel.srv.mgr.NotifySitdownRemind;
import net.ihago.channel.srv.mgr.NotifyStandUp;
import net.ihago.channel.srv.mgr.NotifyStartGame;
import net.ihago.channel.srv.mgr.NotifySwitchLbs;
import net.ihago.channel.srv.mgr.NotifyUpdateBgMusicSetting;
import net.ihago.channel.srv.mgr.NotifyVideoStatus;
import net.ihago.channel.srv.mgr.TranscodeInfo;
import net.ihago.channel.srv.mgr.Uri;

/* JADX INFO: loaded from: classes7.dex */
public class g extends com.yy.hiyo.channel.service.notify.a {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ q b;
        final /* synthetic */ g c;

        a(g r1, String r2, q r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r0 = this.c.a.b();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.size() <= 0) goto L25;
            Iterator<WeakReference<com.yy.hiyo.channel.base.callback.f>> r1 = r0.iterator();
        L9:
            if (r1.hasNext() == false) goto L26;
            WeakReference<com.yy.hiyo.channel.base.callback.f> r2 = r1.next();
            if (r2 == null) goto L9;
            com.yy.hiyo.channel.base.callback.f r3 = r2.get();
            if (r3 == null) goto L9;
            r3.b(this.a, this.b);
            goto L9
        L26:
            return;
        }
    }

    public g(com.yy.hiyo.channel.service.notify.a.InterfaceC1713a r1) {
        super(r1);
    }

    private void c(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L25;
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 != null) goto L11;
        m.l("ChannelNotifyHandler_Normal", "handleGiftToken getIChannelCenterService is null", new Object[0]);
        return;
    L11:
        com.yy.hiyo.channel.base.service.j r6 = r0.tm(r4);
        if (r6 != null) goto L15;
        m.l("ChannelNotifyHandler_Normal", "handleGiftToken getChannel is null", new Object[0]);
        return;
    L15:
        ChannelDetailInfo r7 = r6.x().a1();
        if (r7 != null) goto L20;
        m.l("ChannelNotifyHandler_Normal", "handleGiftToken getCacheDetail is null", new Object[0]);
        return;
    L20:
        if (p1.k(r5, r7.extInfo.giftTransToken) == true) goto L24;
        m.l("ChannelNotifyHandler_Normal", "handleGiftToken update token", new Object[0]);
        r7.extInfo.giftTransToken = r5;
        return;
    L24:
        return;
    }

    private void d(Integer r11, Notify r12) {
        if (r11 != null) goto L5;
        return;
    L5:
        q r1 = new q();
        r1.a = r12.cid;
        r1.c = new q.a();
        if (r11.intValue() != Uri.UriSeat.getValue()) goto L12;
        NotifySeat r13 = r12.seat;
        if (r13 == null) goto L245;
        List<SeatUser> r14 = r13.seat_users;
        if (r14 == null) goto L245;
        r1.b = q.b.i;
        r1.c.d = new NotifyDataDefine.r(com.yy.hiyo.channel.base.a.g(r14));
    L245:
        b(r12.cid, r1);
        return;
    L12:
        int r7 = 0;
        if (r11.intValue() != Uri.UriLoadPlugin.getValue()) goto L24;
        NotifyLoadPlugin r15 = r12.load_plugin;
        if (r15 == null) goto L245;
        PluginInfo r0 = r15.info;
        if (r0 == null) goto L245;
        r1.b = q.b.v;
        r1.c.s = new NotifyDataDefine.b0(com.yy.hiyo.channel.base.a.f(r0, "loadnotify", r1.a));
        ChannelPluginData r2 = r1.c.s.a;
        if (r15.reason.intValue() != LoadPluginReason.LPR_GID_EXPIRE.getValue()) goto L21;
        boolean r16 = true;
    L22:
        r2.setAutoSwitch(r16);
        m.l("ChannelNotifyHandler_Normal", "loadplugin cid:%s,plugin:%s", new Object[]{r1.a, r1.c.s.a.toString()});
        goto L245
    L21:
        r16 = false;
        goto L22
    L24:
        if (r11.intValue() != Uri.UriChangeJoinMode.getValue()) goto L29;
        NotifyChangeJoinMode r17 = r12.change_join_mode;
        if (r17 == null) goto L245;
        r1.b = q.b.d;
        r1.c.q = new NotifyDataDefine.q();
        r1.c.q.a = r17.mode.intValue();
        goto L245
    L29:
        if (r11.intValue() != Uri.UriEnter.getValue()) goto L44;
        m.l("ChannelNotifyHandler_Normal", "UriJoinNotify", new Object[0]);
        NotifyEnter r18 = r12.enter;
        if (r18 == null) goto L245;
        if (r18.user_info.__isDefaultInstance() == true) goto L245;
        EnterUserInfo r3 = r18.user_info;
        r1.b = q.b.e;
        r1.c.a = new NotifyDataDefine.JoinNotify();
        NotifyDataDefine.JoinNotify r4 = r1.c.a;
        r4.icon = r3.url;
        r4.iconframeID = r3.icon_frame.longValue();
        NotifyDataDefine.JoinNotify r5 = r1.c.a;
        r5.nick = r3.nick;
        r5.user = r18.uid.longValue();
        r1.c.a.seat = r18.seat.intValue();
        r1.c.a.sex = r3.sex.intValue();
        r1.c.a.isBBSEnter = !TextUtils.isEmpty(r3.bbs_user.post_id);
        r1.c.a.source = r18.source.intValue();
        NotifyDataDefine.JoinNotify r6 = r1.c.a;
        if (r18.noble_level.intValue() <= 0) goto L37;
        boolean r8 = true;
    L38:
        r6.isNobleEnter = r8;
        NotifyDataDefine.JoinNotify r9 = r1.c.a;
        r9.nobleIcon = r18.noble_icon;
        r9.userType = r18.comer_flag.intValue();
        NotifyDataDefine.JoinNotify r10 = r1.c.a;
        if (r18.role.intValue() != ChannelRoleType.CRT_GUEST.getValue()) goto L41;
        boolean r19 = true;
    L42:
        r10.isGuest = r19;
        r1.c.a.isInUserLabelWhiteList = r18.ncg_white_user.booleanValue();
        r1.c.a.labelId = r18.ncg_label_id.longValue();
        r1.c.a.cards = u1.a(r18.cards);
        r1.c.a.newUserType = r18.new_user_type.intValue();
        m.l("ChannelNotifyHandler_Normal", "UriJoinNotify uid: %d, nick: %s, noble_level: %d, noble_icon: %s,comer_flag %s, label_id %s newUserType %s", new Object[]{r18.uid, r3.nick, r18.noble_level, r18.noble_icon, r18.comer_flag, r18.ncg_label_id, r18.new_user_type});
        goto L245
    L41:
        r19 = false;
        goto L42
    L37:
        r8 = false;
        goto L38
    L44:
        if (r11.intValue() != Uri.UriLeave.getValue()) goto L49;
        NotifyLeave r110 = r12.leave;
        if (r110 == null) goto L245;
        r1.b = q.b.f;
        r1.c.b = new NotifyDataDefine.LeaveNotify();
        r1.c.b.user = r110.uid.longValue();
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.c().U(com.yy.hiyo.linkmic.base.d.class)).handleLeaveRoomNotify(r12.cid, r110.uid.longValue());
        goto L245
    L49:
        if (r11.intValue() != Uri.UriSitDown.getValue()) goto L54;
        NotifySitDown r111 = r12.sit_down;
        if (r111 == null) goto L245;
        r1.b = q.b.j;
        r1.c.e = new NotifyDataDefine.v();
        r1.c.e.b = r111.seat.intValue();
        r1.c.e.a = r111.uid.longValue();
        goto L245
    L54:
        if (r11.intValue() != Uri.UriSitdownPlz.getValue()) goto L59;
        NotifySitdownPlz r112 = r12.sitdown_plz;
        if (r112 == null) goto L245;
        r1.b = q.b.l;
        r1.c.g = new NotifyDataDefine.x();
        NotifyDataDefine.x r20 = r1.c.g;
        r20.a = r112.plz_id;
        r20.b = r112.inviter.longValue();
        goto L245
    L59:
        if (r11.intValue() != Uri.UriSitDownPlzAccept.getValue()) goto L64;
        NotifySitDownPlzAccept r113 = r12.sit_down_plz_accept;
        if (r113 == null) goto L245;
        r1.b = q.b.m;
        r1.c.h = new NotifyDataDefine.w();
        r1.c.h.b = r113.accept.booleanValue();
        r1.c.h.c = r113.seat.intValue();
        r1.c.h.a = r113.uid.longValue();
        goto L245
    L64:
        if (r11.intValue() != Uri.UriStandUp.getValue()) goto L69;
        NotifyStandUp r114 = r12.stand_up;
        if (r114 == null) goto L245;
        r1.b = q.b.k;
        r1.c.f = new NotifyDataDefine.y();
        r1.c.f.b = r114.seat.intValue();
        r1.c.f.a = r114.uid.longValue();
        goto L245
    L69:
        if (r11.intValue() != Uri.UriStandUpPlz.getValue()) goto L74;
        if (r12.stand_up_plz == null) goto L245;
        r1.b = q.b.n;
        r1.c.i = new NotifyDataDefine.z();
        goto L245
    L74:
        if (r11.intValue() != Uri.UriLockSeat.getValue()) goto L79;
        NotifyLockSeat r115 = r12.lock_seat;
        if (r115 == null) goto L245;
        r1.b = q.b.o;
        r1.c.j = new NotifyDataDefine.i();
        r1.c.j.a = r115.seat.intValue();
        r1.c.j.b = r115.uid.longValue();
        goto L245
    L79:
        if (r11.intValue() != Uri.UriUnlockSeat.getValue()) goto L84;
        NotifyLockSeat r116 = r12.lock_seat;
        if (r116 == null) goto L245;
        r1.b = q.b.p;
        r1.c.k = new NotifyDataDefine.c0();
        r1.c.k.a = r116.seat.intValue();
        goto L245
    L84:
        if (r11.intValue() != Uri.UriSetMic.getValue()) goto L89;
        NotifySetMic r117 = r12.set_mic;
        if (r117 == null) goto L245;
        r1.b = q.b.q;
        r1.c.l = new NotifyDataDefine.s();
        r1.c.l.b = r117.uid.longValue();
        r1.c.l.d = r117.mic_close.intValue();
        r1.c.l.c = r117.mic_ban.intValue();
        r1.c.l.a = r117.seat.intValue();
        goto L245
    L89:
        if (r11.intValue() != Uri.UriChangeSeat.getValue()) goto L94;
        NotifyChangeSeat r118 = r12.change_seat;
        if (r118 == null) goto L245;
        r1.b = q.b.r;
        r1.c.m = new NotifyDataDefine.e0();
        r1.c.m.c = r118.new_seat.intValue();
        r1.c.m.b = r118.old_seat.intValue();
        r1.c.m.a = r118.uid.longValue();
        goto L245
    L94:
        if (r11.intValue() != Uri.UriSetBackground.getValue()) goto L99;
        NotifySetBackground r119 = r12.set_background;
        if (r119 == null) goto L245;
        r1.b = q.b.s;
        r1.c.o = new NotifyDataDefine.t();
        NotifyDataDefine.t r21 = r1.c.o;
        r21.a = r12.cid;
        r21.b = com.yy.hiyo.channel.base.a.j(r119.background);
        goto L245
    L99:
        if (r11.intValue() != Uri.UriNewBackground.getValue()) goto L104;
        NotifyNewBackground r120 = r12.new_background;
        if (r120 == null) goto L245;
        r1.b = q.b.t;
        r1.c.p = new NotifyDataDefine.j();
        r1.c.p.a = com.yy.hiyo.channel.base.a.j(r120.background);
        goto L245
    L104:
        if (r11.intValue() != Uri.UriOpenVoiceChat.getValue()) goto L109;
        NotifyOpenVoiceChat r121 = r12.open_voice_chat;
        if (r121 == null) goto L245;
        r1.b = q.b.u;
        r1.c.r = new NotifyDataDefine.m();
        r1.c.r.a = r121.uid.longValue();
        goto L245
    L109:
        if (r11.intValue() != Uri.UriChannelLock.getValue()) goto L114;
        NotifyChannelLock r122 = r12.channel_lock;
        if (r122 == null) goto L245;
        r1.b = q.b.g;
        r1.c.c = new NotifyDataDefine.c();
        r1.c.c.a = r122.lock.booleanValue();
        r1.c.c.b = r122.pwd_token;
        goto L245
    L114:
        if (r11.intValue() != Uri.UriReady.getValue()) goto L119;
        NotifyReady r123 = r12.ready;
        if (r123 == null) goto L245;
        r1.b = q.b.w;
        r1.c.t = new NotifyDataDefine.n();
        r1.c.t.c = r123.ready.booleanValue();
        r1.c.t.b = r123.seat.intValue();
        r1.c.t.a = r123.uid.longValue();
        goto L245
    L119:
        if (r11.intValue() != Uri.UriStartGame.getValue()) goto L124;
        NotifyStartGame r124 = r12.start_game;
        if (r124 == null) goto L245;
        r1.b = q.b.x;
        r1.c.u = new NotifyDataDefine.o();
        r1.c.u.b = r124.uid.longValue();
        r1.c.u.a = com.yy.hiyo.channel.base.a.f(r124.plugin_info, "notifystart", r1.a);
        r1.c.u.a.update(true, r124.join_game_ctx, r124.url);
        m.l("ChannelNotifyHandler_Normal", "pluginstart cid:%s,plugin:%s", new Object[]{r1.a, r1.c.u.a.toString()});
        goto L245
    L124:
        if (r11.intValue() != Uri.UriGameFinish.getValue()) goto L129;
        if (r12.game_finish == null) goto L245;
        r1.b = q.b.y;
        r1.c.v = new NotifyDataDefine.e();
        goto L245
    L129:
        if (r11.intValue() != Uri.UriExecuteEnter.getValue()) goto L134;
        if (r12.execute_enter == null) goto L245;
        r1.b = q.b.D;
        r1.c.A = new NotifyDataDefine.g();
        goto L245
    L134:
        if (r11.intValue() != Uri.UriRadioStationNotify.getValue()) goto L139;
        NotifyRadioStation r125 = r12.enter_radio;
        if (r125 == null) goto L245;
        r1.b = q.b.z;
        r1.c.w = new NotifyDataDefine.p();
        r1.c.w.a = r125.from_uid.longValue();
        goto L245
    L139:
        if (r11.intValue() != Uri.UriARGift.getValue()) goto L144;
        NotifyARGift r126 = r12.notify_ar_gift;
        if (r126 == null) goto L245;
        r1.b = q.b.i0;
        r1.c.F = new NotifyDataDefine.d0();
        r1.c.F.a = r126.uid.longValue();
        r1.c.F.b = r126.close.booleanValue();
        goto L245
    L144:
        if (r11.intValue() != Uri.UriVideoStatusNotify.getValue()) goto L155;
        NotifyVideoStatus r127 = r12.video_status;
        if (r127 == null) goto L245;
        r1.b = q.b.A;
        r1.c.x = new NotifyDataDefine.f0();
        r1.c.x.a = r127.is_open.booleanValue();
        NotifyDataDefine.f0 r22 = r1.c.x;
        r22.d = r127.round_id;
        r22.b = r127.is_paid_show.booleanValue();
        if (r127.transcode_list.__isDefaultInstance() == true) goto L245;
        ArrayList r23 = new ArrayList();
    L151:
        if (r7 >= r127.transcode_list.transcode_info.size()) goto L153;
        TranscodeInfo r24 = r127.transcode_list.transcode_info.get(r7);
        t0 r25 = new t0();
        u0.k(r25, r24);
        r23.add(r25);
        r7 = r7 + 1;
        goto L151
    L153:
        r1.c.x.c = r23;
        goto L245
    L155:
        if (r11.intValue() != Uri.UriKTVStatusNotify.getValue()) goto L160;
        NotifyKTVStatus r128 = r12.ktv_status;
        if (r128 == null) goto L245;
        r1.b = q.b.B;
        r1.c.y = new NotifyDataDefine.f();
        r1.c.y.a = r128.is_open.booleanValue();
        goto L245
    L160:
        if (r11.intValue() != Uri.UriChannelUpgradeNotify.getValue()) goto L165;
        NotifyChannelUpgrade r129 = r12.channel_upgrade;
        if (r129 == null) goto L245;
        r1.b = q.b.C;
        r1.c.z = new NotifyDataDefine.d();
        NotifyDataDefine.d r26 = r1.c.z;
        r26.b = r129.top_cid;
        r26.a = r129.version.intValue();
        goto L245
    L165:
        if (r11.intValue() != Uri.UriSwitchLbsNotify.getValue()) goto L170;
        NotifySwitchLbs r130 = r12.switch_lbs;
        if (r130 == null) goto L245;
        r1.b = q.b.U;
        r1.c.B = new NotifyDataDefine.a0();
        r1.c.B.a = r130.status.booleanValue();
        r1.c.B.b = r130.oper.longValue();
        r1.c.B.c = r130.longitude.doubleValue();
        r1.c.B.d = r130.latitude.doubleValue();
        goto L245
    L170:
        if (r11.intValue() != Uri.UriBgMusicNotify.getValue()) goto L175;
        NotifyBgMusic r131 = r12.bg_music;
        if (r131 == null) goto L245;
        r1.b = q.b.V;
        r1.c.C = new NotifyDataDefine.a();
        r1.c.C.a = r131.oper_uid.longValue();
        r1.c.C.b = r131.play.booleanValue();
        r1.c.C.c = r131.manual.booleanValue();
        r1.c.C.d = r131.cid;
        goto L245
    L175:
        if (r11.intValue() != Uri.UriUpdateBgMusicSettingNotify.getValue()) goto L180;
        NotifyUpdateBgMusicSetting r132 = r12.update_music_setting;
        if (r132 == null) goto L245;
        r1.b = q.b.W;
        r1.c.D = new NotifyDataDefine.b();
        r1.c.D.a = r132.enable_master.booleanValue();
        goto L245
    L180:
        if (r11.intValue() != Uri.UriGlobalLeaveNotify.getValue()) goto L183;
        NotifyDataDefine.GlobalLeaveNotify r133 = NotifyDataDefine.GlobalLeaveNotify.from(r12.global_leave);
        r1.b = q.b.X;
        r1.c.W = r133;
        goto L245
    L183:
        if (r11.intValue() != Uri.UriLockAllSeats.getValue()) goto L188;
        NotifyLockAllSeats r134 = r12.lock_all_seats;
        if (r134 == null) goto L245;
        r1.b = q.b.Y;
        r1.c.X = new NotifyDataDefine.h();
        NotifyDataDefine.h r27 = r1.c.X;
        r27.b = r134.cid;
        r27.a = r134.lock.booleanValue();
        goto L245
    L188:
        if (r11.intValue() != Uri.UriSetVideo.getValue()) goto L193;
        NotifySetVideo r135 = r12.set_video;
        if (r135 == null) goto L245;
        r1.b = q.b.Z;
        r1.c.n = new NotifyDataDefine.u();
        r1.c.n.b = r135.uid.longValue();
        r1.c.n.d = r135.video_close.intValue();
        r1.c.n.c = r135.video_ban.intValue();
        r1.c.n.a = r135.seat.intValue();
        goto L245
    L193:
        if (r11.intValue() != Uri.UriRemindPlayerEnter.getValue()) goto L198;
        NotifyRemindPlayerEnter r136 = r12.RemindPlayerEnter;
        if (r136 == null) goto L245;
        r1.b = q.b.f0;
        r1.c.E = new NotifyDataDefine.k();
        r1.c.E.a = r136.enter_uid.longValue();
        goto L245
    L198:
        if (o(r11) == false) goto L201;
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.c().U(com.yy.hiyo.linkmic.base.d.class)).handleNotify(r12.cid, r11.intValue(), r12);
        goto L245
    L201:
        if (r11.intValue() != Uri.UriRoomAnchorTextMsg.getValue()) goto L206;
        NotifyRoomAnchorTextMsg r137 = r12.room_anchor_msg;
        if (r137 == null) goto L245;
        r1.b = q.b.j0;
        r1.c.G = new NotifyDataDefine.l();
        r1.c.G.a = r137.anchor_uid.longValue();
        NotifyDataDefine.l r28 = r1.c.G;
        r28.b = r137.cid;
        r28.c = r137.text;
        goto L245
    L206:
        if (r11.intValue() != Uri.UriChannelRoomPartyEntry.getValue()) goto L222;
        m.l("ChannelNotifyHandler_Normal", "UriChannelRoomPartyEntry", new Object[0]);
        r1.c.f0 = new NotifyDataDefine.ChannelRoomPartyEntry();
        r1.b = q.b.m0;
        PluginInfo r138 = r12.channel_room_party_entry.plugin_info;
        if (r138 == null) goto L212;
        Integer r139 = r138.type;
        if (r139 == null) goto L212;
        r1.c.f0.pluginType = r139.intValue();
    L212:
        UserInfo r140 = r12.channel_room_party_entry.user_info;
        if (r140 == null) goto L217;
        String r29 = r140.avatar;
        if (r29 == null) goto L217;
        r1.c.f0.avatar = r29;
    L217:
        if (r140 == null) goto L245;
        String r141 = r140.nick;
        if (r141 == null) goto L245;
        r1.c.f0.nick = r141;
        goto L245
    L222:
        if (r11.intValue() != Uri.UriCloseRoom.getValue()) goto L225;
        m.l("ChannelNotifyHandler_Normal", "UriCloseRoom", new Object[0]);
        r1.b = q.b.n0;
        h(r12.cid);
        goto L245
    L225:
        if (r11.intValue() != Uri.UriSitdownRemind.getValue()) goto L229;
        m.l("ChannelNotifyHandler_Normal", "UriVipSitdownRemind", new Object[0]);
        n(r12.cid, r12.sitdown_remind);
        return;
    L229:
        if (r11.intValue() != Uri.UriSeatPattern.getValue()) goto L235;
        m.l("ChannelNotifyHandler_Normal", "UriSeatPattern", new Object[0]);
        r1.b = q.b.p0;
        r1.c.h0 = new NotifyDataDefine.SeatPattern();
        if (r12.seat_pattern.current_seat_pattern.patterns.size() <= 0) goto L233;
        r1.c.h0.seatPattern = r12.seat_pattern.current_seat_pattern.patterns.get(0).intValue();
    L233:
        r1.c.h0.pluginId = r12.seat_pattern.current_seat_pattern.pid;
        goto L245
    L235:
        if (r11.intValue() != Uri.UriFreeSitdownApply.getValue()) goto L243;
        m.l("ChannelNotifyHandler_Normal", "UriSeatPattern", new Object[0]);
        r1.b = q.b.q0;
        r1.c.i0 = new NotifyDataDefine.FreeSitDownApply();
        NotifyFreeSitdownApply r142 = r12.free_sitdown_apply;
        if (r142 == null) goto L245;
        NotifyDataDefine.FreeSitDownApply r30 = r1.c.i0;
        r30.cid = r142.cid;
        UserInfo r143 = r142.user;
        if (r143 == null) goto L241;
        r30.uid = r143.uid.longValue();
        NotifyDataDefine.FreeSitDownApply r144 = r1.c.i0;
        UserInfo r31 = r12.free_sitdown_apply.user;
        r144.nick = r31.nick;
        r144.avatar = r31.avatar;
    L241:
        r1.c.i0.seat = r12.free_sitdown_apply.seat.intValue();
        goto L245
    L243:
        if (r11.intValue() == Uri.UriReceiveMsg.getValue()) goto L245;
        m.d("ChannelNotifyHandler_Normal", "unknown notify!", new Object[0]);
        goto L245
    }

    private void f(String r10, long r11, boolean r13, long r14) {
        ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r0 = this.a.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.callback.f>> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.callback.f> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.callback.f r3 = r2.get();
        if (r3 == null) goto L9;
        r3.z(r10, r11, r13, r14);
        goto L9
    L24:
        return;
    }

    private void g(String r3, long r4) {
        y r0 = y.a(com.yy.appbase.notify.a.G);
        r0.b = new com.yy.hiyo.channel.base.bean.j(r3, r4);
        z.i().l(r0);
        if (ChannelDefine.a == true) goto L6;
        m.l("FTRoomGroupSigNotify", "handleNotifyBanner cid:%s, reason:%s!", new Object[]{r3, Long.valueOf(r4)});
        return;
    }

    private void h(String r2) {
        y r0 = y.a(com.yy.appbase.notify.a.b0);
        r0.b = r2;
        z.i().l(r0);
    }

    private void i(String r2) {
        y r0 = y.a(com.yy.appbase.notify.a.Q);
        r0.b = r2;
        z.i().l(r0);
    }

    private void j(String r11, NotifyKickOff r12) {
        if (r12.uid.longValue() != com.yy.appbase.account.b.n()) goto L12;
        y r0 = y.a(com.yy.appbase.notify.a.F);
        q0 r9 = new q0(r11, r12.frozen_time.longValue(), r12.type.intValue(), r12.reason, r12.vip_level.longValue());
        l r1 = (l) ServiceManagerProxy.getService(l.class);
        if (r1 != null) goto L7;
    L11:
        r0.b = r9;
        z.i().l(r0);
        goto L12
    L7:
        if (TextUtils.isEmpty(r11) == true) goto L11;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(r11);
        if (r2 == null) goto L11;
        r9.a(r2.R2().yf().getPluginId());
    L12:
        String r3 = com.yy.hiyo.channel.service.notify.a.a(r12.op_nick);
        String r4 = com.yy.hiyo.channel.service.notify.a.a(r12.nick);
        if (ChannelDefine.a == true) goto L16;
        m.l("FTRoomGroupSigNotify", "handleNotifyKillOff cid:%s, frozenTime:%s, opuid:%s, uid:%s, opnick:%s, nick:%s", new Object[]{r11, String.valueOf(r12.frozen_time), String.valueOf(r12.op_uid), String.valueOf(r12.uid), r3, r4});
    L16:
        if (r12.op_uid.longValue() <= 0) goto L19;
        p1.E(r4);
        return;
    }

    private void k(String r3, long r4) {
        ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r0 = this.a.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.callback.f>> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.callback.f> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.callback.f r5 = r2.get();
        if (r5 == null) goto L9;
        r5.F(r3, r4);
        goto L9
    L24:
        return;
    }

    private void l(String r3, List<UserInfo> r4) {
        ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r0 = this.a.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.callback.f>> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.callback.f> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.callback.f r5 = r2.get();
        if (r5 == null) goto L9;
        r5.s(r3, r4);
        goto L9
    L24:
        return;
    }

    private void m(NotifyForbidAgeOpenCamera r5) {
        m.l("ChannelNotifyHandler_Normal", "handleTeenagerForbidCamera " + r5.uid + "," + r5.cid, new Object[0]);
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 != null) goto L6;
        m.l("ChannelNotifyHandler_Normal", "handleTeenagerForbidCamera getIChannelCenterService is null", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.base.service.j r6 = r0.tm(r5.cid);
        if (r6 != null) goto L10;
        m.l("ChannelNotifyHandler_Normal", "handleTeenagerForbidCamera getChannel is null", new Object[0]);
        return;
    L10:
        r6.T2().pg(true);
    }

    private void n(String r4, NotifySitdownRemind r5) {
        String r0 = e0.a(r5.msgs);
        y r1 = y.a(com.yy.appbase.notify.a.d0);
        r1.b = new w(r4, r5.seat.intValue(), r0);
        z.i().l(r1);
    }

    private boolean o(Integer r3) {
        if (r3.intValue() != Uri.UriJoinMicQueue.getValue()) goto L5;
    L20:
        return true;
    L5:
        if (r3.intValue() == Uri.UriStartJoinMic.getValue()) goto L20;
        if (r3.intValue() == Uri.UriChangeJoinMicType.getValue()) goto L20;
        if (r3.intValue() == Uri.UriCloseJoinMic.getValue()) goto L20;
        if (r3.intValue() == Uri.UriInviteJoinMic.getValue()) goto L20;
        if (r3.intValue() == Uri.UriRejectJoinMic.getValue()) goto L20;
        if (r3.intValue() == Uri.UriJoinMicBalanceBelow.getValue()) goto L20;
        if (r3.intValue() == Uri.UriJoinMicPriceChange.getValue()) goto L20;
        return false;
    }

    public synchronized void b(String r2, q r3) {
        monitor-enter(this);
        if (r3 != null) goto L12;
        monitor-exit(this);
        return;
    L12:
        u.W(new a(this, r2, r3));     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void e(Integer r14, Notify r15) {
        if (r14 != null) goto L5;
        return;
    L5:
        if (r14.intValue() != Uri.UriOnlines.getValue()) goto L12;
        NotifyOnlines r16 = r15.onlines;
        if (r16 != null) goto L9;
    L48:
        c(r15.cid, r15.gift_trans_token);
        return;
    L9:
        if (r16.onlines.intValue() < 0) goto L48;
        k(r15.cid, r15.onlines.onlines.intValue());
        goto L48
    L12:
        if (r14.intValue() != Uri.UriOnlinesDisplay.getValue()) goto L17;
        NotifyOnlinesDisplay r17 = r15.onlines_display;
        if (r17 == null) goto L48;
        l(r15.cid, r17.users);
        goto L48
    L17:
        if (r14.intValue() != Uri.UriBanned.getValue()) goto L30;
        NotifyBanned r18 = r15.banned;
        if (r18 == null) goto L48;
        if (r18.oper.longValue() <= 0) goto L48;
        long r0 = System.currentTimeMillis() / 1000;
        long r4 = r15.banned.time.longValue();
        String r7 = r15.cid;
        long r8 = r15.banned.oper.longValue();
        if (r4 > 0) goto L25;
    L27:
        boolean r10 = false;
    L28:
        f(r7, r8, r10, r15.banned.time.longValue());
        goto L48
    L25:
        if (r4 <= r0) goto L27;
        r10 = true;
        goto L28
    L30:
        if (r14.intValue() != Uri.UriKickOff.getValue()) goto L35;
        NotifyKickOff r19 = r15.kick_off;
        if (r19 == null) goto L48;
        j(r15.cid, r19);
        goto L48
    L35:
        if (r14.intValue() != Uri.UriChannelBanned.getValue()) goto L40;
        NotifyChannelBanned r110 = r15.group_banned;
        if (r110 == null) goto L48;
        g(r15.cid, r110.reason.longValue());
        goto L48
    L40:
        if (r14.intValue() != Uri.UriForceLeaveNotify.getValue()) goto L45;
        if (r15.force_leave == null) goto L48;
        i(r15.cid);
        goto L48
    L45:
        if (r14.intValue() != Uri.UriForbidAgeOpenCamera.getValue()) goto L47;
        m(r15.forbid_age);
        goto L48
    L47:
        d(r14, r15);
        goto L48
    }
}
