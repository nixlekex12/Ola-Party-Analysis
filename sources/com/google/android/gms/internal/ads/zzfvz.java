package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzfvz extends zzfwr {
    private final int zza;

    @Nullable
    private final String zzb;

    /* synthetic */ zzfvz(int r1, String r2, zzfvy r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzfwr) == false) goto L17;
        zzfwr r6 = (zzfwr) r5;
        if (this.zza != r6.zza()) goto L17;
        String r1 = this.zzb;
        String r7 = r6.zzb();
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
        String r0 = this.zzb;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return r1 ^ ((this.zza ^ 1000003) * 1000003);
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    public final String toString() {
        return "OverlayDisplayState{statusCode=" + this.zza + ", sessionToken=" + this.zzb + "}";
    }

    @Override // com.google.android.gms.internal.ads.zzfwr
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfwr
    @Nullable
    public final String zzb() {
        return this.zzb;
    }
}
