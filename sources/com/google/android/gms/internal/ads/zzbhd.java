package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbhd {
    private final Context zza;

    public zzbhd(Context r1) {
        this.zza = r1;
    }

    public final void zza(zzbwq r4) {
        ((zzbhe) com.google.android.gms.ads.internal.util.client.zzq.zzb(this.zza, "com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy", new zzbhc())).zze(r4);     // Catch: RemoteException -> L4 com.google.android.gms.ads.internal.util.client.zzp -> L8
        return;
    L4:
        e = move-exception;
        String r5 = String.valueOf(e.getMessage());
        String r0 = "Error calling setFlagsAccessedBeforeInitializedListener: ";
    L6:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r0.concat(r5));
        return;
    L8:
        e = move-exception;
        r5 = String.valueOf(e.getMessage());
        r0 = "Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:";
        goto L6
    }
}
