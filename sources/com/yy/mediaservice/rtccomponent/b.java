package com.yy.mediaservice.rtccomponent;

import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.wath.AudienceLineStreamInfoListener;

/* JADX INFO: loaded from: classes10.dex */
public interface b {
    void a(@NotNull String r1, @NotNull ViewGroup r2, @NotNull com.yy.hiyo.voice.base.mediav1.bean.a r3, @Nullable String r4, long r5, boolean r7, @Nullable tv.athena.live.player.a r8);

    void b(@NotNull ViewGroup r1, boolean r2);

    void c(@NotNull String r1, @Nullable String r2, @Nullable IDataCallback<Integer> r3);

    @Nullable
    Boolean d();

    void e(@NotNull Function1<? super AudienceLineStreamInfoListener, Unit> r1);

    void f(@NotNull String r1, @Nullable IDataCallback<Integer> r2);

    void g(int r1);

    void h(@NotNull com.yy.hiyo.voice.base.mediav1.bean.a r1);

    void setSceneId(long r1);

    void stopPreload();
}
