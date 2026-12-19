package com.google.android.gms.internal.measurement;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzie extends zzid {
    private final Object zza;

    zzie(Object r1) {
        this.zza = r1;
    }

    public final boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof zzie) == true) goto L5;
        return false;
    L5:
        return this.zza.equals(((zzie) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        String r0 = this.zza.toString();
        StringBuilder r1 = new StringBuilder(r0.length() + 13);
        r1.append("Optional.of(");
        r1.append(r0);
        r1.append(")");
        return r1.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzid
    public final Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzid
    public final boolean zzb() {
        return true;
    }
}
