package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzv extends zzx {
    private final Callable zze;

    /* synthetic */ zzv(Callable r8, zzu r9) {
        super(false, 1, 5, null, null, null);
        this.zze = r8;
    }

    @Override // com.google.android.gms.common.zzx
    final String zza() {
        return (String) this.zze.call();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
