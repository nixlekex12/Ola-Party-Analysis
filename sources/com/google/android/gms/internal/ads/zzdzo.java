package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzo implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzdzo(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        zzflt r0 = (zzflt) this.zza.zzb();
        Context r1 = (Context) this.zzb.zzb();
        final CookieManager r2 = com.google.android.gms.ads.internal.zzu.zzq().zza(r1);
        zzfln r3 = zzfln.zzv;
        zzflk r4 = zzfld.zza(new zzdzl(r2), r3, r0).zzi(1, TimeUnit.SECONDS);
        final zzfkw r5 = new zzdzm();
        return r4.zzc(Exception.class, new zzfle(r5)).zza();
    }
}
