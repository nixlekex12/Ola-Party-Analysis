package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaer {
    public final zzaeu zza;
    public final zzaeu zzb;

    public zzaer(zzaeu r1, zzaeu r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzaer.class != r5.getClass()) goto L15;
        zzaer r6 = (zzaer) r5;
        if (this.zza.equals(r6.zza) == false) goto L15;
        if (this.zzb.equals(r6.zzb) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzaeu r0 = this.zza;
        zzaeu r1 = this.zzb;
        String r2 = r0.toString();
        if (r0.equals(r1) == false) goto L5;
        String r3 = "";
    L7:
        return "[" + r2 + r3 + "]";
    L5:
        r3 = ", ".concat(this.zzb.toString());
        goto L7
    }
}
