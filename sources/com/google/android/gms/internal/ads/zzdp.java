package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdp {
    public static final zzdp zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzc = null;
    private final zzgbc zzd;

    static {
        zza = new zzdp(zzgbc.zzm());
        zzc = Integer.toString(0, 36);
        zzb = new zzdm();
    }

    public zzdp(List r1) {
        this.zzd = zzgbc.zzk(r1);
    }

    public final boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (zzdp.class == r3.getClass()) goto L10;
        return false;
    L10:
        return this.zzd.equals(((zzdp) r3).zzd);
    }

    public final int hashCode() {
        return this.zzd.hashCode();
    }

    public final zzgbc zza() {
        return this.zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean zzb(int r5) {
        int r1 = 0;
    L4:
        if (r1 >= this.zzd.size()) goto L13;
        zzdo r2 = (zzdo) this.zzd.get(r1);
        if (r2.zzc() == false) goto L12;
        if (r2.zza() != r5) goto L12;
        return true;
    L12:
        r1 = r1 + 1;
        goto L4
    L13:
        return false;
    }
}
