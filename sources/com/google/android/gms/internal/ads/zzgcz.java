package com.google.android.gms.internal.ads;

import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzgcz extends zzgaa implements Set {
    zzgcz(Set r1, zzfyh r2) {
        super(r1, r2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object r1) {
        return zzgde.zzd(this, r1);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzgde.zza(this);
    }
}
