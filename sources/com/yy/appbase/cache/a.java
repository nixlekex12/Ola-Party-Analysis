package com.yy.appbase.cache;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a<Key, Value> {
    @Nullable
    Value get(@NotNull Key r1);

    @Nullable
    Value put(@NotNull Key r1, @NotNull Value r2);

    @Nullable
    Value remove(@NotNull Key r1);
}
