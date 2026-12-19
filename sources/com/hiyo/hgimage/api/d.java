package com.hiyo.hgimage.api;

import android.content.Context;
import com.bumptech.glide.request.target.k;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface d {
    void a(@NotNull Context r1, @Nullable Object r2);

    void b(@NotNull Context r1, @Nullable com.bumptech.glide.load.c r2);

    void c(@NotNull Context r1, boolean r2);

    void d(@NotNull Context r1, boolean r2);

    @NotNull
    <T> com.hiyo.hgimage.preload.b<T> e(@NotNull ImageData<T> r1);

    @Nullable
    <T> T f(@NotNull ImageData<T> r1);

    void g(@NotNull Context r1);

    <T> void h(@NotNull ImageData<T> r1, @Nullable Function1<? super k<T>, Unit> r2);

    void i(@NotNull Context r1, int r2);

    @Nullable
    File j(@NotNull Context r1);

    <T> void k(@NotNull ImageData<T> r1);
}
