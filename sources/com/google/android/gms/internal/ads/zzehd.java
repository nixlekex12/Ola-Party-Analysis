package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzehd extends Enum {
    public static final zzehd zza = null;
    public static final zzehd zzb = null;
    public static final zzehd zzc = null;
    public static final zzehd zzd = null;
    private static final /* synthetic */ zzehd[] zze = null;
    private final String zzf;

    static {
        zzehd r0 = new zzehd("BEGIN_TO_RENDER", 0, "beginToRender");
        zza = r0;
        zzehd r1 = new zzehd("DEFINED_BY_JAVASCRIPT", 1, "definedByJavascript");
        zzb = r1;
        zzehd r3 = new zzehd("ONE_PIXEL", 2, "onePixel");
        zzc = r3;
        zzehd r5 = new zzehd("UNSPECIFIED", 3, "unspecified");
        zzd = r5;
        zze = new zzehd[]{r0, r1, r3, r5};
    }

    private zzehd(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzf = r3;
    }

    public static zzehd[] values() {
        return (zzehd[]) zze.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzf;
    }
}
