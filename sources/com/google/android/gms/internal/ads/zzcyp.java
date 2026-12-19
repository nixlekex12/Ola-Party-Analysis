package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcyp {
    private final zzflt zza;
    private final VersionInfoParcel zzb;
    private final ApplicationInfo zzc;
    private final String zzd;
    private final List zze;
    private final PackageInfo zzf;
    private final zzhkj zzg;
    private final String zzh;
    private final zzexz zzi;
    private final com.google.android.gms.ads.internal.util.zzg zzj;
    private final zzfho zzk;
    private final zzdeu zzl;

    public zzcyp(zzflt r1, VersionInfoParcel r2, ApplicationInfo r3, String r4, List r5, @Nullable PackageInfo r6, zzhkj r7, com.google.android.gms.ads.internal.util.zzg r8, String r9, zzexz r10, zzfho r11, zzdeu r12) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r9;
        this.zzi = r10;
        this.zzj = r8;
        this.zzk = r11;
        this.zzl = r12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzbxu zza(com.google.common.util.concurrent.m r17, Bundle r18) throws Exception {
        Bundle r2 = (Bundle) r17.get();
        String r8 = (String) ((com.google.common.util.concurrent.m) this.zzg.zzb()).get();
        zzbeg r1 = zzbep.zzhq;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L5;
    L7:
        boolean r12 = false;
    L8:
        String r9 = this.zzh;
        PackageInfo r7 = this.zzf;
        List r6 = this.zze;
        String r5 = this.zzd;
        ApplicationInfo r4 = this.zzc;
        return new zzbxu(r2, this.zzb, r4, r5, r6, r7, r8, r9, null, null, r12, this.zzk.zzb(), r18);
    L5:
        if (this.zzj.zzS() == false) goto L7;
        r12 = true;
        goto L8
    }

    public final com.google.common.util.concurrent.m zzb(Bundle r4) {
        this.zzl.zza();
        zzfln r0 = zzfln.zza;
        Bundle r1 = new Bundle();
        return zzfld.zzc(this.zzi.zza(r1, r4), r0, this.zza).zza();
    }

    public final com.google.common.util.concurrent.m zzc() {
        final Bundle r0 = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcd)).booleanValue() == false) goto L7;
        Bundle r1 = this.zzk.zzs;
        if (r1 == null) goto L7;
        r0.putAll(r1);
    L7:
        final com.google.common.util.concurrent.m r2 = zzb(r0);
        return this.zza.zza(zzfln.zzb, new com.google.common.util.concurrent.m[]{r2, (com.google.common.util.concurrent.m) this.zzg.zzb()}).zza(new zzcyo(this, r2, r0)).zza();
    }
}
