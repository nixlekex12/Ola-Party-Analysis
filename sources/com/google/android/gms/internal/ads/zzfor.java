package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfor extends Enum {
    public static final zzfor zza = null;
    public static final zzfor zzb = null;
    public static final zzfor zzc = null;
    public static final zzfor zzd = null;
    public static final zzfor zze = null;
    public static final zzfor zzf = null;
    public static final zzfor zzg = null;
    public static final zzfor zzh = null;
    private static final /* synthetic */ zzfor[] zzi = null;
    private final String zzj;

    static {
        zzfor r0 = new zzfor("DEFINED_BY_JAVASCRIPT", 0, "definedByJavaScript");
        zza = r0;
        zzfor r1 = new zzfor("UNSPECIFIED", 1, "unspecified");
        zzb = r1;
        zzfor r3 = new zzfor("LOADED", 2, "loaded");
        zzc = r3;
        zzfor r5 = new zzfor("BEGIN_TO_RENDER", 3, "beginToRender");
        zzd = r5;
        zzfor r7 = new zzfor("ONE_PIXEL", 4, "onePixel");
        zze = r7;
        zzfor r9 = new zzfor("VIEWABLE", 5, "viewable");
        zzf = r9;
        zzfor r11 = new zzfor("AUDIBLE", 6, "audible");
        zzg = r11;
        zzfor r13 = new zzfor("OTHER", 7, "other");
        zzh = r13;
        zzi = new zzfor[]{r0, r1, r3, r5, r7, r9, r11, r13};
    }

    private zzfor(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzj = r3;
    }

    public static zzfor[] values() {
        return (zzfor[]) zzi.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzj;
    }
}
