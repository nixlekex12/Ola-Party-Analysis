package com.hiyo.grace.singlerequest.strategy;

import com.hiyo.grace.Request;
import com.hiyo.grace.r1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface b {
    int a();

    @Nullable
    <T> String b(@NotNull Request<T> r1);

    long c(@NotNull Request<?> r1, @Nullable r1<?> r2);

    boolean d();
}
