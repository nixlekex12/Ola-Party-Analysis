package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdqe implements zzblp {

    @Nullable
    private final zzbiz zza;
    private final zzdqs zzb;
    private final zzhkj zzc;

    public zzdqe(zzdme r1, zzdlt r2, zzdqs r3, zzhkj r4) {
        this.zza = r1.zzc(r2.zzA());
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r3, Map r4) {
        String r5 = (String) r4.get("asset");
        this.zza.zze((zzbip) this.zzc.zzb(), r5);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to call onCustomClick for asset " + r5 + ".", e);
    }

    public final void zzb() {
        if (this.zza != null) goto L5;
        return;
    L5:
        this.zzb.zzl("/nativeAdCustomClick", this);
    }
}
