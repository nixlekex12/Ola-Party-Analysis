package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzelm implements zzgfa {
    private final zzflt zza;
    private final zzczn zzb;
    private final zzfoa zzc;
    private final zzfoe zzd;
    private final Executor zze;
    private final ScheduledExecutorService zzf;
    private final zzcus zzg;
    private final zzelf zzh;
    private final zzehq zzi;
    private final Context zzj;
    private final zzfmn zzk;
    private final zzekp zzl;
    private final zzdux zzm;

    zzelm(Context r1, zzflt r2, zzelf r3, zzczn r4, zzfoa r5, zzfoe r6, zzcus r7, Executor r8, ScheduledExecutorService r9, zzehq r10, zzfmn r11, zzekp r12, zzdux r13) {
        this.zzj = r1;
        this.zza = r2;
        this.zzh = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zzg = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzi = r10;
        this.zzk = r11;
        this.zzl = r12;
        this.zzm = r13;
    }

    static String zzc(zzfhf r5) {
        String r1 = "No fill.";
        if (true == ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfC)).booleanValue()) goto L5;
        String r0 = "No ad config.";
    L6:
        int r2 = r5.zzb.zzb.zze;
        if (r2 != 0) goto L9;
    L19:
        r1 = r0;
    L20:
        zzfgv r6 = r5.zzb.zzb.zzi;
        if (r6 != null) goto L23;
        return r1;
    L23:
        return r6.zza();
    L9:
        if (r2 < 200) goto L14;
        if (r2 >= 300) goto L14;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfB)).booleanValue() == true) goto L19;
    L14:
        if (r2 >= 300) goto L16;
    L18:
        r1 = "Received error HTTP response code: " + r2;
        goto L20
    L16:
        if (r2 >= 400) goto L18;
        r1 = "No location header to follow redirect or too many redirects.";
        goto L20
    L5:
        r0 = "No fill.";
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final /* synthetic */ com.google.common.util.concurrent.m zza(Object r9) throws Exception {
        final zzfhf r10 = (zzfhf) r9;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcd)).booleanValue() == false) goto L9;
        zzbxu r0 = r10.zzb.zzd;
        if (r0 == null) goto L9;
        Bundle r1 = r0.zzm;
        if (r1 == null) goto L9;
        this.zzm.zza().putAll(r1);
    L9:
        String r2 = zzc(r10);
        this.zzi.zzi(r10.zzb.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzis)).booleanValue() == false) goto L18;
        int r3 = r10.zzb.zzb.zze;
        if (r3 == 0) goto L18;
        if (r3 < 200) goto L69;
        if (r3 < 300) goto L18;
    L69:
        return zzgft.zzg(new zzelj(3, r2));
    L18:
        zzfgw r4 = r10.zzb.zzb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdA)).booleanValue() == false) goto L23;
        String r5 = r4.zzp;
        if (TextUtils.isEmpty(r5) == true) goto L23;
        this.zzi.zzh(r5, r10.zzb.zza);
    L35:
        this.zzb.zzo(new zzcqh(r10, this.zzd, this.zzc), this.zze);
        if (r10.zzb.zzb.zzq > 1) goto L70;
        String r6 = zzc(r10);
        zzflt r7 = this.zza;
        int r8 = 0;
        zzfky r11 = zzfld.zzc(zzgft.zzg(new zzelj(3, r6)), zzfln.zzn, r7).zza();
        this.zzh.zzl();
        Iterator r12 = r10.zzb.zza.iterator();
    L40:
        if (r12.hasNext() == false) goto L50;
        final zzfgt r13 = (zzfgt) r12.next();
        Iterator r14 = r13.zza.iterator();
    L43:
        if (r14.hasNext() == false) goto L49;
        String r15 = (String) r14.next();
        final zzehl r16 = this.zzg.zza(r13.zzb, r15);
        if (r16 == null) goto L43;
        if (r16.zzb(r10, r13) == false) goto L43;
        r11 = this.zza.zzb(zzfln.zzo, r11).zzh("render-config-" + r8 + "-" + r15).zzc(Throwable.class, new zzelk(this, r13, r10, r16)).zza();
    L49:
        r8 = r8 + 1;
        goto L40
    L50:
        final zzelf r17 = this.zzh;
        Objects.requireNonNull(r17);
        r11.addListener(new zzell(r17), this.zze);
        return r11;
    L70:
        return this.zzl.zzb(r10);
    L23:
        Iterator r18 = r10.zzb.zza.iterator();
    L25:
        if (r18.hasNext() == false) goto L35;
        zzfgt r19 = (zzfgt) r18.next();
        this.zzi.zzd(r19);
        Iterator r20 = r19.zza.iterator();
    L28:
        if (r20.hasNext() == false) goto L34;
        zzehl r21 = this.zzg.zza(r19.zzb, (String) r20.next());
        if (r21 == null) goto L28;
        if (r21.zzb(r10, r19) == false) goto L28;
    L34:
        this.zzi.zzf(r19, 0, zzfiq.zzd(1, null, null));
        goto L25
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(zzfgt r5, zzfhf r6, zzehl r7, Throwable r8) throws Exception {
        zzfmc r9 = zzfmb.zza(this.zzj, zzfmu.zzu);
        r9.zze(r5.zzF);
        r9.zzj();
        com.google.common.util.concurrent.m r10 = zzgft.zzo(r7.zza(r6, r5), r5.zzS, TimeUnit.MILLISECONDS, this.zzf);
        this.zzh.zzf(r6, r5, r10, this.zzc);
        zzfmm.zzb(r10, this.zzk, r9);
        return r10;
    }
}
