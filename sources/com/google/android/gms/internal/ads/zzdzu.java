package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.annotation.Nullable;
import com.google.android.gms.common.wrappers.Wrappers;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzu implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzdzu(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r0 = (Context) this.zza.zzb();
        ApplicationInfo r1 = ((zzdzq) this.zzb).zza();
        return Wrappers.packageManager(r0).getPackageInfo(r1.packageName, 0);
    L5:
        return null;
    }
}
