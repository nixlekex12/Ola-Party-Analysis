package com.yy.hiyo.channel.service;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.SameCityInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.r0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.i1;
import com.yy.hiyo.channel.base.service.j0;
import com.yy.hiyo.channel.base.service.k0;
import com.yy.hiyo.channel.base.service.l1;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.base.service.p0;
import com.yy.hiyo.channel.base.service.q0;
import com.yy.hiyo.channel.base.service.s0;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.base.service.t1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.y0;
import com.yy.hiyo.channel.base.utils.ChannelStatsHelper;
import com.yy.hiyo.channel.cbase.module.ChannelModuleLoader;
import com.yy.hiyo.channel.component.barrage.BarrageService;
import com.yy.hiyo.channel.component.seat.speakwave.SeatSpeakWaveService;
import com.yy.hiyo.channel.guide.composequeue.ComposeQueue;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.service.assistgame.GameOperationService;
import com.yy.hiyo.channel.service.certification.ChannelCertificationService;
import com.yy.hiyo.channel.service.channelgroup.BaseRoomGameService;
import com.yy.hiyo.channel.service.channelgroup.GroupPlayService;
import com.yy.hiyo.channel.service.config.ConfigService;
import com.yy.hiyo.channel.service.family.FamilyService;
import com.yy.hiyo.channel.service.lobbygame.LobbyGameService;
import com.yy.hiyo.channel.service.media.MediaServiceImpl;
import com.yy.hiyo.channel.service.party3d.VirtualGameService;
import com.yy.hiyo.channel.service.plugin.PluginService;
import com.yy.hiyo.channel.service.tag.TagService;
import com.yy.hiyo.channel.service.teamup.TeamUpService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.channel.srv.mgr.DisbandRes;

/* JADX INFO: loaded from: classes7.dex */
public class d implements com.yy.hiyo.channel.base.service.j, com.yy.hiyo.channel.base.callback.f {
    private com.yy.hiyo.channel.service.notify.e A;
    private LobbyGameService B;
    private VirtualGameService C;
    private final com.yy.hiyo.channel.service.request.a D;
    private final com.yy.hiyo.channel.service.notify.c E;
    private final List<com.yy.hiyo.channel.service.a> F;
    private final Object G;
    private PluginService H;
    private HashMap<String, com.yy.hiyo.channel.base.service.j> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.yy.hiyo.channel.base.service.j f957J;
    private final String K;
    private boolean L;
    private g0 M;
    private final com.yy.hiyo.channel.cbase.context.f N;
    private EnterParam O;
    private com.yy.hiyo.channel.base.bean.x P;
    private final Activity Q;
    private int R;
    private final ChannelModuleLoader S;
    private final com.yy.hiyo.channel.service.pluginservice.a T;
    private ComposeQueue U;
    private com.yy.hiyo.channel.service.zone.a V;
    private ChannelCertificationService W;
    private final String a;
    private com.yy.hiyo.channel.service.data.j b;
    private com.yy.hiyo.channel.service.role.d c;
    private com.yy.hiyo.channel.component.publicscreen.c d;
    private final com.yy.hiyo.channel.service.data.l f;
    private com.yy.hiyo.channel.service.rolepermission.c g;
    private com.yy.hiyo.channel.service.seat.c h;
    private SeatSpeakWaveService i;
    private MediaServiceImpl j;
    private com.yy.hiyo.channel.service.calculator.a k;
    private com.yy.hiyo.channel.service.voicefilter.c l;
    private TagService m;
    private FamilyService n;
    private com.yy.hiyo.channel.service.crawler.a o;
    private com.yy.hiyo.channel.service.member.a p;
    private com.yy.hiyo.channel.service.channeltitle.a q;
    private ConfigService r;
    private BarrageService s;
    private GroupPlayService t;
    private TeamUpService u;
    private com.yy.hiyo.channel.service.invite.a v;
    private GameOperationService w;
    private BaseRoomGameService x;
    private com.yy.hiyo.channel.component.invite.online.search.b y;
    private com.yy.hiyo.channel.component.bottombar.v2.c z;

    class a extends com.yy.hiyo.channel.base.service.j.g {
        final /* synthetic */ EnterParam b;
        final /* synthetic */ d c;

        a(d r1, com.yy.hiyo.channel.base.service.j.c r2, EnterParam r3) {
            this.c = r1;
            this.b = r3;
            super(r2);
        }

        @Override // com.yy.hiyo.channel.base.service.j.g, com.yy.hiyo.channel.base.service.j.c
        public void e(EnterParam r4, ChannelDetailInfo r5, com.yy.hiyo.channel.base.bean.x r6) {
            g0 r0 = d.J(this.c);
            ChannelInfo r1 = r5.baseInfo;
            r0.KE(r1.gid, r1.pid);
            d.K(this.c, false, r5, r6, this.b);
            d.L(this.c, true);
            super.e(r4, r5, r6);
        }
    }

    class b implements com.yy.hiyo.channel.base.service.j.e {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.e a;
        final /* synthetic */ d b;

        b(d r1, com.yy.hiyo.channel.base.service.j.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r2, String r3, Exception r4) {
            this.b.i0();
            com.yy.hiyo.channel.base.service.j.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(String r2, ChannelLeaveResp r3) {
            this.b.i0();
            com.yy.hiyo.channel.base.service.j.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2, r3);
            return;
        }
    }

    class c implements com.yy.hiyo.channel.base.service.j.e {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.e b;
        final /* synthetic */ d c;

