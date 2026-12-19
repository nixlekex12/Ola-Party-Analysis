package com.hiyo.hgimage.api;

import com.bumptech.glide.load.DataSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface g<T> {
    void onLoadFailed(@NotNull Exception r1);

    void onResourceReady(@Nullable T r1, boolean r2, @Nullable DataSource r3);
}
