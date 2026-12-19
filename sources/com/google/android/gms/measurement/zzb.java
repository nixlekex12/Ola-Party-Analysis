package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzhi;
import com.google.android.gms.measurement.internal.zzhj;
import com.google.android.gms.measurement.internal.zzio;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzb extends zzd {
    private final zzio zza;

    public zzb(zzio r2) {
        super(null);
        Preconditions.checkNotNull(r2);
        this.zza = r2;
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final int zza(String r2) {
        return this.zza.zza(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final long zzb() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Boolean zzc() {
        return (Boolean) this.zza.zzg(4);
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Double zzd() {
        return (Double) this.zza.zzg(2);
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Integer zze() {
        return (Integer) this.zza.zzg(3);
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Long zzf() {
        return (Long) this.zza.zzg(1);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final Object zzg(int r2) {
        return this.zza.zzg(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final String zzh() {
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final String zzi() {
        return this.zza.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final String zzj() {
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final String zzk() {
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.measurement.zzd
    public final String zzl() {
        return (String) this.zza.zzg(0);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final List zzm(String r2, String r3) {
        return this.zza.zzm(r2, r3);
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Map zzn(boolean r3) {
        return this.zza.zzo(null, null, r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final Map zzo(String r2, String r3, boolean r4) {
        return this.zza.zzo(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzp(String r2) {
        this.zza.zzp(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzq(String r2, String r3, Bundle r4) {
        this.zza.zzq(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzr(String r2) {
        this.zza.zzr(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzs(String r2, String r3, Bundle r4) {
        this.zza.zzs(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzt(String r7, String r8, Bundle r9, long r10) {
        this.zza.zzt(r7, r8, r9, r10);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzu(zzhj r2) {
        this.zza.zzu(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzv(Bundle r2) {
        this.zza.zzv(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzw(zzhi r2) {
        this.zza.zzw(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzx(zzhj r2) {
        this.zza.zzx(r2);
    }
}
