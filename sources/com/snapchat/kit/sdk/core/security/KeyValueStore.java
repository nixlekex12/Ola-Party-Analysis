package com.snapchat.kit.sdk.core.security;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface KeyValueStore {
    void clearEntry(@NonNull String r1);

    <T> T get(@NonNull String r1, Class<T> r2);

    String getString(@NonNull String r1, @Nullable String r2);

    void put(@NonNull String r1, Object r2);

    void putString(@NonNull String r1, String r2);
}
