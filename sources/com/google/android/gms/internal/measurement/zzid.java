package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzid implements Serializable {
    zzid() {
    }

    public static zzid zzc() {
        return zzib.zza;
    }

    public static zzid zzd(Object r1) {
        return new zzie(r1);
    }

    public abstract Object zza();

    public abstract boolean zzb();
}
