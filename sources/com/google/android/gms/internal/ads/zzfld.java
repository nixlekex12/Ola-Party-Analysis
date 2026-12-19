package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfld {
    public static final zzflk zza(Callable r1, Object r2, zzfll r3) {
        return zzb(r1, zzfll.zze(r3), r2, r3);
    }

    public static final zzflk zzb(Callable r9, zzgge r10, Object r11, zzfll r12) {
        return new zzflk(r12, r11, null, zzfll.zzd(), Collections.emptyList(), r10.zzb(r9), null);
    }

    public static final zzflk zzc(com.google.common.util.concurrent.m r9, Object r10, zzfll r11) {
        return new zzflk(r11, r10, null, zzfll.zzd(), Collections.emptyList(), r9, null);
    }

    public static final zzflk zzd(final zzfkx r1, zzgge r2, Object r3, zzfll r4) {
        return zzb(new zzflc(r1), r2, r3, r4);
    }
}
