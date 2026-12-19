package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzezo implements zzexw {
    private final Context zza;
    private final String zzb;
    private final zzgge zzc;

    public zzezo(@Nullable zzbxw r1, Context r2, String r3, zzgge r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 42;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzezn(this);
        return this.zzc.zzb(r0);
    }
}
