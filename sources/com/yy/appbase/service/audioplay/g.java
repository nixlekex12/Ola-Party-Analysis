package com.yy.appbase.service.audioplay;

import android.app.Activity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface g extends com.hgrouter.service.b {
    void CA();

    void E9(@Nullable f r1);

    int P2();

    void S8(@Nullable f r1);

    void X9(int r1);

    boolean isPlaying();

    void m8(boolean r1, @NotNull Activity r2);

    int my();

    void pause();

    void play(@Nullable String r1);

    void release();

    void resume();

    void seekTo(int r1);

    void stop();

    @Nullable
    String zf();
}
