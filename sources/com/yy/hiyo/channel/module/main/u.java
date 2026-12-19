package com.yy.hiyo.channel.module.main;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.w2;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class u extends com.yy.hiyo.mvp.base.r implements z, x {
    private static boolean w;
    private r.o b;
    private ChannelWindow c;
    private com.yy.hiyo.channel.base.service.j d;
    private EnterParam f;
    private boolean g;
    private boolean h;
    private m0 i;
    protected com.yy.framework.core.ui.dialog.frame.h j;
    private com.yy.appbase.live.a k;
    private m0 l;
    private long m;
    private boolean n;
    private boolean o;
    private boolean p;
    private long q;
    private Runnable r;
    private boolean s;
    private FrameLayout t;
    private View u;
    private View v;

    class a implements Runnable {
        final /* synthetic */ u a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.u$a$a, reason: collision with other inner class name */
        class DialogInterfaceOnCancelListenerC1418a implements DialogInterface.OnCancelListener {
            final /* synthetic */ a a;

            DialogInterfaceOnCancelListenerC1418a(a r1) {
                this.a = r1;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface r3) {
                com.yy.base.logger.m.l("ChannelWindowTestController", "enterChannel, loadingDialog cancel clicked!", new Object[0]);
                if (u.xO(this.a.a) == false) goto L5;
                return;
            L5:
                this.a.a.rE(true);
            }
        }

        a(u r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u.xO(this.a) == false) goto L5;
            return;
        L5:
            if (u.yO(this.a) == true) goto L16;
            u r0 = this.a;
            if (r0.j != null) goto L10;
            r0.j = new com.yy.framework.core.ui.dialog.frame.h(u.GO(this.a));
        L10:
            com.yy.base.logger.m.l("ChannelWindowTestController", "enterChannel, show loading Dialog!", new Object[0]);
            if (u.JO(this.a) == null) goto L13;
            this.a.j.a();
        L13:
            u.KO(this.a, new m0("", true, false, null, new DialogInterfaceOnCancelListenerC1418a(this)));
            u.LO(this.a, 0);
            u r1 = this.a;
            r1.j.x(u.JO(r1));
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ EnterParam a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.x c;
        final /* synthetic */ u d;

        class a implements com.yy.hiyo.channel.base.service.j.e {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.j.e
            public void a(int r1, String r2, Exception r3) {
            }

            @Override // com.yy.hiyo.channel.base.service.j.e
            public void b(String r1, ChannelLeaveResp r2) {
            }
        }

        b(u r1, EnterParam r2, com.yy.hiyo.channel.base.service.j r3, com.yy.hiyo.channel.base.bean.x r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.MO(this.d).mChannelTimingStat.c();
            if (u.xO(this.d) == false) goto L13;
            Object[] r0 = new Object[2];
            EnterParam r4 = this.a;
            r0[0] = r4.roomId;
            com.yy.hiyo.channel.base.c r5 = r4.gameInfo;
            if (r5 == null) goto L7;
            String r6 = r5.a;
        L8:
            r0[1] = r6;
            com.yy.base.logger.m.d("ChannelWindowTestController", "onJoinSuccess but destroyed,cid:%s,gameid:%s!", r0);
            if (this.a != u.MO(this.d)) goto L11;
            com.yy.base.logger.m.l("ChannelWindowTestController", "play leave channel request by onJoinSuccess but destroyed!", new Object[0]);
            this.b.Z2(new a(this));
        L11:
            com.yy.hiyo.channel.base.utils.c.c(this.a.roomId).c("End by Window destroy!", new Object[0]);
            return;
        L7:
            r6 = "";
            goto L8
        L13:
            u.NO(this.d, this.b);
            if (u.MO(this.d).callBack == null) goto L16;
            u.MO(this.d).callBack.onSuccess();
            u.MO(this.d).callBack = null;
        L16:
            com.yy.hiyo.channel.base.utils.c.c(this.a.roomId).a("Window Pre Show!", new Object[0]);
            com.yy.base.logger.m.l("ChannelWindowTestController", "onJoinSuccess cid:%s!", new Object[]{this.b.e()});
            u.AO(this.d, true);
            if (u.OO(this.d) != null) goto L20;
            u r1 = this.d;
            u.PO(r1, this.b, u.MO(r1));
        L22:
            ChannelInfo r2 = this.b.x().U5(null).baseInfo;
            if (this.c.i == false) goto L30;
            com.yy.base.logger.m.l("ChannelWindowTestController", "channel upgrade version:%s!", new Object[]{Integer.valueOf(r2.version)});
            if (ServiceManagerProxy.d() == null) goto L30;
            com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class);
            if (r7 == null) goto L30;
            r7.s7(null, true);
            r7.qp(null);
        L30:
            if (u.QO(this.d) == null) goto L32;
            u.QO(this.d).Hj(this.a, this.c, this.d);
        L32:
            com.yy.base.logger.m.l("ChannelWindowTestController", "onJoinSuccess hide dialog", new Object[0]);
            u.zO(this.d);
            com.yy.hiyo.channel.module.main.web.c.a.g(this.b);
            com.yy.hiyo.channel.base.utils.l.a.l(this.b);
            if (r2.version == 0) goto L35;
        L37:
            PrivilegeHelper.a.a();
            return;
        L35:
            if (this.b.R2().yf().mode != 1) goto L37;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.E5();
            goto L37
        L20:
            if (com.yy.base.g.t == false) goto L22;
            this.b.u3().g8();
            goto L22
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.base.bean.x a;
        final /* synthetic */ EnterParam b;
        final /* synthetic */ u c;

        c(u r1, com.yy.hiyo.channel.base.bean.x r2, EnterParam r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.MO(this.c).mChannelTimingStat.b();
            com.yy.hiyo.channel.base.bean.x r0 = this.a;
            if (r0 == null) goto L11;
            ChannelPluginData r1 = r0.b;
            if (r1 == null) goto L11;
            if (r1.isVideoMode() == true) goto L11;
            if (this.a.b.mode == 15) goto L11;
            w2 r2 = u.MO(this.c).mChannelTimingStat;
            ChannelPluginData r3 = this.a.b;
            r2.g(r3.mode, r3.getPluginId(), false, u.MO(this.c).entry);
        L11:
            com.yy.hiyo.channel.base.utils.c.c(this.b.roomId).a("Window After Show!", new Object[0]);
        }
    }

    class d implements Runnable {
        final /* synthetic */ EnterParam a;
        final /* synthetic */ u b;

        d(u r1, EnterParam r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.base.utils.c.c(this.a.roomId).c(" End by Window 8秒后", new Object[0]);
        }
    }

    class e implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ u a;

        e(u r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(String r1, ChannelPluginData r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(String r1, boolean r2) {
            com.yy.hiyo.voice.base.c r3 = com.yy.hiyo.voice.base.c.a;
            u.BO(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
        }
    }

    class f implements Runnable {
        final /* synthetic */ u a;

        f(u r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u.CO(this.a) == false) goto L5;
            return;
        L5:
            if (u.xO(this.a) == true) goto L13;
            u.DO(this.a, true);
            u.EO(this.a);
            if (u.OO(this.a) == null) goto L12;
            u.FO(this.a).r(u.OO(this.a), true);
            return;
        L12:
            return;
        }
    }

    class g implements com.yy.appbase.live.a {
        final /* synthetic */ u a;

        g(u r1) {
            this.a = r1;
        }
    }

    class h implements DialogInterface.OnCancelListener {
        final /* synthetic */ u a;

        h(u r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
        }
    }

    class i implements com.yy.hiyo.channel.base.service.j.c {
        final /* synthetic */ u a;

        class a implements Runnable {
            final /* synthetic */ EnterParam a;
            final /* synthetic */ com.yy.hiyo.channel.base.bean.x b;
            final /* synthetic */ ChannelDetailInfo c;
            final /* synthetic */ i d;

            a(i r1, EnterParam r2, com.yy.hiyo.channel.base.bean.x r3, ChannelDetailInfo r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                u r0 = this.d.a;
                u.HO(r0, this.a, this.b, ((com.yy.hiyo.channel.base.l) r0.getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.c.baseInfo.gid));
            }
        }

        i(u r1) {
            this.a = r1;
        }

        public static /* synthetic */ void F(i r0) {
            r0.G();
        }

        private /* synthetic */ void G() {
            this.a.getDialogLinkManager().a();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "room_enter_click"));
            EnterParam r0 = EnterParam.of("multivideo", -1, null).Z(66).V();
            ((com.yy.hiyo.channel.base.t) this.a.getServiceManager().U(com.yy.hiyo.channel.base.t.class)).zd(r0);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void A(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailByOnlineLimit,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).A(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void B(EnterParam r3, long r4, String r6) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).B(r3, r4, r6);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void C(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailByInviteClickMaxLimit,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).C(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void D(long r3, String r5) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).D(r3, r5);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void E(EnterParam r9, String r10, long r11, String r13) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).E(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void a(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onInOwnerBlackList,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).a(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void b(EnterParam r9, String r10, long r11, String r13) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).b(r9, r10, r11, r13);
            com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.view.b r12 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.view.b();
            r12.c(new v(this));
            this.a.getDialogLinkManager().x(r12);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void c(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onPrivateChannel,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).c(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void d(String r10, EnterParam r11, String r12, long r13, String r15) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).d(r10, r11, r12, r13, r15);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void e(EnterParam r7, ChannelDetailInfo r8, com.yy.hiyo.channel.base.bean.x r9) {
            if (r9 == null) goto L10;
            ChannelPluginData r3 = r9.b;
            if (r3 == null) goto L10;
            if (r9.a == null) goto L10;
            com.yy.base.logger.m.l("ChannelWindowTestController", "JoinCallBack success, cid:%s, pmode:%d,pluginId:%s!", new Object[]{r8.baseInfo.gid, Integer.valueOf(r3.getMode()), r9.b.getId()});
        L12:
            if (u.xO(this.a) == false) goto L14;
        L16:
            com.yy.base.taskexecutor.u.W(new a(this, r7, r9, r8));
            return;
        L14:
            if (u.QO(this.a) == null) goto L16;
            u.QO(this.a).T2(u.MO(this.a)).e(u.MO(this.a), r8, r9);
        L10:
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack success cid:%s, but data is invalid!", new Object[]{r8.baseInfo.gid});
            goto L12
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void f(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailChannelShowNumLimit,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).f(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void g(EnterParam r9, com.yy.hiyo.channel.base.bean.j r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r9.roomId;
            com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
            if (r2 == null) goto L5;
            String r3 = r2.a;
        L6:
            r0[1] = r3;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onChannelBanned,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).g(r9, r10, r11, r12, r14);
            goto L11
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void h(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onKickOffFrozenError,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).h(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void i(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailByInviteExpire,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).i(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void j(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onChannelNoMatch,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).j(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void k(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailByNeedPassword,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).k(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void l(EnterParam r9, String r10, long r11, String r13) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).l(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void m(EnterParam r9, String r10, long r11, String r13) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).m(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void n(EnterParam r12, long r13, String r15, long r16, String r18) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).n(r12, r13, r15, r16, r18);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void o(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailNumberNoArrow,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).o(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void p(EnterParam r5, int r6, String r7, Exception r8) {
            Object[] r0 = new Object[4];
            r0[0] = r5.roomId;
            com.yy.hiyo.channel.base.c r1 = r5.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            r0[2] = Integer.valueOf(r6);
            r0[3] = r7;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack on other error,cid:%s,gameid:%s,errorCode:%d,errorTips:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, r6, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).p(r5, r6, r7, r8);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void q(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailByChannelNotExist,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).q(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void r(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailByPasswordError,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).r(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void s(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onInBlackList,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).s(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void t(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailSensitive,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).t(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void u(EnterParam r9, String r10, long r11, String r13) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).u(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void v(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onFailByPasswordTryTooFrequently,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).v(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void w(EnterParam r9, String r10, long r11, String r13) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).w(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void x(EnterParam r10, String r11, long r12, String r14) {
            Object[] r0 = new Object[2];
            r0[0] = r10.roomId;
            com.yy.hiyo.channel.base.c r1 = r10.gameInfo;
            if (r1 == null) goto L5;
            String r2 = r1.a;
        L6:
            r0[1] = r2;
            com.yy.base.logger.m.d("ChannelWindowTestController", "JoinCallBack onChannelNoMatch,cid:%s,gameid:%s!", r0);
            if (u.xO(this.a) == false) goto L9;
        L11:
            u.IO(this.a, -1, "");
            return;
        L9:
            if (u.QO(this.a) == null) goto L11;
            u.QO(this.a).T2(u.MO(this.a)).x(r10, r11, r12, r14);
            goto L11
        L5:
            r2 = "";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void y(EnterParam r9, String r10, long r11, String r13) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).y(r9, r10, r11, r13);
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void z(EnterParam r9, String r10, long r11, String r13) {
            if (u.xO(this.a) == false) goto L5;
        L7:
            u.IO(this.a, -1, "");
            return;
        L5:
            if (u.QO(this.a) == null) goto L7;
            u.QO(this.a).T2(u.MO(this.a)).z(r9, r10, r11, r13);
            goto L7
        }
    }

    static {
    }

    public u(com.yy.framework.core.m r3, r.o r4) {
        super(r3);
        this.m = -1;
        this.p = true;
        this.b = r4;
    }

    static /* synthetic */ boolean AO(u r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ void BO(u r0, boolean r1) {
        r0.cP(r1);
    }

    static /* synthetic */ boolean CO(u r0) {
        return r0.s;
    }

    static /* synthetic */ boolean DO(u r0, boolean r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ void EO(u r0) {
        r0.dP();
    }

    static /* synthetic */ com.yy.framework.core.ui.f FO(u r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ Context GO(u r0) {
        return r0.mContext;
    }

    static /* synthetic */ void HO(u r0, EnterParam r1, com.yy.hiyo.channel.base.bean.x r2, com.yy.hiyo.channel.base.service.j r3) {
        r0.aP(r1, r2, r3);
    }

    static /* synthetic */ void IO(u r0, int r1, String r2) {
        r0.ZO(r1, r2);
    }

    static /* synthetic */ m0 JO(u r0) {
        return r0.i;
    }

    static /* synthetic */ m0 KO(u r0, m0 r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ long LO(u r0, long r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ EnterParam MO(u r0) {
        return r0.f;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j NO(u r0, com.yy.hiyo.channel.base.service.j r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ ChannelWindow OO(u r0) {
        return r0.c;
    }

    static /* synthetic */ void PO(u r0, com.yy.hiyo.channel.base.service.j r1, EnterParam r2) {
        r0.fP(r1, r2);
    }

    static /* synthetic */ r.o QO(u r0) {
        return r0.b;
    }

    private void RO() {
        XO();
        if (this.i == null) goto L6;
        com.yy.base.logger.m.l("ChannelWindowTestController", "cancelLoadingDialog!", new Object[0]);
        this.j.a();
        this.i.g(null);
        this.i = null;
        return;
    }

    private com.yy.hiyo.channel.base.service.j.c SO() {
        return new i(this);
    }

    private FrameLayout TO() {
        FrameLayout r0 = this.t;
        if (r0 == null) goto L5;
        return r0;
    L5:
        YYFrameLayout r1 = new YYFrameLayout(this.mContext);
        r1.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        YYFrameLayout r2 = new YYFrameLayout(this.mContext);
        this.u = r2;
        r1.addView(r2, new FrameLayout.LayoutParams(-1, -1));
        this.u.setVisibility(0);
        this.t = r1;
        YYView r3 = new YYView(this.mContext);
        this.v = r3;
        r1.addView(r3, new FrameLayout.LayoutParams(-1, -1));
        this.v.setBackgroundResource(R.drawable.icon_end_page_bg);
        this.v.setVisibility(8);
        return r1;
    }

    private Runnable UO() {
        Runnable r0 = this.r;
        if (r0 == null) goto L5;
        return r0;
    L5:
        f r1 = new f(this);
        this.r = r1;
        return r1;
    }

    private static int VO() {
        int r0 = d1.l("videoshowtime", -1);
        if (r0 >= 0) goto L6;
        return 0;
    L6:
        return r0;
    }

    private FrameLayout WO() {
        TO();
        if (((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0() == null) goto L6;
        com.yy.hiyo.channel.base.utils.c.c(((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0().e()).a("VideoPlayer Pre Create PlayView", new Object[0]);
    L6:
        if (((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0() == null) goto L8;
        com.yy.hiyo.channel.base.utils.c.c(((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0().e()).a("VideoPlayer After Create PlayView", new Object[0]);
    L8:
        this.k = new g(this);
        gP();
        return this.t;
    }

    private void XO() {
        if (this.l == null) goto L8;
        com.yy.framework.core.ui.dialog.frame.h r0 = this.j;
        if (r0 == null) goto L9;
        r0.a();
        this.l = null;
        return;
    L9:
        return;
    }

    public static boolean YO() {
        if (com.yy.base.g.f == false) goto L5;
        return true;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L11;
        return false;
    L11:
        return true;
    }

    private void ZO(int r4, String r5) {
        com.yy.base.logger.m.d("ChannelWindowTestController", "onJoinError!", new Object[0]);
        EnterParam r0 = this.f;
        if (r0 == null) goto L7;
        EnterParam.d r1 = r0.callBack;
        if (r1 == null) goto L7;
        r1.onError(r4, r5);
        this.f.callBack = null;
    L7:
        RO();
        r.o r6 = this.b;
        if (r6 != null) goto L10;
        return;
    L10:
        if (this.g == true) goto L14;
        r6.Uy(this, r4);
        return;
    }

    private void aP(EnterParam r6, com.yy.hiyo.channel.base.bean.x r7, com.yy.hiyo.channel.base.service.j r8) {
        RO();
        this.h = true;
        if (this.q != 0) goto L5;
        this.q = SystemClock.uptimeMillis();
    L5:
        this.p = r7.b.isVideoMode();
        com.yy.hiyo.channel.base.utils.c.c(r6.roomId).a("Window Join Success!", new Object[0]);
        b r0 = new b(this, r6, r8, r7);
        r.o r1 = this.b;
        if (r1 == null) goto L8;
        r1.Tj(this, r0, r8.e());
    L8:
        com.yy.base.taskexecutor.u.W(new c(this, r7, r6));
        com.yy.base.taskexecutor.u.X(new d(this, r6), 8000);
    }

    private void bP(@NonNull com.yy.hiyo.channel.base.service.j r2, EnterParam r3) {
        r2.J0(r3, SO());
    }

    private void cP(boolean r1) {
        this.p = r1;
        if (r1 == true) goto L6;
        this.n = false;
        this.o = false;
        return;
    }

    private void dP() {
        int r1 = 8;
        if (this.p == false) goto L13;
        if (this.o == false) goto L10;
        if (this.v.getVisibility() == 8) goto L17;
    L14:
        View r0 = this.v;
    L15:
        r0.setVisibility(r1);
        return;
    L17:
        return;
    L10:
        if (this.v.getVisibility() == 0) goto L18;
        r0 = this.v;
        r1 = 0;
        goto L15
    L18:
        return;
    L13:
        if (this.v.getVisibility() != 8) goto L14;
    }

    private void eP() {
        if (this.l != null) goto L6;
        this.l = new m0("", true, false, null, new h(this));
    L6:
        if (this.j != null) goto L8;
        this.j = new com.yy.framework.core.ui.dialog.frame.h(this.mContext);
    L8:
        this.j.x(this.l);
    }

    private void fP(com.yy.hiyo.channel.base.service.j r9, EnterParam r10) {
        this.d = r9;
        YYFrameLayout r0 = new YYFrameLayout(this.mContext);
        r0.setBackgroundColor(-256);
        r0.setLayoutParams(new ViewGroup.LayoutParams(100, 1000));
        ChannelWindow r1 = new ChannelWindow(getEnvironment().getContext(), r10, this, false);
        this.c = r1;
        r1.getBaseLayer().addView(WO());
        if (r10.entry != 24) goto L8;
        AbstractWindow r11 = this.mWindowMgr.h(this.c);
        if ((r11 instanceof ChannelWindow) == false) goto L8;
        this.mWindowMgr.u(r11, true);
    L8:
        if (d1.e("key_first_enter_channel_time") == true) goto L11;
        long r4 = s1.k();
        d1.x("key_first_enter_channel_time", r4);
        com.yy.base.logger.m.l("ChannelWindowTestController", "set firstEnterChannelTime=" + r4, new Object[0]);
    L11:
        if (r9.x().U5(null).baseInfo.isSameCity == true) goto L13;
    L15:
        r9.R2().Y2(new e(this));
        int r12 = VO();
        long r5 = SystemClock.uptimeMillis() - this.q;
        long r6 = 0;
        if (r5 <= 0) goto L20;
        long r13 = r12;
        if (r5 >= r13) goto L20;
        r6 = r13 - r5;
        com.yy.base.logger.m.l("ChannelWindowTestController", "delay show Window:%d", new Object[]{Integer.valueOf((int) r6)});
    L20:
        com.yy.base.taskexecutor.u.X(UO(), r6);
        return;
    L13:
        if (d1.e("key_first_enter_samecity_channel_time") == true) goto L15;
        long r7 = s1.k();
        d1.x("key_first_enter_samecity_channel_time", r7);
        com.yy.base.logger.m.l("ChannelWindowTestController", "set firstEnterSameCityChannelTime=" + r7, new Object[0]);
        goto L15
    }

    private void gP() {
        com.yy.base.logger.m.l("ChannelWindowTestController", "subscribeStreamInfo", new Object[0]);
        if (this.n == true) goto L6;
        this.n = true;
        return;
    }

    public static boolean hP() {
        if (YO() == false) goto L15;
        int r0 = d1.l("videoshowtype", -1);
        if (r0 != 1) goto L8;
        return true;
    L8:
        if (r0 != 2) goto L15;
        if (w == false) goto L13;
        w = false;
        return false;
    L13:
        w = true;
        return true;
    L15:
        return false;
    }

    static /* synthetic */ boolean xO(u r0) {
        return r0.g;
    }

    static /* synthetic */ boolean yO(u r0) {
        return r0.h;
    }

    static /* synthetic */ void zO(u r0) {
        r0.RO();
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void Jn(z.a r1) {
    }

    @Override // com.yy.hiyo.channel.module.main.x
    public /* synthetic */ String Vx() {
        return w.a(this);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public /* synthetic */ z Y3() {
        return y.d(this);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void cz(boolean r1, com.yy.appbase.callback.c r2, Map<String, Object> r3, boolean r4, String r5, int r6) {
        this.g = true;
        this.q = 0;
        RO();
        ChannelWindow r7 = this.c;
        if (r7 == null) goto L5;
        this.mWindowMgr.n(r7, false);
    L5:
        r.o r8 = this.b;
        if (r8 == null) goto L8;
        r8.Zc(this);
    L8:
        if (r2 == null) goto L10;
        r2.a(true);
    L10:
        this.h = false;
        this.c = null;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public String e() {
        com.yy.hiyo.channel.base.service.j r0 = this.d;
        if (r0 != null) goto L5;
        EnterParam r1 = this.f;
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1.roomId;
    L5:
        return r0.e();
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public com.yy.hiyo.channel.base.service.j getChannel() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public boolean isDestroyed() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void mA(EnterParam r4, boolean r5, boolean r6) {
        Object[] r7 = new Object[3];
        r7[0] = r4.roomId;
        com.yy.hiyo.channel.base.c r0 = r4.gameInfo;
        if (r0 == null) goto L5;
        String r1 = r0.a;
    L6:
        r7[1] = r1;
        if (r5 == false) goto L9;
        String r2 = "true";
    L10:
        r7[2] = r2;
        com.yy.base.logger.m.l("ChannelWindowTestController", "enterChannel, cid:%s,gameId:%s,showWindowAfterJoinSucces:%s!", r7);
        r4.mChannelTimingStat.i(r4.roomId);
        if (p1.E(r4.roomId) == false) goto L14;
        com.yy.base.logger.m.d("ChannelWindowTestController", "enterChannel error:param is errored,no cid and no gameid!", new Object[0]);
        return;
    L14:
        this.q = SystemClock.uptimeMillis();
        TO();
        this.f = r4;
        bP(((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r4.roomId), r4);
        a r8 = new a(this);
        if (r5 == true) goto L17;
        long r9 = 400;
    L18:
        com.yy.base.taskexecutor.u.X(r8, r9);
        return;
    L17:
        r9 = 200;
        goto L18
    L9:
        r2 = "false";
        goto L10
    L5:
        r1 = "";
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public /* synthetic */ String mj() {
        return y.c(this);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r2) {
        if (r2 == this.c) goto L5;
        return;
    L5:
        if (this.p == true) goto L7;
        return;
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (this.g == true) goto L15;
        eP();
        return;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public EnterParam qL() {
        com.yy.hiyo.channel.base.service.j r0 = this.d;
        if (r0 == null) goto L7;
        return r0.v();
    L7:
        return this.f;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void rE(boolean r8) {
        cz(r8, null, null, false, null, 0);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public /* synthetic */ EnterParam tB() {
        return y.b(this);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void tI(EnterParam r3) {
        Runnable r4 = this.r;
        if (r4 == null) goto L5;
        com.yy.base.taskexecutor.u.Y(r4);
    L5:
        ChannelWindow r5 = this.c;
        if (r5 == null) goto L9;
        this.mWindowMgr.r(r5, true);
        return;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public /* synthetic */ void x4(boolean r1) {
        y.a(this, r1);
    }
}
