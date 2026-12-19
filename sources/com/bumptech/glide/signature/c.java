package com.bumptech.glide.signature;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.bumptech.glide.load.c {
    private static final c b = null;

    static {
        b = new c();
    }

    private c() {
    }

    @NonNull
    public static c c() {
        return b;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r1) {
    }

    public String toString() {
        return "EmptySignature";
    }
}
