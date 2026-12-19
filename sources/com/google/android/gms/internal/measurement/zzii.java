package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzii implements Serializable, zzif {
    final Object zza;

    zzii(Object r1) {
        this.zza = r1;
    }

    public final boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof zzii) == false) goto L12;
        Object r0 = this.zza;
        Object r4 = ((zzii) r3).zza;
        if (r0 != r4) goto L7;
        return true;
    L7:
        if (r0.equals(r4) == true) goto L13;
        return false;
    L13:
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza});
    }

    public final String toString() {
        String r0 = this.zza.toString();
        StringBuilder r1 = new StringBuilder(r0.length() + 22);
        r1.append("Suppliers.ofInstance(");
        r1.append(r0);
        r1.append(")");
        return r1.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzif
    public final Object zza() {
        return this.zza;
    }
}
