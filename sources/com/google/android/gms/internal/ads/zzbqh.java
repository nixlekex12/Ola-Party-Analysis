package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbqh {

    @VisibleForTesting
    static final com.google.android.gms.ads.internal.util.zzbd zza = null;

    @VisibleForTesting
    static final com.google.android.gms.ads.internal.util.zzbd zzb = null;
    private final zzbpt zzc;

    static {
        zza = new zzbqf();
        zzb = new zzbqg();
    }

    public zzbqh(Context r9, VersionInfoParcel r10, String r11, @Nullable zzfmq r12) {
        this.zzc = new zzbpt(r9, r10, r11, zza, zzb, r12);
    }

    public final zzbpx zza(String r3, zzbqa r4, zzbpz r5) {
        return new zzbql(this.zzc, r3, r4, r5);
    }

    public final zzbqq zzb() {
        return new zzbqq(this.zzc);
    }
}
