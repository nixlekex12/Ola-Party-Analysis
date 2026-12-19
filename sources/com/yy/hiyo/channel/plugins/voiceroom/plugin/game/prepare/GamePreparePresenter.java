package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.model.bean.RoomInfo;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GamePreparePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.seat.h, j1, t {
    private com.yy.hiyo.channel.component.seat.bean.a h;
    private androidx.lifecycle.t<Integer> i;
    private androidx.lifecycle.t<GameInfo> j;
    private androidx.lifecycle.t<String> k;
    private androidx.lifecycle.t<List<View>> l;
    private com.yy.hiyo.channel.component.seat.h.a m;
    private androidx.lifecycle.t<String> n;
    private androidx.lifecycle.t<Boolean> o;
    private androidx.lifecycle.t<Boolean> p;
    private com.yy.hiyo.channel.plugins.voiceroom.common.game.c q;
    private androidx.lifecycle.t<Boolean> r;
    private d1.m s;
    private u t;
    private final com.yy.base.event.kvo.helper.a u;

    class a implements u {
        final /* synthetic */ GamePreparePresenter a;

        a(GamePreparePresenter r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.game.service.callback.u
        public void j2(GameInfoSource r3, List<GameInfo> r4) {
            if (com.yy.base.utils.r.f(r4) == false) goto L5;
            return;
        L5:
            if (GameInfoSource.VOICE_ROOM != r3) goto L27;
            Iterator<GameInfo> r5 = r4.iterator();
        L8:
            if (r5.hasNext() == false) goto L14;
            GameInfo r6 = r5.next();
            if (r6 == null) goto L8;
            if (GamePreparePresenter.qf(this.a).equals(r6.gid) == false) goto L8;
            GamePreparePresenter.rf(this.a).q(r6);
            com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "onGameInfoChanged %s", new Object[]{r6});
            ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).removeGameInfoListener(GamePreparePresenter.sf(this.a));
        L14:
            GameInfo r7 = (GameInfo) GamePreparePresenter.rf(this.a).f();
            if (r7 != null) goto L17;
            return;
        L17:
            if (p1.k(r7.gid, GamePreparePresenter.qf(this.a)) == true) goto L29;
            GamePreparePresenter.rf(this.a).q(null);
            return;
        L29:
            return;
        }
    }

    class b implements d1.m {
        final /* synthetic */ GamePreparePresenter a;

        b(GamePreparePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onMemberListChanged(String r1, ArrayList r2) {
            f1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public void onMyRoleChanged(String r3, int r4) {
            androidx.lifecycle.t r5 = GamePreparePresenter.tf(this.a);
            if (this.a.getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L5;
        L8:
            boolean r6 = true;
        L9:
            r5.q(Boolean.valueOf(r6));
            GamePreparePresenter.uf(this.a);
            return;
        L5:
            if (this.a.getChannel().t3().N() == true) goto L8;
            r6 = false;
            goto L9
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onRoleChanged(String r1, long r2, int r4) {
            f1.c(this, r1, r2, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
            f1.d(this, r1, r3);
        }
    }

    public GamePreparePresenter() {
        this.h = new com.yy.hiyo.channel.component.seat.bean.a();
        this.i = new com.yy.hiyo.channel.component.seat.d();
        this.j = new com.yy.hiyo.channel.component.seat.d();
        this.k = new com.yy.hiyo.channel.component.seat.d();
        this.l = new androidx.lifecycle.t();
        this.n = new com.yy.hiyo.channel.component.seat.d();
        this.o = new com.yy.hiyo.channel.component.seat.d();
        this.p = new com.yy.hiyo.channel.component.seat.d();
        this.r = new com.yy.hiyo.channel.component.seat.d();
        this.t = new a(this);
        this.u = new com.yy.base.event.kvo.helper.a(this);
    }

    private /* synthetic */ void Af(Boolean r4) {
        if (r4.booleanValue() == false) goto L5;
        com.yy.hiyo.channel.component.seat.bean.a r5 = this.h;
        Pair r0 = new Pair(Boolean.TRUE, "READIED");
    L6:
        r5.n(r0);
        return;
    L5:
        r5 = this.h;
        r0 = new Pair(Boolean.TRUE, "JOINED");
        goto L6
    }

    private /* synthetic */ void Bf(Object r3) {
        if ((r3 instanceof w1) == true) goto L5;
        return;
    L5:
        if (((w1) r3).b() <= 0) goto L9;
        this.q.changeReady(true, new g(this));
        return;
    }

    private /* synthetic */ void Cf(Boolean r4) {
        if (r4.booleanValue() == false) goto L6;
        this.h.n(new Pair(Boolean.TRUE, "JOINED"));
        return;
    }

    private static /* synthetic */ void Df(Boolean r2) {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "startPlay onResponse %b", new Object[]{r2});
    }

    private /* synthetic */ void Ef() {
        this.u.d(df().getRoomInfo());
        getChannel().T2().o2(this);
    }

    private /* synthetic */ void Ff(Boolean r4) {
        if (r4.booleanValue() == false) goto L6;
        this.h.n(new Pair(Boolean.TRUE, "READIED"));
        return;
    }

    private void Hf(Pair<Boolean, String> r6) {
        byte r0 = 1;
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "onGuestAction %s", new Object[]{r6.toString()});
        String r1 = (String) r6.second;
        r1.hashCode();
        switch(r1.hashCode()) {
            case -2101200055: goto L13;
            case 2252048: goto L10;
            case 1798396242: goto L6;
            default: goto L4;
        };
    L4:
        r0 = -1;
    L16:
        switch(r0) {
            case 0: goto L23;
            case 1: goto L20;
            case 2: goto L18;
            default: goto L28;
        };
    L18:
        this.q.changeReady(false, new e(this));
        SeatTrack.INSTANCE.cancelReadyClick(e(), vf());
        return;
    L23:
        Jf();
        SeatTrack.INSTANCE.upReadyClick(e(), vf());
        return;
    L28:
        return;
    L20:
        if (((Boolean) r6.first).booleanValue() == false) goto L22;
        ((SeatPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(SeatPresenter.class)).a9(-1, new d(this));
        SeatTrack.INSTANCE.downJoinClick(e(), vf());
        return;
    L22:
        ToastUtils.q(getContext(), x0.k(R.string.short_tips_seat_full), 0);
        return;
    L6:
        if (r1.equals("READIED") == false) goto L4;
        r0 = 2;
        goto L16
    L10:
        if (r1.equals("INIT") == true) goto L16;
    L13:
        if (r1.equals("JOINED") == false) goto L4;
        r0 = 0;
        goto L16
    }

    private void If(Pair<Boolean, String> r6) {
        byte r0 = 1;
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "onOwnerAction %s", new Object[]{r6.toString()});
        String r1 = (String) r6.second;
        r1.hashCode();
        switch(r1.hashCode()) {
            case -2101200055: goto L13;
            case 2252048: goto L10;
            case 1798396242: goto L6;
            default: goto L4;
        };
    L4:
        r0 = -1;
    L17:
        switch(r0) {
            case 0: goto L23;
            case 1: goto L22;
            case 2: goto L20;
            default: goto L27;
        };
    L22:
        ToastUtils.k(getContext(), R.string.short_tips_not_all_ready, 0);
        return;
    L23:
        Jf();
        return;
    L27:
        return;
    L20:
        if (((Boolean) r6.first).booleanValue() == false) goto L22;
        this.q.startPlay(new c());
        SeatTrack.INSTANCE.startGameClick(e(), vf());
        return;
    L6:
        if (r1.equals("READIED") == false) goto L4;
        r0 = 2;
        goto L17
    L10:
        if (r1.equals("INIT") == true) goto L17;
    L13:
        if (r1.equals("JOINED") == false) goto L4;
        r0 = 0;
        goto L17
    }

    private void Jf() {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "onReady", new Object[0]);
        this.q.changeReady(true, com.yy.hiyo.mvp.base.callback.c.d(this, new f(this)));
    }

    private void Lf() {
        Qf(getChannel().T2().d6(), getChannel().T2().Ee(), this.h.r());
    }

    private void Mf(String r5) {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "setData gameId: %s", new Object[]{r5});
        this.h.q(null);
        if (com.yy.base.utils.r.e(r5) == true) goto L6;
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).addGameInfoListener(this.t, true);
        return;
    }

    private void Qf(List<Long> r2, List<Long> r3, boolean r4) {
        if (this.q.b() == false) goto L19;
        if (r4 == false) goto L6;
        return;
    L6:
        if (Kf() != null) goto L8;
        return;
    L8:
        if (Kf().f() != null) goto L10;
        return;
    L10:
        if (this.h.f() == null) goto L12;
        String r5 = (String) this.h.f().second;
    L14:
        if (p1.k("FAIL", r5) == false) goto L16;
        return;
    L16:
        if (isDestroyed() == true) goto L24;
        Rf(r2, r3);
        return;
    L24:
        return;
    L12:
        r5 = "";
        goto L14
    }

    private void Rf(List<Long> r10, List<Long> r11) {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "updateActionEnable isManager %s, isDestroyed: %b, uid: %s, status: %s, is", new Object[]{Boolean.valueOf(t1()), Boolean.valueOf(isDestroyed()), r10, r11});
        if (isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("FTVoiceRoomGame GamePreparePresenter", "updateActionEnable isDestroyed presenter 被销毁了", new Object[0]);
        return;
    L6:
        String r5 = "JOINED";
        if (t1() == false) goto L14;
        boolean r12 = yf();
        boolean r13 = e0.b(getChannel().T2().H(com.yy.appbase.account.b.n()));
        com.yy.hiyo.channel.component.seat.bean.a r0 = this.h;
        Boolean r2 = Boolean.valueOf(r12);
        if (r12 == false) goto L11;
    L10:
        r5 = "READIED";
    L13:
        r0.n(new Pair(r2, r5));
        return;
    L11:
        if (r13 == false) goto L13;
    L14:
        boolean r1 = xf(r10, r11);
        int r14 = r10.indexOf(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r14 <= 0) goto L20;
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "在座位%s上，是否可以操作:%s", new Object[]{Integer.valueOf(r14), Boolean.valueOf(r1)});
        com.yy.hiyo.channel.component.seat.bean.a r3 = this.h;
        Boolean r4 = Boolean.valueOf(r1);
        if (e0.b(r11.get(r14).longValue()) == false) goto L19;
        r5 = "READIED";
    L19:
        r3.n(new Pair(r4, r5));
        return;
    L20:
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "不在座位上，是否可以操作:%s", new Object[]{Boolean.valueOf(r1)});
        this.h.n(new Pair(Boolean.valueOf(r1), "INIT"));
    }

    private FragmentActivity getContext() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
    }

    public static /* synthetic */ void jf(Boolean r0) {
        Df(r0);
    }

    public static /* synthetic */ void kf(GamePreparePresenter r0) {
        r0.Ef();
    }

    public static /* synthetic */ void lf(GamePreparePresenter r0, Boolean r1) {
        r0.Af(r1);
    }

    public static /* synthetic */ void mf(GamePreparePresenter r0, Object r1) {
        r0.Bf(r1);
    }

    public static /* synthetic */ void nf(GamePreparePresenter r0, Boolean r1) {
        r0.Ff(r1);
    }

    public static /* synthetic */ void pf(GamePreparePresenter r0, Boolean r1) {
        r0.Cf(r1);
    }

    static /* synthetic */ String qf(GamePreparePresenter r0) {
        return r0.vf();
    }

    static /* synthetic */ androidx.lifecycle.t rf(GamePreparePresenter r0) {
        return r0.j;
    }

    static /* synthetic */ u sf(GamePreparePresenter r0) {
        return r0.t;
    }

    private boolean t1() {
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
    L9:
        return false;
    L7:
        if (getChannel().T2().X1(com.yy.appbase.account.b.n()) == false) goto L9;
        return true;
    }

    static /* synthetic */ androidx.lifecycle.t tf(GamePreparePresenter r0) {
        return r0.r;
    }

    static /* synthetic */ void uf(GamePreparePresenter r0) {
        r0.Lf();
    }

    private String vf() {
        return df().getRoomGame().getPluginId();
    }

    private boolean xf(List<Long> r10, List<Long> r11) {
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L19;
        int r0 = r10.size();
        int r3 = 0;
    L5:
        if (r3 >= r0) goto L18;
        if (r10.get(r3).longValue() != 0) goto L17;
        if (e0.c(r11.get(r3).longValue()) == true) goto L17;
        if (getChannel().T2().u(r3 + 1) == false) goto L16;
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L16;
        if (getChannel().t3().N() == false) goto L17;
    L16:
        return true;
    L17:
        r3 = r3 + 1;
        goto L5
    L18:
        return false;
    L19:
        return true;
    }

    private boolean yf() {
        GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(vf());
        if (r0 == null) goto L24;
        int r1 = r0.getMinPlayerCount();
        int r4 = com.yy.base.utils.r.t(df().getSeatData().getSeatUidsList());
        int r5 = com.yy.base.utils.r.t(getChannel().T2().Ee());
        int r6 = 0;
        int r7 = 0;
    L5:
        if (r6 >= r4) goto L17;
        long r8 = getChannel().T2().d6().get(r6).longValue();
        if (r6 >= r5) goto L9;
        long r12 = getChannel().T2().Ee().get(r6).longValue();
    L11:
        if (r8 <= 0) goto L16;
        if (e0.b(r12) == false) goto L15;
        r7 = r7 + 1;
        goto L16
    L15:
        boolean r9 = false;
    L18:
        com.yy.base.featurelog.d.b("FTVoiceRoom", "seat user is all ready:%b, ready count:%d, min player count:%d", new Object[]{Boolean.valueOf(r9), Integer.valueOf(r7), Integer.valueOf(r1)});
        if (r9 == false) goto L22;
        if (r7 < r1) goto L22;
        return true;
    L22:
        return false;
    L16:
        r6 = r6 + 1;
        goto L5
    L9:
        r12 = 0;
        goto L11
    L17:
        r9 = true;
        goto L18
    L24:
        com.yy.base.featurelog.d.a("FTVoiceRoom", "游戏id：%s 的信息为空，未准备状态。", new Object[]{vf()});
        return false;
    }

    private boolean zf(String r3) {
        PrepareStatusPresenter r0 = (PrepareStatusPresenter) getPresenter(PrepareStatusPresenter.class);
        if (r0.kf(r3) == true) goto L5;
    L7:
        return false;
    L5:
        if (r0.lf(r3) == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public boolean A5() {
        return df().isInAssistGame();
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public LiveData<Boolean> C0() {
        return this.r;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public void Ce() {
        if (this.h.f() != null) goto L5;
        return;
    L5:
        if (t1() == false) goto L7;
        If(this.h.f());
        return;
    L7:
        Hf(this.h.f());
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public boolean E8() {
        return df().isInChessGame();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NonNull com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == true) goto L6;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.b(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public void G9() {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "quitGameMode", new Object[0]);
        getChannel().R2().Dc(null);
    }

    public void Gf(String r5) {
        if (zf(r5) == true) goto L5;
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "destroy GamePreparePresenter ui", new Object[0]);
        this.o.q(Boolean.FALSE);
        return;
    L5:
        if ("GAME_LOADING".equals(r5) == false) goto L9;
        com.yy.hiyo.channel.component.seat.bean.a r6 = Kf();
        Pair r0 = new Pair(Boolean.FALSE, "LOADING");
    L7:
        r6.n(r0);
    L18:
        Boolean r7 = Boolean.TRUE;
        if ((!r7.equals(this.o.f())) == true) goto L21;
        SeatTrack.INSTANCE.reportGameRulePanelShow(((PrepareStatusPresenter) getPresenter(PrepareStatusPresenter.class)).df().getRoomId());
    L21:
        this.o.q(r7);
        return;
    L9:
        if ("GAME_FAIL".equals(r5) == false) goto L12;
        r6 = Kf();
        r0 = new Pair(Boolean.FALSE, "FAIL");
        goto L7
    L12:
        if ("GAME_NOT_SUPPORT".equals(r5) == false) goto L14;
    L17:
        Kf().n(new Pair(Boolean.FALSE, "NOT_SUPPORT"));
        wf().n(x0.k(R.string.short_tips_game_not_compat));
        goto L18
    L14:
        if (this.q.b() == false) goto L17;
        Kf().n(new Pair(Boolean.FALSE, "INIT"));
        Qf(getChannel().T2().d6(), getChannel().T2().Ee(), false);
        goto L18
    }

    public com.yy.hiyo.channel.component.seat.bean.a Kf() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public androidx.lifecycle.t<List<View>> Ma() {
        return this.l;
    }

    public void Nf(int r4) {
        if (this.i.f() != null) goto L5;
    L6:
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "setGameProgress %d", new Object[]{Integer.valueOf(r4)});
        this.i.q(Integer.valueOf(r4));
        return;
    L5:
        if (this.i.f().equals(Integer.valueOf(r4)) == false) goto L6;
    }

    public void Of(com.yy.hiyo.channel.component.seat.h.a r1) {
        this.m = r1;
    }

    public void Pf(@NonNull com.yy.hiyo.channel.plugins.voiceroom.common.game.c r1) {
        this.q = r1;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public androidx.lifecycle.t<String> S3() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public LiveData<Boolean> S9() {
        return this.o;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public LiveData<GameInfo> V() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public boolean X6() {
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r0 = ((AbsPluginPresenter) getPresenter(AbsPluginPresenter.class)).jf(null, null);
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
    L9:
        return false;
    L7:
        if (r0.a == false) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public LiveData<Integer> Ya() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NonNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        super.mo751if(r4);
        this.q = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.a(getChannel());
        this.s = new b(this);
        getChannel().t3().Na(this.s);
        androidx.lifecycle.t<Boolean> r5 = this.r;
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        r5.q(Boolean.valueOf(r0));
        z.i().p(com.yy.appbase.notify.a.v, this);
        return;
    L5:
        if (getChannel().t3().N() == true) goto L8;
        r0 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public LiveData<Boolean> ke() {
        return this.p;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public /* bridge */ /* synthetic */ LiveData md() {
        return Kf();
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public void nb() {
        SeatTrack.INSTANCE.panelCloseClick(e(), vf());
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        if (r2.a != com.yy.appbase.notify.a.v) goto L6;
        ye();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePreparePresenter", "onDestroy", new Object[0]);
        this.u.a();
        getChannel().T2().Q6(this);
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).removeGameInfoListener(this.t);
        z.i().t(com.yy.appbase.notify.a.v, this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@NonNull com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "mode", sourceClass = RoomInfo.class)
    public void onRoomModeChanged(com.yy.base.event.kvo.b r1) {
        Mf(vf());
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r2) {
        Lf();
        if (Boolean.valueOf(t1()).equals(this.p.f()) == true) goto L6;
        this.p.q(Boolean.valueOf(t1()));
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public void showGameRule(GameInfo r2) {
        com.yy.hiyo.channel.component.seat.h.a r0 = this.m;
        if (r0 == null) goto L5;
        r0.showGameRule(r2);
    L5:
        SeatTrack.INSTANCE.reportGameRuleBtnClick(e());
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public int td() {
        return 8;
    }

    public androidx.lifecycle.t<String> wf() {
        return this.n;
    }

    @Override // com.yy.hiyo.channel.component.seat.h
    public void ye() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(AbsPluginPresenter.class) == false) goto L9;
        ((AbsPluginPresenter) getPresenter(AbsPluginPresenter.class)).pf();
        return;
    }
}
