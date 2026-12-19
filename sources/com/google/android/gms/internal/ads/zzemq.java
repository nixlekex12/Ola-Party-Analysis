package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzemq implements zzehn {
    private final zzenu zza;
    private final zzdst zzb;

    zzemq(zzenu r1, zzdst r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzehn
    @Nullable
    public final zzeho zza(String r3, JSONObject r4) throws zzfhv {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbF)).booleanValue() == true) goto L13;
        zzbte r5 = this.zza.zza(r3);
    L9:
        if (r5 != null) goto L12;
        return null;
    L12:
        return new zzeho(r5, new zzejh(), r3);
    L13:
        r5 = this.zzb.zzb(r3);     // Catch: RemoteException -> L6
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Coundn't create RTB adapter: ", e);
        r5 = null;
        goto L9
    }
}
