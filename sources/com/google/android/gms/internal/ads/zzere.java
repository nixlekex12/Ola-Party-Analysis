package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzere implements zzexw {
    private final zzgge zza;
    private final zzdst zzb;
    private final zzdxf zzc;
    private final zzerg zzd;

    public zzere(zzgge r1, zzdst r2, zzdxf r3, zzerg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzlH;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
    L8:
        zzbeg r1 = zzbep.zzbs;
        if (zzfyv.zzd((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)) == true) goto L20;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L13;
    L17:
        this.zzd.zzc(true);
        return this.zza.zzb(new zzerd(this));
    L13:
        if (this.zzd.zzd() == true) goto L20;
        if (this.zzc.zzt() == true) goto L17;
    L20:
        return zzgft.zzh(new zzerf(new Bundle()));
    L5:
        if (this.zzd.zza() == null) goto L8;
        zzerf r2 = this.zzd.zza();
        r2.getClass();
        return zzgft.zzh(r2);
    }

    final /* synthetic */ zzerf zzc() throws Exception {
        zzbeg r0 = zzbep.zzbs;
        List r1 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).split(";"));
        Bundle r2 = new Bundle();
        Iterator r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L18;
        String r4 = (String) r3.next();
        zzfim r5 = this.zzb.zzc(r4, new JSONObject());     // Catch: zzfhv -> L17
        r5.zzC();     // Catch: zzfhv -> L17
        boolean r6 = this.zzc.zzt();     // Catch: zzfhv -> L17
        Bundle r7 = new Bundle();     // Catch: zzfhv -> L17
        zzbeg r8 = zzbep.zzlH;     // Catch: zzfhv -> L17
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L24;
        if (r6 == true) goto L24;
    L28:
        zzbtt r9 = r5.zze();     // Catch: zzfhv -> L23
        if (r9 == null) goto L15;
        r7.putString("adapter_version", r9.toString());     // Catch: zzfhv -> L23
    L15:
        r2.putBundle(r4, r7);     // Catch: zzfhv -> L17
    L24:
        zzbtt r10 = r5.zzf();     // Catch: zzfhv -> L22
        if (r10 == null) goto L28;
        r7.putString(HianalyticsBaseData.SDK_VERSION, r10.toString());     // Catch: zzfhv -> L22
        goto L28
    L18:
        zzerf r11 = new zzerf(r2);
        zzbeg r12 = zzbep.zzlH;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r12)).booleanValue() == false) goto L21;
        this.zzd.zzb(r11);
    L21:
        return r11;
    }
}
