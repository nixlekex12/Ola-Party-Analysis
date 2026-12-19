package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfr extends zzjy implements zzlk {
    private zzfr() {
        super(zzfs.zzf());
    }

    /* synthetic */ zzfr(zzfj r1) {
        super(zzfs.zzf());
    }

    public final int zza() {
        return ((zzfs) this.zza).zzb();
    }

    public final long zzb() {
        return ((zzfs) this.zza).zzc();
    }

    public final long zzc() {
        return ((zzfs) this.zza).zzd();
    }

    public final zzfr zzd(Iterable r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzm((zzfs) this.zza, r2);
        return this;
    }

    public final zzfr zze(zzfv r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzk((zzfs) this.zza, (zzfw) r2.zzaE());
        return this;
    }

    public final zzfr zzf(zzfw r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzk((zzfs) this.zza, r2);
        return this;
    }

    public final zzfr zzg() {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzn((zzfs) this.zza);
        return this;
    }

    public final zzfr zzh(int r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzo((zzfs) this.zza, r2);
        return this;
    }

    public final zzfr zzi(String r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzp((zzfs) this.zza, r2);
        return this;
    }

    public final zzfr zzj(int r2, zzfv r3) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzj((zzfs) this.zza, r2, (zzfw) r3.zzaE());
        return this;
    }

    public final zzfr zzk(int r2, zzfw r3) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzj((zzfs) this.zza, r2, r3);
        return this;
    }

    public final zzfr zzl(long r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzr((zzfs) this.zza, r2);
        return this;
    }

    public final zzfr zzm(long r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfs.zzq((zzfs) this.zza, r2);
        return this;
    }

    public final zzfw zzn(int r2) {
        return ((zzfs) this.zza).zzg(r2);
    }

    public final String zzo() {
        return ((zzfs) this.zza).zzh();
    }

    public final List zzp() {
        return Collections.unmodifiableList(((zzfs) this.zza).zzi());
    }

    public final boolean zzq() {
        return ((zzfs) this.zza).zzu();
    }
}
