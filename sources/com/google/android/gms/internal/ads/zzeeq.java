package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
final class zzeeq implements zzgfp {
    final /* synthetic */ zzfkw zza;

    zzeeq(zzeer r1, zzfkw r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to get offline signal database: ".concat(String.valueOf(r2.getMessage())));
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r2) {
        SQLiteDatabase r3 = (SQLiteDatabase) r2;
        this.zza.zza(r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Error executing function on offline signal database: ".concat(String.valueOf(e.getMessage())));
    }
}
