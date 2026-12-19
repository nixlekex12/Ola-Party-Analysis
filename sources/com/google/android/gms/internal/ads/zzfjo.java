package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfjo implements zzfjm {
    private final String zza;

    public zzfjo(String r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfjm
    public final boolean equals(Object r2) {
        if ((r2 instanceof zzfjo) == true) goto L7;
        return false;
    L7:
        return this.zza.equals(((zzfjo) r2).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfjm
    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
