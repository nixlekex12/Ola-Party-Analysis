package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.InteractiveGameContext;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.barrage.WorldFightingBarragePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.gitft.WorldFightingGiftPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.reportgamestate.WorldFightingReportGameStatePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.seat.WorldFightingSeatPresenter;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WorldFightingFuncPresenter extends BaseChannelPresenter<b, InteractiveGameContext> implements com.yy.hiyo.game.service.callback.interactiveGame.b {
    public WorldFightingFuncPresenter() {
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.b
    public void F5(@Nullable Object r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        ((WorldFightingBarragePresenter) getPresenter(WorldFightingBarragePresenter.class)).F5(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.b
    public void Ld(@Nullable Object r2) {
        ((WorldFightingReportGameStatePresenter) getPresenter(WorldFightingReportGameStatePresenter.class)).Ld(r2);
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.b
    public void N6() {
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).k7(new WorldFightingFuncPresenter$randomMatch$1(this));
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.b
    public void P9(@NotNull IComGameCallAppCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        ((WorldFightingGiftPresenter) getPresenter(WorldFightingGiftPresenter.class)).P9(r2);
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.b
    public void Q8() {
        k.w(this, new WorldFightingFuncPresenter$openInvitePanel$1(this));
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.b
    public void S7(@NotNull IComGameCallAppCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        ((WorldFightingSeatPresenter) getPresenter(WorldFightingSeatPresenter.class)).S7(r2);
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.b
    public void X4(@NotNull final IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).vl(new WorldFightingFuncPresenter$cancelMatch$1(r3));
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.b
    public void xb(@Nullable Object r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        ((WorldFightingGiftPresenter) getPresenter(WorldFightingGiftPresenter.class)).xb(r2, r3);
    }
}
