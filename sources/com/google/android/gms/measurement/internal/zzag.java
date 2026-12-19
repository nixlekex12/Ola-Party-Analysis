package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzag extends Enum {
    public static final zzag zza = null;
    public static final zzag zzb = null;
    public static final zzag[] zzc = null;
    private static final /* synthetic */ zzag[] zze = null;
    public final String zzd;

    static {
        zzag r0 = new zzag("AD_STORAGE", 0, "ad_storage");
        zza = r0;
        zzag r1 = new zzag("ANALYTICS_STORAGE", 1, "analytics_storage");
        zzb = r1;
        zze = new zzag[]{r0, r1};
        zzc = new zzag[]{r0, r1};
    }

    private zzag(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzd = r3;
    }

    public static zzag[] values() {
        return (zzag[]) zze.clone();
    }
}
