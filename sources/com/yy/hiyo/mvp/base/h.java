package com.yy.hiyo.mvp.base;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d0;
import androidx.lifecycle.h0;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface h extends androidx.lifecycle.m, androidx.lifecycle.n, com.yy.hiyo.mvp.base.callback.a {

    public static final class a {
        @NotNull
        public static <P extends d0> P a(@NotNull h r1, @NotNull Class<P> r2) {
            Intrinsics.checkNotNullParameter(r2, "clazz");
            return (P) r1.getPresenter(r2);
        }

        public static boolean b(@NotNull h r1, @NotNull Class<? extends e> r2) {
            Intrinsics.checkNotNullParameter(r2, "clazz");
            return r1.Eb(r2);
        }
    }

    void E0(@NotNull Lifecycle.Event r1);

    boolean Eb(@NotNull Class<? extends e> r1);

    @NotNull
    i G2();

    void Mr(@NotNull Map<Class<? extends d0>, ? extends Class<? extends d0>> r1);

    boolean ZB(@NotNull Class<? extends e> r1);

    @NotNull
    Context getContext();

    @NotNull
    <P extends d0> P getPresenter(@NotNull Class<P> r1);

    @NotNull
    <P extends d0> P getViewModel(@NotNull Class<P> r1);

    @NotNull
    h0 getViewModelStore();

    boolean isDestroy();

    void of(@NotNull Map<Class<? extends d0>, ? extends Class<? extends d0>> r1);

    void onDestroy();

    @NotNull
    HashMap<String, Object> yr();
}
