package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzenu {
    private final ConcurrentHashMap zza;
    private final zzdst zzb;

    public zzenu(zzdst r2) {
        this.zza = new ConcurrentHashMap();
        this.zzb = r2;
    }

    @CheckForNull
    public final zzbte zza(String r2) {
        if (this.zza.containsKey(r2) == true) goto L5;
        return null;
    L5:
        return (zzbte) this.zza.get(r2);
    }

    public final void zzb(String r3) {
        zzbte r0 = this.zzb.zzb(r3);     // Catch: RemoteException -> L4
        this.zza.put(r3, r0);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Couldn't create RTB adapter : ", e);
    }
}
