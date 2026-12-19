package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Comparator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgan extends zzgcn implements Serializable {
    final Comparator zza;

    zzgan(Comparator r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgcn, java.util.Comparator
    public final int compare(Object r2, Object r3) {
        return this.zza.compare(r2, r3);
    }

    @Override // java.util.Comparator
    public final boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzgan) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((zzgan) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }
}
