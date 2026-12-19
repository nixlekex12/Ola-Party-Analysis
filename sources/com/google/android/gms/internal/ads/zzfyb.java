package com.google.android.gms.internal.ads;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfyb implements Serializable {
    zzfyb() {
    }

    public static zzfyb zzc() {
        return zzfxk.zza;
    }

    public static zzfyb zzd(@CheckForNull Object r1) {
        if (r1 != null) goto L5;
        return zzfxk.zza;
    L5:
        return new zzfyl(r1);
    }

    public abstract zzfyb zza(zzfxu r1);

    public abstract Object zzb(Object r1);
}
