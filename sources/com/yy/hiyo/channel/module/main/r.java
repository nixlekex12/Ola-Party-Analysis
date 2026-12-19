package com.yy.hiyo.channel.module.main;

import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.widget.volume.VolumeViewManager;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.sword.SwordHelper;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.utils.ChannelStatsHelper;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.component.familygroup.FamilyGroupPresenter;
import com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowManager;
import com.yy.hiyo.channel.module.main.enter.ChannelKeepAliveService;
import com.yy.hiyo.channel.service.entered.EnteredChannel;
import com.yy.hiyo.channel.w2;
import com.yy.hiyo.game.base.FilterRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.ihago.channel.srv.mgr.ECode;

/* JADX INFO: loaded from: classes7.dex */
public class r extends com.yy.hiyo.mvp.base.r implements z, com.yy.hiyo.channel.cbase.j, x {
    private static int w;
    private final String b;
    private final o c;
    private com.yy.hiyo.channel.base.service.j d;
    private EnterParam f;
    protected ChannelWindow g;
    private boolean h;
    private boolean i;
    private Runnable j;
    protected boolean k;
    private boolean l;
    private boolean m;
    private ArrayList<com.yy.appbase.callback.c> n;
    private com.yy.hiyo.channel.cbase.widget.b o;
    protected com.yy.hiyo.channel.module.main.game.o p;
    private com.yy.hiyo.channel.module.main.exit.f q;
    private PluginManager r;
    com.yy.hiyo.channel.module.main.enter.t s;
    private Runnable t;
    private boolean u;
    private z.a v;

    class a implements PluginManager.a {
        final /* synthetic */ r a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.r$a$a, reason: collision with other inner class name */
        class C1417a implements com.yy.hiyo.channel.cbase.widget.d.b {
            final /* synthetic */ a a;

            C1417a(a r1) {
                this.a = r1;
            }
        }

        a(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.PluginManager.a
        @NonNull
        public ChannelWindow a() {
            return this.a.g;
        }

        @Override // com.yy.hiyo.channel.module.main.PluginManager.a
        public com.yy.hiyo.channel.cbase.j b() {
            return this.a;
        }

        @Override // com.yy.hiyo.channel.module.main.PluginManager.a
        public void c() {
            if (r.AO(this.a) != null) goto L7;
            r.BO(this.a, ((com.yy.hiyo.channel.cbase.widget.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.widget.c.class)).Jt(r.CO(this.a)));
            r.AO(this.a).x0(this.a.rP(), this.a.g.getRightContainer(), this.a.g.getDrawerLayout());
            r.AO(this.a).u0(new C1417a(this));
            if (r.CO(this.a).x().Nd() == false) goto L8;
            this.a.g.getDrawerLayout().setDrawerLockMode(1, 8388613);
        L8:
            this.a.s.G();
            return;
        L7:
            r.AO(this.a).w0(this.a.rP());
            goto L8
        }

        @Override // com.yy.hiyo.channel.module.main.PluginManager.a
        public boolean isDestroyed() {
            return this.a.k;
        }
    }

    class b implements com.yy.hiyo.channel.module.main.exit.f.c {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.exit.f.c
        public void a(boolean r3) {
            r r0 = this.a;
            if (r0.g == null) goto L12;
            com.yy.framework.core.ui.f r1 = r.XO(r0);
            if (r3 == true) goto L7;
        L9:
            boolean r4 = false;
        L10:
            r1.p(r4, this.a.g);
            return;
        L7:
            if (r.HO(this.a) == false) goto L9;
            r4 = true;
            goto L10
        }

        @Override // com.yy.hiyo.channel.module.main.exit.f.c
        public void b(String r2) {
            this.a.pP(r2);
        }

        @Override // com.yy.hiyo.channel.module.main.exit.f.c
        public AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> c() {
            if (r.TO(this.a) != null) goto L7;
            return null;
        L7:
            return r.TO(this.a).r();
        }

        @Override // com.yy.hiyo.channel.module.main.exit.f.c
        public String e() {
            return this.a.e();
        }

        @Override // com.yy.hiyo.channel.module.main.exit.f.c
        public com.yy.hiyo.channel.base.service.j getChannel() {
            return r.CO(this.a);
        }

        @Override // com.yy.hiyo.channel.module.main.exit.f.c
        public EnterParam v() {
            return r.aP(this.a);
        }
    }

    class c implements com.yy.hiyo.channel.base.service.j.e {
        final /* synthetic */ ChannelPluginData a;
        final /* synthetic */ r b;

        c(r r1, ChannelPluginData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r1, String r2, Exception r3) {
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(String r2, ChannelLeaveResp r3) {
            r.hP(r.CO(this.b), r3, this.a);
        }
    }

    class d implements com.yy.hiyo.channel.base.service.j.e {
        final /* synthetic */ ChannelPluginData a;
        final /* synthetic */ r b;

        d(r r1, ChannelPluginData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r1, String r2, Exception r3) {
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(String r2, ChannelLeaveResp r3) {
            r.hP(r.CO(this.b), r3, this.a);
        }
    }

    class e implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.cbase.widget.b a;
        final /* synthetic */ PluginManager b;
        final /* synthetic */ r c;

        e(r r1, com.yy.hiyo.channel.cbase.widget.b r2, PluginManager r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.cbase.widget.b r0 = this.a;
            if (r0 == null) goto L5;
            r0.onDestroy();
        L5:
            PluginManager r1 = this.b;
            if (r1 == null) goto L8;
            r1.n();
        L8:
            this.c.s.A();
            r r2 = this.c;
            if (r2.g == null) goto L14;
            if (r.YO(r2).j(this.c.g) == true) goto L14;
            this.c.s.D();
        L14:
            if (r.aP(this.c) != null) goto L16;
            return;
        L16:
            if (r.aP(this.c).guideGameConfig != null) goto L18;
            return;
        L18:
            if (r.aP(this.c).savingStatesForTeamUp == true) goto L23;
            com.yy.base.logger.m.l(r.LO(this.c), "destroy, start guide game:%s", new Object[]{r.aP(this.c).guideGameConfig.a});
            ((i0) ServiceManagerProxy.getService(i0.class)).nO(p1.p("hago://channel/toGuideQuickJoin?gid=%s&%s=true", new Object[]{r.aP(this.c).guideGameConfig.a, "lightGuide"}));
            return;
        }
    }

    class f implements com.yy.hiyo.channel.module.main.game.o.e {
        final /* synthetic */ r a;

