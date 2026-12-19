package com.google.android.gms.internal.fido;

/* JADX INFO: loaded from: classes3.dex */
final class zzar extends zzao {
    private final zzat zza;

    zzar(zzat r2, int r3) {
        super(r2.size(), r3);
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.fido.zzao
    protected final Object zza(int r2) {
        return this.zza.get(r2);
    }
}
