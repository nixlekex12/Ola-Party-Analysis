package com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.game.base.bean.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends com.yy.hiyo.mvp.base.e {
    @NotNull
    LiveData<Boolean> C0();

    @NotNull
    LiveData<GameInfo> V();

    void m5();

    void showGameRule(@Nullable GameInfo r1);
}
