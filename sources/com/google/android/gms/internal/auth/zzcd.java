package com.google.android.gms.internal.auth;

import android.content.Context;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzcd extends zzda {
    private final Context zza;
    private final zzdj zzb;

    zzcd(Context r1, @Nullable zzdj r2) {
        if (r1 == null) goto L7;
        this.zza = r1;
        this.zzb = r2;
        return;
    L7:
        throw new NullPointerException("Null context");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzda) == false) goto L17;
        zzda r6 = (zzda) r5;
        if (this.zza.equals(r6.zza()) == false) goto L17;
        zzdj r1 = this.zzb;
        zzdj r7 = r6.zzb();
        if (r1 != null) goto L14;
        if (r7 != null) goto L17;
    L16:
        return true;
    L14:
        if (r1.equals(r7) == true) goto L16;
    L17:
        return false;
    }

    public final int hashCode() {
        int r0 = (this.zza.hashCode() ^ 1000003) * 1000003;
        zzdj r1 = this.zzb;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 ^ r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public final String toString() {
        return "FlagsContext{context=" + this.zza.toString() + ", hermeticFileOverrides=" + String.valueOf(this.zzb) + "}";
    }

    @Override // com.google.android.gms.internal.auth.zzda
    final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzda
    @Nullable
    final zzdj zzb() {
        return this.zzb;
    }
}
