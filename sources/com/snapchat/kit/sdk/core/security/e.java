package com.snapchat.kit.sdk.core.security;

import androidx.annotation.NonNull;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private final SecretKey a;
    private final boolean b;

    public e(@NonNull SecretKey r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public SecretKey a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }
}
