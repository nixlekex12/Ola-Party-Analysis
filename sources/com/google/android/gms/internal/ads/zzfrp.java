package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
public final class zzfrp {
    private final Context zza;
    private final Looper zzb;

    public zzfrp(@NonNull Context r1, @NonNull Looper r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final void zza(@NonNull String r4) {
        zzfsf r0 = zzfsj.zza();
        r0.zza(this.zza.getPackageName());
        r0.zzc(zzfsi.zzb);
        zzfsc r1 = zzfsd.zza();
        r1.zzb(r4);
        r1.zza(zzfsb.zzb);
        r0.zzb(r1);
        zzfsj r5 = (zzfsj) r0.zzbn();
        new zzfrq(this.zza, this.zzb, r5).zza();
    }
}
