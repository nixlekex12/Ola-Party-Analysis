package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfoj {
    public zzfoj() {
    }

    public static zzfoj zza(zzfok r2, zzfol r3) {
        zzfqd.zza();
        return new zzfon(r2, r3, UUID.randomUUID().toString());
    }

    public abstract void zzb(View r1, zzfoq r2, @Nullable String r3);

    public abstract void zzc();

    public abstract void zzd(View r1);

    public abstract void zze();
}
