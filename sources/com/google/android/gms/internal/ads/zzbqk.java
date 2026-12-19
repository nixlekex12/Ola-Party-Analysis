package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbqk implements zzbme {
    final /* synthetic */ zzbql zza;
    private final zzbpn zzb;
    private final zzccn zzc;

    public zzbqk(zzbql r1, zzbpn r2, zzccn r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    public final void zza(@Nullable String r3) {
        if (r3 != null) goto L4;
        this.zzc.zzd(new zzbpw());     // Catch: Throwable -> L6 IllegalStateException -> L11
    L12:
        goto L9
    L4:
        this.zzc.zzd(new zzbpw(r3));     // Catch: Throwable -> L6 IllegalStateException -> L11
    L6:
        th = move-exception;
        this.zzb.zzb();
        throw th;
    L9:
        this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    public final void zzb(JSONObject r3) {
        this.zzc.zzc(zzbql.zzc(this.zza).zza(r3));     // Catch: Throwable -> L4 JSONException -> L6 IllegalStateException -> L13
    L14:
        goto L11
    L4:
        th = move-exception;
        this.zzb.zzb();
        throw th;
    L6:
        e = move-exception;
        this.zzc.zzd(e);     // Catch: Throwable -> L4
    L11:
        this.zzb.zzb();
    }
}
