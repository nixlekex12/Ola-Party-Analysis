package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaai {
    public static final zzaac zza = null;
    public static final zzaac zzb = null;
    public static final zzaac zzc = null;
    public static final zzaac zzd = null;
    private final ExecutorService zze;

    @Nullable
    private zzaad zzf;

    @Nullable
    private IOException zzg;

    static {
        zza = new zzaac(0, -9223372036854775807L, null);
        zzb = new zzaac(1, -9223372036854775807L, null);
        zzc = new zzaac(2, -9223372036854775807L, null);
        zzd = new zzaac(3, -9223372036854775807L, null);
    }

    public zzaai(String r1) {
        this.zze = zzgd.zzE("ExoPlayer:Loader:ProgressiveMediaPeriod");
    }

    public static zzaac zzb(boolean r2, long r3) {
        return new zzaac(r2 ? 1 : 0, r3, null);
    }

    static /* bridge */ /* synthetic */ zzaad zzc(zzaai r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ ExecutorService zzd(zzaai r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ void zze(zzaai r0, zzaad r1) {
        r0.zzf = r1;
    }

    static /* bridge */ /* synthetic */ void zzf(zzaai r0, IOException r1) {
        r0.zzg = r1;
    }

    public final long zza(zzaae r12, zzaaa r13, int r14) {
        Looper r2 = Looper.myLooper();
        zzeq.zzb(r2);
        this.zzg = null;
        long r8 = SystemClock.elapsedRealtime();
        new zzaad(this, r2, r12, r13, r14, r8).zzc(0);
        return r8;
    }

    public final void zzg() {
        zzaad r0 = this.zzf;
        zzeq.zzb(r0);
        r0.zza(false);
    }

    public final void zzh() {
        this.zzg = null;
    }

    public final void zzi(int r2) throws IOException {
        IOException r0 = this.zzg;
        if (r0 != null) goto L8;
        zzaad r1 = this.zzf;
        if (r1 == null) goto L9;
        r1.zzb(r2);
        return;
    L9:
        return;
    L8:
        throw r0;
    }

    public final void zzj(@Nullable zzaaf r3) {
        zzaad r0 = this.zzf;
        if (r0 == null) goto L5;
        r0.zza(true);
    L5:
        this.zze.execute(new zzaag(r3));
        this.zze.shutdown();
    }

    public final boolean zzk() {
        if (this.zzg == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzl() {
        if (this.zzf == null) goto L6;
        return true;
    L6:
        return false;
    }
}
