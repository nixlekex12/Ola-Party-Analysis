package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame;

import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.WorldFightingFuncPresenter;
import com.yy.hiyo.mvp.base.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class InteractiveGameFuncPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, InteractiveGameContext> implements com.yy.hiyo.game.service.callback.interactiveGame.a {
    public InteractiveGameFuncPresenter() {
    }

    @Override // com.yy.hiyo.game.service.callback.interactiveGame.a
    @NotNull
    public com.yy.hiyo.game.service.callback.interactiveGame.b Pa() {
        e r0 = getPresenter(WorldFightingFuncPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(WorldFighti…uncPresenter::class.java)");
        return (com.yy.hiyo.game.service.callback.interactiveGame.b) r0;
    }
}
