package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzfvt extends zzfwe {

    @Nullable
    private final String zza;

    @Nullable
    private final String zzb;

    /* synthetic */ zzfvt(String r1, String r2, zzfvs r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzfwe) == false) goto L22;
        zzfwe r6 = (zzfwe) r5;
        String r1 = this.zza;
        if (r1 != null) goto L13;
        if (r6.zzb() != null) goto L22;
    L14:
        String r2 = this.zzb;
        String r7 = r6.zza();
        if (r2 != null) goto L19;
        if (r7 != null) goto L22;
    L21:
        return true;
    L19:
        if (r2.equals(r7) == true) goto L21;
    L13:
        if (r1.equals(r6.zzb()) == true) goto L14;
    L22:
        return false;
    }

    public final int hashCode() {
        String r0 = this.zza;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        String r3 = this.zzb;
        if (r3 == null) goto L11;
        r1 = r3.hashCode();
    L11:
        return ((r2 ^ 1000003) * 1000003) ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "OverlayDisplayDismissRequest{sessionToken=" + this.zza + ", appId=" + this.zzb + "}";
    }

    @Override // com.google.android.gms.internal.ads.zzfwe
    @Nullable
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfwe
    @Nullable
    public final String zzb() {
        return this.zza;
    }
}
