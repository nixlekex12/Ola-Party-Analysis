package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexh implements zzexw {
    private final zzcau zza;
    private final zzgge zzb;
    private final Context zzc;

    public zzexh(zzcau r1, zzgge r2, Context r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 34;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzexg(this);
        return this.zzb.zzb(r0);
    }

    final /* synthetic */ zzexi zzc() throws Exception {
        if (this.zza.zzp(this.zzc) == false) goto L5;
        String r0 = this.zza.zzd(this.zzc);
        if (r0 != null) goto L9;
        String r3 = "";
    L10:
        String r1 = this.zza.zzb(this.zzc);
        if (r1 != null) goto L13;
        String r4 = "";
    L14:
        String r2 = this.zza.zza(this.zzc);
        if (r2 != null) goto L17;
        String r5 = "";
    L19:
        if (true == this.zza.zzp(this.zzc)) goto L21;
        String r6 = null;
    L23:
        if ("TIME_OUT".equals(r4) == false) goto L25;
        Long r7 = (Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzag);
    L26:
        if (r6 != null) goto L28;
        String r8 = "";
    L30:
        return new zzexi(r3, r4, r5, r8, r7);
    L28:
        r8 = r6;
        goto L30
    L25:
        r7 = null;
        goto L26
    L21:
        r6 = "fa";
        goto L23
    L17:
        r5 = r2;
        goto L19
    L13:
        r4 = r1;
        goto L14
    L9:
        r3 = r0;
        goto L10
    L5:
        return new zzexi(null, null, null, null, null);
    }
}
