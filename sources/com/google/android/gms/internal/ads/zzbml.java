package com.google.android.gms.internal.ads;

import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public final class zzbml extends zzbmn {
    private final OnH5AdsEventListener zza;

    public zzbml(OnH5AdsEventListener r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbmo
    public final void zzb(String r2) {
        this.zza.onH5AdsEvent(r2);
    }
}
