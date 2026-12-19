package com.yy.hiyo.channel.cbase.publicscreen.callback;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface c extends j {
    void Je(@NotNull String r1, @Nullable String r2, @Nullable String r3, long r4, @NotNull String r6, @Nullable BaseImMsg r7);

    @Nullable
    com.yy.hiyo.channel.base.service.j getChannel();

    void onDestroy();
}
