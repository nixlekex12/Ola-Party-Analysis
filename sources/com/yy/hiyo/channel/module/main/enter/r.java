package com.yy.hiyo.channel.module.main.enter;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.x;
import net.ihago.channel.srv.mgr.ECode;

/* JADX INFO: loaded from: classes7.dex */
public class r {
    private String a;
    private b b;
    private Context c;

    class a implements com.yy.hiyo.channel.base.service.j.c {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        public static /* synthetic */ void F(com.yy.framework.core.ui.dialog.frame.h r0) {
            G(r0);
        }

        private static /* synthetic */ void G(com.yy.framework.core.ui.dialog.frame.h r4) {
            r4.a();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "room_enter_click"));
            EnterParam r5 = EnterParam.of("multivideo", -1, null).Z(66).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "11", "-1")).V();
            ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class)).zd(r5);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void A(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onFailByOnlineLimit,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r11, r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).A(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void B(EnterParam r3, long r4, String r6) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r4, r6);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).B(r3, r4, r6);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void C(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onFailByInviteClickMaxLimit,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r11, r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).C(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void D(long r3, String r5) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r3, r5);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).D(r3, r5);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void E(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).E(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void a(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).a(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void b(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L18:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L18;
            r.b(this.a).T2(this.a.e()).b(r9, r10, r11, r13);
            int r12 = r9.entry;
            if (r12 != 67) goto L9;
        L16:
            EnterParam r14 = EnterParam.of("multivideo", -1, null).Z(66).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "11", "-1")).V();
            ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.t.class)).zd(r14);
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.multi_video_match_room_finish), 0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "automatically_match_toast_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
            return;
        L9:
            if (r12 == 68) goto L16;
            if (r12 != 24) goto L15;
            z.i().l(y.b(com.yy.appbase.notify.a.U, r9.extra.get("multivideo_swipe_type")));
            return;
        L15:
            com.yy.base.logger.m.d(r.a(this.a), "onFailEnterMultiVideoRoom", new Object[0]);
            com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.view.b r15 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.view.b();
            final com.yy.framework.core.ui.dialog.frame.h r16 = new com.yy.framework.core.ui.dialog.frame.h(r.d(this.a));
            r15.c(new q(r16));
            r16.x(r15);
            goto L18
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void c(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onPrivateChannel,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, ECode.PRIVATE.getValue(), r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).c(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void d(String r10, EnterParam r11, String r12, long r13, String r15) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r13, r15);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).d(r10, r11, r12, r13, r15);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void e(EnterParam r6, ChannelDetailInfo r7, x r8) {
            if (r8 != null) goto L5;
        L10:
            com.yy.base.logger.m.d(r.a(this.a), "JoinCallBack success cid:%s, but data is invalid!", new Object[]{r7.baseInfo.gid});
        L12:
            if (r.b(this.a) != null) goto L14;
        L16:
            r.b(this.a).a(r6, r8, ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).tm(r7.baseInfo.gid));
            return;
        L14:
            if (r.b(this.a).isDestroy() == true) goto L16;
            r.b(this.a).T2(this.a.e()).e(this.a.e(), r7, r8);
            goto L16
        L5:
            if (r8.b == null) goto L10;
            if (r8.a == null) goto L10;
            com.yy.base.logger.m.l(r.a(this.a), "JoinCallBack success, cid:%s, pmode:%d,pluginId:%s!", new Object[]{r7.baseInfo.gid, Integer.valueOf(r8.b.getMode()), r8.b.getId()});
            goto L12
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void f(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).f(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void g(EnterParam r10, com.yy.hiyo.channel.base.bean.j r11, String r12, long r13, String r15) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r2 = r10.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onChannelBanned,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r13, r15);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).g(r10, r11, r12, r13, r15);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void h(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onKickOffFrozenError,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, ECode.KICK_OFF_FROZE.getValue(), r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).h(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void i(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onFailByInviteExpire,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r11, r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).i(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void j(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onChannelNoMatch,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r11, r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).j(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void k(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onFailByNeedPassword,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, ECode.LOCKED.getValue(), r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).k(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void l(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).l(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void m(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).m(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void n(EnterParam r12, long r13, String r15, long r16, String r18) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r16, r18);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).n(r12, r13, r15, r16, r18);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void o(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, ECode.ONLY_ARROW_MEMBER_ENTER.getValue(), r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).o(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void p(EnterParam r5, int r6, String r7, Exception r8) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[4];
            r1[0] = r5.roomId;
            com.yy.hiyo.channel.base.c r2 = r5.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            r1[2] = Integer.valueOf(r6);
            r1[3] = r7;
            com.yy.base.logger.m.d(r0, "JoinCallBack on other error,cid:%s,gameid:%s,errorCode:%d,errorTips:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r6, r7);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).p(r5, r6, r7, r8);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void q(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onFailByChannelNotExist,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r11, r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).q(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void r(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onFailByPasswordError,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, ECode.PASSWORD_ERROR.getValue(), r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).r(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void s(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).s(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void t(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).t(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void u(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).u(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void v(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onFailByPasswordTryTooFrequently,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r11, r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).v(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void w(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).w(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void x(EnterParam r9, String r10, long r11, String r13) {
            String r0 = r.a(this.a);
            Object[] r1 = new Object[2];
            r1[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r1[1] = r3;
            com.yy.base.logger.m.d(r0, "JoinCallBack onChannelNoMatch,cid:%s,gameid:%s!", r1);
            if (r.b(this.a) != null) goto L9;
        L11:
            r.c(this.a, r11, r13);
            return;
        L9:
            if (r.b(this.a).isDestroy() == true) goto L11;
            r.b(this.a).T2(this.a.e()).x(r9, r10, r11, r13);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void y(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).y(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void z(EnterParam r9, String r10, long r11, String r13) {
            if (r.b(this.a) != null) goto L5;
        L7:
            r.c(this.a, r11, r13);
            return;
        L5:
            if (r.b(this.a).isDestroy() == true) goto L7;
            r.b(this.a).T2(this.a.e()).z(r9, r10, r11, r13);
            goto L7
        }
    }

    public interface b {
        com.yy.hiyo.channel.base.service.j.c T2(EnterParam r1);

        void a(EnterParam r1, x r2, com.yy.hiyo.channel.base.service.j r3);

        void b(int r1, String r2);

        boolean isDestroy();

        EnterParam v();
    }

    public r(Context r1, String r2, b r3) {
        this.a = r2;
        this.b = r3;
        this.c = r1;
    }

    static /* synthetic */ String a(r r0) {
        return r0.a;
    }

    static /* synthetic */ b b(r r0) {
        return r0.b;
    }

    static /* synthetic */ void c(r r0, long r1, String r3) {
        r0.g(r1, r3);
    }

    static /* synthetic */ Context d(r r0) {
        return r0.c;
    }

    private void g(long r2, String r4) {
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.b((int) r2, r4);
        return;
    }

    EnterParam e() {
        return this.b.v();
    }

    public com.yy.hiyo.channel.base.service.j.c f() {
        return new a(this);
    }
}
