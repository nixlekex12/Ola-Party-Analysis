package com.yy.hiyo.pk.base.video.create;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.framework.core.ui.e0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    long K();

    boolean O(long r1);

    @NotNull
    e0 a();

    void b(long r1, @NotNull String r3);

    @NotNull
    com.yy.hiyo.channel.pk.point.a c(@NotNull String r1, @NotNull com.yy.hiyo.channel.pk.point.b r2, @NotNull Function0<Unit> r3);

    void d(boolean r1);

    void e(@Nullable String r1, int r2);

    void f(long r1);

    void g(int r1, @NotNull com.yy.appbase.callback.b<Boolean> r2);

    @NotNull
    Context getContext();

    @NotNull
    ViewGroup h();

    void hideMatchingView();

    void i();

    boolean isCarousel();

    void j(int r1);

    void o0(@NotNull com.yy.appbase.floatnotice.a r1);

    void sendMsg(@NotNull CharSequence r1, long r2);
}
