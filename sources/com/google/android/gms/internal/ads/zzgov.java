package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgov extends zzghx {
    private final zzgqm zza;

    public zzgov(zzgqm r1) {
        this.zza = r1;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgov) == true) goto L5;
        return false;
    L5:
        zzgqm r5 = ((zzgov) r4).zza;
        if (this.zza.zzc().zzg().equals(r5.zzc().zzg()) == true) goto L8;
    L13:
        return false;
    L8:
        if (this.zza.zzc().zzi().equals(r5.zzc().zzi()) == false) goto L13;
        if (this.zza.zzc().zzh().equals(r5.zzc().zzh()) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        zzgqm r1 = this.zza;
        return Objects.hash(new Object[]{r1.zzc(), r1.zzd()});
    }

    public final String toString() {
        Object[] r1 = new Object[2];
        r1[0] = this.zza.zzc().zzi();
        zzgxn r2 = this.zza.zzc().zzg();
        zzgxn r3 = zzgxn.zza;
        int r4 = r2.ordinal();
        if (r4 == 1) goto L13;
        if (r4 != 2) goto L6;
        String r0 = "LEGACY";
    L14:
        r1[1] = r0;
        return String.format("(typeUrl=%s, outputPrefixType=%s)", r1);
    L6:
        if (r4 != 3) goto L8;
        r0 = "RAW";
        goto L14
    L8:
        if (r4 == 4) goto L10;
        r0 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L14
    L10:
        r0 = "CRUNCHY";
        goto L14
    L13:
        r0 = "TINK";
        goto L14
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zza.zzc().zzg() == zzgxn.zzd) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzgqm zzb() {
        return this.zza;
    }
}
