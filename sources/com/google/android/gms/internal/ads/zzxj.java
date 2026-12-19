package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxj extends zzdc {
    private static final Object zzc = null;
    private static final zzbu zzd = null;
    private final long zze;
    private final long zzf;
    private final boolean zzg;

    @Nullable
    private final zzbu zzh;

    @Nullable
    private final zzbk zzi;

    static {
        zzc = new Object();
        zzaw r0 = new zzaw();
        r0.zza("SinglePeriodTimeline");
        r0.zzb(Uri.EMPTY);
        zzd = r0.zzc();
    }

    public zzxj(long r4, long r6, long r8, long r10, long r12, long r14, long r16, boolean r18, boolean r19, boolean r20, @Nullable Object r21, zzbu r22, @Nullable zzbk r23) {
        this.zze = r10;
        this.zzf = r12;
        this.zzg = r18;
        r22.getClass();
        this.zzh = r22;
        this.zzi = r23;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zza(Object r2) {
        if (zzc.equals(r2) == false) goto L6;
        return 0;
    L6:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzb() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzc() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final zzcz zzd(int r11, zzcz r12, boolean r13) {
        zzeq.zza(r11, 0, 1);
        if (r13 == false) goto L5;
        Object r14 = zzc;
    L6:
        r12.zzl(null, r14, 0, this.zze, 0, zzd.zza, false);
        return r12;
    L5:
        r14 = null;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final zzdb zze(int r23, zzdb r24, long r25) {
        zzeq.zza(r23, 0, 1);
        Object r2 = zzdb.zza;
        zzbu r3 = this.zzh;
        long r4 = this.zzf;
        zzbk r13 = this.zzi;
        r24.zza(r2, r3, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.zzg, false, r13, 0, r4, 0, 0, 0);
        return r24;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final Object zzf(int r3) {
        zzeq.zza(r3, 0, 1);
        return zzc;
    }
}
