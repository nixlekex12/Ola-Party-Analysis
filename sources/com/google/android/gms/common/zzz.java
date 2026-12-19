package com.google.android.gms.common;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.common.zzag;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzz {

    @Nullable
    private String zza;
    private long zzb;
    private zzag zzc;
    private zzag zzd;

    zzz() {
        this.zzb = -1;
        this.zzc = zzag.zzl();
        this.zzd = zzag.zzl();
    }

    @CanIgnoreReturnValue
    final zzz zza(long r1) {
        this.zzb = r1;
        return this;
    }

    @CanIgnoreReturnValue
    final zzz zzb(List r1) {
        Preconditions.checkNotNull(r1);
        this.zzd = zzag.zzk(r1);
        return this;
    }

    @CanIgnoreReturnValue
    final zzz zzc(List r1) {
        Preconditions.checkNotNull(r1);
        this.zzc = zzag.zzk(r1);
        return this;
    }

    @CanIgnoreReturnValue
    final zzz zzd(String r1) {
        this.zza = r1;
        return this;
    }

    final zzab zze() {
        if (this.zza == null) goto L18;
        if (this.zzb < 0) goto L16;
        if (this.zzc.isEmpty() == false) goto L14;
        if (this.zzd.isEmpty() == false) goto L14;
        throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
    L14:
        return new zzab(this.zza, this.zzb, this.zzc, this.zzd, null);
    L16:
        throw new IllegalStateException("minimumStampedVersionNumber must be greater than or equal to 0");
    L18:
        throw new IllegalStateException("packageName must be defined");
    }
}
