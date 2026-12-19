package com.google.android.gms.internal.ads;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcw extends zzgcn implements Serializable {
    final zzgcn zza;

    zzgcw(zzgcn r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgcn, java.util.Comparator
    public final int compare(Object r2, Object r3) {
        return this.zza.compare(r3, r2);
    }

    @Override // java.util.Comparator
    public final boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzgcw) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((zzgcw) r2).zza);
    }

    public final int hashCode() {
        return -this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString().concat(".reverse()");
    }
}
