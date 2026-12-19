package com.yy.appbase.degrade;

import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends com.hgrouter.service.b {
    @Nullable
    SceneOptConfigItem PA(@NotNull String r1);

    void d5(@NotNull String r1);

    boolean j5();

    void nB(@NotNull String r1);

    @Nullable
    <T> List<T> nF(@NotNull Collection<? extends T> r1, float r2, int r3, int r4, @NotNull Comparator<T> r5);

    @NotNull
    <T> b<T> pd(@NotNull String r1, @NotNull c<T> r2);
}
