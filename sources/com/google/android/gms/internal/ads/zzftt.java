package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzftt extends zzftz {
    private final String zzb;
    private final int zzc;

    /* synthetic */ zzftt(String r1, boolean r2, boolean r3, zzftp r4, zzftq r5, int r6, zzfts r7) {
        this.zzb = r1;
        this.zzc = r6;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzftz) == false) goto L15;
        zzftz r6 = (zzftz) r5;
        if (this.zzb.equals(r6.zzc()) == false) goto L15;
        r6.zzd();
        r6.zze();
        r6.zza();
        r6.zzb();
        int r1 = this.zzc;
        int r7 = r6.zzf();
        if (r1 == 0) goto L14;
        if (r7 != 1) goto L15;
        return true;
    L14:
        throw null;
    L15:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zzb.hashCode() ^ 1000003;
        if (this.zzc == 0) goto L7;
        return (((((r0 * 1000003) ^ 1237) * 1000003) ^ 1237) * 583896283) ^ 1;
    L7:
        throw null;
    }

    public final String toString() {
        if (this.zzc == 1) goto L5;
        String r0 = "null";
    L7:
        return "FileComplianceOptions{fileOwner=" + this.zzb + ", hasDifferentDmaOwner=false, skipChecks=false, dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=" + r0 + "}";
    L5:
        r0 = "READ_AND_WRITE";
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzftz
    public final zzftp zza() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzftz
    public final zzftq zzb() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzftz
    public final String zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzftz
    public final boolean zzd() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzftz
    public final boolean zze() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzftz
    public final int zzf() {
        return this.zzc;
    }
}
