package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzda extends Enum {
    public static final zzda zza = null;
    public static final zzda zzb = null;
    public static final zzda zzc = null;
    public static final zzda zzd = null;
    private static final /* synthetic */ zzda[] zze = null;

    static {
        zzda r0 = new zzda("NONE", 0);
        zza = r0;
        zzda r1 = new zzda("PSK", 1);
        zzb = r1;
        zzda r3 = new zzda("EAP", 2);
        zzc = r3;
        zzda r5 = new zzda("OTHER", 3);
        zzd = r5;
        zze = new zzda[]{r0, r1, r3, r5};
    }

    private zzda(String r1, int r2) {
        super(r1, r2);
    }

    public static zzda valueOf(String r1) {
        return (zzda) Enum.valueOf(zzda.class, r1);
    }

    public static zzda[] values() {
        return (zzda[]) zze.clone();
    }
}
