package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpj {
    public static final zzpj zza = null;
    public final String zzb;

    @Nullable
    private final zzpi zzc;

    @Nullable
    private final Object zzd;

    static {
        if (zzgd.zza >= 31) goto L5;
        zzpj r0 = new zzpj("");
    L6:
        zza = r0;
        return;
    L5:
        r0 = new zzpj(zzpi.zza, "");
        goto L6
    }

    @RequiresApi
    public zzpj(LogSessionId r2, String r3) {
        this(new zzpi(r2), r3);
    }

    private zzpj(zzpi r1, String r2) {
        this.zzc = r1;
        this.zzb = r2;
        this.zzd = new Object();
    }

    public zzpj(String r3) {
        if (zzgd.zza >= 31) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        this.zzb = r3;
        this.zzc = null;
        this.zzd = new Object();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzpj) == true) goto L8;
        return false;
    L8:
        zzpj r6 = (zzpj) r5;
        if (Objects.equals(this.zzb, r6.zzb) == true) goto L11;
    L15:
        return false;
    L11:
        if (Objects.equals(this.zzc, r6.zzc) == false) goto L15;
        if (Objects.equals(this.zzd, r6.zzd) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zzb, this.zzc, this.zzd});
    }

    @RequiresApi
    public final LogSessionId zza() {
        zzpi r0 = this.zzc;
        r0.getClass();
        return r0.zzb;
    }
}
