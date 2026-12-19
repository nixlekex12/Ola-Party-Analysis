package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfov extends Enum {
    public static final zzfov zza = null;
    public static final zzfov zzb = null;
    public static final zzfov zzc = null;
    private static final /* synthetic */ zzfov[] zzd = null;
    private final String zze;

    static {
        zzfov r0 = new zzfov("NATIVE", 0, "native");
        zza = r0;
        zzfov r1 = new zzfov("JAVASCRIPT", 1, "javascript");
        zzb = r1;
        zzfov r3 = new zzfov("NONE", 2, "none");
        zzc = r3;
        zzd = new zzfov[]{r0, r1, r3};
    }

    private zzfov(String r1, int r2, String r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzfov[] values() {
        return (zzfov[]) zzd.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }
}
