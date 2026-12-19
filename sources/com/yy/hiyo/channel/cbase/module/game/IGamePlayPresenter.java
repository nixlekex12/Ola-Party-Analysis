package com.yy.hiyo.channel.cbase.module.game;

import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.gamemode.GameMvp;
import com.yy.hiyo.game.base.gamemode.a;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IGamePlayPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements GameMvp.IPresenter {
    public IGamePlayPresenter() {
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void exit3DGame(String r1, n r2, int r3) {
        a.a(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void gen3dAvatarAndScene() {
        a.b(this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
        return a.c(this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1) {
        return a.d(this, r1);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void getRoleState(long r1, long r3, IAppCallGameCallback r5) {
        a.f(this, r1, r3, r5);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return a.g(this, r1);
    }

    public abstract void hd(@NotNull AppNotifyGameDefine r1, @Nullable Object r2);

    public abstract void jf(@NotNull String r1, @NotNull AppNotifyGameDefine r2, @NotNull IAppCallGameCallback r3);

    public abstract void kf(boolean r1, long r2);

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void onBackKeyPressed() {
        a.h(this);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void openDiyPage() {
        a.i(this);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void openPhotoMode() {
        a.j(this);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void openPvp() {
        a.k(this);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void openVirtual() {
        a.l(this);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void playAction(long r1, long r3, int r5) {
        a.m(this, r1, r3, r5);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void pvpVoucherChange() {
        a.n(this);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ void start3DGame(e0 r1, YYFrameLayout r2, GameInfo r3, int r4, String r5) {
        a.o(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* synthetic */ boolean startGame(YYFrameLayout r1, GameInfo r2, String r3, String r4, String r5) {
        return a.p(this, r1, r2, r3, r4, r5);
    }
}