        f(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.game.o.e
        public boolean a(FilterRunnable r2) {
            return this.a.uP(r2);
        }

        @Override // com.yy.hiyo.channel.module.main.game.o.e
        public void exit() {
            this.a.rE(false);
        }

        @Override // com.yy.hiyo.channel.module.main.game.o.e
        public com.yy.hiyo.channel.base.service.j getChannel() {
            return r.CO(this.a);
        }
    }

    class g implements com.yy.hiyo.channel.module.main.enter.t.f {
        final /* synthetic */ r a;

        g(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.t.f
        public void a() {
            this.a.rE(true);
        }

        @Override // com.yy.hiyo.channel.module.main.enter.t.f
        public boolean b() {
            return r.PO(this.a);
        }

        @Override // com.yy.hiyo.channel.module.main.enter.t.f
        public com.yy.hiyo.channel.base.service.j getChannel() {
            return this.a.getChannel();
        }

        @Override // com.yy.hiyo.channel.module.main.enter.t.f
        public com.yy.hiyo.mvp.base.h getMvpContext() {
            return this.a.rP();
        }

        @Override // com.yy.hiyo.channel.module.main.enter.t.f
        public boolean isDestroy() {
            return this.a.k;
        }
    }

    class h implements com.yy.hiyo.channel.module.main.enter.r.b {
        final /* synthetic */ r a;

        h(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.r.b
        public com.yy.hiyo.channel.base.service.j.c T2(EnterParam r2) {
            return r.bP(this.a).T2(r2);
        }

        @Override // com.yy.hiyo.channel.module.main.enter.r.b
        public void a(EnterParam r2, com.yy.hiyo.channel.base.bean.x r3, com.yy.hiyo.channel.base.service.j r4) {
            r.cP(this.a, r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.module.main.enter.r.b
        public void b(int r2, String r3) {
            r.dP(this.a, r2, r3);
        }

        @Override // com.yy.hiyo.channel.module.main.enter.r.b
        public boolean isDestroy() {
            return this.a.k;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.r.b
        public EnterParam v() {
            return r.aP(this.a);
        }
    }

    class i implements Runnable {
        final /* synthetic */ r a;

        i(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r.eP(this.a) == true) goto L34;
            r r0 = this.a;
            if (r0.k == true) goto L35;
            r.fP(r0, true);
            r r1 = this.a;
            if (r1.g == null) goto L32;
            AbstractWindow r2 = r.gP(r1).f();
            if (r2 != null) goto L12;
        L16:
            com.yy.framework.core.ui.f r3 = r.IO(this.a);
            r r4 = this.a;
            ChannelWindow r5 = r4.g;
            if (r.HO(r4) == false) goto L25;
            EnterParam r6 = r.aP(this.a);
            if (r.aP(this.a).entry == 24) goto L21;
            boolean r7 = true;
        L23:
            if (((Boolean) r6.getExtra("show_window_animation", Boolean.valueOf(r7))).booleanValue() == false) goto L25;
            boolean r8 = true;
        L26:
            r3.r(r5, r8);
        L28:
            if (r.aP(this.a).entry != 24) goto L32;
            AbstractWindow r9 = r.JO(this.a).h(this.a.g);
            if ((r9 instanceof ChannelWindow) == false) goto L32;
            r.KO(this.a).u(r9, true);
            goto L32
        L21:
            r7 = false;
        L25:
            r8 = false;
            goto L26
        L12:
            if (p1.k(r2.getName(), "ChannelEndPage") == false) goto L14;
        L15:
            r.DO(this.a).n(r2, false);
            r.FO(this.a).r(this.a.g, false);
            r.GO(this.a).r(r2, false);
            goto L28
        L14:
            if (p1.k(r2.getName(), "ChangeRoomLoadingWindow") == false) goto L16;
        L32:
            r.ZO(this.a, null);
            com.yy.hiyo.channel.base.utils.c.c(this.a.e()).a("Window After Show!", new Object[0]);
            return;
        L35:
            return;
        }
    }

    class j implements DefaultWindow.a {
        private final DefaultWindow.a a;
        final /* synthetic */ AbstractWindow b;
        final /* synthetic */ r c;

        j(r r1, AbstractWindow r2) {
            this.c = r1;
            this.b = r2;
            this.a = this;
        }

        public static /* synthetic */ void a(j r0) {
            r0.g();
        }

        private /* synthetic */ void g() {
            DefaultWindow.removeGlobalMonitor(this.a);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            com.yy.framework.core.ui.q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            com.yy.framework.core.ui.q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            com.yy.framework.core.ui.q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(DefaultWindow r2) {
            if (r2 != this.c.g) goto L6;
            this.b.setBackgroundToNull();
            r2.post(new s(this));
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            com.yy.framework.core.ui.q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            com.yy.framework.core.ui.q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            com.yy.framework.core.ui.q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            com.yy.framework.core.ui.q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            com.yy.framework.core.ui.q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            com.yy.framework.core.ui.q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            com.yy.framework.core.ui.q.j(this, r1);
        }
    }

    class k implements Runnable {
        final /* synthetic */ EnterParam a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.x c;
        final /* synthetic */ r d;

        class a implements com.yy.hiyo.channel.base.service.j.e {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.j.e
            public void a(int r1, String r2, Exception r3) {
            }

            @Override // com.yy.hiyo.channel.base.service.j.e
            public void b(String r1, ChannelLeaveResp r2) {
            }
        }

        class b implements Runnable {
            final /* synthetic */ k a;

            b(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (r.QO(this.a.d) == true) goto L5;
            L8:
                r r0 = this.a.d;
                if (r0.k == false) goto L12;
                com.yy.base.logger.m.l(r.LO(r0), "showpage but destroyed, cid:%s!", new Object[]{this.a.b.e()});
                return;
            L12:
                r.UO(r0, new PluginManager(r.VO(r0), this.a.d.getEnvironment(), r.aP(this.a.d), new EnteredChannel(this.a.b)));
                if (r.TO(this.a.d) == null) goto L15;
                r.TO(this.a.d).x(this.a.b);
            L15:
                r.OO(this.a.d, null);
                return;
            L5:
                if (r.SO(this.a.d) == true) goto L8;
                com.yy.base.logger.m.l(r.LO(this.a.d), "showpage window not shown, wait to shown cid:%s!", new Object[]{this.a.b.e()});
            }
        }

        class c implements Runnable {
            final /* synthetic */ k a;

            c(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (r.NO(this.a.d) != null) goto L5;
                return;
            L5:
                r.NO(this.a.d).run();
            }
        }

        k(r r1, EnterParam r2, com.yy.hiyo.channel.base.service.j r3, com.yy.hiyo.channel.base.bean.x r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            r.aP(this.d).mChannelTimingStat.c();
            r r0 = this.d;
            boolean r1 = r0.k;
            String r2 = r.LO(r0);
            if (r1 == false) goto L13;
            Object[] r3 = new Object[2];
            EnterParam r4 = this.a;
            r3[0] = r4.roomId;
            com.yy.hiyo.channel.base.c r5 = r4.gameInfo;
            if (r5 == null) goto L7;
            String r6 = r5.a;
        L8:
            r3[1] = r6;
            com.yy.base.logger.m.d(r2, "onJoinSuccess but destroyed,cid:%s,gameid:%s!", r3);
            if (this.a != r.aP(this.d)) goto L11;
            com.yy.base.logger.m.l(r.LO(this.d), "play leave channel request by onJoinSuccess but destroyed!", new Object[0]);
            this.b.Z2(new a(this));
        L11:
            com.yy.hiyo.channel.base.utils.c.c(this.a.roomId).c("End by Window destroy!", new Object[0]);
            return;
        L7:
            r6 = "";
            goto L8
        L13:
            com.yy.base.logger.m.l(r2, "onJoinSuccess hide dialog", new Object[0]);
            r.EO(this.d, this.b);
            this.d.s.C();
            if (r.aP(this.d).callBack == null) goto L16;
            r.aP(this.d).callBack.onSuccess();
            r.aP(this.d).callBack = null;
        L16:
            com.yy.hiyo.channel.base.utils.c.c(this.a.roomId).a("Window Pre Show!", new Object[0]);
            com.yy.base.logger.m.l(r.LO(this.d), "onJoinSuccess cid:%s!", new Object[]{this.b.e()});
            r.RO(this.d, true);
            r r7 = this.d;
            if (r7.g != null) goto L20;
            r.MO(r7, this.b, r.aP(r7));
        L22:
            this.d.g.Fc();
            ChannelInfo r8 = this.b.x().U5(null).baseInfo;
            if (this.c.i == false) goto L29;
            com.yy.base.logger.m.l(r.LO(this.d), "channel upgrade version:%s!", new Object[]{Integer.valueOf(r8.version)});
            if (ServiceManagerProxy.d() == null) goto L29;
            com.yy.hiyo.channel.base.l r9 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class);
            if (r9 == null) goto L29;
            r9.s7(null, true);
            r9.qp(null);
        L29:
            r.OO(this.d, new b(this));
            if (this.d.s.w() == false) goto L32;
        L35:
            r.NO(this.d).run();
        L37:
            if (r.bP(this.d) == null) goto L39;
            r.bP(this.d).Hj(this.a, this.c, this.d);
        L39:
            com.yy.hiyo.channel.module.main.web.c.a.g(this.b);
            com.yy.hiyo.channel.base.utils.l.a.l(this.b);
            if (r8.version == 0) goto L42;
        L44:
            PrivilegeHelper.a.a();
            if (r8.isGroupParty() == true) goto L47;
        L51:
            r.WO(this.d, 0);
            ChannelStatsHelper.a.j(this.b);
            return;
        L47:
            if (this.b.t3() == null) goto L51;
            if (this.b.t3().N() == false) goto L51;
            this.b.x().U5(null).extInfo.isShareRoomToGroup = true;
            goto L51
        L42:
            if (this.b.R2().yf().mode != 1) goto L44;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.E5();
            goto L44
        L32:
            if (this.d.s.x() == false) goto L35;
            com.yy.base.taskexecutor.u.W(new c(this));
            goto L37
        L20:
            if (com.yy.base.g.t == false) goto L22;
            this.b.u3().g8();
            goto L22
        }
    }

    class l implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.base.bean.x a;
        final /* synthetic */ r b;

        l(r r1, com.yy.hiyo.channel.base.bean.x r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            r.aP(this.b).mChannelTimingStat.b();
            com.yy.hiyo.channel.base.bean.x r0 = this.a;
            if (r0 == null) goto L12;
            ChannelPluginData r1 = r0.b;
            if (r1 != null) goto L7;
            return;
        L7:
            if (r1.isVideoMode() == false) goto L9;
            return;
        L9:
            if (this.a.b.mode == 15) goto L15;
            w2 r2 = r.aP(this.b).mChannelTimingStat;
            ChannelPluginData r3 = this.a.b;
            r2.g(r3.mode, r3.getPluginId(), false, r.aP(this.b).entry);
            return;
        L15:
            return;
        }
    }

    class m implements Runnable {
        final /* synthetic */ r a;

        class a implements Runnable {
            final /* synthetic */ m a;

            a(m r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (r.NO(this.a.a) == null) goto L6;
                r.NO(this.a.a).run();
                return;
            }
        }

        m(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.taskexecutor.u.W(new a(this));
        }
    }

    class n implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ r b;

        n(r r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.base.utils.c.c(this.a).c("End By Window Shown 8秒后", new Object[0]);
        }
    }

