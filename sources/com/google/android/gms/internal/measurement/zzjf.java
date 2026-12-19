package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public class zzjf {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    static {
    }

    /* synthetic */ zzjf(zzje r1) {
    }

    public static int zzb(int r1) {
        int r0 = r1 >>> 1;
        return (-(r1 & 1)) ^ r0;
    }

    public static long zzc(long r4) {
        long r0 = r4 >>> 1;
        return (-(r4 & 1)) ^ r0;
    }
}
