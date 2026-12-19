package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzjo extends zzje {
    private final zzjq zza;

    zzjo(zzjq r2, int r3) {
        super(r2.size(), r3);
        this.zza = r2;
    }

    @Override // com.google.android.libraries.places.internal.zzje
    protected final Object zza(int r2) {
        return this.zza.get(r2);
    }
}
