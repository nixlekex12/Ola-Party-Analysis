package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbmd implements zzbme {
    final /* synthetic */ zzccn zza;

    zzbmd(zzbmf r1, zzccn r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    public final void zza(@Nullable String r2) {
        zzbpw r0 = new zzbpw(r2);
        this.zza.zzd(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    public final void zzb(JSONObject r2) {
        this.zza.zzc(r2);
    }
}
