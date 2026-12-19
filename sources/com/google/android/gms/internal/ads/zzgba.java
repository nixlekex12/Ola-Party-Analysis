package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzgba extends zzfzc {
    private final zzgbc zza;

    zzgba(zzgbc r2, int r3) {
        super(r2.size(), r3);
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzfzc
    protected final Object zza(int r2) {
        return this.zza.get(r2);
    }
}
