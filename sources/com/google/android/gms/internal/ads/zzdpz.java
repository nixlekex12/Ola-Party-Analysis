package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzdpz implements zzbhj {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdqa zzb;

    zzdpz(zzdqa r1, String r2) {
        this.zza = "_videoMediaView";
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final JSONObject zza() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final JSONObject zzb() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzc() {
        zzdqa r0 = this.zzb;
        if (zzdqa.zzc(r0) == null) goto L6;
        String r1 = this.zza;
        zzdqa.zzc(r0).zzF(r1);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzd(MotionEvent r1) {
    }
}
