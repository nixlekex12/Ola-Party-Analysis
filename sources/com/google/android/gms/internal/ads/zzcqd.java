package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.InputEvent;
import androidx.annotation.VisibleForTesting;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcqd {

    @VisibleForTesting
    zzbwl zza;

    @VisibleForTesting
    zzbwl zzb;
    private final Context zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;
    private final zzehh zze;
    private final zzdsi zzf;
    private final zzgge zzg;
    private final Executor zzh;
    private final ScheduledExecutorService zzi;

    zzcqd(Context r1, com.google.android.gms.ads.internal.util.zzg r2, zzehh r3, zzdsi r4, zzgge r5, zzgge r6, ScheduledExecutorService r7) {
        this.zzc = r1;
        this.zzd = r2;
        this.zze = r3;
        this.zzf = r4;
        this.zzg = r5;
        this.zzh = r6;
        this.zzi = r7;
    }

    static /* bridge */ /* synthetic */ Context zza(zzcqd r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ zzgge zzf(zzcqd r0) {
        return r0.zzg;
    }

    public static boolean zzj(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return false;
    L6:
        zzbeg r0 = zzbep.zzkh;
        return r2.contains((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0));
    }

    private final com.google.common.util.concurrent.m zzk(final String r5, @Nullable final InputEvent r6, Random r7) {
    L14:
        e = move-exception;
        return zzgft.zzg(e);
    L3:
        if (r5.contains((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkh)) == false) goto L13;
        if (this.zzd.zzS() == true) goto L13;
        final Uri.Builder r0 = Uri.parse(r5).buildUpon();     // Catch: Exception -> L14
        long r1 = r7.nextInt(Integer.MAX_VALUE);     // Catch: Exception -> L14
        r0.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzki), String.valueOf(r1));     // Catch: Exception -> L14
        if (r6 != null) goto L11;
        r0.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkj), "11");     // Catch: Exception -> L14
        return zzgft.zzh(r0.toString());
    L11:
        return zzgft.zzf(zzgft.zzn(zzgfk.zzu(this.zze.zza()), new zzcpx(this, r0, r5, r6), this.zzh), Throwable.class, new zzcpy(this, r0), this.zzg);
    L13:
        return zzgft.zzh(r5);
    }

    public final com.google.common.util.concurrent.m zzb(final String r3, Random r4) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return zzgft.zzh(r3);
    L7:
        return zzgft.zzf(zzk(r3, this.zzf.zza(), r4), Throwable.class, new zzcpu(this, r3), this.zzg);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(String r2, final Throwable r3) throws Exception {
        Runnable r0 = new zzcpw(this, r3);
        this.zzg.zza(r0);
        return zzgft.zzh(r2);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzd(final Uri.Builder r3, String r4, InputEvent r5, Integer r6) throws Exception {
        if (r6.intValue() != 1) goto L8;
        Uri.Builder r7 = r3.build().buildUpon();
        zzbeg r0 = zzbep.zzkk;
        r7.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0), "1");
        zzbeg r1 = zzbep.zzkj;
        r7.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1), "12");
        zzbeg r2 = zzbep.zzkl;
        if (r4.contains((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)) == false) goto L10;
        zzbeg r8 = zzbep.zzkm;
        r7.authority((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8));
    L10:
        return zzgft.zzn(zzgfk.zzu(this.zze.zzb(r7.build(), r5)), new zzcpz(r3), this.zzh);
    L8:
        zzbeg r9 = zzbep.zzkj;
        r3.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9), "10");
        return zzgft.zzh(r3.toString());
    }

    final /* synthetic */ com.google.common.util.concurrent.m zze(Uri.Builder r2, final Throwable r3) throws Exception {
        Runnable r0 = new zzcpv(this, r3);
        this.zzg.zza(r0);
        zzbeg r4 = zzbep.zzkj;
        r2.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4), "9");
        return zzgft.zzh(r2.toString());
    }

    final /* synthetic */ void zzg(Throwable r3) {
        zzbeg r0 = zzbep.zzko;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        zzbwl r1 = zzbwj.zzc(this.zzc);
        this.zzb = r1;
        String r2 = "AttributionReporting.getUpdatedUrlAndRegisterSource";
    L5:
        r1.zzh(r3, r2);
        return;
    L7:
        r1 = zzbwj.zza(this.zzc);
        this.zza = r1;
        r2 = "AttributionReportingSampled.getUpdatedUrlAndRegisterSource";
        goto L5
    }

    final /* synthetic */ void zzh(Throwable r3) {
        zzbeg r0 = zzbep.zzko;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        zzbwl r1 = zzbwj.zzc(this.zzc);
        this.zzb = r1;
        String r2 = "AttributionReporting";
    L5:
        r1.zzh(r3, r2);
        return;
    L7:
        r1 = zzbwj.zza(this.zzc);
        this.zza = r1;
        r2 = "AttributionReportingSampled";
        goto L5
    }

    public final void zzi(String r5, zzfoe r6, Random r7) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        zzgft.zzr(zzgft.zzo(zzk(r5, this.zzf.zza(), r7), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkn)).intValue(), TimeUnit.MILLISECONDS, this.zzi), new zzcqc(this, r6, r5), this.zzg);
    }
}
