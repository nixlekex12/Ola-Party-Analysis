package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.CancellationTokenSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzhp extends zzhu {
    private final CancellationTokenSource zza;
    private final String zzb;

    zzhp(CancellationTokenSource r1, String r2) {
        this.zza = r1;
        if (r2 == null) goto L7;
        this.zzb = r2;
        return;
    L7:
        throw new NullPointerException("Null placeId");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzhu) == false) goto L12;
        zzhu r6 = (zzhu) r5;
        if (this.zza.equals(r6.zza()) == false) goto L12;
        if (this.zzb.equals(r6.zzb()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        int r1 = r0 * 1000003;
        return r1 ^ this.zzb.hashCode();
    }

    public final String toString() {
        return "PlaceRequest{source=" + this.zza.toString() + ", placeId=" + this.zzb + "}";
    }

    @Override // com.google.android.libraries.places.internal.zzhw
    public final CancellationTokenSource zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzhu
    public final String zzb() {
        return this.zzb;
    }
}