        c(d r1, String r2, com.yy.hiyo.channel.base.service.j.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r5, String r6, Exception r7) {
            if (ChannelDefine.a == true) goto L5;
            com.yy.base.logger.m.d("FTRoomGroup", this.a + ",leave eror, errorCode:%d errorTips:%s!", new Object[]{Integer.valueOf(r5), r6});
        L5:
            com.yy.hiyo.channel.base.service.j.e r0 = this.b;
            if (r0 == null) goto L9;
            r0.a(r5, r6, r7);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(String r4, ChannelLeaveResp r5) {
            if (ChannelDefine.a == true) goto L5;
            com.yy.base.logger.m.l("FTRoomGroup", this.a + ",leaveGroup success!", new Object[0]);
        L5:
            com.yy.hiyo.channel.base.service.j.e r0 = this.b;
            if (r0 == null) goto L9;
            r0.b(r4, r5);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.d$d, reason: collision with other inner class name */
    class C1682d implements com.yy.hiyo.channel.base.service.j.b {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.b a;
        final /* synthetic */ d b;

        C1682d(d r1, com.yy.hiyo.channel.base.service.j.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.b
        public void a(String r3) {
            com.yy.hiyo.channel.base.service.j.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r3);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroup", this.b.e() + ",disbandChannel eror,onFailByCannotDeleteTopChannel!", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.b
        public void b(String r7, DisbandRes r8, long r9, @NonNull String r11) {
            com.yy.hiyo.channel.base.service.j.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r7, r8, r9, r11);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroup", this.b.e() + ",disbandChannel eror, errorCode:%d errorTips:%s!", new Object[]{Long.valueOf(r9), r11});
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.b
        public void c(String r3) {
            com.yy.hiyo.channel.base.service.j.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.c(r3);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroup", this.b.e() + ",disbandChannel eror,onFailByStillHasOthersIn!", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.b
        public void onSuccess(String r4) {
            if (d.M(this.b) == null) goto L5;
            d.M(this.b).remove(r4);
        L5:
            d.N(this.b, r4, -1);
            com.yy.hiyo.channel.base.service.j.b r0 = this.a;
            if (r0 == null) goto L9;
            r0.onSuccess(r4);
        L9:
            if (ChannelDefine.a == true) goto L12;
            com.yy.base.logger.m.l("FTRoomGroup", this.b.e() + ",disbandChannel success:%s!", new Object[]{r4});
            return;
        }
    }

    class e implements com.yy.hiyo.channel.base.service.j.d {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.d a;
        final /* synthetic */ long b;
        final /* synthetic */ d c;

        e(d r1, com.yy.hiyo.channel.base.service.j.d r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.j.d
        public void a(int r3, String r4, Exception r5) {
            com.yy.hiyo.channel.base.service.j.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r3, r4, r5);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.d("FTRoomGroup", this.c.e() + "," + this.b + ",kickoff eror, errorCode:%d errorTips:%s!", new Object[]{Integer.valueOf(r3), r4});
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.d
        public void b(String r7, long r8, long r10) {
            com.yy.hiyo.channel.base.service.j.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r7, r8, r10);
        L6:
            if (ChannelDefine.a == true) goto L9;
            com.yy.base.logger.m.l("FTRoomGroup", this.c.e() + ",kickoff success uid:%s,online:%s!", new Object[]{Long.valueOf(r8), String.valueOf(r10)});
        L9:
            if (r10 <= 0) goto L12;
            d r9 = this.c;
            r9.F(r9.e(), r10);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ d a;

        class a extends com.yy.hiyo.channel.base.service.j.g {
            final /* synthetic */ f b;

            a(f r1, com.yy.hiyo.channel.base.service.j.c r2) {
                this.b = r1;
                super(r2);
            }

            @Override // com.yy.hiyo.channel.base.service.j.g, com.yy.hiyo.channel.base.service.j.c
            public void e(EnterParam r3, ChannelDetailInfo r4, com.yy.hiyo.channel.base.bean.x r5) {
                d.K(this.b.a, true, r4, r5, r3);
                com.yy.base.logger.m.l("FTRoomGroup", this.b.a.e() + ",UriLeaveAndReJoinNotify leave and join success!", new Object[0]);
            }
        }

        f(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p1.k(d.J(this.a).GK(), this.a.e()) == true) goto L6;
            com.yy.base.logger.m.l("FTRoomGroup", this.a.e() + ",UriLeaveAndReJoinNotify cur channel changed!", new Object[0]);
            return;
        L6:
            com.yy.base.logger.m.l("FTRoomGroup", this.a.e() + ",UriLeaveAndReJoinNotify leave and join!", new Object[0]);
            EnterParam r0 = d.O(this.a);
            if (r0 != null) goto L9;
            r0 = new EnterParam();
            r0.roomId = this.a.e();
        L9:
            com.yy.hiyo.channel.service.request.join.e.T(r0, new a(this, null));
        }
    }

    class g implements com.yy.hiyo.channel.base.service.j.e {
        final /* synthetic */ Runnable a;
        final /* synthetic */ d b;

        g(d r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r1, String r2, Exception r3) {
            this.a.run();
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(String r1, ChannelLeaveResp r2) {
            this.a.run();
        }
    }

    public d(String r5, com.yy.hiyo.channel.base.service.j r6, com.yy.hiyo.channel.service.data.l r7, Activity r8) {
        CopyOnWriteArrayList r0 = new CopyOnWriteArrayList();
        this.F = r0;
        this.G = new Object();
        String r1 = "FTRoomGroup" + r5;
        this.a = r1;
        com.yy.base.logger.m.l(r1, "new Channel,groupId:%s, parent %s", new Object[]{r5, r6});
        this.K = r5;
        this.f957J = r6;
        this.f = r7;
        this.D = new com.yy.hiyo.channel.service.request.a();
        this.N = new com.yy.hiyo.channel.cbase.context.f(r5);
        com.yy.hiyo.channel.service.notify.c r9 = new com.yy.hiyo.channel.service.notify.c(this);
        this.E = r9;
        r0.add(r9);
        this.Q = r8;
        this.T = new com.yy.hiyo.channel.service.pluginservice.a(this);
        this.S = new ChannelModuleLoader(this);
        x();
        t3();
        EnterParam.checkChannelLegalityOrEmpty(r5);
    }

    public static /* synthetic */ void H(d r0, String r1, Boolean r2) {
        r0.d0(r1, r2);
    }

    public static /* synthetic */ void I(d r0) {
        r0.e0();
    }

    static /* synthetic */ g0 J(d r0) {
        return r0.M;
    }

    static /* synthetic */ void K(d r0, boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3, EnterParam r4) {
        r0.h0(r1, r2, r3, r4);
    }

    static /* synthetic */ boolean L(d r0, boolean r1) {
        r0.L = r1;
        return r1;
    }

    static /* synthetic */ HashMap M(d r0) {
        return r0.I;
    }

    static /* synthetic */ void N(d r0, String r1, long r2) {
        r0.k0(r1, r2);
    }

    static /* synthetic */ EnterParam O(d r0) {
        return r0.O;
    }

    private List<com.yy.hiyo.channel.service.a> X() {
        return this.F;
    }

    private void Z(@NonNull final String r8, NotifyDataDefine.GlobalLeaveNotify r9) {
        if (x().a1() != null) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L10;
    L12:
        boolean r3 = false;
    L13:
        com.yy.base.logger.m.l("FTRoomGroup", "handleGlobalLeave 退房, cid %s, isOwner %s, notify %s, forceQuit: %s", new Object[]{r8, Boolean.valueOf(r0), r9, Boolean.valueOf(r3)});
        if (r3 == false) goto L17;
        this.b.xk(com.yy.appbase.account.b.n(), new com.yy.hiyo.channel.service.c(this, r8));
        return;
    L17:
        return;
    L10:
        if (r9.isForceQuit(r9.pluginMode, r9.pluginId) == false) goto L12;
        r3 = true;
        goto L13
    L5:
        if (x().a1().baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L7;
        r0 = true;
        goto L8
    }

    private void a0(NotifyDataDefine.c r3) {
        EnterParam r0 = this.O;
        r0.pwdToken = r3.b;
        r0.setExtra("IS_ENTER_BY_PWD", Boolean.valueOf(r3.a));
    }

    private boolean b0() {
        g0 r0 = this.M;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (p1.k(r0.GK(), e()) == false) goto L7;
        return true;
    }

    private void c0(EnterParam r2, com.yy.hiyo.channel.base.service.j.c r3, boolean r4) {
        if (this.L == true) goto L5;
        b3(r2);
    L5:
        a r0 = new a(this, r3, r2);
        if (r4 == false) goto L8;
        com.yy.hiyo.channel.service.request.join.e.S(r2, r0);
        return;
    L8:
        com.yy.hiyo.channel.service.request.join.e.T(r2, r0);
    }

    private /* synthetic */ void d0(String r5, Boolean r6) {
        com.yy.base.logger.m.l("FTRoomGroup", "handleGlobalLeave 退房, %s, isSameRegion： %s", new Object[]{r5, r6});
        if (Boolean.TRUE.equals(r6) == true) goto L6;
        ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class)).JG(r5);
        ToastUtils.k(this.Q, R.string.short_tips_gloabal_force_leave, 0);
        return;
    }

    private /* synthetic */ void e0() {
        this.M.L6().s(false);
        this.M.cr().l();
    }

    private void g0(@Nullable com.yy.hiyo.channel.base.service.j.e r2, boolean r3) {
        b r0 = new b(this, r2);
        this.L = false;
        String r4 = e();
        j0(r4);
        if (r3 == false) goto L5;
        com.yy.hiyo.channel.service.request.join.e.Z(r4, r0);
        return;
    L5:
        f0(r4, r0);
    }

    private void h0(boolean r7, ChannelDetailInfo r8, com.yy.hiyo.channel.base.bean.x r9, EnterParam r10) {
        Object[] r2 = new Object[2];
        r2[0] = r10;
        if (r8 == null) goto L5;
        String r4 = r8.baseInfo.getChannelId();
    L6:
        r2[1] = r4;
        com.yy.base.logger.m.b("Channel", "onJoined enterParam:%s, cid:%s", r2);
        this.O = r10;
        this.P = r9;
        x();
        t3();
        u3();
        h1 r0 = T2();
        r0.te();
        r0.z(r9.c, r7);
        r0.Sb(r9.d);
        R2();
        D3();
        f3();
        w3();
        N2();
        if (r8 != null) goto L9;
    L13:
        List<com.yy.hiyo.channel.service.a> r1 = this.F;
        monitor-enter(r1);
    L30:
        th = move-exception;
        throw th;
    L16:
        if (this.F.size() <= 0) goto L21;
        Iterator<com.yy.hiyo.channel.service.a> r3 = this.F.iterator();     // Catch: Throwable -> L30
    L19:
        if (r3.hasNext() == false) goto L21;
        r3.next().sh(r7, r8, r9);     // Catch: Throwable -> L30
    L21:
        monitor-exit(r1);     // Catch: Throwable -> L30
        this.S.m(r7, r8, r9, r10);
        this.T.p(r7, r8, r9);
        ChannelPluginData r5 = r9.b;
        if (r5 == null) goto L25;
        int r6 = r5.mode;
    L26:
        com.yy.framework.core.v.r().d(com.yy.appbase.growth.l.D, r6, 0, e());
        g0 r11 = this.M;
        if (r11 == null) goto L36;
        r11.D0(r7, r8, r9, r10);
        return;
    L36:
        return;
    L25:
        r6 = 0;
        goto L26
    L9:
        if (r8.baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L13;
        if (r9.b.mode != 19) goto L13;
        M2().V1();
        goto L13
    L5:
        r4 = "";
        goto L6
    }

    private void j0(String r6) {
        this.S.n(r6);
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (this.F.size() <= 0) goto L10;
        Iterator<com.yy.hiyo.channel.service.a> r1 = this.F.iterator();     // Catch: Throwable -> L22
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().xh();     // Catch: Throwable -> L22
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L22
        this.T.r();
        ComposeQueue r2 = this.U;
        if (r2 == null) goto L14;
        r2.h();
        this.U = null;
    L14:
        ChannelPluginData r3 = R2().yf();
        if (r3 == null) goto L17;
        int r4 = r3.mode;
    L18:
        com.yy.framework.core.v.r().d(com.yy.appbase.growth.l.E, r4, 0, e());
        g0 r5 = this.M;
        if (r5 == null) goto L28;
        r5.w2(r6);
        return;
    L28:
        return;
    L17:
        r4 = 0;
        goto L18
    }

    private void k0(String r4, long r5) {
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.F.size() <= 0) goto L10;
        Iterator<com.yy.hiyo.channel.service.a> r1 = this.F.iterator();     // Catch: Throwable -> L15
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().Bh(r4, r5);     // Catch: Throwable -> L15
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L15
        this.T.u(r4, r5);
        g0 r6 = this.M;
        if (r6 == null) goto L21;
        r6.df().D(r4, new NotifyDataDefine.DisbandGroup());
        com.yy.base.taskexecutor.u.r(new com.yy.hiyo.channel.service.b(this), 2000);
        return;
    }

    private void n0(d r5) {
        if (r5.c.d4() == 15) goto L6;
        return;
    L6:
        if (ChannelDefine.i(r5.H.yf().mode) == false) goto L8;
        return;
    L8:
        if (ChannelDefine.b(r5.H.yf().mode) == true) goto L17;
        r0 r0 = new r0(r5.e(), r5.H.yf().getPluginId(), r5.H.yf().mode);
        if (r5.H.yf().mode != 19) goto L13;
        String r6 = com.yy.base.utils.json.a.o(r0);
        String r1 = "key_last_create_3d_channel_info";
    L14:
        d1.y(r1, r6);
        return;
    L13:
        r6 = com.yy.base.utils.json.a.o(r0);
        r1 = "key_last_create_party_channel_info";
        goto L14
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void A(String r3, @Nullable List<String> r4) {
        d r5 = S(r3);
        if (r5 != null) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.f(r4) == true) goto L8;
        String r6 = r4.get(0);
    L9:
        ChannelDetailInfo r7 = r5.x().U5(null);
        if (r7 == null) goto L16;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L16;
        ChannelTag r9 = r8.tag;
        if (r9 == null) goto L16;
        r9.update(new ChannelTagItem(r6), true, null);
    L16:
        w3().Cd();
        return;
    L8:
        r6 = "";
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public i1 A3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.i != null) goto L14;
        this.i = new SeatSpeakWaveService(e(), this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.i);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        SeatSpeakWaveService r2 = this.i;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.callback.h
    public void B(String r4, String r5, BaseImMsg r6) {
        d r7 = S(r4);
        if (r7 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
        List<com.yy.hiyo.channel.service.a> r1 = r7.X();     // Catch: Throwable -> L16
        if (r1.size() <= 0) goto L13;
        Iterator<com.yy.hiyo.channel.service.a> r2 = r1.iterator();     // Catch: Throwable -> L16
    L11:
        if (r2.hasNext() == false) goto L13;
        r2.next().Vg(r5, r6);     // Catch: Throwable -> L16
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L16
        r7.T.f(r5, r6);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void B3() {
        ComposeQueue r0 = this.U;
        if (r0 == null) goto L6;
        r0.h();
        this.U = null;
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void C(String r1, NotifyDataDefine.SetHiddenChannelNick r2) {
        com.yy.hiyo.channel.base.callback.e.s(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public k0 C3() {
        if (this.o != null) goto L13;
        this.o = new com.yy.hiyo.channel.service.crawler.a(this);
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
        this.F.add(this.o);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L13:
        return this.o;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void D(String r3, NotifyDataDefine.DisbandGroup r4) {
        if (S(r3) != null) goto L5;
        return;
    L5:
        k0(r4.cid, r4.getSignalVer());
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public t0 D3() {
        Object r0 = this.G;
        monitor-enter(r0);
        MediaServiceImpl r1 = this.j;     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L8:
        R2();     // Catch: Throwable -> L18
        MediaServiceImpl r2 = new MediaServiceImpl(this, this.f);     // Catch: Throwable -> L18
        this.j = r2;     // Catch: Throwable -> L18
        r2.Oj(this.Q);     // Catch: Throwable -> L18
        this.j.Mh(this.M);     // Catch: Throwable -> L18
        List<com.yy.hiyo.channel.service.a> r3 = this.F;     // Catch: Throwable -> L18
        monitor-enter(r3);     // Catch: Throwable -> L18
        this.F.add(this.j);     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        MediaServiceImpl r4 = this.j;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r4;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void E(String r4, NotifyDataDefine.SetAnnouncement r5) {
        d r6 = S(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
        List<com.yy.hiyo.channel.service.a> r1 = r6.X();     // Catch: Throwable -> L16
        if (r1.size() <= 0) goto L13;
        Iterator<com.yy.hiyo.channel.service.a> r2 = r1.iterator();     // Catch: Throwable -> L16
    L11:
        if (r2.hasNext() == false) goto L13;
        r2.next().Wg(r5);     // Catch: Throwable -> L16
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L16
        r6.T.g(r5);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.g0 E3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.n != null) goto L14;
        this.n = new FamilyService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.n);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        FamilyService r2 = this.n;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void F(String r3, long r4) {
        d r5 = S(r3);
        if (r5 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = r5.X();
        if (r0.size() <= 0) goto L11;
        Iterator<com.yy.hiyo.channel.service.a> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        r1.next().Og(r4);
    L11:
        r5.T.d(r4);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void G(String r1, NotifyDataDefine.InviteApprove r2) {
        com.yy.hiyo.channel.base.callback.e.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void J0(EnterParam r2, com.yy.hiyo.channel.base.service.j.c r3) {
        c0(r2, r3, false);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public /* bridge */ /* synthetic */ Object L2() {
        return V();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public s1 M2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.C != null) goto L14;
        this.C = new VirtualGameService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.C);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        VirtualGameService r2 = this.C;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public q0 N2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.A != null) goto L14;
        this.A = new com.yy.hiyo.channel.service.notify.e(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.A);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.service.notify.e r2 = this.A;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void O2(long r7, com.yy.hiyo.channel.base.service.j.d r9, int r10) {
        this.D.V(e(), r7, new e(this, r9, r7), r10);
    }

    void P(d r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.I != null) goto L7;
        this.I = new HashMap();
    L7:
        com.yy.hiyo.channel.base.service.j r0 = this.I.get(r3.e());
        if (r0 == null) goto L11;
        if (r0 == r3) goto L13;
        m0(r0);
        goto L11
    L13:
        return;
    L11:
        this.I.put(r3.e(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public p0 P2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.v != null) goto L14;
        this.v = new com.yy.hiyo.channel.service.invite.a(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.v);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.service.invite.a r2 = this.v;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.w Q() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.r != null) goto L14;
        this.r = new ConfigService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.r);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        ConfigService r2 = this.r;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.g Q2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.k != null) goto L7;
        this.k = new com.yy.hiyo.channel.service.calculator.a(this);     // Catch: Throwable -> L10
    L7:
        com.yy.hiyo.channel.service.calculator.a r1 = this.k;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    }

    public void R() {
        if (this.L == false) goto L9;
        Z2(null);
        if (com.yy.base.g.f == false) goto L9;
        throw new RuntimeException("no call leave!");
    L9:
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
    L32:
        th = move-exception;
        throw th;
    L12:
        if (this.F.size() <= 0) goto L17;
        Iterator<com.yy.hiyo.channel.service.a> r2 = this.F.iterator();     // Catch: Throwable -> L32
    L15:
        if (r2.hasNext() == false) goto L17;
        r2.next().onDestroy();     // Catch: Throwable -> L32
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L32
        this.T.n();
        HashMap<String, com.yy.hiyo.channel.base.service.j> r1 = this.I;
        if (r1 == null) goto L43;
        Set<String> r3 = r1.keySet();
        if (r3 != null) goto L23;
    L30:
        this.I.clear();
        return;
    L23:
        if (r3.size() <= 0) goto L30;
        Iterator<String> r4 = r3.iterator();
    L26:
        if (r4.hasNext() == false) goto L30;
        String r5 = r4.next();
        com.yy.hiyo.channel.base.service.j r6 = this.I.get(r5);
        if (r6 == null) goto L26;
        r6.Z2(null);
        ((d) r6).R();
        goto L26
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.plugin.a R2() {
        Object r0 = this.G;
        monitor-enter(r0);
        PluginService r1 = this.H;     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L8:
        x();     // Catch: Throwable -> L18
        PluginService r2 = new PluginService(this);     // Catch: Throwable -> L18
        this.H = r2;     // Catch: Throwable -> L18
        r2.Mh(this.M);     // Catch: Throwable -> L18
        List<com.yy.hiyo.channel.service.a> r3 = this.F;     // Catch: Throwable -> L18
        monitor-enter(r3);     // Catch: Throwable -> L18
        this.F.add(this.H);     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        PluginService r4 = this.H;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r4;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    d S(String r3) {
        if (p1.k(r3, e()) == false) goto L5;
        return this;
    L5:
        HashMap<String, com.yy.hiyo.channel.base.service.j> r0 = this.I;
        if (r0 != null) goto L8;
        return null;
    L8:
        com.yy.hiyo.channel.base.service.j r4 = r0.get(r3);
        if (r4 != null) goto L11;
        return null;
    L11:
        return (d) r4;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void S2(String r2) {
        this.D.t(r2);
    }

    int T() {
        return this.R;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public h1 T2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.h != null) goto L14;
        this.h = new com.yy.hiyo.channel.service.seat.c(e(), this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.h);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.service.seat.c r2 = this.h;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    public ChannelModuleLoader U() {
        return this.S;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.u U2() {
        if (this.U != null) goto L6;
        this.U = new ComposeQueue();
    L6:
        return this.U;
    }

    public final com.yy.hiyo.channel.cbase.context.f V() {
        return this.N;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.s V2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.q != null) goto L14;
        this.q = new com.yy.hiyo.channel.service.channeltitle.a(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.q);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.service.channeltitle.a r2 = this.q;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Nullable
    com.yy.hiyo.channel.base.service.j W() {
        if (this.f957J != null) goto L10;
        ChannelDetailInfo r0 = this.b.a1();
        if (r0 == null) goto L10;
        if (com.yy.base.utils.r.e(r0.baseInfo.getParentId()) == true) goto L10;
        this.f957J = y3().tm(r0.baseInfo.getParentId());
    L10:
        return this.f957J;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.c W2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.x != null) goto L14;
        this.x = new BaseRoomGameService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.x);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        BaseRoomGameService r2 = this.x;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.channelzone.a X2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.V != null) goto L14;
        this.V = new com.yy.hiyo.channel.service.zone.a(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.V);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.service.zone.a r2 = this.V;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    public com.yy.hiyo.channel.base.service.j Y(String r4) {
        HashMap<String, com.yy.hiyo.channel.base.service.j> r0 = this.I;
        if (r0 != null) goto L5;
        this.I = new HashMap();
        com.yy.hiyo.channel.base.service.j r1 = null;
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        com.yy.base.logger.m.l("Channel", "createChannel parentId:%s, cid: %s", new Object[]{e(), r4});
        d r2 = new d(r4, this, this.f, this.Q);
        r2.o0(this.M);
        this.I.put(r2.e(), r2);
        return r2;
    L5:
        r1 = r0.get(r4);
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public j0 Y2() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.w != null) goto L14;
        this.w = new GameOperationService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.w);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        GameOperationService r2 = this.w;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void Z2(@Nullable com.yy.hiyo.channel.base.service.j.e r2) {
        g0(r2, false);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public <T extends com.yy.hiyo.channel.base.service.pluginservice.a> void a3(Class<T> r2, com.yy.hiyo.channel.base.service.pluginservice.b<T> r3) {
        this.T.w(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f, com.yy.hiyo.channel.base.callback.h
    public void b(String r7, com.yy.hiyo.channel.base.bean.q r8) {
        d r0 = S(r7);
        if (r0 != null) goto L6;
        return;
    L6:
        if (r8.b == com.yy.hiyo.channel.base.bean.q.b.D) goto L8;
    L11:
        int r1 = r8.b;
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.g) goto L17;
        if (b0() == false) goto L26;
        a0(r8.c.c);
    L26:
        List<com.yy.hiyo.channel.service.a> r9 = this.F;
        monitor-enter(r9);
        List<com.yy.hiyo.channel.service.a> r2 = this.F;     // Catch: Throwable -> L39
        if (r2 != null) goto L31;
    L36:
        monitor-exit(r9);     // Catch: Throwable -> L39
        r0.T.s(r8);
        r0.V().k(r8);
        return;
    L31:
        if (r2.size() <= 0) goto L36;
        Iterator<com.yy.hiyo.channel.service.a> r3 = this.F.iterator();     // Catch: Throwable -> L39
    L34:
        if (r3.hasNext() == false) goto L36;
        r3.next().yh(r8);     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    L17:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.U) goto L24;
        NotifyDataDefine.a0 r10 = r8.c.B;
        ChannelDetailInfo r4 = r0.x().U5(null);
        if (r4 == null) goto L26;
        ChannelInfo r5 = r4.baseInfo;
        boolean r6 = r10.a;
        r5.isSameCity = r6;
        if (r6 == false) goto L26;
        String r11 = r10.c + "_" + r10.d;
        r4.baseInfo.sameCityInfo = new SameCityInfo(r11, "", "", "");
        goto L26
    L24:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.X) goto L26;
        Z(r7, r8.c.W);
        goto L26
    L8:
        if (p1.k(this.M.GK(), e()) == false) goto L11;
        com.yy.base.logger.m.l("FTRoomGroup", e() + ",UriLeaveAndReJoinNotify!", new Object[0]);
        f0(e(), new g(this, new f(this)));
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void b3(EnterParam r4) {
        this.O = r4;
        D3();
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.F.size() <= 0) goto L10;
        Iterator<com.yy.hiyo.channel.service.a> r1 = this.F.iterator();     // Catch: Throwable -> L15
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().zh(r4);     // Catch: Throwable -> L15
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L15
        this.S.o(r4);
        this.T.t(r4);
        g0 r5 = this.M;
        if (r5 == null) goto L21;
        r5.Ts(this);
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void c(String r4, NotifyDataDefine.SetGuestSpeakLimit r5) {
        d r6 = S(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
        List<com.yy.hiyo.channel.service.a> r1 = r6.X();     // Catch: Throwable -> L16
        if (r1.size() <= 0) goto L13;
        Iterator<com.yy.hiyo.channel.service.a> r2 = r1.iterator();     // Catch: Throwable -> L16
    L11:
        if (r2.hasNext() == false) goto L13;
        r2.next().Xg(r5);     // Catch: Throwable -> L16
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L16
        r6.T.h(r5);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public <T extends com.yy.hiyo.channel.base.service.pluginservice.a> T c3(Class<T> r2) {
        return (T) this.T.a(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public s0 d3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.B != null) goto L14;
        this.B = new LobbyGameService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.B);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        LobbyGameService r2 = this.B;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public String e() {
        return this.K;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void e3(com.yy.hiyo.mvp.base.j.a r2) {
        com.yy.hiyo.channel.cbase.context.f r0 = V();
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.b(r2);
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void f(String r1, NotifyDataDefine.ChannelNewPost r2) {
        com.yy.hiyo.channel.base.callback.e.b(this, r1, r2);
    }

    public void f0(String r2, com.yy.hiyo.channel.base.service.j.e r3) {
        com.yy.hiyo.channel.service.request.a.W(r2, new c(this, r2, r3));
        ChannelStatsHelper.a.k(this);
        n0(this);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public t1 f3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.l != null) goto L14;
        this.l = new com.yy.hiyo.channel.service.voicefilter.c(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.l);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.service.voicefilter.c r2 = this.l;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void g(String r3, NotifyDataDefine.CreateGroup r4) {
        d r5 = S(r3);
        if (r5 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = r5.X();
        if (r0.size() <= 0) goto L11;
        Iterator<com.yy.hiyo.channel.service.a> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        r1.next().Hg(r4);
    L11:
        r5.T.c(r4);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.f g3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.z != null) goto L14;
        this.z = new com.yy.hiyo.channel.component.bottombar.v2.c(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.z);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.component.bottombar.v2.c r2 = this.z;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public Activity getContext() {
        return this.Q;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void h(String r4, NotifyDataDefine.FamilyShowNotify r5) {
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.F.size() <= 0) goto L10;
        Iterator<com.yy.hiyo.channel.service.a> r1 = this.F.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().qh(r4, r5);     // Catch: Throwable -> L13
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.T.o(r4, r5);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void h3(String r8, com.yy.hiyo.channel.base.service.j.b r9) {
        if (p1.E(r8) == false) goto L7;
        if (r9 == null) goto L9;
        r9.b(r8, null, 101, "");
        return;
    L9:
        return;
    L7:
        this.D.u(r8, new C1682d(this, r9));
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void i(String r4, NotifyDataDefine.SetName r5) {
        d r6 = S(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
        List<com.yy.hiyo.channel.service.a> r1 = r6.X();     // Catch: Throwable -> L16
        if (r1.size() <= 0) goto L13;
        Iterator<com.yy.hiyo.channel.service.a> r2 = r1.iterator();     // Catch: Throwable -> L16
    L11:
        if (r2.hasNext() == false) goto L13;
        r2.next().dh(r5);     // Catch: Throwable -> L16
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L16
        r6.T.j(r5);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void i0() {
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.F.size() <= 0) goto L10;
        Iterator<com.yy.hiyo.channel.service.a> r1 = this.F.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().uh();     // Catch: Throwable -> L13
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.T.q();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.bean.x i3() {
        return this.P;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void j(String r1, NotifyDataDefine.SetPicSendMode r2) {
        com.yy.hiyo.channel.base.callback.e.t(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void j3(com.yy.hiyo.channel.base.service.j.f r3) {
        this.D.X(e(), r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void k(String r4, NotifyDataDefine.SetJoinMode r5) {
        d r6 = S(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
        List<com.yy.hiyo.channel.service.a> r1 = r6.X();     // Catch: Throwable -> L16
        if (r1.size() <= 0) goto L13;
        Iterator<com.yy.hiyo.channel.service.a> r2 = r1.iterator();     // Catch: Throwable -> L16
    L11:
        if (r2.hasNext() == false) goto L13;
        r2.next().ah(r5);     // Catch: Throwable -> L16
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L16
        r6.T.i(r5);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void k3(com.yy.hiyo.mvp.base.j.a r2) {
        com.yy.hiyo.channel.cbase.context.f r0 = V();
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.a(r2);
        return;
    L8:
        return;
    }

    public void l0(boolean r4) {
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.F.size() <= 0) goto L10;
        Iterator<com.yy.hiyo.channel.service.a> r1 = this.F.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().Lh(r4);     // Catch: Throwable -> L13
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.T.v(r4);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public y0 l3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.y != null) goto L14;
        this.y = new com.yy.hiyo.channel.component.invite.online.search.b(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.y);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.component.invite.online.search.b r2 = this.y;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void m(String r1, NotifyDataDefine.InviteApproveStatus r2) {
        com.yy.hiyo.channel.base.callback.e.e(this, r1, r2);
    }

    void m0(com.yy.hiyo.channel.base.service.j r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        HashMap<String, com.yy.hiyo.channel.base.service.j> r0 = this.I;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.remove(r2);
        com.yy.hiyo.channel.base.service.j r3 = this.I.get(r2.e());
        if (r3 == null) goto L11;
        this.I.remove(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.certification.a m3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.W != null) goto L14;
        this.W = new ChannelCertificationService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.W);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        ChannelCertificationService r2 = this.W;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void n(String r3, NotifyDataDefine.SetSpeakMode r4) {
        d r5 = S(r3);
        if (r5 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = r5.X();
        if (r0.size() <= 0) goto L11;
        Iterator<com.yy.hiyo.channel.service.a> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        r1.next().hh(r4);
    L11:
        r5.T.l(r4);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void n3(boolean r1, EnterParam r2, ChannelDetailInfo r3, com.yy.hiyo.channel.base.bean.x r4) {
        h0(r1, r3, r4, r2);
        this.L = true;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void o(String r3, NotifyDataDefine.SetVoiceEnterMode r4) {
        d r5 = S(r3);
        if (r5 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = r5.X();
        if (r0.size() <= 0) goto L11;
        Iterator<com.yy.hiyo.channel.service.a> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        r1.next().ih(r4);
    L11:
        r5.T.m(r4);
    }

    public void o0(g0 r1) {
        this.M = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void o3(EnterParam r2, com.yy.hiyo.channel.base.service.j.c r3) {
        c0(r2, r3, true);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void p(String r4, NotifyDataDefine.SetRole r5) {
        d r6 = S(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = this.F;
        monitor-enter(r0);
        List<com.yy.hiyo.channel.service.a> r1 = r6.X();     // Catch: Throwable -> L16
        if (r1.size() <= 0) goto L13;
        Iterator<com.yy.hiyo.channel.service.a> r2 = r1.iterator();     // Catch: Throwable -> L16
    L11:
        if (r2.hasNext() == false) goto L13;
        r2.next().fh(r5);     // Catch: Throwable -> L16
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L16
        r6.T.k(r5);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    void p0(int r5) {
        com.yy.base.logger.m.l(this.a, "updateIndex,oldIndex:%d, newIndex:%d", new Object[]{Integer.valueOf(this.R), Integer.valueOf(r5)});
        this.R = r5;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.rolepermission.a p3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.g != null) goto L7;
        com.yy.hiyo.channel.service.rolepermission.c r1 = new com.yy.hiyo.channel.service.rolepermission.c(this);     // Catch: Throwable -> L10
        this.g = r1;     // Catch: Throwable -> L10
        this.F.add(r1);     // Catch: Throwable -> L10
    L7:
        this.g.Mh(this.M);     // Catch: Throwable -> L10
        com.yy.hiyo.channel.service.rolepermission.c r2 = this.g;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r2;
    }

    void q0(d r1) {
        this.f957J = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public long q3(ChannelPluginData r3) {
        ChannelDetailInfo r0 = x().a1();
        if (r0 == null) goto L12;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L12;
        String r2 = r1.source;
        if ("hago.amongus".equals(r2) == true) goto L11;
        if ("hago.amongus-user".equals(r2) == false) goto L12;
    L11:
        return com.yy.hiyo.voice.base.c.n;
    L12:
        if (r3 == null) goto L14;
        int r4 = r3.mode;
        if (r4 != 11) goto L20;
        return com.yy.hiyo.voice.base.c.e;
    L20:
        if (r4 != 12) goto L24;
        return com.yy.hiyo.voice.base.c.f;
    L24:
        if (r4 != 14) goto L32;
        if (r3.isVideoMode() == false) goto L30;
        return com.yy.hiyo.voice.base.c.g;
    L30:
        return com.yy.hiyo.voice.base.c.d;
    L32:
        if (r4 != 15) goto L36;
        return com.yy.hiyo.voice.base.c.h;
    L36:
        if (r4 != 400) goto L44;
        if (com.yy.base.g.t == false) goto L42;
        return com.yy.hiyo.voice.base.c.n;
    L42:
        return com.yy.hiyo.voice.base.c.o;
    L44:
        if (r3.isKtv3D() == false) goto L48;
        return com.yy.hiyo.voice.base.c.r;
    L48:
        if (r3.mode != 19) goto L52;
        return com.yy.hiyo.voice.base.c.q;
    L52:
        return com.yy.hiyo.voice.base.c.d;
    L14:
        return com.yy.hiyo.voice.base.c.d;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void r(String r1, NotifyDataDefine.SetHiddenChannelTitle r2) {
        com.yy.hiyo.channel.base.callback.e.u(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.o r3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.p != null) goto L14;
        this.p = new com.yy.hiyo.channel.service.member.a(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.p);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        com.yy.hiyo.channel.service.member.a r2 = this.p;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void s(String r3, List<UserInfo> r4) {
        d r5 = S(r3);
        if (r5 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = r5.X();
        if (r0.size() <= 0) goto L11;
        Iterator<com.yy.hiyo.channel.service.a> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        r1.next().Pg(r4);
    L11:
        r5.T.e(r4);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.p1 s3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.u != null) goto L14;
        this.u = new TeamUpService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.u);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        TeamUpService r2 = this.u;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.d1 t3() {
        Object r0 = this.G;
        monitor-enter(r0);
        com.yy.hiyo.channel.service.role.d r1 = this.c;     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L8:
        x();     // Catch: Throwable -> L18
        com.yy.hiyo.channel.service.role.d r2 = new com.yy.hiyo.channel.service.role.d(this, this.f);     // Catch: Throwable -> L18
        this.c = r2;     // Catch: Throwable -> L18
        r2.Mh(this.M);     // Catch: Throwable -> L18
        List<com.yy.hiyo.channel.service.a> r3 = this.F;     // Catch: Throwable -> L18
        monitor-enter(r3);     // Catch: Throwable -> L18
        this.F.add(1, this.c);     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        com.yy.hiyo.channel.service.role.d r4 = this.c;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r4;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.k u() {
        Object r0 = this.G;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.s != null) goto L7;
        this.s = new BarrageService(this);     // Catch: Throwable -> L10
    L7:
        BarrageService r1 = this.s;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public v0 u3() {
        Object r0 = this.G;
        monitor-enter(r0);
        com.yy.hiyo.channel.component.publicscreen.c r1 = this.d;     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L8:
        com.yy.hiyo.channel.component.publicscreen.c r2 = new com.yy.hiyo.channel.component.publicscreen.c(this.M.S(), this);     // Catch: Throwable -> L18
        this.d = r2;     // Catch: Throwable -> L18
        r2.Mh(this.M);     // Catch: Throwable -> L18
        List<com.yy.hiyo.channel.service.a> r3 = this.F;     // Catch: Throwable -> L18
        monitor-enter(r3);     // Catch: Throwable -> L18
        this.F.add(this.d);     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        com.yy.hiyo.channel.component.publicscreen.c r4 = this.d;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r4;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public EnterParam v() {
        return this.O;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public o0 v3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.t != null) goto L14;
        this.t = new GroupPlayService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.t);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        GroupPlayService r2 = this.t;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void w(String r1, NotifyDataDefine.ChannelNewPost r2) {
        com.yy.hiyo.channel.base.callback.e.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public l1 w3() {
        Object r0 = this.G;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.m != null) goto L14;
        this.m = new TagService(this);     // Catch: Throwable -> L17
        List<com.yy.hiyo.channel.service.a> r1 = this.F;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.F.add(this.m);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L14:
        TagService r2 = this.m;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    @NonNull
    public com.yy.hiyo.channel.base.service.y x() {
        Object r0 = this.G;
        monitor-enter(r0);
        com.yy.hiyo.channel.service.data.j r1 = this.b;     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L8:
        com.yy.hiyo.channel.service.data.j r2 = new com.yy.hiyo.channel.service.data.j(this, this.f);     // Catch: Throwable -> L18
        this.b = r2;     // Catch: Throwable -> L18
        r2.Mh(this.M);     // Catch: Throwable -> L18
        List<com.yy.hiyo.channel.service.a> r3 = this.F;     // Catch: Throwable -> L18
        monitor-enter(r3);     // Catch: Throwable -> L18
        this.F.add(0, this.b);     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        com.yy.hiyo.channel.service.data.j r4 = this.b;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r4;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public String x3() {
        com.yy.hiyo.channel.service.data.j r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.a1() != null) goto L7;
        return null;
    L7:
        if (this.b.a1().baseInfo != null) goto L9;
        return null;
    L9:
        return this.b.a1().baseInfo.cvid;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public boolean y() {
        return this.L;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public /* synthetic */ com.yy.hiyo.channel.base.l y3() {
        return com.yy.hiyo.channel.base.service.i.a(this);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void z(String r10, long r11, boolean r13, long r14) {
        d r12 = S(r10);
        if (r12 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.channel.service.a> r0 = r12.X();
        if (r0.size() <= 0) goto L11;
        Iterator<com.yy.hiyo.channel.service.a> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        r1.next().Gg(r11, r13, r14);
    L11:
        r12.T.b(r11, r13, r14);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void z3(com.yy.hiyo.channel.base.service.j.e r2) {
        g0(r2, true);
    }
}
