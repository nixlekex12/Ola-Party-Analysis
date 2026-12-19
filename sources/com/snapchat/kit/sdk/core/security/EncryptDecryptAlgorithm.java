package com.snapchat.kit.sdk.core.security;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface EncryptDecryptAlgorithm {
    @Nullable
    String decrypt(@Nullable String r1);

    @Nullable
    String encrypt(@Nullable String r1);
}
