package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
final class zzefy implements zzgfp {
    final /* synthetic */ zzfkw zza;

    zzefy(zzefz r1, zzfkw r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to get offline buffered ping database: ".concat(String.valueOf(r2.getMessage())));
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r2) {
        SQLiteDatabase r3 = (SQLiteDatabase) r2;
        this.zza.zza(r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Error executing function on offline buffered ping database: ".concat(String.valueOf(e.getMessage())));
    }
}
