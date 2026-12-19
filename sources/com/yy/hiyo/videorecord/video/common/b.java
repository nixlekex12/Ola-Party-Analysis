package com.yy.hiyo.videorecord.video.common;

import android.content.Context;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.yy.hiyo.video.base.player.e;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    void a();

    int b();

    int c();

    int d();

    void e(boolean r1);

    void f(IPlayerStateUpdateListener r1);

    e g();

    void h(String r1, int r2, int r3, Context r4, Function0<Unit> r5);

    void i(long r1);

    boolean isPlaying();

    @Nullable
    TextureView j();

    int k();

    String l();

    int m();

    void n(String r1, int r2, boolean r3, Context r4, Function0<Unit> r5);

    boolean o();

    void p(boolean r1);

    void pause();

    void resume();

    void setDisplayMode(int r1);

    void stop();
}
