package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlo {
    public final long zza;
    public final float zzb;
    public final long zzc;

    /* synthetic */ zzlo(zzlm r3, zzln r4) {
        this.zza = zzlm.zzc(r3);
        this.zzb = zzlm.zza(r3);
        this.zzc = zzlm.zzb(r3);
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzlo) == true) goto L8;
        return false;
    L8:
        zzlo r9 = (zzlo) r8;
        if (this.zza == r9.zza) goto L11;
    L15:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L15;
        if (this.zzc != r9.zzc) goto L15;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.zza), Float.valueOf(this.zzb), Long.valueOf(this.zzc)});
    }

    public final zzlm zza() {
        return new zzlm(this, null);
    }
}
