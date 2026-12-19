package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzczh implements zzhkp {
    private final zzczg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzczh(zzczg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    @Nullable
    public final /* synthetic */ Object zzb() {
        Context r2 = (Context) this.zzb.zzb();
        VersionInfoParcel r3 = ((zzcjv) this.zzc).zza();
        zzfgt r0 = ((zzcvg) this.zzd).zza();
        zzcab r6 = new zzcab();
        zzcac r4 = r0.zzB;
        if (r4 == null) goto L10;
        zzfgy r1 = r0.zzt;
        if (r1 != null) goto L7;
        String r5 = null;
    L9:
        return new zzcaa(r2, r3, r4, r5, r6);
    L7:
        r5 = r1.zzb;
        goto L9
    L10:
        return null;
    }
}
