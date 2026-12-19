package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhbn extends Enum {
    public static final zzhbn zza = null;
    public static final zzhbn zzb = null;
    public static final zzhbn zzc = null;
    public static final zzhbn zzd = null;
    public static final zzhbn zze = null;
    public static final zzhbn zzf = null;
    public static final zzhbn zzg = null;
    private static final /* synthetic */ zzhbn[] zzh = null;

    static {
        zzhbn r0 = new zzhbn("GET_MEMOIZED_IS_INITIALIZED", 0);
        zza = r0;
        zzhbn r1 = new zzhbn("SET_MEMOIZED_IS_INITIALIZED", 1);
        zzb = r1;
        zzhbn r3 = new zzhbn("BUILD_MESSAGE_INFO", 2);
        zzc = r3;
        zzhbn r5 = new zzhbn("NEW_MUTABLE_INSTANCE", 3);
        zzd = r5;
        zzhbn r7 = new zzhbn("NEW_BUILDER", 4);
        zze = r7;
        zzhbn r9 = new zzhbn("GET_DEFAULT_INSTANCE", 5);
        zzf = r9;
        zzhbn r11 = new zzhbn("GET_PARSER", 6);
        zzg = r11;
        zzh = new zzhbn[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private zzhbn(String r1, int r2) {
        super(r1, r2);
    }

    public static zzhbn[] values() {
        return (zzhbn[]) zzh.clone();
    }
}
