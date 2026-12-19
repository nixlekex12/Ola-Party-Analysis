package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcjd implements zzcoq {

    @Nullable
    private static zzcjd zza;

    public zzcjd() {
    }

    private static synchronized zzcjd zzD(Context r4, @Nullable zzbrf r5, int r6, boolean r7, int r8, zzcki r9) {
        monitor-enter(zzcjd.class);
        zzcjd r10 = zza;     // Catch: Throwable -> L19
        if (r10 == null) goto L8;
        monitor-exit(zzcjd.class);
        return r10;
    L8:
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Throwable -> L19
        zzbep.zza(r4);     // Catch: Throwable -> L19
        if (((Boolean) zzbgc.zze.zze()).booleanValue() == false) goto L11;
        zzbdz.zzd(r4);     // Catch: Throwable -> L19
    L11:
        zzfik r11 = zzfik.zzd(r4);     // Catch: Throwable -> L19
        VersionInfoParcel r12 = r11.zzc(241806000, false, r8);     // Catch: Throwable -> L19
        r11.zzf(r5);     // Catch: Throwable -> L19
        zzclw r13 = new zzclw(null);     // Catch: Throwable -> L19
        zzcje r2 = new zzcje();     // Catch: Throwable -> L19
        r2.zzf(r12);     // Catch: Throwable -> L19
        r2.zze(r4);     // Catch: Throwable -> L19
        r2.zzd(r0);     // Catch: Throwable -> L19
        r13.zzb(new zzcjg(r2, null));     // Catch: Throwable -> L19
        r13.zzc(new zzcnj(r9));     // Catch: Throwable -> L19
        zzcjd r14 = r13.zza();     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.zzu.zzo().zzu(r4, r12);     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.zzu.zzc().zzi(r4);     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.zzu.zzp().zzl(r4);     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.zzu.zzp().zzk(r4);     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.util.zzd.zza(r4);     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.zzu.zzb().zzd(r4);     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.zzu.zzv().zzb(r4);     // Catch: Throwable -> L19
        r14.zza().zzc();     // Catch: Throwable -> L19
        zzcav.zzd(r4);     // Catch: Throwable -> L19
        zzbeg r15 = zzbep.zzgs;     // Catch: Throwable -> L19
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r15)).booleanValue() == false) goto L16;
        zzbeg r16 = zzbep.zzaw;     // Catch: Throwable -> L19
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r16)).booleanValue() == true) goto L16;
        new zzefm(r4, r12, new zzbdm(new zzbdu(r4)), new zzeer(new zzeen(r4), r14.zzA())).zzb(com.google.android.gms.ads.internal.zzu.zzo().zzi().zzS());     // Catch: Throwable -> L19
    L16:
        zza = r14;     // Catch: Throwable -> L19
        monitor-exit(zzcjd.class);
        return r14;
    L19:
        th = move-exception;
        throw th;
    }

    public static zzcjd zzb(Context r6, @Nullable zzbrf r7, int r8) {
        return zzD(r6, r7, 241806000, false, r8, new zzcki());
    }

    public abstract zzgge zzA();

    public abstract Executor zzB();

    public abstract ScheduledExecutorService zzC();

    public abstract com.google.android.gms.ads.internal.util.zzcf zza();

    public abstract zzcnt zzc();

    public abstract zzcrs zzd();

    public abstract zzctf zze();

    public abstract zzdca zzf();

    public abstract zzdjg zzg();

    public abstract zzdkc zzh();

    public abstract zzdrl zzi();

    public abstract zzdvc zzj();

    public abstract zzdwl zzk();

    public abstract zzdya zzl();

    public abstract zzdyx zzm();

    public abstract zzegk zzn();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzk zzo();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzq zzp();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzaj zzq();

    @Override // com.google.android.gms.internal.ads.zzcoq
    public final zzeyv zzr(zzbxu r2, int r3) {
        return zzs(new zzfay(r2, r3));
    }

    protected abstract zzeyv zzs(zzfay r1);

    public abstract zzfbt zzt();

    public abstract zzfdh zzu();

    public abstract zzfey zzv();

    public abstract zzfgm zzw();

    public abstract zzfid zzx();

    public abstract zzfin zzy();

    public abstract zzfmq zzz();
}
