package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfyl extends zzfyb {
    private final Object zza;

    zzfyl(Object r1) {
        this.zza = r1;
    }

    public final boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof zzfyl) == true) goto L5;
        return false;
    L5:
        return this.zza.equals(((zzfyl) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.zza.toString() + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzfyb
    public final zzfyb zza(zzfxu r3) {
        Object r4 = r3.apply(this.zza);
        zzfyg.zzc(r4, "the Function passed to Optional.transform() must not return null.");
        return new zzfyl(r4);
    }

    @Override // com.google.android.gms.internal.ads.zzfyb
    public final Object zzb(Object r1) {
        return this.zza;
    }
}
