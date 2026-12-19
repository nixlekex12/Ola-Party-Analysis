package com.google.firebase.analytics;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.gms.measurement.internal.zzhi;
import com.google.android.gms.measurement.internal.zzhj;
import com.google.android.gms.measurement.internal.zzio;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzc implements zzio {
    final /* synthetic */ zzee zza;

    zzc(zzee r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final int zza(String r2) {
        return this.zza.zza(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final long zzb() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    @Nullable
    public final Object zzg(int r2) {
        return this.zza.zzh(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    @Nullable
    public final String zzh() {
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    @Nullable
    public final String zzi() {
        return this.zza.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    @Nullable
    public final String zzj() {
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    @Nullable
    public final String zzk() {
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final List zzm(@Nullable String r2, @Nullable String r3) {
        return this.zza.zzp(r2, r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final Map zzo(@Nullable String r2, @Nullable String r3, boolean r4) {
        return this.zza.zzq(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzp(String r2) {
        this.zza.zzu(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzq(String r2, @Nullable String r3, @Nullable Bundle r4) {
        this.zza.zzv(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzr(String r2) {
        this.zza.zzw(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzs(String r2, String r3, Bundle r4) {
        this.zza.zzy(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzt(String r7, String r8, Bundle r9, long r10) {
        this.zza.zzz(r7, r8, r9, r10);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzu(zzhj r2) {
        this.zza.zzB(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzv(Bundle r2) {
        this.zza.zzD(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzw(zzhi r2) {
        this.zza.zzJ(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzx(zzhj r2) {
        this.zza.zzO(r2);
    }
}
