package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameGoldChangeBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.config.GameCommonConfig;
import com.yy.hiyo.game.base.config.GameCommonConfigData;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.wrapper.ComponentGameWrapper;
import com.yy.hiyo.game.service.IGameService;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class GamePlayPresenter extends AbsGamePlayPresenter {
    private d1.m x;

    class a implements d1.m {
        final /* synthetic */ GamePlayPresenter a;

        a(GamePlayPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onMemberListChanged(String r1, ArrayList r2) {
            f1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public void onMyRoleChanged(String r1, int r2) {
            this.a.Gf();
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

    class b implements com.yy.hiyo.game.service.callback.m {
        final /* synthetic */ String a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ YYFrameLayout c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ HashMap h;
        final /* synthetic */ GamePlayPresenter i;

        b(GamePlayPresenter r1, String r2, GameInfo r3, YYFrameLayout r4, String r5, String r6, String r7, String r8, HashMap r9) {
            this.i = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
        }

        @Override // com.yy.hiyo.game.service.callback.m
        public void a(GameInfo r12, com.yy.hiyo.game.service.bean.j r13) {
            com.yy.base.logger.m.l("FTVoiceRoom Game GamePlayPresenter", "last room game leave callback " + this.a, new Object[0]);
            if (this.i.Af() != null) goto L5;
            return;
        L5:
            if (this.i.vf() == null) goto L13;
            GameInfo r14 = this.b;
            if (r14 == null) goto L9;
            String r15 = r14.gid;
        L10:
            this.i.vf().startGame(this.c, this.b, this.d, this.e, this.i.getRoomGameBridge(), this.f, this.g, GamePlayPresenter.Uf(this.i, r15), GamePlayPresenter.Vf(this.i, r15), this.h);
            return;
        L9:
            r15 = "";
            goto L10
        }
    }

    public GamePlayPresenter() {
    }

    public static /* synthetic */ void Tf(GamePlayPresenter r0, com.yy.hiyo.game.service.callback.m r1, GameInfo r2, com.yy.hiyo.game.service.bean.j r3) {
        r0.ag(r1, r2, r3);
    }

    static /* synthetic */ boolean Uf(GamePlayPresenter r0, String r1) {
        return r0.Yf(r1);
    }

    static /* synthetic */ boolean Vf(GamePlayPresenter r0, String r1) {
        return r0.Zf(r1);
    }

    private boolean Yf(String r4) {
        if (p1.G(r4) == false) goto L16;
        int r0 = B();
        if (r0 != 1) goto L14;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_COMMON_CONFIG);
        if ((r1 instanceof GameCommonConfig) == false) goto L18;
        GameCommonConfigData r2 = ((GameCommonConfig) r1).mGameCommonConfigData;
        if (r2 != null) goto L11;
        return false;
    L11:
        if (r2.getBaseRoomTransBgGame().contains(r4) == false) goto L20;
        return true;
    L20:
        return false;
    L18:
        return false;
    L14:
        if (r0 != 102) goto L21;
        return true;
    L21:
        return false;
    L16:
        return false;
    }

    private boolean Zf(String r2) {
        if (p1.G(r2) == true) goto L5;
        return false;
    L5:
        if (B() != 102) goto L10;
        return true;
    L10:
        return false;
    }

    private /* synthetic */ void ag(com.yy.hiyo.game.service.callback.m r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        Pf(null);
        if (r2 == null) goto L6;
        r2.a(r3, r4);
        return;
    }

    @Nullable
    public CocoViewBean Wf(String r2) {
        return wf().b(r2);
    }

    public GameInnerStatus Xf() {
        return xf();
    }

    public void bg(GameGoldChangeBean r2) {
        yf().a(r2);
    }

    public void cg(long r2, AppNotifyGameDefine r4, Object r5) {
        if (vf() == null) goto L6;
        vf().appNotifyGame(r2, r4, r5);
        return;
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void exitGame(final com.yy.hiyo.game.service.callback.m r4) {
        if (vf() != null) goto L5;
    L7:
        if (r4 == null) goto L9;
        r4.a(null, null);
    L9:
        com.yy.base.featurelog.d.a("FTVoiceRoom", "exit game error,no wrapper!!!", new Object[0]);
    L10:
        wf().a();
        Qf(null);
        return;
    L5:
        if (vf().isPlayingRoomGame(e()) == false) goto L7;
        vf().exitGame(new b0(this, r4));
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.a.InterfaceC1667a
    public void hd(AppNotifyGameDefine r3, Object r4) {
        cg(((IGameService) ServiceManagerProxy.d().U(IGameService.class)).WL().Fc(), r3, r4);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.AbsGamePlayPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        super.mo751if(r2);
        this.x = new a(this);
        getChannel().t3().Na(this.x);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public boolean isGaming() {
        if (ServiceManagerProxy.d() == null) goto L14;
        com.yy.hiyo.game.service.f r0 = (com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class);
        if (r0 != null) goto L7;
        return false;
    L7:
        if (r0.isPlaying() == true) goto L9;
        return false;
    L9:
        if (com.yy.base.utils.r.k(r0.qw().gid, df().getRoomGame().getId()) == true) goto L11;
        return false;
    L11:
        if (r0.qw().getGameMode() != 8) goto L18;
        return true;
    L18:
        return false;
    L14:
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter
    public void jf(@NonNull String r2, @NonNull AppNotifyGameDefine r3, @NonNull IAppCallGameCallback r4) {
        if (vf() == null) goto L6;
        vf().appCallGameWithCallback(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter
    public void kf(boolean r1, long r2) {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.AbsGamePlayPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void registerGameLifecycle(com.yy.hiyo.game.service.protocol.c r3) {
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(r3);
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public boolean startGame(YYFrameLayout r24, GameInfo r25, String r26, String r27, String r28) {
        String r2 = "";
        if (vf() != null) goto L5;
    L6:
        Pf(new ComponentGameWrapper(ServiceManagerProxy.d()));
    L7:
        HashMap<String, Integer> r10 = new HashMap();
        EnterParam r6 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7();     // Catch: Exception -> L15
        String r7 = (String) r6.extra.get("game_extend");     // Catch: Exception -> L15
    L13:
        e = e;
    L17:
        com.yy.base.logger.m.l("FTVoiceRoom Game GamePlayPresenter", "startGame, ex:%s", new Object[]{e});
    L18:
        String r19 = r7;
        Qf(r25);
        com.yy.hiyo.game.service.f r0 = (com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class);
        com.yy.hiyo.game.service.bean.j r1 = r0.Xj();
        if ((r1 instanceof com.yy.hiyo.game.service.bean.f) == false) goto L26;
        String r5 = r1.getPlayerSessionId();
        if (p1.E(r5) == false) goto L23;
    L27:
        if (r25 == null) goto L30;
        r2 = r25.gid;
    L30:
        return vf().startGame(r24, r25, r27, r26, getRoomGameBridge(), r28, r19, Yf(r2), Zf(r2), r10);
    L23:
        if (r5.equals(r26) == true) goto L27;
        com.yy.base.logger.m.l("FTVoiceRoom Game GamePlayPresenter", "wating last room game exit, last room " + r5, new Object[0]);
        r0.eM(new b(this, r5, r25, r24, r27, r26, r28, r19, r10));
        return false;
    L26:
        com.yy.base.logger.m.l("FTVoiceRoom Game GamePlayPresenter", "current playing game context is null", new Object[0]);
        goto L27
    L10:
        if (((Integer) r6.getExtra("first_ent_type", 0)).intValue() == 0) goto L18;
        r10.put("first_ent_type", (Integer) r6.getExtra("first_ent_type", 0));     // Catch: Exception -> L13
        r10.put("second_ent_type", (Integer) r6.getExtra("second_ent_type", 0));     // Catch: Exception -> L13
        r10.put("third_ent_type", (Integer) r6.getExtra("third_ent_type", 0));     // Catch: Exception -> L13
        r6.setExtra("first_ent_type", 0);     // Catch: Exception -> L13
    L15:
        e = e;
        r7 = "";
        goto L17
    L5:
        if ((vf() instanceof ComponentGameWrapper) == true) goto L7;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void unRegisterGameLifecycle(com.yy.hiyo.game.service.protocol.c r3) {
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).unRegisterGameLifecycle(r3);
    }
}
