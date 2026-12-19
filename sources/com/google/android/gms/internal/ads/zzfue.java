package com.google.android.gms.internal.ads;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfue implements Closeable {
    public zzfue() {
    }

    public static zzfuq zza() {
        return new zzfuq();
    }

    public static zzfuq zzb(final int r2, zzfup r3) {
        return new zzfuq(new zzfuc(r2), new zzfud(), r3);
    }

    public static zzfuq zzc(zzfyw<Integer> r1, zzfyw<Integer> r2, zzfup r3) {
        return new zzfuq(r1, r2, r3);
    }

    static /* synthetic */ Integer zzd(int r0) {
        return Integer.valueOf(r0);
    }

    static /* synthetic */ Integer zze() {
        return -1;
    }
}
