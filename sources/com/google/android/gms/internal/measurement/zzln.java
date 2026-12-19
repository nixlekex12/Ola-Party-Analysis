package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzln implements zzlu {
    private final zzlj zza;
    private final zzml zzb;
    private final boolean zzc;
    private final zzjp zzd;

    private zzln(zzml r1, zzjp r2, zzlj r3) {
        this.zzb = r1;
        this.zzc = r2.zzc(r3);
        this.zzd = r2;
        this.zza = r3;
    }

    static zzln zzc(zzml r1, zzjp r2, zzlj r3) {
        return new zzln(r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(Object r3) {
        zzml r0 = this.zzb;
        int r1 = r0.zzb(r0.zzc(r3));
        if (this.zzc == true) goto L5;
        return r1;
    L5:
        this.zzd.zza(r3);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(Object r3) {
        int r0 = this.zzb.zzc(r3).hashCode();
        if (this.zzc == true) goto L5;
        return r0;
    L5:
        this.zzd.zza(r3);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final Object zze() {
        return this.zza.zzbI().zzaG();
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzf(Object r2) {
        this.zzb.zzg(r2);
        this.zzd.zzb(r2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzg(Object r2, Object r3) {
        zzlw.zzF(this.zzb, r2, r3);
        if (this.zzc == false) goto L6;
        zzlw.zzE(this.zzd, r2, r3);
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzh(Object r1, byte[] r2, int r3, int r4, zzio r5) throws IOException {
        zzkc r6 = (zzkc) r1;
        if (r6.zzc != zzmm.zzc()) goto L6;
        r6.zzc = zzmm.zze();
    L6:
        zzjz r7 = (zzjz) r1;
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzi(Object r1, zznd r2) throws IOException {
        this.zzd.zza(r1);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzj(Object r3, Object r4) {
        if (this.zzb.zzc(r3).equals(this.zzb.zzc(r4)) == true) goto L7;
        return false;
    L7:
        if (this.zzc == true) goto L10;
        return true;
    L10:
        this.zzd.zza(r3);
        this.zzd.zza(r4);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzk(Object r2) {
        this.zzd.zza(r2);
        throw null;
    }
}
