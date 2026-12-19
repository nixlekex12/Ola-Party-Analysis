package com.yy.appbase.cache;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c<Key, Value> implements a<Key, Value> {

    @NotNull
    private final a<Key, Value> a;

    public c(@NotNull a<Key, Value> r2) {
        Intrinsics.checkNotNullParameter(r2, "delegate");
        this.a = r2;
    }

    @Override // com.yy.appbase.cache.a
    @Nullable
    public Value get(@NotNull Key r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.get(r2);
    }

    @Override // com.yy.appbase.cache.a
    @Nullable
    public Value put(@NotNull Key r2, @NotNull Value r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        return this.a.put(r2, r3);
    }

    @Override // com.yy.appbase.cache.a
    @Nullable
    public Value remove(@NotNull Key r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.remove(r2);
    }
}
