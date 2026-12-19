package com.yy.hago.gamesdk.interfaces;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public interface a<D> {
    void onError(int r1, @Nullable String r2);

    void onSuccess(D r1);
}
