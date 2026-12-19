package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.game.base.gamemode.GameMvp;

/* JADX INFO: loaded from: classes7.dex */
public class GameViewContainer extends YYFrameLayout implements GameMvp.IView {
    private GameMvp.IPresenter a;

    public GameViewContainer(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setPresenter(GameMvp.IPresenter r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IView, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((GameMvp.IPresenter) r1);
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IView, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
