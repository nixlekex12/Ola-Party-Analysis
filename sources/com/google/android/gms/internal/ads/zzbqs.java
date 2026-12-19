package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbqs implements zzbme {
    final /* synthetic */ zzbqt zza;
    private final zzccn zzb;

    public zzbqs(zzbqt r1, zzccn r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    public final void zza(@Nullable String r3) {
        if (r3 != null) goto L5;
        this.zzb.zzd(new zzbpw());     // Catch: IllegalStateException -> L7
        return;
    L5:
        this.zzb.zzd(new zzbpw(r3));     // Catch: IllegalStateException -> L7
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    public final void zzb(JSONObject r2) {
        this.zzb.zzc(r2);     // Catch: JSONException -> L4 IllegalStateException -> L7
        return;
    L4:
        e = move-exception;
        this.zzb.zzd(e);
        return;
    }
}
