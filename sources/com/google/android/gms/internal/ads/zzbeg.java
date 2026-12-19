package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbeg {
    private final int zza;
    private final String zzb;
    private final Object zzc;
    private final Object zzd;

    /* synthetic */ zzbeg(int r1, String r2, Object r3, Object r4, zzbef r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        com.google.android.gms.ads.internal.client.zzba.zza().zzd(this);
    }

    public static zzbeg zzf(int r1, String r2, float r3, float r4) {
        return new zzbed(1, r2, Float.valueOf(r3), Float.valueOf(r4));
    }

    public static zzbeg zzg(int r1, String r2, int r3, int r4) {
        return new zzbeb(1, r2, Integer.valueOf(r3), Integer.valueOf(r4));
    }

    public static zzbeg zzh(int r0, String r1, long r2, long r4) {
        return new zzbec(1, r1, Long.valueOf(r2), Long.valueOf(r4));
    }

    public static zzbeg zzi(int r1, String r2, Boolean r3, Boolean r4) {
        return new zzbea(r1, r2, r3, r4);
    }

    public static zzbeg zzj(int r1, String r2, String r3, String r4) {
        return new zzbee(1, r2, r3, r4);
    }

    public static zzbeg zzk(int r1, String r2) {
        zzbeg r3 = zzj(1, "gads:sdk_core_constants:experiment_id", null, null);
        com.google.android.gms.ads.internal.client.zzba.zza().zzc(r3);
        return r3;
    }

    protected abstract Object zza(JSONObject r1);

    public abstract Object zzb(Bundle r1);

    protected abstract Object zzc(SharedPreferences r1);

    public abstract void zzd(SharedPreferences.Editor r1, Object r2);

    public final int zze() {
        return this.zza;
    }

    public final Object zzl() {
        return com.google.android.gms.ads.internal.client.zzba.zzc().zza(this);
    }

    public final Object zzm() {
        if (com.google.android.gms.ads.internal.client.zzba.zzc().zzf() == false) goto L6;
        return this.zzd;
    L6:
        return this.zzc;
    }

    public final String zzn() {
        return this.zzb;
    }
}
