package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zzdu extends zzch {
    private final com.google.android.gms.measurement.internal.zzhi zza;

    zzdu(com.google.android.gms.measurement.internal.zzhi r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final int zzd() {
        return System.identityHashCode(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final void zze(String r7, String r8, Bundle r9, long r10) {
        this.zza.interceptEvent(r7, r8, r9, r10);
    }
}
