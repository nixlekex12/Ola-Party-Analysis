package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzdj implements zzdp {
    private final zzdf zza;
    private final zzeg zzb;
    private final boolean zzc;
    private final zzbo zzd;

    private zzdj(zzeg r1, zzbo r2, zzdf r3) {
        this.zzb = r1;
        this.zzc = r2.zzc(r3);
        this.zzd = r2;
        this.zza = r3;
    }

    static zzdj zzc(zzeg r1, zzbo r2, zzdf r3) {
        return new zzdj(r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final int zza(Object r3) {
        zzeg r0 = this.zzb;
        int r1 = r0.zzb(r0.zzd(r3));
        if (this.zzc == true) goto L5;
        return r1;
    L5:
        this.zzd.zza(r3);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final int zzb(Object r3) {
        int r0 = this.zzb.zzd(r3).hashCode();
        if (this.zzc == true) goto L5;
        return r0;
    L5:
        this.zzd.zza(r3);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final Object zze() {
        zzdf r0 = this.zza;
        if ((r0 instanceof zzcb) == false) goto L7;
        return ((zzcb) r0).zzi();
    L7:
        return r0.zzk().zze();
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final void zzf(Object r2) {
        this.zzb.zzg(r2);
        this.zzd.zzb(r2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final void zzg(Object r2, Object r3) {
        zzdr.zzB(this.zzb, r2, r3);
        if (this.zzc == true) goto L5;
        return;
    L5:
        this.zzd.zza(r3);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final void zzh(Object r1, byte[] r2, int r3, int r4, zzan r5) throws IOException {
        zzcb r6 = (zzcb) r1;
        if (r6.zzc != zzeh.zzc()) goto L6;
        r6.zzc = zzeh.zzf();
    L6:
        zzby r7 = (zzby) r1;
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final void zzi(Object r1, zzey r2) throws IOException {
        this.zzd.zza(r1);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final boolean zzj(Object r3, Object r4) {
        if (this.zzb.zzd(r3).equals(this.zzb.zzd(r4)) == true) goto L7;
        return false;
    L7:
        if (this.zzc == true) goto L10;
        return true;
    L10:
        this.zzd.zza(r3);
        this.zzd.zza(r4);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final boolean zzk(Object r2) {
        this.zzd.zza(r2);
        throw null;
    }
}
