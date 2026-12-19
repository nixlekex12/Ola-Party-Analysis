package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzajf implements zzajg {
    private static final Object zza = null;
    private volatile zzajg zzb;
    private volatile Object zzc;

    static {
        zza = new Object();
    }

    private zzajf(zzajg r2) {
        this.zzc = zza;
        this.zzb = r2;
    }

    public static zzajg zza(zzajg r1) {
        return new zzajf(r1);
    }

    @Override // com.google.android.libraries.places.internal.zzajg
    public final Object zzb() {
        Object r0 = this.zzc;
        if (r0 == zza) goto L5;
        return r0;
    L5:
        if (this.zzb == null) goto L10;
        zzcq r1 = new zzcq();
        this.zzc = r1;
        this.zzb = null;
        return r1;
    L10:
        return this.zzc;
    }
}
