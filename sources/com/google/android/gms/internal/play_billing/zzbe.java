package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public class zzbe {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    static {
    }

    /* synthetic */ zzbe(zzbd r1) {
    }

    public static int zzb(int r1) {
        int r0 = r1 & 1;
        return (r1 >>> 1) ^ (-r0);
    }

    public static long zzc(long r3) {
        long r0 = 1 & r3;
        return (r3 >>> 1) ^ (-r0);
    }
}
