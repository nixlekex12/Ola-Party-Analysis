package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeg extends zzjy implements zzlk {
    private zzeg() {
        super(zzeh.zzd());
    }

    /* synthetic */ zzeg(zzef r1) {
        super(zzeh.zzd());
    }

    public final int zza() {
        return ((zzeh) this.zza).zzb();
    }

    public final int zzb() {
        return ((zzeh) this.zza).zzc();
    }

    public final zzeg zzc(int r2, zzei r3) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzeh.zzj((zzeh) this.zza, r2, (zzej) r3.zzaE());
        return this;
    }

    public final zzeg zzd(int r2, zzer r3) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzeh.zzi((zzeh) this.zza, r2, (zzes) r3.zzaE());
        return this;
    }

    public final zzej zze(int r2) {
        return ((zzeh) this.zza).zze(r2);
    }

    public final zzes zzf(int r2) {
        return ((zzeh) this.zza).zzf(r2);
    }
}
