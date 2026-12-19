package com.hiyo.grace;

import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface j<F, T> {

    @Metadata
    public interface a {
        @Nullable
        <T> j<T, d> a(@Nullable com.hiyo.grace.bridge.c r1);

        @Nullable
        <T> j<s1, T> b(@Nullable com.hiyo.grace.bridge.l r1);

        @Nullable
        <T> n1<T> c(@Nullable com.hiyo.grace.bridge.l r1);
    }

    @Nullable
    T a(@NotNull Grace r1, F r2, @Nullable g<T> r3, @Nullable h<T> r4, @Nullable com.hiyo.grace.a r5) throws IOException;
}
