package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzflk {
    final /* synthetic */ zzfll zza;
    private final Object zzb;

    @Nullable
    private final String zzc;
    private final com.google.common.util.concurrent.m zzd;
    private final List zze;
    private final com.google.common.util.concurrent.m zzf;

    private zzflk(zzfll r1, Object r2, String r3, com.google.common.util.concurrent.m r4, List r5, com.google.common.util.concurrent.m r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    /* synthetic */ zzflk(zzfll r8, Object r9, String r10, com.google.common.util.concurrent.m r11, List r12, com.google.common.util.concurrent.m r13, zzflj r14) {
        this(r8, r9, null, r11, r12, r13);
    }

    public final zzfky zza() {
        Object r1 = this.zzb;
        String r2 = this.zzc;
        if (r2 != null) goto L5;
        r2 = this.zza.zzf(r1);
    L5:
        final zzfky r0 = new zzfky(r1, r2, this.zzf);
        zzfll.zzc(this.zza).zza(r0);
        com.google.common.util.concurrent.m r3 = this.zzd;
        Runnable r4 = new zzflh(this, r0);
        zzgge r5 = zzcci.zzf;
        r3.addListener(r4, r5);
        zzgft.zzr(r0, new zzfli(this, r0), r5);
        return r0;
    }

    public final zzflk zzb(Object r3) {
        return this.zza.zzb(r3, zza());
    }

    public final zzflk zzc(Class r10, zzgfa r11) {
        zzgge r0 = zzfll.zze(this.zza);
        com.google.common.util.concurrent.m r7 = zzgft.zzf(this.zzf, r10, r11, r0);
        return new zzflk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, r7);
    }

    public final zzflk zzd(final com.google.common.util.concurrent.m r2) {
        return zzg(new zzflg(r2), zzcci.zzf);
    }

    public final zzflk zze(final zzfkw r2) {
        return zzf(new zzflf(r2));
    }

    public final zzflk zzf(zzgfa r2) {
        return zzg(r2, zzfll.zze(this.zza));
    }

    public final zzflk zzg(zzgfa r9, Executor r10) {
        com.google.common.util.concurrent.m r0 = this.zzf;
        return new zzflk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzgft.zzn(r0, r9, r10));
    }

    public final zzflk zzh(String r9) {
        com.google.common.util.concurrent.m r4 = this.zzd;
        List r5 = this.zze;
        com.google.common.util.concurrent.m r6 = this.zzf;
        return new zzflk(this.zza, this.zzb, r9, r4, r5, r6);
    }

    public final zzflk zzi(long r10, TimeUnit r12) {
        ScheduledExecutorService r0 = zzfll.zzg(this.zza);
        com.google.common.util.concurrent.m r7 = zzgft.zzo(this.zzf, r10, r12, r0);
        return new zzflk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, r7);
    }
}
