package com.hiyo.grace;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface h<T> {
    void onFailure(@Nullable g<T> r1, @Nullable Throwable r2);

    void onResponse(@Nullable g<T> r1, @Nullable r1<T> r2);
}
