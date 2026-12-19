package com.yy.hiyo.channel.plugins.voiceroom.common.game;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    @MainThread
    void a(@NonNull GameInfo r1, long r2, long r4);

    @MainThread
    void b(@NonNull GameInfo r1);

    @MainThread
    void c(@Nullable GameInfo r1, int r2, String r3);
}
