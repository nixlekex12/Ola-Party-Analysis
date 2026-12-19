package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfdw implements zzfek {
    private final zzfjc zza;
    private final Executor zzb;
    private final zzgfp zzc;

    public zzfdw(zzfjc r2, Executor r3) {
        this.zzc = new zzfdu(this);
        this.zza = r2;
        this.zzb = r3;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zza(zzcys r5, zzfef r6) throws Exception {
        zzfjc r0 = this.zza;
        zzfjm r1 = r6.zzb;
        zzbxu r7 = r6.zza;
        zzfjl r2 = r0.zzb(r1);
        if (r2 == null) goto L7;
        if (r7 == null) goto L7;
        zzgft.zzr(r5.zzb().zzh(r7), this.zzc, this.zzb);
    L7:
        return zzgft.zzh(new zzfdv(r1, r7, r2));
    }

    public final com.google.common.util.concurrent.m zzb(zzfel r2, zzfej r3, final zzcys r4) {
        return zzgft.zze(zzgft.zzn(zzgfk.zzu(new zzfeg(this.zza, r4, this.zzb).zzc()), new zzfds(this, r4), this.zzb), Exception.class, new zzfdt(this), this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzfek
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.m zzc(zzfel r1, zzfej r2, Object r3) {
        return zzb(r1, r2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfek
    public final /* bridge */ /* synthetic */ Object zzd() {
        return null;
    }
}
