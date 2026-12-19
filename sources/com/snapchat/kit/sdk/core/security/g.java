package com.snapchat.kit.sdk.core.security;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class g implements KeyValueStore {
    private final SharedPreferences a;
    private final EncryptDecryptAlgorithm b;
    private final com.google.gson.e c;

    public g(SharedPreferences r1, EncryptDecryptAlgorithm r2, com.google.gson.e r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // com.snapchat.kit.sdk.core.security.KeyValueStore
    public void clearEntry(@NonNull String r2) {
        this.a.edit().remove(r2).apply();
    }

    @Override // com.snapchat.kit.sdk.core.security.KeyValueStore
    public <T> T get(@NonNull String r4, Class<T> r5) {
        String r1 = getString(r4, null);
        if (r1 != null) goto L9;
        return null;
    L9:
        return (T) this.c.l(r1, r5);
    L7:
        clearEntry(r4);
        return null;
    }

    @Override // com.snapchat.kit.sdk.core.security.KeyValueStore
    public String getString(@NonNull String r3, @Nullable String r4) {
        String r0 = this.a.getString(r3, null);
        if (r0 != null) goto L5;
        return r4;
    L5:
        String r1 = this.b.decrypt(r0);
        if (r1 != null) goto L9;
        clearEntry(r3);
        return r4;
    L9:
        return r1;
    }

    @Override // com.snapchat.kit.sdk.core.security.KeyValueStore
    public void put(@NonNull String r2, Object r3) {
        putString(r2, this.c.u(r3));
    }

    @Override // com.snapchat.kit.sdk.core.security.KeyValueStore
    public void putString(@NonNull String r2, @Nullable String r3) {
        if (r3 != null) goto L4;
        String r4 = null;
    L5:
        this.a.edit().putString(r2, r4).apply();
        return;
    L4:
        r4 = this.b.encrypt(r3);
        goto L5
    }
}
