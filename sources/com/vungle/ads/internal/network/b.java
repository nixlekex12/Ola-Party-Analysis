package com.vungle.ads.internal.network;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface b<T> {
    void onFailure(@Nullable a<T> r1, @Nullable Throwable r2);

    void onResponse(@Nullable a<T> r1, @Nullable d<T> r2);
}
