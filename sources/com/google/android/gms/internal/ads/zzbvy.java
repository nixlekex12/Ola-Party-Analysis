package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.query.UpdateImpressionUrlsCallback;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbvy extends zzbvu {
    final /* synthetic */ UpdateImpressionUrlsCallback zza;

    zzbvy(zzbwd r1, UpdateImpressionUrlsCallback r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final void zze(String r2) {
        this.zza.onFailure(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final void zzf(List r2) {
        this.zza.onSuccess(r2);
    }
}
