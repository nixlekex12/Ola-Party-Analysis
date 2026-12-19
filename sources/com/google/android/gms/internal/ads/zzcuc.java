package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcuc implements zzdaz, zzdaf {
    private final Context zza;

    @Nullable
    private final zzchd zzb;
    private final zzfgt zzc;
    private final VersionInfoParcel zzd;

    @Nullable
    private zzehg zze;
    private boolean zzf;
    private final zzehe zzg;

    public zzcuc(Context r1, @Nullable zzchd r2, zzfgt r3, VersionInfoParcel r4, zzehe r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzg = r5;
    }

    private final synchronized void zza() {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc.zzU == true) goto L7;
    L30:
        monitor-exit(this);
        return;
    L7:
        if (this.zzb == null) goto L30;
        if (com.google.android.gms.ads.internal.zzu.zzA().zzl(this.zza) == false) goto L30;
        VersionInfoParcel r0 = this.zzd;     // Catch: Throwable -> L32
        String r4 = r0.buddyApkVersion + "." + r0.clientJarVersion;     // Catch: Throwable -> L32
        zzfhr r1 = this.zzc.zzW;     // Catch: Throwable -> L32
        String r8 = r1.zza();     // Catch: Throwable -> L32
        if (r1.zzc() != 1) goto L13;
        zzehc r10 = zzehc.zzc;     // Catch: Throwable -> L32
        zzehd r9 = zzehd.zzb;     // Catch: Throwable -> L32
    L18:
        zzehg r2 = com.google.android.gms.ads.internal.zzu.zzA().zza(r4, this.zzb.zzG(), "", "javascript", r8, r9, r10, this.zzc.zzam);     // Catch: Throwable -> L32
        this.zze = r2;     // Catch: Throwable -> L32
        Object r3 = this.zzb;     // Catch: Throwable -> L32
        if (r2 == null) goto L30;
        zzfoj r5 = r2.zza();     // Catch: Throwable -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfb)).booleanValue() == false) goto L26;
        com.google.android.gms.ads.internal.zzu.zzA().zzj(r5, this.zzb.zzG());     // Catch: Throwable -> L32
        Iterator r6 = this.zzb.zzV().iterator();     // Catch: Throwable -> L32
    L24:
        if (r6.hasNext() == false) goto L27;
        com.google.android.gms.ads.internal.zzu.zzA().zzg(r5, (View) r6.next());     // Catch: Throwable -> L32
    L27:
        this.zzb.zzat(this.zze);     // Catch: Throwable -> L32
        com.google.android.gms.ads.internal.zzu.zzA().zzk(r5);     // Catch: Throwable -> L32
        this.zzf = true;     // Catch: Throwable -> L32
        this.zzb.zzd("onSdkLoaded", new androidx.collection.a());     // Catch: Throwable -> L32
        monitor-exit(this);
        return;
    L26:
        com.google.android.gms.ads.internal.zzu.zzA().zzj(r5, (View) r3);     // Catch: Throwable -> L32
        goto L27
    L13:
        zzfgt r7 = this.zzc;     // Catch: Throwable -> L32
        zzehc r11 = zzehc.zza;     // Catch: Throwable -> L32
        if (r7.zzf != 1) goto L16;
        zzehd r12 = zzehd.zzc;     // Catch: Throwable -> L32
    L17:
        r9 = r12;
        r10 = r11;
        goto L18
    L16:
        r12 = zzehd.zza;     // Catch: Throwable -> L32
        goto L17
    }

    private final boolean zzb() {
        zzbeg r0 = zzbep.zzfc;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return false;
    L5:
        if (this.zzg.zzd() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final synchronized void zzr() {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (zzb() == false) goto L9;
        this.zzg.zzb();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L9:
        if (this.zzf == true) goto L12;
        zza();     // Catch: Throwable -> L22
    L12:
        if (this.zzc.zzU == true) goto L14;
    L20:
        monitor-exit(this);
        return;
    L14:
        if (this.zze == null) goto L20;
        zzchd r0 = this.zzb;     // Catch: Throwable -> L22
        if (r0 == null) goto L20;
        r0.zzd("onSdkImpression", new androidx.collection.a());     // Catch: Throwable -> L22
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final synchronized void zzs() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (zzb() == false) goto L9;
        this.zzg.zzc();     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L9:
        if (this.zzf == false) goto L12;
        monitor-exit(this);
        return;
    L12:
        zza();     // Catch: Throwable -> L15
        monitor-exit(this);
    }
}
