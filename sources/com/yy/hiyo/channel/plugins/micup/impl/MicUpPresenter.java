package com.yy.hiyo.channel.plugins.micup.impl;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo;
import com.yy.hiyo.channel.plugins.micup.bean.SeatUser;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGameContainer;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePreparePresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.weight.YYPlaceHolderView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpPresenter extends AbsPluginPresenter implements com.yy.hiyo.channel.plugins.micup.interfaces.j, com.yy.hiyo.channel.plugins.micup.interfaces.p, j1, com.yy.hiyo.channel.component.profile.profilecard.base.r {
    private com.yy.hiyo.channel.plugins.micup.interfaces.l A;
    private com.yy.hiyo.channel.plugins.micup.interfaces.d B;
    u<Map<Long, Point>> C;
    private com.yy.hiyo.channel.plugins.micup.interfaces.e l;
    private com.yy.hiyo.channel.plugins.micup.interfaces.n m;
    private com.yy.hiyo.channel.plugins.micup.interfaces.i n;
    private com.yy.hiyo.channel.plugins.micup.interfaces.o o;
    private ViewGroup p;
    private boolean q;
    private List<com.yy.hiyo.channel.plugins.micup.interfaces.h> r;
    private t<Map<Long, Point>> s;
    private t<Map<Long, FacePoint>> t;
    private com.yy.hiyo.channel.plugins.micup.interfaces.d u;
    private com.yy.hiyo.channel.cbase.context.pagelifecycle.b v;
    private n w;
    private RoomGameContainer x;
    private CopyOnWriteArrayList<com.yy.hiyo.channel.plugins.micup.interfaces.l> y;
    private com.yy.hiyo.channel.plugins.micup.interfaces.b z;

    class a implements com.yy.hiyo.channel.plugins.micup.interfaces.b {
        final /* synthetic */ MicUpPresenter a;

        a(MicUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public void a(com.yy.hiyo.channel.plugins.micup.bean.e r3) {
            Iterator r0 = MicUpPresenter.wf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.channel.plugins.micup.interfaces.h) r0.next()).a(r3);
            goto L4
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public void b(List<PlayerInfo> r3, int r4, String r5) {
            Iterator r0 = MicUpPresenter.wf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.channel.plugins.micup.interfaces.h) r0.next()).c(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public void c() {
            MicUpPresenter.xf(this.a).q(Boolean.TRUE);
            ((GamePreparePresenter) this.a.getPresenter(GamePreparePresenter.class)).Gf("GAMING");
            MicUpPresenter.zf(this.a, false);
            MicUpPresenter.Af(this.a, true);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public void d() {
            MicUpPresenter.Bf(this.a).q(Boolean.FALSE);
            com.yy.base.featurelog.d.b("FTMicUpBase", "on game ended.isMinized:%b", new Object[]{Boolean.valueOf(!MicUpPresenter.Cf(this.a).t())});
            if (MicUpPresenter.Df(this.a).t() == false) goto L7;
            MicUpPresenter.Ef(this.a);
            if (d1.g("key_micup_first_play_get_guide", true) == false) goto L7;
            d1.u("key_micup_first_play_get_guide", false);
        L7:
            this.a.df().getRoomGame().update(false, "", "");
            this.a.Lf(0, null);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public void e(int r3, int r4) {
            Iterator r0 = MicUpPresenter.wf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.channel.plugins.micup.interfaces.h) r0.next()).d(r3, r4);
            goto L4
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public void f() {
            MicUpPresenter.Ff(this.a).q(Boolean.FALSE);
            com.yy.base.featurelog.d.b("FTMicUpBase", "on onRoomExceptionFinish.", new Object[0]);
            Iterator r1 = MicUpPresenter.wf(this.a).iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((com.yy.hiyo.channel.plugins.micup.interfaces.h) r1.next()).e();
            goto L4
        L6:
            this.a.Lf(0, null);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public void g(int r3) {
            Iterator r0 = MicUpPresenter.wf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.channel.plugins.micup.interfaces.h) r0.next()).b(r3);
            goto L4
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.mvp.base.h] */
        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public com.yy.hiyo.mvp.base.h getMvpContext() {
            return this.a.getMvpContext();
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.b
        public void h(long r9, int r11, String r12, String r13) {
            Iterator r0 = MicUpPresenter.wf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.channel.plugins.micup.interfaces.h) r0.next()).f(r9, r11, r12, r13);
            goto L4
        }
    }

    class b implements com.yy.hiyo.channel.plugins.micup.interfaces.l {
        final /* synthetic */ MicUpPresenter a;

        b(MicUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.l
        public void a() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.base.logger.m.l("FTMicUpMicUpPresenter", "onPrepareMicUp ended!!!, mode %d, isGameStarted %b, gameId %s", new Object[]{Long.valueOf(this.a.df().getRoomInfo().getMode()), Boolean.valueOf(this.a.Tf()), this.a.df().getGameInfo().getPluginId()});
            this.a.df().getGameInfo().update(false, "", "");
            this.a.qf();
            Iterator r0 = MicUpPresenter.Gf(this.a).iterator();
        L7:
            if (r0.hasNext() == false) goto L9;
            ((com.yy.hiyo.channel.plugins.micup.interfaces.l) r0.next()).a();
            goto L7
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.l
        public void b() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.base.logger.m.l("FTMicUpMicUpPresenter", p1.p("onPrepareMicUp started!!! mode %d, isGameStarted %b, gameId %s", new Object[]{Long.valueOf(this.a.df().getRoomInfo().getMode()), Boolean.valueOf(this.a.df().getGameInfo().isStarted()), this.a.df().getGameInfo().getPluginId()}), new Object[0]);
            this.a.eg();
            Iterator r0 = MicUpPresenter.Gf(this.a).iterator();
        L7:
            if (r0.hasNext() == false) goto L9;
            ((com.yy.hiyo.channel.plugins.micup.interfaces.l) r0.next()).b();
            goto L7
        }
    }

    class c implements com.yy.hiyo.channel.plugins.micup.interfaces.d {
        final /* synthetic */ MicUpPresenter a;

        c(MicUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.d
        public void a(long r6) {
            if (r6 != 0) goto L5;
            ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).yf(4);
            return;
        L5:
            ShowGiftPanelParam r2 = new ShowGiftPanelParam(4);
            r2.setSelectedUid(Collections.singletonList(Long.valueOf(r6)));
            ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).zf(r2);
        }
    }

    class d implements o.e {
        final /* synthetic */ MicUpPresenter a;

        d(MicUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.impl.o.e
        public void a(SeatUser r4) {
            ((ProfileCardPresenter) this.a.getPresenter(ProfileCardPresenter.class)).Af(r4.userInfoKS.uid, OpenProfileFrom.FROM_MICUP);
        }
    }

    class e implements u<Map<Long, Point>> {
        final /* synthetic */ MicUpPresenter a;

        e(MicUpPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable Map<Long, Point> r2) {
            MicUpPresenter.yf(this.a, r2);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Map<Long, Point> r1) {
            a(r1);
        }
    }

    class f implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ MicUpPresenter a;

        f(MicUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onShown() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.h(this);
        }
    }

    class g implements com.yy.appbase.common.f<com.yy.hiyo.channel.plugins.micup.songrepo.g> {
        final /* synthetic */ MicUpPresenter a;

        g(MicUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            com.yy.base.logger.m.d("FTMicUpMicUpPresenter", "requestCurrSongRepo error, code=%d, msg=%s", new Object[]{Long.valueOf(r2), r4});
        }

        public void b(@Nullable com.yy.hiyo.channel.plugins.micup.songrepo.g r3) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            if (r3 == null) goto L8;
            ((GamePreparePresenter) this.a.getPresenter(GamePreparePresenter.class)).S3().q(r3.b());
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(@Nullable com.yy.hiyo.channel.plugins.micup.songrepo.g r1) {
            b(r1);
        }
    }

    class h implements com.yy.appbase.common.f<Boolean> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.micup.songrepo.g a;
        final /* synthetic */ MicUpPresenter b;

        h(MicUpPresenter r1, com.yy.hiyo.channel.plugins.micup.songrepo.g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            com.yy.base.logger.m.d("FTMicUpMicUpPresenter", "openSongRepoSwitchPanel requestSwitchSongRepo error, code=%d, msg=%s", new Object[]{Long.valueOf(r2), r4});
        }

        public void b(@Nullable Boolean r3) {
            com.yy.base.logger.m.l("FTMicUpMicUpPresenter", "openSongRepoSwitchPanel requestSwitchSongRepo success, " + this.a, new Object[0]);
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(@Nullable Boolean r1) {
            b(r1);
        }
    }

    public MicUpPresenter() {
        this.r = new CopyOnWriteArrayList();
        this.s = new t();
        this.t = new t();
        this.y = new CopyOnWriteArrayList();
        this.z = new a(this);
        this.A = new b(this);
        this.B = new c(this);
        this.C = new e(this);
    }

    static /* synthetic */ void Af(MicUpPresenter r0, boolean r1) {
        r0.rf(r1);
    }

    static /* synthetic */ t Bf(MicUpPresenter r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c Cf(MicUpPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c Df(MicUpPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ void Ef(MicUpPresenter r0) {
        r0.cg();
    }

    static /* synthetic */ t Ff(MicUpPresenter r0) {
        return r0.i;
    }

    static /* synthetic */ CopyOnWriteArrayList Gf(MicUpPresenter r0) {
        return r0.y;
    }

    private void If() {
        if ("micup".equals(df().getGameInfo().getPluginId()) == true) goto L5;
        return;
    L5:
        getChannel().R2().kf(true, null);
    }

    private List<View> Jf() {
        YYImageView r0 = new YYImageView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        r0.setImageResource(R.drawable.ic_song_repo_switch);
        int r1 = w0.d(4.0f);
        r0.setPadding(r1, r1, r1, r1);
        r0.setOnClickListener(new com.yy.hiyo.channel.plugins.micup.impl.f(this));
        LinkedList r2 = new LinkedList();
        r2.add(r0);
        return r2;
    }

    private void Kf() {
        com.yy.hiyo.channel.plugins.micup.interfaces.o r0 = this.o;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    private com.yy.hiyo.channel.plugins.micup.bean.c Mf() {
        return yb().v0();
    }

    private com.yy.hiyo.channel.plugins.micup.interfaces.o Pf() {
        if (this.o != null) goto L6;
        r r0 = new r(getChannel().e());
        this.o = r0;
        r0.a(this);
    L6:
        return this.o;
    }

    private t<Map<Long, FacePoint>> Qf(Map<Long, Point> r7) {
        if (r7 == null) goto L11;
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<Long, Point>> r8 = r7.entrySet().iterator();
    L5:
        if (r8.hasNext() == false) goto L9;
        Map.Entry<Long, Point> r1 = r8.next();
        FacePoint r2 = new FacePoint();
        Point r3 = r1.getValue();
        long r4 = r1.getKey().longValue();
        if (r3 == null) goto L5;
        r2.set(r3.x, r3.y);
        r2.setWidth(w0.d(30.0f));
        r2.setHeight(w0.d(30.0f));
        r2.setType(1);
        r0.put(Long.valueOf(r4), r2);
        goto L5
    L9:
        this.t.q(r0);
    L11:
        return this.t;
    }

    private void Rf() {
        this.v = new f(this);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().G4(this.v);
        this.s.j(mo770getLifeCycleOwner(), this.C);
    }

    private void Sf() {
        Pf().init();
        com.yy.hiyo.channel.plugins.micup.songrepo.g r0 = Pf().c();
        if (r0 == null) goto L5;
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).S3().q(r0.b());
        return;
    L5:
        Pf().b(new g(this));
    }

    private /* synthetic */ void Uf(View r1) {
        Yf();
    }

    private /* synthetic */ void Vf(com.yy.hiyo.channel.plugins.micup.songrepo.g r3) {
        Pf().d(r3, new h(this, r3));
    }

    private /* synthetic */ void Wf(boolean r1) {
        if (r1 == false) goto L5;
        If();
        return;
    }

    private void Yf() {
        com.yy.base.logger.m.l("FTMicUpMicUpPresenter", "openSongRepoSwitchPanel", new Object[0]);
        dg(new com.yy.hiyo.channel.plugins.micup.impl.g(this));
        if (df() == null) goto L6;
        com.yy.hiyo.channel.plugins.micup.j.i(df().getRoomId(), 4);
        return;
    }

    private void Zf(String r3) {
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).play(r3);
    }

    private void bg() {
        if (this.v == null) goto L6;
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().t6(this.v);
        return;
    }

    private void cg() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.plugins.micup.common.a.a;
        r0.obj = new com.yy.hiyo.channel.plugins.micup.impl.h(this);
        Bundle r1 = new Bundle();
        r1.putString("room_id", df().getRoomId());
        r1.putBoolean("is_audience", Mf().m(com.yy.appbase.account.b.n()));
        r1.putInt("term", Mf().k());
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L5;
        int r2 = 5;
    L6:
        r1.putInt("role_type", r2);
        r0.setData(r1);
        v.r().v(r0);
        return;
    L5:
        r2 = 4;
        goto L6
    }

    private void dg(com.yy.hiyo.channel.plugins.micup.songrepo.b r3) {
        Pf().e(ef(), r3);
    }

    public static /* synthetic */ void tf(MicUpPresenter r0, View r1) {
        r0.Uf(r1);
    }

    public static /* synthetic */ void uf(MicUpPresenter r0, boolean r1) {
        r0.Wf(r1);
    }

    public static /* synthetic */ void vf(MicUpPresenter r0, com.yy.hiyo.channel.plugins.micup.songrepo.g r1) {
        r0.Vf(r1);
    }

    static /* synthetic */ List wf(MicUpPresenter r0) {
        return r0.r;
    }

    static /* synthetic */ t xf(MicUpPresenter r0) {
        return r0.i;
    }

    static /* synthetic */ t yf(MicUpPresenter r0, Map r1) {
        return r0.Qf(r1);
    }

    static /* synthetic */ void zf(MicUpPresenter r0, boolean r1) {
        r0.sf(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == true) goto L6;
        this.p = Of().getGamingContainer();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.p
    public void Fd(com.yy.hiyo.channel.plugins.micup.songrepo.g r2) {
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).S3().q(r2.b());
    }

    public void Hf(@NonNull com.yy.hiyo.channel.plugins.micup.interfaces.l r2) {
        this.y.add(r2);
    }

    public void Lf(int r5, com.yy.appbase.callback.b r6) {
        com.yy.base.logger.m.l("FTMicUpMicUpPresenter", "exitMicUp reason:%d", new Object[]{Integer.valueOf(r5)});
        com.yy.hiyo.channel.plugins.micup.bean.c r0 = Mf();
        if (r5 != 1) goto L5;
        int r1 = 2;
    L6:
        r0.r(r1);
        Kf();
        com.yy.hiyo.channel.plugins.micup.interfaces.i r2 = this.n;
        if (r2 == null) goto L9;
        r2.a(r5);
    L9:
        com.yy.hiyo.channel.plugins.micup.interfaces.n r3 = this.m;
        if (r3 == null) goto L12;
        r3.a(r5);
    L12:
        com.yy.hiyo.channel.plugins.micup.interfaces.e r4 = this.l;
        if (r4 == null) goto L15;
        r4.a(r5);
    L15:
        ViewGroup r7 = this.p;
        if (r7 == null) goto L18;
        r7.removeAllViews();
        this.p.setVisibility(8);
    L18:
        this.q = false;
        this.u = null;
        this.l = null;
        if (r5 != 0) goto L32;
        sf(true);
        rf(false);
        if (getMvpContext() != 0) goto L23;
    L25:
        com.yy.mediaservice.room.a r8 = getChannel().D3().N8();
        if (r8 == null) goto L30;
        ChannelPluginData r9 = getChannel().R2().yf();
        if (r9 == null) goto L30;
        r8.setSceneId(getChannel().q3(r9));
    L30:
        this.r.clear();
        this.m = null;
        this.n = null;
        return;
    L23:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L25;
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Gf("GAME_PREPARE");
        goto L25
    L32:
        return;
    L5:
        r1 = 3;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public void M5(boolean r4) {
        super.M5(r4);
        if (r4 == false) goto L8;
        com.yy.base.logger.m.l("FTMicUpMicUpPresenter", "mic up running :%b", new Object[]{Boolean.valueOf(Tf())});
        if (Tf() == true) goto L9;
        Xf(this.p, true, this.A, this.B);
        return;
    L9:
        return;
    }

    public t<Map<Long, FacePoint>> Nf() {
        return this.t;
    }

    protected RoomGameContainer Of() {
        if (this.x != null) goto L6;
        this.x = new RoomGameContainer(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L6:
        return this.x;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.j
    public void T4(com.yy.hiyo.channel.plugins.micup.interfaces.h r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.r.contains(r2) == true) goto L8;
        this.r.add(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
    public boolean Tc() {
        return !Tf();
    }

    public boolean Tf() {
        if (Mf() != null) goto L5;
    L7:
        return false;
    L5:
        if (Mf().j() != 1) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.j
    public void X5(int r4, Map<String, Object> r5) {
        if (r4 == 0) goto L5;
        if (r4 != 1) goto L21;
        if (r5 == null) goto L26;
        Object r6 = r5.get("audio");
        if ((r6 instanceof String) == false) goto L27;
        String r7 = (String) r6;
        if (p1.G(r7) == false) goto L28;
        Zf(r7);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L21:
        if (r4 != 2) goto L30;
        if (r5 == null) goto L31;
        this.s.n((Map) r5.get("seat"));
        return;
    L31:
        return;
    L30:
        return;
    L5:
        if (this.u != null) goto L8;
        com.yy.base.logger.m.d("FTMicUpMicUpPresenter", "onHandleEvent error!!!,messageId:%d, params:%s", new Object[]{Integer.valueOf(r4), r5});
        return;
    L8:
        long r0 = 0;
        if (r5 == null) goto L13;
        Object r8 = r5.get("uid");
        if ((r8 instanceof Long) == false) goto L13;
        r0 = ((Long) r8).longValue();
    L13:
        this.u.a(r0);
    }

    public void Xf(ViewGroup r1, boolean r2, com.yy.hiyo.channel.plugins.micup.interfaces.l r3, com.yy.hiyo.channel.plugins.micup.interfaces.d r4) {
        this.u = r4;
        yb().u0(r3, r2);
    }

    public void ag(@NonNull com.yy.hiyo.channel.plugins.micup.interfaces.l r2) {
        this.y.remove(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void eg() {
        ViewGroup r0 = this.p;
        if (r0 != null) goto L5;
    L21:
        com.yy.base.logger.m.l("FTMicUpMicUpPresenter", "startMicUp return!!! mainContainer:%s, hasSetUp:%b, state:%d", new Object[]{r0, Boolean.valueOf(this.q), Integer.valueOf(Mf().j())});
        return;
    L5:
        if (this.q == true) goto L21;
        com.yy.mediaservice.room.a r1 = getChannel().D3().N8();
        if (r1 == null) goto L10;
        r1.setSceneId(com.yy.hiyo.voice.base.c.f);
    L10:
        this.q = true;
        com.yy.base.logger.m.l("FTMicUpMicUpPresenter", "startMicUp...", new Object[0]);
        ViewGroup r2 = this.p;
        if (r2 == null) goto L13;
        r2.setVisibility(0);
        this.p.removeAllViews();
        androidx.constraintlayout.widget.b r3 = new androidx.constraintlayout.widget.b();
        RoomGameContainer r4 = Of();
        r3.l(r4);
        r3.I(R.id.gaming_container, "");
        r3.d(r4);
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) this.p.getLayoutParams();
        r5.leftMargin = 0;
        r5.rightMargin = 0;
        this.p.setLayoutParams(r5);
        LayoutInflater.from(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).inflate(R.layout.layout_micup_container_channel, this.p);
    L13:
        RoomData r6 = df();
        if (this.l != null) goto L16;
        this.l = new com.yy.hiyo.channel.plugins.micup.impl.e(r6, Mf());
    L16:
        this.l.e(this, getMvpContext());
        this.l.n((YYFrameLayout) this.p.findViewById(R.id.main_container));
        if (this.m != null) goto L19;
        o r7 = new o(r6, Mf());
        this.m = r7;
        r7.d(new d(this));
    L19:
        this.m.e(this, getMvpContext());
        this.m.l((YYFrameLayout) this.p.findViewById(R.id.seat_container));
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.j
    public void i6(com.yy.hiyo.channel.plugins.micup.interfaces.h r2) {
        this.r.remove(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        super.mo751if(r2);
        Rf();
        this.w = new n(getChannel());
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Pf(this.w);
        this.i.q(Boolean.FALSE);
        getChannel().T2().o2(this);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a jf(@Nullable GameInfo r1, @Nullable GameInfo r2) {
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r3 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a();
        r3.a = !Tf();
        return r3;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
    public boolean k9() {
        return !Tf();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    @SuppressLint({"colorParseUsage"})
    public void lf(long r3) {
        super.lf(r3);
        if (Tf() == true) goto L6;
        ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_mic_up));
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Gf("GAME_PREPARE");
        Xf(this.p, df().getGameInfo().isStarted(), this.A, this.B);
        ((MusicPlayerPresenter) getPresenter(MusicPlayerPresenter.class)).jg(false);
        Sf();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("FTMicUpMicUpPresenter", "on destroy", new Object[0]);
        Lf(0, null);
        RoomGameContainer r0 = this.x;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        bg();
        getChannel().T2().Q6(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r6) {
        h1 r0 = getChannel().T2();
        int r1 = getChannel().T2().Eb(com.yy.appbase.account.b.n());
        if (r1 >= 1) goto L5;
    L9:
        boolean r2 = r0.X1(com.yy.appbase.account.b.n());
        t<List<View>> r7 = ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Ma();
        if (r2 == false) goto L12;
        r7.q(Jf());
        return;
    L12:
        r7.q(null);
        return;
    L5:
        if (r0.Qe() == true) goto L9;
        if (r0.u(r1) == false) goto L9;
        getChannel().R2().kf(true, null);
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
    public boolean r9() {
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.j
    public com.yy.hiyo.channel.plugins.micup.interfaces.a s0() {
        return yb().s0();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NonNull View r2) {
        super.ta(r2);
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        RoomGameContainer r0 = Of();
        this.x = r0;
        ((YYPlaceHolderView) r2).c(r0);
        this.x.setPresenter(this);
        Of().setPreparePresenter((GamePreparePresenter) getPresenter(GamePreparePresenter.class));
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.j
    public com.yy.hiyo.channel.plugins.micup.interfaces.i yb() {
        if (this.n != null) goto L6;
        k r0 = new k(getChannel(), df());
        this.n = r0;
        r0.t0(this.z);
    L6:
        return this.n;
    }
}
