package com.google.android.gms.internal.ads;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzzm {

    @Nullable
    private zzzl zza;

    @Nullable
    private zzzu zzb;

    public zzzm() {
    }

    @Nullable
    public zzmo zze() {
        throw null;
    }

    @CallSuper
    public void zzj() {
        this.zza = null;
        this.zzb = null;
    }

    public void zzk(zzk r1) {
        throw null;
    }

    public boolean zzn() {
        throw null;
    }

    public abstract zzzn zzp(zzmp[] r1, zzxr r2, zzvo r3, zzdc r4) throws zzjh;

    public abstract void zzq(@Nullable Object r1);

    protected final zzzu zzr() {
        zzzu r0 = this.zzb;
        zzeq.zzb(r0);
        return r0;
    }

    @CallSuper
    public final void zzs(zzzl r1, zzzu r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    protected final void zzt() {
        zzzl r0 = this.zza;
        if (r0 == null) goto L6;
        r0.zzj();
        return;
    }
}
