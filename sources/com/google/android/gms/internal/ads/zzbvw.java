package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;

/* JADX INFO: loaded from: classes3.dex */
final class zzbvw extends zzcbc {
    final /* synthetic */ QueryInfoGenerationCallback zza;

    zzbvw(zzbvx r1, QueryInfoGenerationCallback r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzcbd
    public final void zzb(String r2) {
        this.zza.onFailure(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcbd
    public final void zzc(String r3, String r4, Bundle r5) {
        QueryInfo r0 = new QueryInfo(new com.google.android.gms.ads.internal.client.zzem(r3, r5, r4));
        this.zza.onSuccess(r0);
    }
}
