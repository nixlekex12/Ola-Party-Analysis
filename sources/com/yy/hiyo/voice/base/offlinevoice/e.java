package com.yy.hiyo.voice.base.offlinevoice;

import android.content.Context;
import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface e {
    @NotNull
    View a(@NotNull Context r1);

    void b(boolean r1, boolean r2, @NotNull String r3);

    @NotNull
    View d(@NotNull Context r1, @NotNull VoiceScene r2);

    void destroy();

    void f(@NotNull String r1);

    void h(@NotNull b r1);

    @NotNull
    View j(@NotNull Context r1, boolean r2);

    void stop();
}
