package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final enum zzmp extends Enum {
    public static final zzmp zza = null;
    public static final zzmp zzb = null;
    public static final zzmp zzc = null;
    public static final zzmp zzd = null;
    private static final /* synthetic */ zzmp[] zze = null;

    static {
        zzmp r0 = new zzmp("BOOLEAN", 0);
        zza = r0;
        zzmp r1 = new zzmp("STRING", 1);
        zzb = r1;
        zzmp r3 = new zzmp("LONG", 2);
        zzc = r3;
        zzmp r5 = new zzmp("DOUBLE", 3);
        zzd = r5;
        zze = new zzmp[]{r0, r1, r3, r5};
    }

    private zzmp(String r1, int r2) {
        super(r1, r2);
    }

    public static zzmp[] values() {
        return (zzmp[]) zze.clone();
    }

    static /* bridge */ /* synthetic */ zzmp zza(Object r2) {
        if ((r2 instanceof String) == false) goto L6;
        return zzb;
    L6:
        if ((r2 instanceof Boolean) == false) goto L9;
        return zza;
    L9:
        if ((r2 instanceof Long) == false) goto L12;
        return zzc;
    L12:
        if ((r2 instanceof Double) == false) goto L16;
        return zzd;
    L16:
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(r2.getClass())));
    }
}
