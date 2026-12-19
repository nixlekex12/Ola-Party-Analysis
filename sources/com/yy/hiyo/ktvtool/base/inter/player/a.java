package com.yy.hiyo.ktvtool.base.inter.player;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.ktvtool.base.callback.b;
import com.yy.hiyo.ktvtool.base.callback.c;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void pause();

    void play(@NonNull String r1, @Nullable c r2);

    void play(@NonNull String r1, @Nullable c r2, long r3);

    void registerKTVPanelUICallback(b r1);

    void resume();

    void stop();
}
