package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzara;
import com.google.android.gms.internal.ads.zzare;
import com.google.android.gms.internal.ads.zzark;
import com.google.android.gms.internal.ads.zzasb;
import com.google.android.gms.internal.ads.zzccn;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbp extends zzare {
    private final zzccn zza;
    private final com.google.android.gms.ads.internal.util.client.zzl zzb;

    public zzbp(String r2, Map r3, zzccn r4) {
        super(0, r2, new zzbo(r4));
        this.zza = r4;
        com.google.android.gms.ads.internal.util.client.zzl r5 = new com.google.android.gms.ads.internal.util.client.zzl(null);
        this.zzb = r5;
        r5.zzd(r2, "GET", null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzare
    protected final zzark zzh(zzara r2) {
        return zzark.zzb(r2, zzasb.zzb(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzare
    protected final /* bridge */ /* synthetic */ void zzo(Object r4) {
        zzara r5 = (zzara) r4;
        Map r0 = r5.zzc;
        int r1 = r5.zza;
        this.zzb.zzf(r0, r1);
        byte[] r2 = r5.zzb;
        if (com.google.android.gms.ads.internal.util.client.zzl.zzk() == false) goto L7;
        if (r2 == null) goto L7;
        this.zzb.zzh(r2);
    L7:
        this.zza.zzc(r5);
    }
}
