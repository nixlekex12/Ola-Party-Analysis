package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzij {
    public static zzif zza(zzif r1) {
        if ((r1 instanceof zzih) == false) goto L5;
    L12:
        return r1;
    L5:
        if ((r1 instanceof zzig) == true) goto L12;
        if ((r1 instanceof Serializable) == false) goto L11;
        return new zzig(r1);
    L11:
        return new zzih(r1);
    }

    public static zzif zzb(Object r1) {
        return new zzii(r1);
    }
}
