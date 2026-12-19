package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzahl implements zzahs {
    private final zzahh zza;
    private final zzaij zzb;
    private final boolean zzc;
    private final zzafp zzd;

    private zzahl(zzaij r1, zzafp r2, zzahh r3) {
        this.zzb = r1;
        this.zzc = r2.zzc(r3);
        this.zzd = r2;
        this.zza = r3;
    }

    static zzahl zzi(zzaij r1, zzafp r2, zzahh r3) {
        return new zzahl(r1, r2, r3);
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final int zza(Object r3) {
        zzaij r0 = this.zzb;
        int r1 = r0.zzb(r0.zzc(r3));
        if (this.zzc == true) goto L5;
        return r1;
    L5:
        this.zzd.zza(r3);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final int zzb(Object r3) {
        int r0 = this.zzb.zzc(r3).hashCode();
        if (this.zzc == true) goto L5;
        return r0;
    L5:
        this.zzd.zza(r3);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final Object zzc() {
        zzahh r0 = this.zza;
        if ((r0 instanceof zzafz) == false) goto L7;
        return ((zzafz) r0).zzy();
    L7:
        return r0.zzD().zzs();
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final void zzd(Object r2) {
        this.zzb.zze(r2);
        this.zzd.zzb(r2);
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final void zze(Object r2, Object r3) {
        zzahu.zzB(this.zzb, r2, r3);
        if (this.zzc == true) goto L5;
        return;
    L5:
        this.zzd.zza(r3);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final void zzf(Object r1, zzaja r2) throws IOException {
        this.zzd.zza(r1);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final boolean zzg(Object r3, Object r4) {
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

    @Override // com.google.android.libraries.places.internal.zzahs
    public final boolean zzh(Object r2) {
        this.zzd.zza(r2);
        throw null;
    }
}
