package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes3.dex */
final class zzae extends zzz {
    private final zzag zza;

    zzae(zzag r2, int r3) {
        super(r2.size(), r3);
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.common.zzz
    protected final Object zza(int r2) {
        return this.zza.get(r2);
    }
}
