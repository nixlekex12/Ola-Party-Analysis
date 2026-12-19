package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgzf {
    private final zzgze zza;

    private zzgzf(zzgze r1) {
        this.zza = r1;
    }

    public static zzgzf zzb(byte[] r0, zzgic r1) {
        return new zzgzf(zzgze.zzb(r0));
    }

    public static zzgzf zzc(int r1) {
        return new zzgzf(zzgze.zzb(zzgqo.zzb(r1)));
    }

    public final int zza() {
        return this.zza.zza();
    }

    public final byte[] zzd(zzgic r1) {
        return this.zza.zzc();
    }
}
