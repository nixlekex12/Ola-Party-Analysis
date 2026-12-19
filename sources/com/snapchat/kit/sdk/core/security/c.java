package com.snapchat.kit.sdk.core.security;

import android.util.Base64;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class c implements EncryptDecryptAlgorithm {
    public c() {
    }

    @Override // com.snapchat.kit.sdk.core.security.EncryptDecryptAlgorithm
    public String decrypt(@Nullable String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new String(Base64.decode(r3, 0));
    }

    @Override // com.snapchat.kit.sdk.core.security.EncryptDecryptAlgorithm
    public String encrypt(@Nullable String r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return Base64.encodeToString(r2.getBytes(), 0);
    }
}