    public interface o {
        void Hj(EnterParam r1, com.yy.hiyo.channel.base.bean.x r2, z r3);

        com.yy.hiyo.channel.base.service.j.c T2(EnterParam r1);

        void Tj(z r1, Runnable r2, String r3);

        void Uy(z r1, int r2);

        void Zc(z r1);

        void dn(z r1);

        void pu(EnterParam r1, com.yy.hiyo.channel.base.bean.x r2, z r3, boolean r4);
    }

    static {
    }

    public r(com.yy.framework.core.m r2, o r3) {
        super(r2);
        this.c = r3;
        w++;
        String r4 = "Channel_WindowController_" + w;
        this.b = r4;
        com.yy.base.logger.m.l(r4, "create!", new Object[0]);
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.widget.b AO(r r0) {
        return r0.o;
    }

    private /* synthetic */ void AP(long r3) {
        HP(r3 + 5);
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.widget.b BO(r r0, com.yy.hiyo.channel.cbase.widget.b r1) {
        r0.o = r1;
        return r1;
    }

    private void BP(int r4, String r5) {
        com.yy.base.logger.m.d(this.b, "onJoinError!", new Object[0]);
        if (ECode.LOCKED.getValue() != r4) goto L5;
    L11:
        this.s.B();
        o r6 = this.c;
        if (r6 != null) goto L14;
        return;
    L14:
        if (this.k == true) goto L18;
        r6.Uy(this, r4);
        return;
    L18:
        return;
    L5:
        if (ECode.PASSWORD_ERROR.getValue() == r4) goto L11;
        EnterParam r0 = this.f;
        if (r0 == null) goto L11;
        EnterParam.d r1 = r0.callBack;
        if (r1 == null) goto L11;
        r1.onError(r4, r5);
        this.f.callBack = null;
        goto L11
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j CO(r r0) {
        return r0.d;
    }

    private void CP(EnterParam r4, com.yy.hiyo.channel.base.bean.x r5, com.yy.hiyo.channel.base.service.j r6) {
        com.yy.hiyo.channel.base.utils.c.c(r4.roomId).a("Window Join Success!", new Object[0]);
        com.yy.hiyo.channel.module.main.enter.h.h(this, r5, mj(), r4, r6);
        k r0 = new k(this, r4, r6, r5);
        o r7 = this.c;
        if (r7 == null) goto L5;
        r7.Tj(this, r0, r6.e());
    L5:
        com.yy.base.taskexecutor.u.W(new l(this, r5));
        com.yy.hiyo.channel.ad.b.c(r6.e());
        EP(this.f);
    }

    static /* synthetic */ com.yy.framework.core.ui.f DO(r r0) {
        return r0.mWindowMgr;
    }

    private void DP(EnterParam r1) {
        EntranceShowManager.INSTANCE.registerNotify();
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j EO(r r0, com.yy.hiyo.channel.base.service.j r1) {
        r0.d = r1;
        return r1;
    }

    private void EP(EnterParam r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (((Boolean) r5.getExtra("needPushReport", Boolean.FALSE)).booleanValue() == false) goto L8;
        String r0 = (String) r5.getExtra("pushId", "");
        String r6 = (String) r5.getExtra("pushState", "");
        com.yy.hiyo.channel.base.hiido.a.a.t("push_enter_room", r0, r6, e());
        return;
    }

    static /* synthetic */ com.yy.framework.core.ui.f FO(r r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ com.yy.framework.core.ui.f GO(r r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ boolean HO(r r0) {
        return r0.mP();
    }

    private void HP(final long r5) {
        if (this.d != null) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L13;
        DownloadPauseManager r0 = DownloadPauseManager.a;
        r0.k(RemoteMessageConst.Notification.CHANNEL_ID, this.d.e());
        r0.k("pluginType", Integer.valueOf(this.d.R2().yf().mode));
        r0.k("gameId", this.d.R2().yf().getPluginId());
        r0.l("enter_channel_duration", Long.valueOf(r5), true);
        if (isDestroyed() == false) goto L9;
        return;
    L9:
        if (r5 > 20) goto L15;
        com.yy.base.taskexecutor.u.X(new q(this, r5), 5000);
        return;
    L15:
        return;
    }

    static /* synthetic */ com.yy.framework.core.ui.f IO(r r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ com.yy.framework.core.ui.f JO(r r0) {
        return r0.mWindowMgr;
    }

    private void JP(com.yy.hiyo.channel.base.service.j r6, EnterParam r7) {
        this.d = r6;
        this.g = this.s.r(this, this.f);
        if (com.yy.hiyo.channel.base.j.a(r7) == true) goto L7;
        com.yy.hiyo.channel.component.channelswipe.l r0 = com.yy.hiyo.channel.component.channelswipe.l.a;
        Object r1 = r0.j(r7.roomId, this.g);
        if ((r1 instanceof com.yy.hiyo.channel.cbase.c) == false) goto L7;
        r0.l(r7.roomId, (String) r7.getExtra("live_cover_url", ""));
        ChannelWindow r2 = this.g;
        r2.setMainPage((com.yy.hiyo.channel.cbase.c) r1);
    L7:
        long r3 = this.s.t();
        if (r3 <= 0) goto L13;
        AbstractWindow r4 = this.mWindowMgr.e();
        if (r4.getBackground() != null) goto L12;
        r4.setBackgroundColor(-1);
        DefaultWindow.addGlobalMonitor(new j(this, r4));
    L12:
        this.mWindowMgr.i(this.g, r4);
        this.g.setVisibility(0);
        com.yy.base.taskexecutor.u.X(sP(), r3);
    L14:
        com.yy.hiyo.channel.module.main.enter.h.f(r6, r7);
        nP().n();
        return;
    L13:
        sP().run();
        goto L14
    }

    static /* synthetic */ com.yy.framework.core.ui.f KO(r r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ String LO(r r0) {
        return r0.b;
    }

    static /* synthetic */ void MO(r r0, com.yy.hiyo.channel.base.service.j r1, EnterParam r2) {
        r0.JP(r1, r2);
    }

    static /* synthetic */ Runnable NO(r r0) {
        return r0.j;
    }

    static /* synthetic */ Runnable OO(r r0, Runnable r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ boolean PO(r r0) {
        return r0.m;
    }

    static /* synthetic */ boolean QO(r r0) {
        return r0.h;
    }

    static /* synthetic */ boolean RO(r r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean SO(r r0) {
        return r0.i;
    }

    static /* synthetic */ PluginManager TO(r r0) {
        return r0.r;
    }

    static /* synthetic */ PluginManager UO(r r0, PluginManager r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ PluginManager.a VO(r r0) {
        return r0.jP();
    }

    static /* synthetic */ void WO(r r0, long r1) {
        r0.HP(r1);
    }

    static /* synthetic */ com.yy.framework.core.ui.f XO(r r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ com.yy.framework.core.ui.f YO(r r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ Runnable ZO(r r0, Runnable r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ EnterParam aP(r r0) {
        return r0.f;
    }

    static /* synthetic */ o bP(r r0) {
        return r0.c;
    }

    static /* synthetic */ void cP(r r0, EnterParam r1, com.yy.hiyo.channel.base.bean.x r2, com.yy.hiyo.channel.base.service.j r3) {
        r0.CP(r1, r2, r3);
    }

    static /* synthetic */ void dP(r r0, int r1, String r2) {
        r0.BP(r1, r2);
    }

    static /* synthetic */ boolean eP(r r0) {
        return r0.u;
    }

    static /* synthetic */ boolean fP(r r0, boolean r1) {
        r0.u = r1;
        return r1;
    }

    static /* synthetic */ com.yy.framework.core.ui.f gP(r r0) {
        return r0.mWindowMgr;
    }

    static void hP(com.yy.hiyo.channel.base.service.j r0, ChannelLeaveResp r1, ChannelPluginData r2) {
        com.yy.hiyo.channel.module.main.exit.b.b(r0, r1, r2);
    }

    private PluginManager.a jP() {
        return new a(this);
    }

    private boolean mP() {
        EnterParam r0 = this.f;
        if (r0 == null) goto L8;
        if (r0.savingStatesForTeamUp == false) goto L8;
        return false;
    L8:
        if (com.yy.base.g.a() != 1) goto L10;
    L13:
        return false;
    L10:
        if (com.yy.base.g.a() == 2) goto L13;
        return true;
    }

    private com.yy.hiyo.channel.module.main.game.o nP() {
        if (this.p != null) goto L6;
        this.p = new com.yy.hiyo.channel.module.main.game.o(this.b, new f(this));
    L6:
        return this.p;
    }

    private com.yy.hiyo.channel.base.service.j.c qP() {
        return new com.yy.hiyo.channel.module.main.enter.r(getEnvironment().getContext(), this.b, new h(this)).f();
    }

    private Runnable sP() {
        Runnable r0 = this.t;
        if (r0 == null) goto L5;
        return r0;
    L5:
        i r1 = new i(this);
        this.t = r1;
        return r1;
    }

    private void tP(boolean r5) {
        String r0 = this.b;
        Object[] r1 = new Object[1];
        if (r5 == false) goto L5;
        String r2 = "true";
    L6:
        r1[0] = r2;
        com.yy.base.logger.m.l(r0, "handleForeGround:%s!", r1);
        if (this.g == null) goto L11;
        AbstractWindow r3 = this.mWindowMgr.f();
        ChannelWindow r4 = this.g;
        if (r3 != r4) goto L11;
        r4.Mc(r5);
    L11:
        if (r5 == true) goto L13;
    L17:
        com.yy.hiyo.channel.base.service.j r6 = this.d;
        if (r6 == null) goto L21;
        r6.u3().C4();
    L21:
        if (this.k == false) goto L23;
        return;
    L23:
        if (this.d == null) goto L29;
        if (r5 == false) goto L26;
        DownloadPauseManager.a.g(PauseStrategy.CHANNEL_BACKGROUND);
        return;
    L26:
        DownloadPauseManager.a.b(PauseStrategy.CHANNEL_BACKGROUND);
        return;
    L29:
        return;
    L13:
        if (this.mWindowMgr.f() != this.g) goto L17;
        com.yy.hiyo.channel.base.service.j r7 = this.d;
        if (r7 == null) goto L21;
        r7.u3().g8();
        goto L21
    L5:
        r2 = "false";
        goto L6
    }

    private void wP() {
        this.s = new com.yy.hiyo.channel.module.main.enter.t(getEnvironment().getContext(), this.b, new g(this));
    }

    public static /* synthetic */ void xO(r r0, PluginManager r1, int r2, boolean r3, boolean r4, boolean r5, ChannelPluginData r6, com.yy.hiyo.channel.cbase.widget.b r7) {
        r0.yP(r1, r2, r3, r4, r5, r6, r7);
    }

    private boolean xP() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L5;
    L7:
        EnterParam r1 = null;
    L9:
        if (r1 != null) goto L11;
        return false;
    L11:
        Bundle r2 = new Bundle();
        r2.putString(RemoteMessageConst.Notification.CHANNEL_ID, r1.roomId);
        r2.putLong("enterStartTime", r1.enterStartTime);
        Message r3 = new Message();
        r3.what = com.yy.appbase.growth.l.K;
        r3.setData(r2);
        r3.obj = new p(this);
        Object r4 = com.yy.framework.core.v.r().n(r3);
        if ((r4 instanceof Boolean) == true) goto L14;
        return false;
    L14:
        return ((Boolean) r4).booleanValue();
    L5:
        if (r0.T0() == null) goto L7;
        r1 = r0.T0().v();
        goto L9
    }

    public static /* synthetic */ void yO(r r0) {
        r0.zP();
    }

    private /* synthetic */ void yP(PluginManager r7, int r8, boolean r9, boolean r10, boolean r11, ChannelPluginData r12, com.yy.hiyo.channel.cbase.widget.b r13) {
        this.m = false;
        if (r7 == null) goto L5;
        r7.z();
    L5:
        boolean r2 = true;
        if (r8 == 24) goto L23;
        ChannelWindow r3 = this.g;
        if (r3 == null) goto L23;
        if (r3.isAttachToWindow() == true) goto L106;
        com.yy.base.logger.m.d(this.b, "destroy, popWindow with no attach!!!!!", new Object[0]);
    L106:
        com.yy.framework.core.ui.f r4 = this.mWindowMgr;     // Catch: Exception -> L20
        if (r9 == true) goto L15;
    L17:
        boolean r14 = false;
    L18:
        r4.p(r14, this.g);     // Catch: Exception -> L20
        goto L23
    L15:
        if (mP() == false) goto L17;
        r14 = true;
    L20:
        e = move-exception;
        com.yy.base.logger.m.e(this.b, e);
    L23:
        if (this.d == null) goto L29;
        if (r10 == true) goto L29;
        com.yy.base.logger.m.l(this.b, "destroy, play leave channel request!", new Object[0]);
        if (r11 == false) goto L28;
        this.d.z3(new c(this, r12));
    L28:
        this.d.Z2(new d(this, r12));
    L30:
        com.yy.base.logger.m.l(this.b, "destroy, enter params :%s", new Object[]{this.f});
        if (this.p != null) goto L33;
    L60:
        com.yy.hiyo.channel.base.service.j r15 = this.d;
        if (r15 == null) goto L63;
        com.yy.hiyo.channel.module.main.web.c.a.f(r15);
        com.yy.hiyo.channel.base.utils.l.a.m(this.d);
    L63:
        EnterParam r16 = this.f;
        if (r16 != null) goto L66;
    L67:
        ChannelKeepAliveService.k(e());
    L68:
        o r17 = this.c;
        if (r17 == null) goto L71;
        r17.Zc(this);
    L71:
        ArrayList<com.yy.appbase.callback.c> r18 = this.n;
        if (r18 != null) goto L74;
    L80:
        ChannelWindow r19 = this.g;
        if (r19 != null) goto L104;
    L85:
        this.l = true;
        destroy();
        e r20 = new e(this, r13, r7);
        if (r8 == 24) goto L101;
        ChannelWindow r21 = this.g;
        if (r21 != null) goto L90;
    L92:
        r20.run();
    L93:
        String r22 = this.b;
        StringBuilder r23 = new StringBuilder();
        r23.append("destroy, LeakCanary watch destroy window ! ");
        if (this.g != null) goto L97;
        r2 = false;
    L97:
        r23.append(r2);
        com.yy.base.logger.m.l(r22, r23.toString(), new Object[0]);
        ChannelWindow r24 = this.g;
        if (r24 == null) goto L100;
        SwordHelper.leakWatch(r24);
    L100:
        this.g = null;
    L102:
        com.yy.base.logger.m.l(this.b, "destroyed!", new Object[0]);
        return;
    L90:
        if (d1.l("channelWindowrecycle", 1) != 1) goto L92;
        com.yy.appbase.util.u.a.x("ChannelWindow", r20, r21, true);
        goto L93
    L101:
        r20.run();
        goto L102
    L104:
        r19.clearFocus();     // Catch: Exception -> L84
        goto L85
    L74:
        if (r18.size() <= 0) goto L80;
        Iterator<com.yy.appbase.callback.c> r25 = this.n.iterator();
    L77:
        if (r25.hasNext() == false) goto L79;
        r25.next().a(true);
        goto L77
    L79:
        this.n.clear();
        this.n = null;
        goto L80
    L66:
        if (r16.savingStatesForTeamUp == true) goto L68;
    L33:
        if (((com.yy.hiyo.game.service.f) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.f.class)).qw() == null) goto L42;
        EnterParam r26 = this.f;
        if (r26 == null) goto L42;
        if (r26.entry != 23) goto L42;
        com.yy.hiyo.channel.base.bean.create.a r27 = r26.mFromCreateParams;
        if (r27 == null) goto L42;
        if (p1.m(r27.v, "hago.indiegame") == true) goto L60;
    L42:
        EnterParam r28 = this.f;
        if (r28 == null) goto L49;
        if (EnterParam.isGameOpenEntry(r28.entry) == false) goto L49;
        if (this.f.forceExitGame == false) goto L60;
    L49:
        if (com.yy.base.env.l.o() != null) goto L51;
    L59:
        this.p.o();
        goto L60
    L51:
        if (p1.k(com.yy.base.env.l.o().u(), this.d.e()) == false) goto L59;
        if (com.yy.base.env.l.p() == null) goto L59;
        com.yy.hiyo.channel.base.service.j r29 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(com.yy.base.env.l.p().u());
        if (r29 == null) goto L59;
        if (r29.W2().B6().getGamePlaying() == false) goto L59;
    L29:
        com.yy.base.logger.m.l(this.b, "destroy, not play leave channel request!", new Object[0]);
        goto L30
    }

    public static /* synthetic */ void zO(r r0, long r1) {
        r0.AP(r1);
    }

    private /* synthetic */ void zP() {
        lP();
    }

    protected void FP(EnterParam r3) {
        ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).J0(r3, qP());
    }

    protected void GP(@NonNull com.yy.hiyo.channel.base.service.j r2, EnterParam r3) {
        r2.J0(r3, qP());
    }

    protected boolean IP(FilterRunnable r1) {
        return com.yy.hiyo.channel.module.main.game.o.q(r1);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void Jn(z.a r1) {
        this.v = r1;
    }

    public /* synthetic */ String Vx() {
        return w.a(this);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public /* synthetic */ z Y3() {
        return y.d(this);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void cz(boolean r9, com.yy.appbase.callback.c r10, Map<String, Object> r11, boolean r12, String r13, int r14) {
        kP(r9, r10, r11, r12, r13, r14, false);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public String e() {
        com.yy.hiyo.channel.base.service.j r0 = this.d;
        if (r0 == null) goto L7;
        return r0.e();
    L7:
        return this.f.roomId;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public com.yy.hiyo.channel.base.service.j getChannel() {
        return this.d;
    }

    @Override // com.yy.framework.core.b
    public final void handleMessage(Message r5) {
        if (this.r == null) goto L8;
        if (r5 == null) goto L8;
        com.yy.base.logger.m.l(this.b, "handleMessage msgId:%d!", new Object[]{Integer.valueOf(r5.what)});
        this.r.s(r5);
        return;
    L8:
        com.yy.base.logger.m.d(this.b, "handleMessage msgId:%d, but no plugin handle!", new Object[]{Integer.valueOf(r5.what)});
    }

    @Override // com.yy.framework.core.b
    public final Object handleMessageSync(Message r5) {
        if (this.r == null) goto L14;
        if (r5 == null) goto L14;
        com.yy.base.logger.m.l(this.b, "handleMessageSync msgId:%d!", new Object[]{Integer.valueOf(r5.what)});
        if (r5.what != com.yy.hiyo.channel.b.w) goto L13;
        if ((this.mWindowMgr.f() instanceof ChannelWindow) == true) goto L13;
        return Boolean.FALSE;
    L13:
        return this.r.t(r5);
    L14:
        com.yy.base.logger.m.d(this.b, "handleMessageSync msgId:%d, but no plugin handle!", new Object[]{Integer.valueOf(r5.what)});
        return null;
    }

    @Override // com.yy.hiyo.channel.cbase.j
    public com.yy.hiyo.channel.cbase.widget.d iF() {
        return this.o.v0();
    }

    public void iP(int r2) {
        com.yy.hiyo.channel.module.main.enter.t r0 = this.s;
        if (r0 == null) goto L6;
        r0.q(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public boolean isDestroyed() {
        return this.k;
    }

    public void jk() {
        com.yy.base.logger.m.l(this.b, "minimize", new Object[0]);
        if (this.g != null) goto L5;
        return;
    L5:
        if (this.d != null) goto L8;
        return;
    L8:
        if (xP() == true) goto L12;
        lP();
        return;
    }

    public void kP(final boolean r14, com.yy.appbase.callback.c r15, Map<String, Object> r16, final boolean r17, String r18, final int r19, final boolean r20) {
        this.v = null;
        PluginManager r1 = this.r;
        if (r1 != null) goto L5;
    L7:
        final ChannelPluginData r7 = null;
    L9:
        if (this.l == true) goto L15;
        if (r15 == null) goto L15;
        if (this.n != null) goto L14;
        this.n = new ArrayList();
    L14:
        this.n.add(r15);
    L17:
        com.yy.base.logger.m.l(this.b, "destroy! destroyed：%b", new Object[]{Boolean.valueOf(this.k)});
        if (this.k == false) goto L20;
        return;
    L20:
        o r0 = this.c;
        if (r0 == null) goto L23;
        r0.dn(this);
    L23:
        com.yy.hiyo.channel.base.service.j r2 = this.d;
        if (r2 == null) goto L26;
        r2.B3();
    L26:
        this.k = true;
        EnterParam r3 = this.f;
        if (r3 != null) goto L29;
    L30:
        com.yy.mediaservice.x r4 = (com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class);
        if (r4 == null) goto L35;
        com.yy.mediaservice.room.a r5 = r4.SE(this.f.roomId, false);
        if (r5 == null) goto L35;
        r5.exit();
    L35:
        final PluginManager r6 = this.r;
        final com.yy.hiyo.channel.cbase.widget.b r8 = this.o;
        final Runnable r12 = new com.yy.hiyo.channel.module.main.n(this, r6, r19, r14, r17, r20, r7, r8);
        PluginManager r9 = this.r;
        if (r9 != null) goto L38;
    L40:
        r12.run();
    L41:
        this.o = null;
        this.r = null;
        unregisterFromMsgDispatcher();
        EnterParam r10 = this.f;
        if (r10 != null) goto L44;
    L45:
        DownloadPauseManager r11 = DownloadPauseManager.a;
        r11.i(PauseStrategy.CHANNEL_BACKGROUND);
        r11.k(RemoteMessageConst.Notification.CHANNEL_ID, null);
        r11.k("pluginType", null);
        r11.k("gameId", null);
        r11.l("enter_channel_duration", null, true);
        return;
    L44:
        if (r10.savingStatesForTeamUp == false) goto L45;
        return;
    L38:
        if (r9.r() == null) goto L40;
        this.r.r().C(new com.yy.hiyo.channel.module.main.o(r12));
        goto L41
    L29:
        if (r3.savingStatesForTeamUp == true) goto L35;
    L15:
        if (r15 == null) goto L17;
        r15.a(true);
        goto L17
    L5:
        if (r1.r() == null) goto L7;
        r7 = this.r.r().Nd();
        goto L9
    }

    public void lP() {
        if (this.q != null) goto L5;
        this.q = new com.yy.hiyo.channel.module.main.exit.f(this.b, new b(this));
    L5:
        this.q.p();
        EnterParam r0 = this.f;
        if (r0 == null) goto L17;
        HashMap<String, Object> r1 = r0.extra;
        if (r1 == null) goto L17;
        if (r1.containsKey("goback") == false) goto L17;
        if ("follow".equals(this.f.extra.get("goback")) == false) goto L15;
        ((com.yy.hiyo.newhome.v5.d) getServiceManager().U(com.yy.hiyo.newhome.v5.d.class)).mJ(null);
        goto L17
    L15:
        if ("teamup".equals(this.f.extra.get("goback")) == false) goto L17;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.r.a);
    L17:
        com.yy.hiyo.channel.base.service.j r2 = this.d;
        if (r2 == null) goto L21;
        r2.s3().m3();
        return;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void mA(EnterParam r2, boolean r3, boolean r4) {
        oP(r2, r3, r4, false);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public /* synthetic */ String mj() {
        return y.c(this);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public final void notify(com.yy.framework.core.y r3) {
        int r0 = r3.a;
        if (r0 != com.yy.framework.core.e.e) goto L8;
        Object r4 = r3.b;
        if (r4 == null) goto L16;
        tP(((Boolean) r4).booleanValue());
        return;
    L16:
        return;
    L8:
        if (r0 != com.yy.appbase.notify.a.U) goto L13;
        Object r5 = r3.b;
        if (r5 == null) goto L18;
        iP(((Integer) r5).intValue());
        return;
    L18:
        return;
    L13:
        if (r0 != com.yy.framework.core.a0.a0) goto L20;
        ((FamilyGroupPresenter) rP().getPresenter(FamilyGroupPresenter.class)).Tf();
        return;
    }

    public void oP(EnterParam r9, boolean r10, boolean r11, boolean r12) {
        String r0 = this.b;
        Object[] r1 = new Object[3];
        r1[0] = r9.roomId;
        com.yy.hiyo.channel.base.c r2 = r9.gameInfo;
        if (r2 == null) goto L5;
        String r3 = r2.a;
    L6:
        r1[1] = r3;
        if (r10 == false) goto L9;
        String r6 = "true";
    L10:
        r1[2] = r6;
        com.yy.base.logger.m.l(r0, "enterChannel, cid:%s,gameId:%s,showWindowAfterJoinSucces:%s!", r1);
        wP();
        this.s.n(r9);
        r9.mChannelTimingStat.i(r9.roomId);
        this.f = r9;
        String r4 = r9.roomId;
        if (r9.savingStatesForTeamUp == true) goto L13;
    L15:
        ChannelDetailInfo r5 = null;
        if (p1.E(r4) == false) goto L18;
        com.yy.hiyo.channel.base.service.j r7 = null;
        r10 = true;
    L19:
        this.d = r7;
        com.yy.base.logger.m.l("ChannelWindow__" + r4, "showWindowAfterJoinSuccess " + r10, new Object[0]);
        if (r10 == true) goto L22;
        JP(r7, this.f);
    L23:
        DP(r9);
        if (r7 == null) goto L26;
        r5 = r7.x().a1();
    L26:
        if (r11 == true) goto L32;
        if (r7 == null) goto L32;
        if (r5 == null) goto L32;
        qP().e(this.f, r5, r7.i3());
    L38:
        this.s.m(this, this.f);
        return;
    L32:
        if (p1.G(r4) == false) goto L37;
        EnterParam r13 = this.f;
        if (r12 == false) goto L36;
        r7.o3(r13, qP());
        goto L38
    L36:
        GP(r7, r13);
        goto L38
    L37:
        FP(this.f);
        goto L38
    L22:
        com.yy.base.logger.m.l("xxxxxxx", "", new Object[0]);
        goto L23
    L18:
        r7 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r4);
        goto L19
    L13:
        if (p1.E(r4) == false) goto L15;
        r4 = (String) r9.getExtra("key_cache_channel_id", "");
        goto L15
    L9:
        r6 = "false";
        goto L10
    L5:
        r3 = "";
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r3) {
        com.yy.base.logger.m.l(this.b, "onWindowAttach!", new Object[0]);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.U, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.a0, this);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l(this.b, "onWindowBackKeyEvent!", new Object[0]);
        com.yy.hiyo.channel.ad.b.d(e());
        if (this.k == false) goto L7;
        return super.onWindowBackKeyEvent();
    L7:
        if (this.d == null) goto L9;
        RoomTrack r0 = RoomTrack.INSTANCE;
        r0.leftUpClick(e(), r0.getPluginId(this.d));
    L9:
        PluginManager r1 = this.r;
        if (r1 != null) goto L14;
        return super.onWindowBackKeyEvent();
    L14:
        return r1.v();
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r4) {
        com.yy.base.logger.m.l(this.b, "onWindowDetach!", new Object[0]);
        super.onWindowDetach(r4);
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.U, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.a0.a0, this);
        if (this.k == false) goto L5;
        this.s.D();
    L5:
        com.yy.hiyo.channel.base.service.j r5 = this.d;
        if (r5 != null) goto L8;
        return;
    L8:
        if (r5.v() == null) goto L15;
        this.d.u3().C4();
        EnterParam r6 = (EnterParam) this.d.v().getExtra("bring_to_front_params", null);
        if (r6 != null) goto L12;
        r6 = this.d.v();
    L12:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.P, r6));
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r3) {
        com.yy.hiyo.channel.base.service.j r4 = this.d;
        if (r4 == null) goto L5;
        r4.u3().C4();
        com.yy.base.logger.m.l(this.b, "onWindowHidden set exitMsgPage!", new Object[0]);
        return;
    L5:
        com.yy.base.logger.m.l(this.b, "onWindowHidden!", new Object[0]);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r8, KeyEvent r9) {
        if (r8 != 24) goto L15;
        if (r9.getAction() != 0) goto L15;
        com.yy.base.logger.m.l(this.b, "KEYCODE_VOLUME_UP", new Object[0]);
        if (getServiceManager() == null) goto L36;
        if (getServiceManager().U(com.yy.hiyo.game.service.f.class) == null) goto L36;
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L36;
        VolumeViewManager.INSTANCE.showVolumeView(getCurrentWindow().getExtLayer(), true, 2);
        return true;
    L36:
        return super.onWindowKeyEvent(r8, r9);
    L15:
        if (r8 != 25) goto L27;
        if (r9.getAction() != 0) goto L27;
        com.yy.base.logger.m.l(this.b, "VOLUME_KEY_DOWN", new Object[0]);
        if (getServiceManager() == null) goto L36;
        if (getServiceManager().U(com.yy.hiyo.game.service.f.class) == null) goto L36;
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L36;
        VolumeViewManager.INSTANCE.showVolumeView(getCurrentWindow().getExtLayer(), false, 2);
        return true;
    L27:
        if (r8 != 4) goto L36;
        if (r9.getAction() != 1) goto L36;
        ChannelWindow r0 = this.g;
        if (r0 == null) goto L36;
        if (r0.Bc() == false) goto L36;
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r5) {
        if (this.i == true) goto L8;
        this.i = true;
        if (this.h == false) goto L7;
        com.yy.base.taskexecutor.u.W(new m(this));
    L7:
        String r6 = e();
        com.yy.hiyo.channel.base.utils.c.c(e()).a("Window Shown", new Object[0]);
        com.yy.base.taskexecutor.u.X(new n(this, r6), 5000);
    L8:
        com.yy.hiyo.channel.module.main.game.o r7 = this.p;
        if (r7 == null) goto L12;
        r7.m();
    L12:
        if (com.yy.base.g.t == false) goto L16;
        com.yy.hiyo.channel.base.service.j r8 = this.d;
        if (r8 == null) goto L16;
        r8.u3().g8();
        com.yy.base.logger.m.l(this.b, "onWindowShown set inMsgPage!", new Object[0]);
    L17:
        com.yy.hiyo.channel.module.main.enter.t r9 = this.s;
        if (r9 == null) goto L20;
        r9.E();
    L20:
        com.yy.hiyo.channel.cbase.widget.b r10 = this.o;
        if (r10 == null) goto L24;
        r10.t0();
        return;
    L24:
        return;
    L16:
        com.yy.base.logger.m.l(this.b, "onWindowShown!", new Object[0]);
        goto L17
    }

    public void pP(String r5) {
        Bundle r0 = new Bundle();
        r0.putInt("channel_exit_type", 1);
        Message r1 = new Message();
        r1.what = com.yy.appbase.a.d.g;
        r1.arg1 = 1;
        r1.arg2 = -1;
        r1.obj = r5;
        r1.setData(r0);
        sendMessage(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.j
    public void q(boolean r2) {
        com.yy.hiyo.channel.module.main.enter.t r0 = this.s;
        if (r0 == null) goto L6;
        r0.F(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public EnterParam qL() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void rE(boolean r11) {
        com.yy.hiyo.channel.base.utils.c.c(e()).c("End By Destroy!", new Object[0]);
        cz(r11, null, null, false, null, 0);
    }

    protected com.yy.hiyo.mvp.base.h rP() {
        PluginManager r0 = this.r;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.r() != null) goto L7;
        return null;
    L7:
        return this.r.r().r();
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public /* synthetic */ EnterParam tB() {
        return y.b(this);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public void tI(EnterParam r7) {
        boolean r2 = false;
        com.yy.base.logger.m.l(this.b, "bringWindowToFront param: %s, window: %s, currentWindow: %s", new Object[]{r7, this.g, getCurrentWindow()});
        EnterParam r0 = this.f;
        if (r0 != null) goto L5;
        this.f = r7;
    L6:
        Runnable r1 = this.t;
        if (r1 == null) goto L13;
        com.yy.base.taskexecutor.u.Y(r1);
        if (this.g == null) goto L13;
        this.t.run();
        return;
    L13:
        if (this.g != null) goto L19;
        if (r7 != null) goto L16;
    L18:
        JP(this.d, r7);
        return;
    L16:
        if (r7 == this.f) goto L18;
        r7.setExtra("show_window_animation", r7.getExtra("show_window_animation", Boolean.TRUE));
        goto L18
    L19:
        AbstractWindow r3 = getCurrentWindow();
        ChannelWindow r4 = this.g;
        if (r3 != r4) goto L22;
        return;
    L22:
        if (this.mWindowMgr.j(r4) == true) goto L24;
        com.yy.framework.core.ui.f r5 = this.mWindowMgr;     // Catch: Exception -> L35
        ChannelWindow r6 = this.g;     // Catch: Exception -> L35
        if (((Boolean) r7.getExtra("show_window_animation", Boolean.TRUE)).booleanValue() == true) goto L29;
    L33:
        r5.r(r6, r2);     // Catch: Exception -> L35
        return;
    L29:
        if (mP() == false) goto L33;
        if (r7.entry == 24) goto L33;
        r2 = true;
    L35:
        e = move-exception;
        com.yy.base.logger.m.e(this.b, e);
        return;
    L24:
        if (this.mWindowMgr.f() == this.g) goto L44;
        com.yy.framework.core.ui.f r8 = this.mWindowMgr;
        r8.p(false, r8.f());
        goto L24
    L44:
        return;
    L5:
        r0.setExtra("bring_to_front_params", r7);
        goto L6
    }

    protected boolean uP(FilterRunnable r2) {
        z.a r0 = this.v;
        if (r0 == null) goto L7;
        return r0.a(this, r2);
    L7:
        return vP(this.p, r2);
    }

    protected boolean vP(com.yy.hiyo.channel.module.main.game.o r1, FilterRunnable r2) {
        return com.yy.hiyo.channel.module.main.game.o.k(r1, r2);
    }

    @Override // com.yy.hiyo.channel.module.main.z
    public /* synthetic */ void x4(boolean r1) {
        y.a(this, r1);
    }
}
