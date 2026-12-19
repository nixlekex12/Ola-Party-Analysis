package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzejq implements zzdjp {
    private final zzfgt zza;
    private final zzbte zzb;
    private final AdFormat zzc;

    @Nullable
    private zzdad zzd;

    zzejq(zzfgt r1, zzbte r2, AdFormat r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzdjp
    public final void zza(boolean r2, Context r3, zzczy r4) throws zzdjo {
        AdFormat r5 = AdFormat.BANNER;     // Catch: Throwable -> L22
        int r6 = this.zzc.ordinal();     // Catch: Throwable -> L22
        if (r6 == 1) goto L9;
        if (r6 != 2) goto L6;
        boolean r7 = this.zzb.zzt(ObjectWrapper.wrap(r3));     // Catch: Throwable -> L22
    L10:
        if (r7 == false) goto L21;
        if (this.zzd == null) goto L28;
        zzbeg r8 = zzbep.zzbx;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L17;
        return;
    L17:
        if (this.zza.zzZ != 2) goto L27;
        this.zzd.zza();
        return;
    L27:
        return;
    L28:
        return;
    L21:
        throw new zzdjo("Adapter failed to show.");
    L6:
        if (r6 != 5) goto L21;
        r7 = this.zzb.zzr(ObjectWrapper.wrap(r3));     // Catch: Throwable -> L22
        goto L10
    L9:
        r7 = this.zzb.zzs(ObjectWrapper.wrap(r3));     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw new zzdjo(th);
    }

    public final void zzb(zzdad r1) {
        this.zzd = r1;
    }
}
