package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfoo extends Enum {
    public static final zzfoo zza = null;
    public static final zzfoo zzb = null;
    public static final zzfoo zzc = null;
    public static final zzfoo zzd = null;
    public static final zzfoo zze = null;
    private static final /* synthetic */ zzfoo[] zzf = null;
    private final String zzg;

    static {
        zzfoo r0 = new zzfoo("DEFINED_BY_JAVASCRIPT", 0, "definedByJavaScript");
        zza = r0;
        zzfoo r1 = new zzfoo("HTML_DISPLAY", 1, "htmlDisplay");
        zzb = r1;
        zzfoo r3 = new zzfoo("NATIVE_DISPLAY", 2, "nativeDisplay");
        zzc = r3;
        zzfoo r5 = new zzfoo("VIDEO", 3, "video");
        zzd = r5;
        zzfoo r7 = new zzfoo("AUDIO", 4, "audio");
        zze = r7;
        zzf = new zzfoo[]{r0, r1, r3, r5, r7};
    }

    private zzfoo(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzfoo[] values() {
        return (zzfoo[]) zzf.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzg;
    }
}
