package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzei extends zzjy implements zzlk {
    private zzei() {
        super(zzej.zzd());
    }

    /* synthetic */ zzei(zzef r1) {
        super(zzej.zzd());
    }

    public final int zza() {
        return ((zzej) this.zza).zza();
    }

    public final zzei zzb(String r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzej.zzi((zzej) this.zza, r2);
        return this;
    }

    public final zzei zzc(int r2, zzel r3) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzej.zzj((zzej) this.zza, r2, r3);
        return this;
    }

    public final zzel zzd(int r2) {
        return ((zzej) this.zza).zze(r2);
    }

    public final String zze() {
        return ((zzej) this.zza).zzg();
    }
}
