package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbbb extends com.google.android.gms.ads.internal.client.zzca {
    private final AppEventListener zza;

    public zzbbb(AppEventListener r1) {
        this.zza = r1;
    }

    public final AppEventListener zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzcb
    public final void zzc(String r2, String r3) {
        this.zza.onAppEvent(r2, r3);
    }
}
