package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdn {
    public static zzdj zza(zzdj r1) {
        if ((r1 instanceof zzdl) == false) goto L5;
    L12:
        return r1;
    L5:
        if ((r1 instanceof zzdk) == true) goto L12;
        if ((r1 instanceof Serializable) == false) goto L11;
        return new zzdk(r1);
    L11:
        return new zzdl(r1);
    }

    public static zzdj zzb(Object r1) {
        return new zzdm(r1);
    }
}
