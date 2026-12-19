package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzcd extends Enum {
    public static final zzcd zza = null;
    public static final zzcd zzb = null;
    public static final zzcd zzc = null;
    public static final zzcd zzd = null;
    public static final zzcd zze = null;
    private static final /* synthetic */ zzcd[] zzf = null;

    static {
        zzcd r0 = new zzcd("DEBUG_PARAM_UNKNOWN", 0);
        zza = r0;
        zzcd r1 = new zzcd("ALWAYS_SHOW", 1);
        zzb = r1;
        zzcd r3 = new zzcd("GEO_OVERRIDE_EEA", 2);
        zzc = r3;
        zzcd r5 = new zzcd("GEO_OVERRIDE_NON_EEA", 3);
        zzd = r5;
        zzcd r7 = new zzcd("PREVIEWING_DEBUG_MESSAGES", 4);
        zze = r7;
        zzf = new zzcd[]{r0, r1, r3, r5, r7};
    }

    private zzcd(String r1, int r2) {
        super(r1, r2);
    }

    public static zzcd[] values() {
        return (zzcd[]) zzf.clone();
    }
}
