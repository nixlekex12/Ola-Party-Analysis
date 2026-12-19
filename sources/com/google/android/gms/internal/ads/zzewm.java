package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewm implements zzexv {
    private zzfvd zza;
    private zzfvd zzb;
    private boolean zzc;
    private boolean zzd;
    private final boolean zze;
    private final boolean zzf;

    public zzewm(zzfvd r1, zzfvd r2, boolean r3, boolean r4, boolean r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzf = r5;
    }

    public zzewm(boolean r2) {
        this.zze = true;
        this.zzf = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r6) {
        Bundle r7 = (Bundle) r6;
        if (this.zze == true) goto L33;
        Bundle r1 = zzfic.zza(r7, "pii");
        if (this.zzf == true) goto L10;
        zzbeg r2 = zzbep.zzcS;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L10;
    L14:
        if (this.zza.zzc() == false) goto L17;
        r1.putString("paidv1_id_android", this.zza.zzb());
        r1.putLong("paidv1_creation_time_android", this.zza.zza());
    L17:
        if (this.zzf == true) goto L21;
        zzbeg r3 = zzbep.zzcT;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L21;
    L25:
        if (this.zzb.zzc() == false) goto L27;
        r1.putString("paidv2_id_android", this.zzb.zzb());
        r1.putLong("paidv2_creation_time_android", this.zzb.zza());
    L27:
        r1.putBoolean("paidv2_pub_option_android", this.zzc);
        r1.putBoolean("paidv2_user_option_android", this.zzd);
    L29:
        if (r1.isEmpty() == true) goto L32;
        r7.putBundle("pii", r1);
        return;
    L32:
        return;
    L21:
        if (this.zzf == false) goto L29;
        zzbeg r4 = zzbep.zzcV;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L29;
    L10:
        if (this.zzf == false) goto L17;
        zzbeg r5 = zzbep.zzcU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L17;
    }
}
