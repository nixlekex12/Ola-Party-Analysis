package com.google.android.libraries.places.internal;

import java.io.Serializable;
import java.util.Comparator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzjg extends zzkb implements Serializable {
    final Comparator zza;

    zzjg(Comparator r1) {
        this.zza = r1;
    }

    @Override // java.util.Comparator
    public final int compare(Object r2, Object r3) {
        return this.zza.compare(r2, r3);
    }

    @Override // java.util.Comparator
    public final boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzjg) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((zzjg) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }
}
