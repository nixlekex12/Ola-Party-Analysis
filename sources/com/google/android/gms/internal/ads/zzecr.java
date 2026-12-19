package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzecr {

    @VisibleForTesting
    public com.google.common.util.concurrent.m zza;
    private final zzdce zzb;
    private final zzebz zzc;
    private final zzflt zzd;
    private final zzfho zze;
    private final VersionInfoParcel zzf;
    private final zzfmq zzg;
    private final zzfmn zzh;
    private final Context zzi;
    private final zzgge zzj;

    zzecr(zzdce r1, zzebz r2, zzflt r3, zzfho r4, VersionInfoParcel r5, zzfmq r6, zzfmn r7, Context r8, zzgge r9) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = r8;
        this.zzj = r9;
    }

    static /* bridge */ /* synthetic */ zzdce zzb(zzecr r0) {
        return r0.zzb;
    }

    final /* synthetic */ zzbwz zza(zzbxu r12, zzeec r13) {
        r13.zzc.put("Content-Type", r13.zze);
        com.google.android.gms.ads.internal.util.zzt r0 = com.google.android.gms.ads.internal.zzu.zzp();
        String r1 = r12.zzb.afmaVersion;
        String r2 = r0.zzc(this.zzi, r1);
        r13.zzc.put("User-Agent", r2);
        Bundle r6 = new Bundle();
        Iterator r3 = r13.zzc.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r4 = (Map.Entry) r3.next();
        r6.putString((String) r4.getKey(), (String) r4.getValue());
        goto L4
    L6:
        int r5 = r13.zzb;
        return new zzbwz(r13.zza, r5, r6, r13.zzd, r13.zzf, r12.zzd, r12.zzh);
    }

    public final com.google.common.util.concurrent.m zzc(final zzbxu r6, final JSONObject r7, final zzbxx r8) {
        this.zzb.zzdn(r6);
        zzfmc r0 = zzfmb.zza(this.zzi, zzfmu.zzp);
        zzeeh r1 = new zzeeh(r6.zzg, this.zzh, r0);
        zzfln r2 = zzfln.zzh;
        com.google.common.util.concurrent.m r3 = zzgft.zzh(new zzeeg(r7, r8));
        com.google.common.util.concurrent.m r4 = zzgft.zzm(this.zzd.zzb(r2, r3).zze(r1).zza(), new zzecn(this, r6), this.zzj);
        zzflk r5 = this.zzd.zzb(zzfln.zzj, r4);
        final zzebz r9 = this.zzc;
        Objects.requireNonNull(r9);
        zzfky r10 = r5.zzf(new zzeco(r9)).zza();
        this.zza = r10;
        zzbpx r11 = com.google.android.gms.ads.internal.zzu.zzf().zza(this.zzi, this.zzf, this.zzg).zza("google.afma.response.normalize", zzedp.zza, zzbqe.zzb);
        com.google.common.util.concurrent.m r12 = zzgft.zzn(this.zzd.zzb(zzfln.zzk, r10).zze(new zzecm(r7, r8)).zzf(r11).zza(), new zzecp(this, r6), this.zzj);
        zzgft.zzr(r12, new zzecq(this), this.zzj);
        return r12;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzd(zzbxu r4, InputStream r5) throws Exception {
        return zzgft.zzh(new zzfhf(new zzfhc(this.zze), zzfhe.zza(new InputStreamReader(r5), r4)));
    }
}
