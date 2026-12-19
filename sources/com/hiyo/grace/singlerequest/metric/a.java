package com.hiyo.grace.singlerequest.metric;

import com.hiyo.grace.Request;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface a {
    void a(@NotNull Request<?> r1);

    void b(@Nullable Throwable r1);

    void c(@NotNull Request<?> r1, @Nullable Throwable r2);

    void d(@NotNull Request<?> r1);

    void e(int r1, @NotNull String r2);

    void f(@NotNull Request<?> r1, @Nullable Throwable r2);
}
