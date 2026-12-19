package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqn {

    @Nullable
    private final Handler zza;

    @Nullable
    private final zzqo zzb;

    public zzqn(@Nullable Handler r1, @Nullable zzqo r2) {
        if (r2 != null) goto L5;
        r1 = null;
    L5:
        this.zza = r1;
        this.zzb = r2;
    }

    public final void zza(final Exception r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqh(this, r3));
        return;
    }

    public final void zzb(final Exception r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqi(this, r3));
        return;
    }

    public final void zzc(final zzqp r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqf(this, r3));
        return;
    }

    public final void zzd(final zzqp r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqg(this, r3));
        return;
    }

    public final void zze(final String r10, final long r11, final long r13) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzql(this, r10, r11, r13));
        return;
    }

    public final void zzf(final String r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqm(this, r3));
        return;
    }

    public final void zzg(final zzix r3) {
        r3.zza();
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqc(this, r3));
        return;
    }

    public final void zzh(final zzix r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqb(this, r3));
        return;
    }

    public final void zzi(final zzan r3, @Nullable final zziy r4) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqj(this, r3, r4));
        return;
    }

    final /* synthetic */ void zzj(Exception r2) {
        int r0 = zzgd.zza;
        this.zzb.zza(r2);
    }

    final /* synthetic */ void zzk(Exception r2) {
        int r0 = zzgd.zza;
        this.zzb.zzh(r2);
    }

    final /* synthetic */ void zzl(zzqp r2) {
        int r0 = zzgd.zza;
        this.zzb.zzi(r2);
    }

    final /* synthetic */ void zzm(zzqp r2) {
        int r0 = zzgd.zza;
        this.zzb.zzj(r2);
    }

    final /* synthetic */ void zzn(String r8, long r9, long r11) {
        int r0 = zzgd.zza;
        this.zzb.zzb(r8, r9, r11);
    }

    final /* synthetic */ void zzo(String r2) {
        int r0 = zzgd.zza;
        this.zzb.zzc(r2);
    }

    final /* synthetic */ void zzp(zzix r2) {
        r2.zza();
        int r0 = zzgd.zza;
        this.zzb.zzd(r2);
    }

    final /* synthetic */ void zzq(zzix r2) {
        int r0 = zzgd.zza;
        this.zzb.zze(r2);
    }

    final /* synthetic */ void zzr(zzan r2, zziy r3) {
        int r0 = zzgd.zza;
        this.zzb.zzf(r2, r3);
    }

    final /* synthetic */ void zzs(long r2) {
        int r0 = zzgd.zza;
        this.zzb.zzg(r2);
    }

    final /* synthetic */ void zzt(boolean r2) {
        int r0 = zzgd.zza;
        this.zzb.zzn(r2);
    }

    final /* synthetic */ void zzu(int r8, long r9, long r11) {
        int r0 = zzgd.zza;
        this.zzb.zzk(r8, r9, r11);
    }

    public final void zzv(final long r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqd(this, r3));
        return;
    }

    public final void zzw(final boolean r3) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqk(this, r3));
        return;
    }

    public final void zzx(final int r10, final long r11, final long r13) {
        Handler r0 = this.zza;
        if (r0 == null) goto L6;
        r0.post(new zzqe(this, r10, r11, r13));
        return;
    }
}
