package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzach {

    @Nullable
    private final Handler zza;

    @Nullable
    private final zzaci zzb;

    public zzach(@Nullable Handler r1, @Nullable zzaci r2) {
        if (r2 != null) goto L5;
        r1 = null;
    L5:
        this.zza = r1;
        this.zzb = r2;
    }

    public final void zza(final String r10, final long r11, final long r13) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzabx(this, r10, r11, r13));
        return;
    }

    public final void zzb(final String r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzacg(this, r3));
        return;
    }

    public final void zzc(final zzix r3) {
        r3.zza();
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzacf(this, r3));
        return;
    }

    public final void zzd(final int r3, final long r4) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzabz(this, r3, r4));
        return;
    }

    public final void zze(final zzix r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzacd(this, r3));
        return;
    }

    public final void zzf(final zzan r3, @Nullable final zziy r4) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzace(this, r3, r4));
        return;
    }

    final /* synthetic */ void zzg(String r8, long r9, long r11) {
        int r0 = zzgd.zza;
        this.zzb.zzp(r8, r9, r11);
    }

    final /* synthetic */ void zzh(String r2) {
        int r0 = zzgd.zza;
        this.zzb.zzq(r2);
    }

    final /* synthetic */ void zzi(zzix r2) {
        r2.zza();
        int r0 = zzgd.zza;
        this.zzb.zzr(r2);
    }

    final /* synthetic */ void zzj(int r2, long r3) {
        int r0 = zzgd.zza;
        this.zzb.zzl(r2, r3);
    }

    final /* synthetic */ void zzk(zzix r2) {
        int r0 = zzgd.zza;
        this.zzb.zzs(r2);
    }

    final /* synthetic */ void zzl(zzan r2, zziy r3) {
        int r0 = zzgd.zza;
        this.zzb.zzu(r2, r3);
    }

    final /* synthetic */ void zzm(Object r2, long r3) {
        int r0 = zzgd.zza;
        this.zzb.zzm(r2, r3);
    }

    final /* synthetic */ void zzn(long r2, int r4) {
        int r0 = zzgd.zza;
        this.zzb.zzt(r2, r4);
    }

    final /* synthetic */ void zzo(Exception r2) {
        int r0 = zzgd.zza;
        this.zzb.zzo(r2);
    }

    final /* synthetic */ void zzp(zzdv r2) {
        int r0 = zzgd.zza;
        this.zzb.zzv(r2);
    }

    public final void zzq(final Object r5) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        final long r1 = SystemClock.elapsedRealtime();
        r0.post(new zzaca(this, r5, r1));
        return;
    }

    public final void zzr(final long r3, final int r5) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzacb(this, r3, r5));
        return;
    }

    public final void zzs(final Exception r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzacc(this, r3));
        return;
    }

    public final void zzt(final zzdv r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzaby(this, r3));
        return;
    }
}
