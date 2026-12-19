package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfoq extends Enum {
    public static final zzfoq zza = null;
    public static final zzfoq zzb = null;
    public static final zzfoq zzc = null;
    public static final zzfoq zzd = null;
    private static final /* synthetic */ zzfoq[] zze = null;

    static {
        zzfoq r0 = new zzfoq("VIDEO_CONTROLS", 0);
        zza = r0;
        zzfoq r1 = new zzfoq("CLOSE_AD", 1);
        zzb = r1;
        zzfoq r3 = new zzfoq("NOT_VISIBLE", 2);
        zzc = r3;
        zzfoq r5 = new zzfoq("OTHER", 3);
        zzd = r5;
        zze = new zzfoq[]{r0, r1, r3, r5};
    }

    private zzfoq(String r1, int r2) {
        super(r1, r2);
    }

    public static zzfoq[] values() {
        return (zzfoq[]) zze.clone();
    }
}
