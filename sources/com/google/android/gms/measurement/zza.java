package com.google.android.gms.measurement;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzgi;
import com.google.android.gms.measurement.internal.zzhi;
import com.google.android.gms.measurement.internal.zzhj;
import com.google.android.gms.measurement.internal.zzin;
import com.google.android.gms.measurement.internal.zzll;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends zzd {
    private final zzgi zza;
    private final zzin zzb;

    public zza(@NonNull zzgi r2) {
        super(null);
        Preconditions.checkNotNull(r2);
        this.zza = r2;
        this.zzb = r2.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final int zza(String r2) {
        this.zzb.zzh(r2);
        return 25;
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final long zzb() {
        return this.zza.zzv().zzq();
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Boolean zzc() {
        return this.zzb.zzi();
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Double zzd() {
        return this.zzb.zzj();
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Integer zze() {
        return this.zzb.zzl();
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Long zzf() {
        return this.zzb.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final Object zzg(int r2) {
        if (r2 == 0) goto L18;
        if (r2 == 1) goto L16;
        if (r2 == 2) goto L14;
        if (r2 == 3) goto L12;
        return this.zzb.zzi();
    L12:
        return this.zzb.zzl();
    L14:
        return this.zzb.zzj();
    L16:
        return this.zzb.zzm();
    L18:
        return this.zzb.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final String zzh() {
        return this.zzb.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final String zzi() {
        return this.zzb.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final String zzj() {
        return this.zzb.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final String zzk() {
        return this.zzb.zzo();
    }

    @Override // com.google.android.gms.measurement.zzd
    public final String zzl() {
        return this.zzb.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final List zzm(String r2, String r3) {
        return this.zzb.zzs(r2, r3);
    }

    @Override // com.google.android.gms.measurement.zzd
    public final Map zzn(boolean r4) {
        List r5 = this.zzb.zzt(r4);
        a r0 = new a(r5.size());
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        zzll r1 = (zzll) r6.next();
        Object r2 = r1.zza();
        if (r2 == null) goto L4;
        r0.put(r1.zzb, r2);
        goto L4
    L8:
        return r0;
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final Map zzo(String r2, String r3, boolean r4) {
        return this.zzb.zzu(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzp(String r4) {
        this.zza.zzd().zzd(r4, this.zza.zzaw().elapsedRealtime());
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzq(String r2, String r3, Bundle r4) {
        this.zza.zzq().zzA(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzr(String r4) {
        this.zza.zzd().zze(r4, this.zza.zzaw().elapsedRealtime());
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzs(String r2, String r3, Bundle r4) {
        this.zzb.zzE(r2, r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzt(String r9, String r10, Bundle r11, long r12) {
        this.zzb.zzF(r9, r10, r11, true, false, r12);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzu(zzhj r2) {
        this.zzb.zzK(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzv(Bundle r2) {
        this.zzb.zzQ(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzw(zzhi r2) {
        this.zzb.zzV(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzio
    public final void zzx(zzhj r2) {
        this.zzb.zzab(r2);
    }
}
