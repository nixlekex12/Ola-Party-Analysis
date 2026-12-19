package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgoy {
    public static final zzgtl zza = null;

    static {
        zza = new zzgox(null);
    }

    public static zzgtr zza(zzgqk r8) {
        zzgtn r0 = new zzgtn();
        r0.zzb(r8.zzc());
        Iterator r1 = r8.zze().iterator();
    L4:
        if (r1.hasNext() == false) goto L24;
        Iterator r2 = ((List) r1.next()).iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        zzgqi r3 = (zzgqi) r2.next();
        zzgwj r4 = r3.zzb();
        zzgwj r5 = zzgwj.zza;
        int r6 = r4.ordinal();
        if (r6 != 1) goto L11;
        zzghk r7 = zzghk.zza;
    L19:
        int r9 = r3.zza();
        String r10 = r3.zzf();
        if (r10.startsWith("type.googleapis.com/google.crypto.") == false) goto L22;
        r10 = r10.substring(34);
    L22:
        r0.zza(r7, r9, r10, r3.zzc().name());
        goto L7
    L11:
        if (r6 != 2) goto L13;
        r7 = zzghk.zzb;
        goto L19
    L13:
        if (r6 != 3) goto L16;
        r7 = zzghk.zzc;
        goto L19
    L16:
        throw new IllegalStateException("Unknown key status");
    L24:
        if (r8.zzb() == null) goto L31;
        r0.zzc(r8.zzb().zza());
    L31:
        return r0.zzd();
    L28:
        e = move-exception;
        throw new IllegalStateException(e);
    }
}
