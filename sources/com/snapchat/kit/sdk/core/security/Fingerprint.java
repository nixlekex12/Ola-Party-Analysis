package com.snapchat.kit.sdk.core.security;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
public class Fingerprint {
    private final String a;

    @Inject
    public Fingerprint(@NonNull Context r2) {
        System.loadLibrary("pruneau");
        this.a = r2.getPackageName();
    }

    private String b() {
        return String.format("%s:%d", new Object[]{this.a, Long.valueOf(System.currentTimeMillis())});
    }

    @Nullable
    private native String sign(@NonNull String r1);

    @Nullable
    public synchronized String a() {
        monitor-enter(this);
        String r0 = sign(b());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
