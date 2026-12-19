package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfjg extends Enum {
    public static final zzfjg zza = null;
    public static final zzfjg zzb = null;
    public static final zzfjg zzc = null;
    private static final /* synthetic */ zzfjg[] zzd = null;

    static {
        zzfjg r0 = new zzfjg("Rewarded", 0);
        zza = r0;
        zzfjg r1 = new zzfjg("Interstitial", 1);
        zzb = r1;
        zzfjg r3 = new zzfjg("AppOpen", 2);
        zzc = r3;
        zzd = new zzfjg[]{r0, r1, r3};
    }

    private zzfjg(String r1, int r2) {
        super(r1, r2);
    }

    public static zzfjg[] values() {
        return (zzfjg[]) zzd.clone();
    }
}
