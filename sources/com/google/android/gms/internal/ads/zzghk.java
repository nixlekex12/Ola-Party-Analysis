package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzghk {
    public static final zzghk zza = null;
    public static final zzghk zzb = null;
    public static final zzghk zzc = null;
    private final String zzd;

    static {
        zza = new zzghk("ENABLED");
        zzb = new zzghk("DISABLED");
        zzc = new zzghk("DESTROYED");
    }

    private zzghk(String r1) {
        this.zzd = r1;
    }

    public final String toString() {
        return this.zzd;
    }
}
