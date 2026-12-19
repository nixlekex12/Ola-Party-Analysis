package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfyj implements Serializable, zzfyh {
    private final List zza;

    /* synthetic */ zzfyj(List r1, zzfyi r2) {
        this.zza = r1;
    }

    public final boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof zzfyj) == true) goto L5;
        return false;
    L5:
        return this.zza.equals(((zzfyj) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder("Predicates.");
        r0.append("and(");
        Iterator r1 = this.zza.iterator();
        boolean r2 = true;
    L4:
        if (r1.hasNext() == false) goto L9;
        Object r3 = r1.next();
        if (r2 == true) goto L8;
        r0.append(',');
    L8:
        r0.append(r3);
        r2 = false;
        goto L4
    L9:
        r0.append(')');
        return r0.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfyh
    public final boolean zza(Object r4) {
        int r1 = 0;
    L4:
        if (r1 >= this.zza.size()) goto L9;
        if (((zzfyh) this.zza.get(r1)).zza(r4) == false) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }
}
