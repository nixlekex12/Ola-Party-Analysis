package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcey implements zzhb {
    private final Context zza;
    private final zzhb zzb;
    private final String zzc;
    private final int zzd;
    private final boolean zze;
    private InputStream zzf;
    private boolean zzg;
    private Uri zzh;
    private volatile zzbcy zzi;
    private boolean zzj;
    private boolean zzk;
    private final AtomicLong zzl;
    private zzhh zzm;

    public zzcey(Context r1, zzhb r2, String r3, int r4, zzie r5, zzcex r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzl = new AtomicLong(-1);
        zzbeg r7 = zzbep.zzbR;
        this.zze = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue();
    }

    private final boolean zzg() {
        if (this.zze == true) goto L5;
        return false;
    L5:
        zzbeg r0 = zzbep.zzer;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
    L11:
        zzbeg r1 = zzbep.zzes;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L14;
    L16:
        return false;
    L14:
        if (this.zzk == true) goto L16;
        return true;
    L8:
        if (this.zzj == true) goto L11;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r2, int r3, int r4) throws IOException {
        if (this.zzg == false) goto L10;
        InputStream r0 = this.zzf;
        if (r0 == null) goto L8;
        return r0.read(r2, r3, r4);
    L8:
        return this.zzb.zza(r2, r3, r4);
    L10:
        throw new IOException("Attempt to read closed CacheDataSource.");
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r6) throws IOException {
        if (this.zzg == true) goto L37;
        this.zzg = true;
        Uri r0 = r6.zza;
        this.zzh = r0;
        this.zzm = r6;
        this.zzi = zzbcy.zza(r0);
        zzbeg r1 = zzbep.zzeo;
        zzbcv r2 = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L22;
        if (this.zzi == null) goto L32;
        zzbcy r3 = this.zzi;
        r3.zzh = r6.zze;
        zzbcy r7 = this.zzi;
        r7.zzi = zzfyv.zzc(this.zzc);
        zzbcy r8 = this.zzi;
        r8.zzj = this.zzd;
        if (this.zzi.zzg == false) goto L11;
        zzbeg r9 = zzbep.zzeq;
    L12:
        long r4 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).longValue();
        com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        com.google.android.gms.ads.internal.zzu.zzd();
        Future r10 = zzbdj.zza(this.zza, this.zzi);
        zzbdk r5 = (zzbdk) r10.get(r4, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L17 Throwable -> L18 Throwable -> L38
        r5.zzd();     // Catch: InterruptedException -> L17 Throwable -> L18 Throwable -> L38
        this.zzj = r5.zzf();     // Catch: InterruptedException -> L17 Throwable -> L18 Throwable -> L38
        this.zzk = r5.zze();     // Catch: InterruptedException -> L17 Throwable -> L18 Throwable -> L38
        r5.zza();     // Catch: InterruptedException -> L17 Throwable -> L18 Throwable -> L38
        if (zzg() == true) goto L39;
        this.zzf = r5.zzc();     // Catch: InterruptedException -> L17 Throwable -> L18 Throwable -> L38
    L39:
    L18:
        r10.cancel(false);     // Catch: Throwable -> L38
    L17:
        r10.cancel(false);     // Catch: Throwable -> L38
        Thread.currentThread().interrupt();     // Catch: Throwable -> L38
    L19:
        com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        throw null;
    L11:
        r9 = zzbep.zzep;
    L32:
        if (this.zzi == null) goto L35;
        zzhf r11 = r6.zza();
        r11.zzd(Uri.parse(this.zzi.zza));
        this.zzm = r11.zze();
    L35:
        return this.zzb.zzb(this.zzm);
    L22:
        if (this.zzi == null) goto L24;
        zzbcy r12 = this.zzi;
        r12.zzh = r6.zze;
        zzbcy r13 = this.zzi;
        r13.zzi = zzfyv.zzc(this.zzc);
        zzbcy r14 = this.zzi;
        r14.zzj = this.zzd;
        r2 = com.google.android.gms.ads.internal.zzu.zzc().zzb(this.zzi);
    L24:
        if (r2 == null) goto L32;
        if (r2.zze() == false) goto L32;
        this.zzj = r2.zzg();
        this.zzk = r2.zzf();
        if (zzg() == true) goto L32;
        this.zzf = r2.zzc();
        return -1;
    L37:
        throw new IOException("Attempt to open an already open CacheDataSource.");
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final Uri zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws IOException {
        if (this.zzg == false) goto L11;
        this.zzg = false;
        this.zzh = null;
        InputStream r1 = this.zzf;
        if (r1 == null) goto L8;
        IOUtils.closeQuietly(r1);
        this.zzf = null;
        return;
    L8:
        this.zzb.zzd();
        return;
    L11:
        throw new IOException("Attempt to close an already closed CacheDataSource.");
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final /* synthetic */ Map zze() {
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzf(zzie r1) {
    }
}
