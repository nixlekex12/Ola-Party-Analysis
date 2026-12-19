package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzehc extends Enum {
    public static final zzehc zza = null;
    public static final zzehc zzb = null;
    public static final zzehc zzc = null;
    private static final /* synthetic */ zzehc[] zzd = null;
    private final String zze;

    static {
        zzehc r0 = new zzehc("HTML_DISPLAY", 0, "htmlDisplay");
        zza = r0;
        zzehc r1 = new zzehc("NATIVE_DISPLAY", 1, "nativeDisplay");
        zzb = r1;
        zzehc r3 = new zzehc("VIDEO", 2, "video");
        zzc = r3;
        zzd = new zzehc[]{r0, r1, r3};
    }

    private zzehc(String r1, int r2, String r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzehc[] values() {
        return (zzehc[]) zzd.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }
}
