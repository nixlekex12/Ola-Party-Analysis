package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes3.dex */
final class zzeag implements zzgfp {
    final /* synthetic */ zzeah zza;

    zzeag(zzeah r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        zzbeg r0 = zzbep.zzgs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        Matcher r4 = zzeah.zzd().matcher(r3.getMessage());
        if (r4.matches() == false) goto L9;
        String r5 = r4.group(1);
        zzeah.zza(this.zza).zzi(Integer.parseInt(r5));
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzfhf r5 = (zzfhf) r4;
        zzbeg r0 = zzbep.zzgs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        zzeah.zza(this.zza).zzi(r5.zzb.zzb.zze);
        zzeah.zza(this.zza).zzj(r5.zzb.zzb.zzf);
        return;
    }
}
