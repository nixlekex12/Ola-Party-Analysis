package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;

/* JADX INFO: loaded from: classes3.dex */
final class zzfgi implements OnAdMetadataChangedListener {
    final /* synthetic */ com.google.android.gms.ads.internal.client.zzdd zza;
    final /* synthetic */ zzfgk zzb;

    zzfgi(zzfgk r1, com.google.android.gms.ads.internal.client.zzdd r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener
    public final void onAdMetadataChanged() {
        if (zzfgk.zzr(this.zzb) == null) goto L11;
        this.zza.zze();     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    }
}
