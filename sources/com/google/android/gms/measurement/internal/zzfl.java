package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfl {

    @VisibleForTesting
    final String zza;
    final /* synthetic */ zzfn zzb;
    private final String zzc;
    private final String zzd;
    private final long zze;

    /* synthetic */ zzfl(zzfn r1, String r2, long r3, zzfk r5) {
        this.zzb = r1;
        Preconditions.checkNotEmpty("health_monitor");
        if (r3 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.checkArgument(r4);
        this.zza = "health_monitor:start";
        this.zzc = "health_monitor:count";
        this.zzd = "health_monitor:value";
        this.zze = r3;
        return;
    L5:
        r4 = false;
        goto L6
    }

    @WorkerThread
    private final long zzc() {
        return this.zzb.zza().getLong(this.zza, 0);
    }

    @WorkerThread
    private final void zzd() {
        this.zzb.zzg();
        long r0 = this.zzb.zzs.zzaw().currentTimeMillis();
        SharedPreferences.Editor r2 = this.zzb.zza().edit();
        r2.remove(this.zzc);
        r2.remove(this.zzd);
        r2.putLong(this.zza, r0);
        r2.apply();
    }

    @WorkerThread
    public final Pair zza() {
        this.zzb.zzg();
        this.zzb.zzg();
        long r0 = zzc();
        if (r0 != 0) goto L5;
        zzd();
        long r1 = 0;
    L6:
        long r4 = this.zze;
        if (r1 >= r4) goto L10;
        return null;
    L10:
        if (r1 <= (r4 + r4)) goto L13;
        zzd();
        return null;
    L13:
        String r2 = this.zzb.zza().getString(this.zzd, null);
        long r5 = this.zzb.zza().getLong(this.zzc, 0);
        zzd();
        if (r2 == null) goto L21;
        if (r5 <= 0) goto L21;
        return new Pair(r2, Long.valueOf(r5));
    L21:
        return zzfn.zza;
    L5:
        r1 = Math.abs(r0 - this.zzb.zzs.zzaw().currentTimeMillis());
        goto L6
    }

    @WorkerThread
    public final void zzb(String r8, long r9) {
        this.zzb.zzg();
        if (zzc() != 0) goto L5;
        zzd();
    L5:
        if (r8 != null) goto L7;
        r8 = "";
    L7:
        long r10 = this.zzb.zza().getLong(this.zzc, 0);
        if (r10 > 0) goto L11;
        SharedPreferences.Editor r11 = this.zzb.zza().edit();
        r11.putString(this.zzd, r8);
        r11.putLong(this.zzc, 1);
        r11.apply();
        return;
    L11:
        long r0 = this.zzb.zzs.zzv().zzG().nextLong();
        long r12 = r10 + 1;
        long r4 = Long.MAX_VALUE / r12;
        SharedPreferences.Editor r6 = this.zzb.zza().edit();
        if ((r0 & Long.MAX_VALUE) >= r4) goto L14;
        r6.putString(this.zzd, r8);
    L14:
        r6.putLong(this.zzc, r12);
        r6.apply();
    }
}
