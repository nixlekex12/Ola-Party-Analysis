package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
final class zzbfp extends QueryInfoGenerationCallback {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbfq zzb;

    zzbfp(zzbfq r1, String r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onFailure(String r4) {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to generate query info for Custom Tab error: ".concat(String.valueOf(r4)));
        zzbfq r0 = this.zzb;     // Catch: JSONException -> L5
        zzbfq.zza(r0).j(r0.zzc(this.zza, r4).toString(), null);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error creating PACT Error Response JSON: ", e);
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onSuccess(QueryInfo r4) {
        String r5 = r4.getQuery();
        zzbfq r0 = this.zzb;     // Catch: JSONException -> L5
        zzbfq.zza(r0).j(r0.zzd(this.zza, r5).toString(), null);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error creating PACT Signal Response JSON: ", e);
    }
}
