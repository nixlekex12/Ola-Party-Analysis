package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfd extends zzjy implements zzlk {
    private zzfd() {
        super(zzfe.zzf());
    }

    /* synthetic */ zzfd(zzey r1) {
        super(zzfe.zzf());
    }

    public final int zza() {
        return ((zzfe) this.zza).zzb();
    }

    public final zzfc zzb(int r2) {
        return ((zzfe) this.zza).zzd(r2);
    }

    public final zzfd zzc() {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfe.zzp((zzfe) this.zza);
        return this;
    }

    public final zzfd zzd(int r2, zzfb r3) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zzfe.zzo((zzfe) this.zza, r2, (zzfc) r3.zzaE());
        return this;
    }

    public final String zze() {
        return ((zzfe) this.zza).zzi();
    }

    public final List zzf() {
        return Collections.unmodifiableList(((zzfe) this.zza).zzj());
    }

    public final List zzg() {
        return Collections.unmodifiableList(((zzfe) this.zza).zzk());
    }
}
