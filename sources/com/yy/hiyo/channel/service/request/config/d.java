package com.yy.hiyo.channel.service.request.config;

import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import biz.ClientHardware;
import biz.UserInfo;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import common.Result;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import net.ihago.abtest.srv.info.GetGroupInfoByUIDReq;
import net.ihago.abtest.srv.info.GetGroupInfoByUIDResp;
import net.ihago.abtest.srv.info.GroupInfo;
import net.ihago.channel.srv.mgr.GetConfigReq;
import net.ihago.channel.srv.mgr.GetConfigRes;
import net.ihago.channel.srv.mgr.GetCreateFamilyPermitReq;
import net.ihago.channel.srv.mgr.GetCreateFamilyPermitRes;

/* JADX INFO: loaded from: classes7.dex */
public class d extends com.yy.hiyo.channel.base.a {

    class a implements Runnable {
        final /* synthetic */ l.e a;
        final /* synthetic */ d b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.config.d$a$a, reason: collision with other inner class name */
        class C1739a extends com.yy.hiyo.proto.callback.d<GetConfigRes> {
            final /* synthetic */ long d;
            final /* synthetic */ a f;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.config.d$a$a$a, reason: collision with other inner class name */
            class RunnableC1740a implements Runnable {
                final /* synthetic */ C1739a a;

