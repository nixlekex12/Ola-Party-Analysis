package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzezu implements zzexv {

    @Nullable
    @VisibleForTesting
    final String zza;

    @VisibleForTesting
    final int zzb;

    public zzezu(@Nullable String r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        JSONObject r4 = (JSONObject) r3;
        if (TextUtils.isEmpty(this.zza) == false) goto L5;
        return;
    L5:
        if (this.zzb == (-1)) goto L15;
        JSONObject r5 = com.google.android.gms.ads.internal.util.zzbw.zzg(r4, "pii");     // Catch: JSONException -> L9
        r5.put("pvid", this.zza);     // Catch: JSONException -> L9
        r5.put("pvid_s", this.zzb);     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Failed putting gms core app set ID info.", e);
        return;
    }
}
