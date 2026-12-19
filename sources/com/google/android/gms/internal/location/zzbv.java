package com.google.android.gms.internal.location;

/* JADX INFO: loaded from: classes3.dex */
final class zzbv extends zzbt {
    private final zzbx zza;

    zzbv(zzbx r2, int r3) {
        super(r2.size(), r3);
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.location.zzbt
    protected final Object zza(int r2) {
        return this.zza.get(r2);
    }
}
