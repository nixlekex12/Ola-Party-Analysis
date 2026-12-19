package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvb {
    final /* synthetic */ zzdvc zza;
    private final Map zzb;

    @VisibleForTesting
    zzdvb(zzdvc r1) {
        this.zza = r1;
        this.zzb = new ConcurrentHashMap();
    }

    static /* bridge */ /* synthetic */ zzdvb zza(zzdvb r2) {
        zzdvc r0 = r2.zza;
        r2.zzb.putAll(zzdvc.zzc(r0));
        return r2;
    }

    public final zzdvb zzb(String r2, @Nullable String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L7:
        return this;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L7;
        this.zzb.put(r2, r3);
        goto L7
    }

    public final zzdvb zzc(zzfgt r3) {
        zzb("aai", r3.zzx);
        zzb("request_id", r3.zzao);
        zzb("ad_format", zzfgt.zza(r3.zzb));
        return this;
    }

    public final zzdvb zzd(zzfgw r2) {
        zzb("gqi", r2.zzb);
        return this;
    }

    public final String zze() {
        return zzdvc.zzb(this.zza).zzb(this.zzb);
    }

    public final void zzf() {
        zzdvc.zzd(this.zza).execute(new zzduz(this));
    }

    public final void zzg() {
        zzdvc.zzd(this.zza).execute(new zzdva(this));
    }

    final /* synthetic */ void zzh() {
        zzdvc.zzb(this.zza).zzf(this.zzb);
    }

    final /* synthetic */ void zzi() {
        zzdvc.zzb(this.zza).zze(this.zzb);
    }
}
