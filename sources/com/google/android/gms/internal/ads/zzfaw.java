package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfaw implements zzexv {
    private final Bundle zza;

    public zzfaw(Bundle r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r4) {
        JSONObject r5 = (JSONObject) r4;
        if (this.zza == null) goto L10;
        com.google.android.gms.ads.internal.util.zzbw.zzg(com.google.android.gms.ads.internal.util.zzbw.zzg(r5, "device"), "play_store").put("parental_controls", com.google.android.gms.ads.internal.client.zzay.zzb().zzi(this.zza));     // Catch: JSONException -> L6
        return;
    L6:
        com.google.android.gms.ads.internal.util.zze.zza("Failed putting parental controls bundle.");
        return;
    }
}
