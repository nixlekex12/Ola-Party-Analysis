package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzdms implements zzbhj {
    final /* synthetic */ zzdnp zza;
    final /* synthetic */ ViewGroup zzb;

    zzdms(zzdnp r1, ViewGroup r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final JSONObject zza() {
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final JSONObject zzb() {
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzc() {
        zzgbc r0 = zzdmp.zza;
        Map r1 = this.zza.zzm();
        if (r1 == null) goto L14;
        int r2 = r0.size();
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L15;
        Object r4 = r1.get((String) r0.get(r3));
        r3 = r3 + 1;
        if (r4 == null) goto L6;
        this.zza.onClick(this.zzb);
        return;
    L15:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbhj
    public final void zzd(MotionEvent r3) {
        this.zza.onTouch(null, r3);
    }
}
