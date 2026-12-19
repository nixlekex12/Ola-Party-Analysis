package com.google.android.libraries.places.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue.Builder
public abstract class zzgq {
    public zzgq() {
    }

    abstract zzgq zzb(int r1);

    abstract zzgr zzc();

    public abstract zzgq zzd(int r1);

    public final zzgr zze() {
        zzgr r0 = zzc();
        zziy.zzk(!r0.zzb().isEmpty(), "Package name must not be empty.");
        return r0;
    }
}
