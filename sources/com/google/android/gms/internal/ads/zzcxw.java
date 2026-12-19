package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcxw implements zzdcg, zzdhu {
    private final Context zza;
    private final zzfho zzb;
    private final VersionInfoParcel zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;
    private final zzdxf zze;
    private final zzfmq zzf;

    public zzcxw(Context r1, zzfho r2, VersionInfoParcel r3, com.google.android.gms.ads.internal.util.zzg r4, zzdxf r5, zzfmq r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    private final void zzc() {
        zzbeg r0 = zzbep.zzdW;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        com.google.android.gms.ads.internal.util.zzg r1 = this.zzd;
        Context r2 = this.zza;
        VersionInfoParcel r3 = this.zzc;
        zzfho r4 = this.zzb;
        zzfmq r6 = this.zzf;
        String r5 = r4.zzf;
        zzcbs r7 = r1.zzh();
        com.google.android.gms.ads.internal.zzu.zza().zzc(r2, r3, r5, r7, r6);
    L5:
        this.zze.zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r1) {
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(zzfhf r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhu
    public final void zze(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzax r2) {
        zzbeg r3 = zzbep.zzdX;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L6;
        zzc();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdhu
    public final void zzf(@Nullable String r1) {
    }
}