                RunnableC1740a(C1739a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    l.e r0 = this.a.f.a;
                    if (r0 == null) goto L5;
                    r0.a(100, "", new Exception("Time out!"));
                L5:
                    m.d("ChannelRequest_Config", "getControlConfig error Timeout!", new Object[0]);
                    com.yy.hiyo.channel.base.a.o("channel/config", SystemClock.uptimeMillis() - this.a.d, false, 99);
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.config.d$a$a$b */
            class b implements Runnable {
                final /* synthetic */ String a;
                final /* synthetic */ int b;
                final /* synthetic */ C1739a c;

                b(C1739a r1, String r2, int r3) {
                    this.c = r1;
                    this.a = r2;
                    this.b = r3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    l.e r0 = this.c.f.a;
                    if (r0 == null) goto L9;
                    StringBuilder r3 = new StringBuilder();
                    String r4 = this.a;
                    if (r4 != null) goto L8;
                    r4 = "";
                L8:
                    r3.append(r4);
                    r3.append(" code:");
                    r3.append(this.b);
                    r0.a(100, "", new Exception(r3.toString()));
                L9:
                    m.d("ChannelRequest_Config", "getControlConfig netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.b), this.a});
                    com.yy.hiyo.channel.base.a.o("channel/config", SystemClock.uptimeMillis() - this.c.d, false, this.b);
                }
            }

            C1739a(a r1, long r2) {
                this.f = r1;
                this.d = r2;
            }

            @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
            @UiThread
            @Deprecated
            public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
                m((GetConfigRes) r1);
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r1, String r2, int r3) {
                u.W(new b(this, r2, r3));
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r1) {
                u.W(new RunnableC1740a(this));
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.d
            @UiThread
            public /* bridge */ /* synthetic */ void l(@NonNull GetConfigRes r1, long r2, String r4) {
                n(r1, r2, r4);
            }

            @UiThread
            @Deprecated
            public void m(@Nullable GetConfigRes r2) {
                if (g.f == true) goto L6;
                return;
            L6:
                throw new RuntimeException("ChannelRequest_Config error, use old result!");
            }

            @UiThread
            public void n(@NonNull GetConfigRes r11, long r12, String r14) {
                if (r.u(r12) == false) goto L26;
                MyChannelControlConfig r15 = new MyChannelControlConfig();
                r15.channelMaxNum = r11.max_channel.longValue();
                r15.guestMsgSendLimitInBasePlugin = r11.guest_limit.longValue();
                r15.memberMsgSendLimitInBasePlugin = r11.send_limit.longValue();
                r15.onlineLimit = r11.online_limit.longValue();
                r15.canOpenVoiceChat = r11.voice_chat.booleanValue();
                r15.canCreateChannel = r11.gray_channel.booleanValue();
                String r0 = r11.cid;
                r15.channelId = r0;
                if (p1.E(r0) == false) goto L7;
                r15.channelId = r11.roomid;
            L7:
                r15.canSwitchVoiceRoomToBasePlugin = r11.change_base;
                r15.guestMsgSendLimitInVoicePlugin = r11.voice_guest_limit.longValue();
                r15.memberMsgSendLimitInVoicePlugin = r11.voice_send_limit.longValue();
                r15.canSwitchBasePluginToVoiceRoom = r11.change_voice_room.booleanValue();
                r15.showAlbumInVoicePlugin = r11.show_album.booleanValue();
                r15.showCameraInVoicePlugin = r11.show_camera.booleanValue();
                r15.showRecordInVoicePlugin = r11.show_video.booleanValue();
                r15.resultConditionMin = r11.result_condition_min.intValue();
                r15.showBasicGradeMedal = r11.show_basic_grade_medal.booleanValue();
                r15.showBasicActivityMedal = r11.show_basic_activity_medal.booleanValue();
                r15.canGuestBasicInput = r11.can_guest_input.booleanValue();
                r15.canGuestSendGif = !r11.forbid_base_guest_gif.booleanValue();
                r15.canGuestSendBigFace = !r11.forbid_base_guest_emoji.booleanValue();
                r15.canGuestSendPhoto = !r11.forbid_base_guest_image.booleanValue();
                r15.canGuestSendPK = !r11.forbid_base_guest_pkgame.booleanValue();
                r15.canGuestJoinVoiceChat = !r11.forbid_base_guest_join_voice.booleanValue();
                r15.canUnseatGuestShowBigFace = !r11.forbid_voice_guest_emoji.booleanValue();
                r15.upgrade = r11.upgrade.booleanValue();
                r15.maxChannelInput = r11.base_msg_max_length.intValue();
                r15.maxRoomInput = r11.chat_msg_max_length.intValue();
                r15.canCreateMultiVideoRoom = r11.create_multi_video.booleanValue();
                r15.lowEndDevice = r11.video_low_end.booleanValue();
                r15.canUseShowVideo = r11.video_permit.booleanValue();
                r15.canUseGroupBg = r11.is_bgi_setting.booleanValue();
                r15.enableDiyPush = r11.can_diy_push.booleanValue();
                r15.canScreenLive = r11.can_share_screen.booleanValue();
                r15.canShowPotential = r11.show_potential_tab.booleanValue();
                Map<Integer, Long> r1 = r11.role_limit;
                if (r1 != null) goto L10;
            L12:
                List<String> r2 = r11.room_bg_colors;
                if (r2 != null) goto L15;
            L17:
                List<Long> r13 = r11.ban_time_selects;
                if (r13 != null) goto L20;
            L22:
                l.e r16 = this.f.a;
                if (r16 == null) goto L25;
                r16.b(r15);
            L25:
                m.l("ChannelRequest_Config", "getControlConfig success:%s!", new Object[]{r15.toString()});
                long r5 = SystemClock.uptimeMillis() - this.d;
                boolean r7 = true;
            L37:
                com.yy.hiyo.channel.base.a.o("channel/config", r5, r7, r12);
                return;
            L20:
                if (r13.size() <= 0) goto L22;
                ArrayList<Long> r3 = new ArrayList();
                r15.banTimeSelects = r3;
                r3.addAll(r13);
                goto L22
            L15:
                if (r2.size() <= 0) goto L17;
                r15.bgcolors.addAll(r2);
                goto L17
            L10:
                if (r1.size() <= 0) goto L12;
                r15.roleLimit = new HashMap(r1);
                goto L12
            L26:
                l.e r4 = this.f.a;
                String r6 = "";
                if (r4 == null) goto L33;
                StringBuilder r8 = new StringBuilder();
                r8.append("code:");
                r8.append(r12);
                r8.append(" msg:");
                if (r14 != null) goto L32;
                r14 = "";
            L32:
                r8.append(r14);
                r4.a(100, "", new Exception(r8.toString()));
            L33:
                Object[] r17 = new Object[2];
                r17[0] = Long.valueOf(r12);
                Result r18 = r11.result;
                if (r18 == null) goto L36;
                r6 = r18.errmsg;
            L36:
                r17[1] = r6;
                m.d("ChannelRequest_Config", "getControlConfig error code:%d,errortips:%s", r17);
                r5 = SystemClock.uptimeMillis() - this.d;
                r7 = false;
                goto L37
            }
        }

        a(d r1, l.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ClientHardware r1 = new ClientHardware(new ClientHardware.CpuInfo(com.yy.base.utils.u.g(), Integer.valueOf(com.yy.base.utils.u.f()), com.yy.base.utils.u.e(), Long.valueOf(com.yy.base.utils.u.p()), Long.valueOf(com.yy.base.utils.u.o())), Integer.valueOf(com.yy.base.utils.xml.a.c()), Build.MODEL, Build.MANUFACTURER);
            GetConfigReq.Builder r0 = new GetConfigReq.Builder().hardware(r1);
            Boolean r2 = Boolean.TRUE;
            GetConfigReq r3 = r0.ret_video_permit(r2).ret_diy_push(r2).build();
            long r4 = SystemClock.uptimeMillis();
            r.o().M(r3, new C1739a(this, r4));
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<GetGroupInfoByUIDResp> {
        final /* synthetic */ l.d d;
        final /* synthetic */ d f;

        b(d r1, l.d r2) {
            this.f = r1;
            this.d = r2;
        }

        public static /* synthetic */ void m(l.d r0) {
            p(r0);
        }

        public static /* synthetic */ void n(l.d r0, int r1, String r2) {
            o(r0, r1, r2);
        }

        private static /* synthetic */ void o(l.d r2, int r3, String r4) {
            if (r2 == null) goto L5;
            r2.b(r3, r4);
            return;
        }

        private static /* synthetic */ void p(l.d r3) {
            if (r3 == null) goto L5;
            r3.b(-1, "");
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, final String r5, final int r6) {
            m.d("ChannelRequest_Config", "getChannelAB error, code:%s, msg:%s", new Object[]{Integer.valueOf(r6), r5});
            final l.d r7 = this.d;
            u.W(new f(r7, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("ChannelRequest_Config", "getChannelAB timeout", new Object[0]);
            final l.d r0 = this.d;
            u.W(new e(r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetGroupInfoByUIDResp r1, long r2, String r4) {
            q(r1, r2, r4);
        }

        public void q(@NonNull GetGroupInfoByUIDResp r6, long r7, String r9) {
            super.l(r6, r7, r9);
            if (r.u(r7) == false) goto L12;
            GroupInfo r8 = r6.groupinfo;
            if (r8 == null) goto L9;
            m.l("ChannelRequest_Config", "getChannelAB layerid=%s, testid=%s, groupid=%s", new Object[]{r8.layerid, r8.testid, r8.groupid});
            l.d r10 = this.d;
            if (r10 == null) goto L16;
            r10.a(r8.layerid, r8.testid, r8.groupid);
            return;
        L16:
            return;
        L9:
            m.d("ChannelRequest_Config", "getChannelAB error grounInfo=null", new Object[0]);
            l.d r11 = this.d;
            if (r11 == null) goto L18;
        L14:
            r11.b(r7, r9);
            return;
        L18:
            return;
        L12:
            m.d("ChannelRequest_Config", "getChannelAB fail, code:%s, msg:%s", new Object[]{Long.valueOf(r7), r9});
            r11 = this.d;
            if (r11 != null) goto L14;
        }
    }

    public d() {
    }

    public static /* synthetic */ Unit p(com.yy.appbase.callback.b r0, GetCreateFamilyPermitRes r1, Long r2, String r3) {
        return v(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit q(com.yy.appbase.callback.b r0, GetCreateFamilyPermitRes r1) {
        return u(r0, r1);
    }

    private static /* synthetic */ Unit u(com.yy.appbase.callback.b r1, GetCreateFamilyPermitRes r2) {
        if (r1 == null) goto L6;
        r1.O1(Boolean.TRUE, new Object[0]);
        return null;
    L6:
        return null;
    }

    private static /* synthetic */ Unit v(com.yy.appbase.callback.b r1, GetCreateFamilyPermitRes r2, Long r3, String r4) {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r2 == null) goto L6;
        r1.O1(Boolean.FALSE, new Object[]{r2.not_permit_reason});
        return null;
    L6:
        r1.W8(100, "getFamilyPermit error", new Object[0]);
        return null;
    }

    public void r(String r4, String r5, long r6, l.d r8) {
        m.l("ChannelRequest_Config", "getChannelAB cid=%s, key=%s, ownerId=%s", new Object[]{r4, r5, Long.valueOf(r6)});
        r.o().M(new GetGroupInfoByUIDReq.Builder().appid("HagoParty-android").layerid(r5).user(new UserInfo.Builder().uid(Long.valueOf(r6)).device(r4).os_type(CommonHttpHeader.getOsType()).app_ver(VersionUtils.j()).build()).build(), new b(this, r8));
    }

    public void s(l.e r4) {
        m.l("ChannelRequest_Config", "getControlConfig!", new Object[0]);
        u.q(new a(this, r4));
    }

    public void t(@Nullable final com.yy.appbase.callback.b<Boolean> r4) {
        m.l("ChannelRequest_Config", "getFamilyPermit", new Object[0]);
        GetCreateFamilyPermitReq r0 = new GetCreateFamilyPermitReq();
        ((net.ihago.channel.srv.mgr.a) p0.a(net.ihago.channel.srv.mgr.a.class)).f(r0).a().a(new com.yy.hiyo.channel.service.request.config.b(r4)).a(new c(r4));
    }
}
