package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgfo extends zzgfm implements com.google.common.util.concurrent.m {
    protected zzgfo() {
    }

    @Override // com.google.common.util.concurrent.m
    public final void addListener(Runnable r2, Executor r3) {
        zzc().addListener(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzgfm
    protected /* bridge */ /* synthetic */ Future zzb() {
        throw null;
    }

    protected abstract com.google.common.util.concurrent.m zzc();
}
