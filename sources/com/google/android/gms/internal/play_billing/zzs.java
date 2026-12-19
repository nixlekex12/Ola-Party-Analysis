package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzs extends zzo {
    private final zzu zza;

    zzs(zzu r2, int r3) {
        super(r2.size(), r3);
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzo
    protected final Object zza(int r2) {
        return this.zza.get(r2);
    }
}
