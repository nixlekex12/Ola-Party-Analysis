package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfom extends Enum {
    public static final zzfom zza = null;
    public static final zzfom zzb = null;
    public static final zzfom zzc = null;
    private static final /* synthetic */ zzfom[] zzd = null;
    private final String zze;

    static {
        zzfom r0 = new zzfom("HTML", 0, "html");
        zza = r0;
        zzfom r1 = new zzfom("NATIVE", 1, "native");
        zzb = r1;
        zzfom r3 = new zzfom("JAVASCRIPT", 2, "javascript");
        zzc = r3;
        zzd = new zzfom[]{r0, r1, r3};
    }

    private zzfom(String r1, int r2, String r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzfom[] values() {
        return (zzfom[]) zzd.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }
}
