package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzgp extends zzgr {
    private final String zza;
    private final int zzb;
    private final int zzc;

    /* synthetic */ zzgp(String r1, int r2, int r3, zzgo r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzgr) == false) goto L14;
        zzgr r6 = (zzgr) r5;
        if (this.zza.equals(r6.zzb()) == false) goto L14;
        if (this.zzb != r6.zza()) goto L14;
        if (this.zzc != r6.zzc()) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc;
    }

    public final String toString() {
        String r0 = this.zza;
        int r1 = this.zzb;
        if (this.zzc == 1) goto L5;
        String r2 = "AUTOCOMPLETE_WIDGET";
    L7:
        return "ClientProfile{packageName=" + r0 + ", versionCode=" + r1 + ", requestSource=" + r2 + "}";
    L5:
        r2 = "PROGRAMMATIC_API";
        goto L7
    }

    @Override // com.google.android.libraries.places.internal.zzgr
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzgr
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzgr
    public final int zzc() {
        return this.zzc;
    }
}
