package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzfz implements zzfb {

    @GuardedBy
    private static final List zza = null;
    private final Handler zzb;

    static {
        zza = new ArrayList(50);
    }

    public zzfz(Handler r1) {
        this.zzb = r1;
    }

    static /* bridge */ /* synthetic */ void zzl(zzfy r3) {
        List r0 = zza;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r0.size() >= 50) goto L7;
        r0.add(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    private static zzfy zzm() {
        List r0 = zza;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r0.isEmpty() == false) goto L7;
        zzfy r1 = new zzfy(null);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = (zzfy) r0.remove(r0.size() - 1);     // Catch: Throwable -> L10
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final Looper zza() {
        return this.zzb.getLooper();
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final zzfa zzb(int r3) {
        Handler r0 = this.zzb;
        zzfy r1 = zzm();
        r1.zzb(r0.obtainMessage(r3), this);
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final zzfa zzc(int r3, @Nullable Object r4) {
        Handler r0 = this.zzb;
        zzfy r1 = zzm();
        r1.zzb(r0.obtainMessage(r3, r4), this);
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final zzfa zzd(int r3, int r4, int r5) {
        Handler r6 = this.zzb;
        zzfy r0 = zzm();
        r0.zzb(r6.obtainMessage(1, r4, r5), this);
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final void zze(@Nullable Object r2) {
        this.zzb.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final void zzf(int r2) {
        this.zzb.removeMessages(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final boolean zzg(int r2) {
        return this.zzb.hasMessages(0);
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final boolean zzh(Runnable r2) {
        return this.zzb.post(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final boolean zzi(int r2) {
        return this.zzb.sendEmptyMessage(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final boolean zzj(int r2, long r3) {
        return this.zzb.sendEmptyMessageAtTime(2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final boolean zzk(zzfa r2) {
        return ((zzfy) r2).zzc(this.zzb);
    }
}
