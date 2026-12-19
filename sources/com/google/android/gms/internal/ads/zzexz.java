package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexz {
    private final Context zza;
    private final Set zzb;
    private final Executor zzc;
    private final zzfmn zzd;
    private final zzdvc zze;
    private long zzf;

    @GuardedBy
    private int zzg;

    public zzexz(Context r1, Executor r2, Set r3, zzfmn r4, zzdvc r5) {
        this.zza = r1;
        this.zzc = r2;
        this.zzb = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    public final com.google.common.util.concurrent.m zza(final Object r14, @Nullable final Bundle r15) {
        zzfmc r0 = zzfmb.zza(this.zza, zzfmu.zzo);
        r0.zzj();
        final ArrayList r1 = new ArrayList(this.zzb.size());
        List r2 = new ArrayList();
        zzbeg r3 = zzbep.zzlM;
        if (((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).isEmpty() == true) goto L5;
        r2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).split(","));
    L5:
        this.zzf = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        final Bundle r4 = new Bundle();
        zzbeg r5 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L13;
        if (r15 == null) goto L13;
        long r6 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        if ((r14 instanceof Bundle) == false) goto L11;
        zzdul r7 = zzdul.zzc;
    L12:
        r15.putLong(r7.zza(), r6);
        goto L13
    L11:
        r7 = zzdul.zzf;
    L13:
        Iterator r8 = this.zzb.iterator();
    L15:
        if (r8.hasNext() == false) goto L23;
        final zzexw r9 = (zzexw) r8.next();
        if (r2.contains(String.valueOf(r9.zza())) == true) goto L15;
        zzbeg r10 = zzbep.zzge;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue() == false) goto L22;
        if (r9.zza() == 44) goto L15;
    L22:
        final long r11 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        com.google.common.util.concurrent.m r12 = r9.zzb();
        r12.addListener(new zzexx(this, r11, r9, r4), zzcci.zzf);
        r1.add(r12);
        goto L15
    L23:
        com.google.common.util.concurrent.m r16 = zzgft.zzb(r1).zza(new zzexy(r1, r14, r15, r4), this.zzc);
        if (zzfmq.zza() == false) goto L26;
        zzfmm.zzb(r16, this.zzd, r0);
    L26:
        return r16;
    }

    public final void zzb(long r5, zzexw r7, Bundle r8) {
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r5;
        if (((Boolean) zzbgm.zza.zze()).booleanValue() == false) goto L6;
        com.google.android.gms.ads.internal.util.zze.zza("Signal runtime (ms) : " + zzfyv.zzc(r7.getClass().getCanonicalName()) + " = " + r0);
    L6:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcd)).booleanValue() == false) goto L17;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzce)).booleanValue() == false) goto L17;
        monitor-enter(this);
        r8.putLong("sig" + r7.zza(), r0);     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L17:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcb)).booleanValue() == true) goto L19;
        return;
    L19:
        zzdvb r6 = this.zze.zza();
        r6.zzb("action", "lat_ms");
        r6.zzb("lat_grp", "sig_lat_grp");
        r6.zzb("lat_id", String.valueOf(r7.zza()));
        r6.zzb("clat_ms", String.valueOf(r0));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcc)).booleanValue() == false) goto L45;
        monitor-enter(this);
        this.zzg++;     // Catch: Throwable -> L42
        monitor-exit(this);     // Catch: Throwable -> L42
        r6.zzb("seq_num", com.google.android.gms.ads.internal.zzu.zzo().zzh().zzd());
        monitor-enter(this);
    L39:
        th = move-exception;
        throw th;
    L27:
        if (this.zzg == this.zzb.size()) goto L29;
    L37:
        monitor-exit(this);     // Catch: Throwable -> L39
        goto L45
    L29:
        if (this.zzf == 0) goto L37;
        this.zzg = 0;     // Catch: Throwable -> L39
        String r9 = String.valueOf(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zzf);     // Catch: Throwable -> L39
        if (r7.zza() > 39) goto L33;
    L36:
        String r10 = "lat_clsg";
    L35:
        r6.zzb(r10, r9);     // Catch: Throwable -> L39
        goto L37
    L33:
        if (r7.zza() >= 52) goto L36;
        r10 = "lat_gmssg";
    L42:
        th = move-exception;
        throw th;
    L45:
        r6.zzg();
    }
}
