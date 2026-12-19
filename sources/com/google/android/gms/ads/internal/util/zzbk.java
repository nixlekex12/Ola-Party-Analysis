package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzaqm;
import com.google.android.gms.internal.ads.zzari;
import com.google.android.gms.internal.ads.zzarj;
import com.google.android.gms.internal.ads.zzasj;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbk extends zzasj {
    final /* synthetic */ byte[] zza;
    final /* synthetic */ Map zzb;
    final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzl zzc;

    zzbk(zzbq r1, int r2, String r3, zzarj r4, zzari r5, byte[] r6, Map r7, com.google.android.gms.ads.internal.util.client.zzl r8) {
        this.zza = r6;
        this.zzb = r7;
        this.zzc = r8;
        super(r2, r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzare
    public final Map zzl() throws zzaqm {
        Map r0 = this.zzb;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzasj, com.google.android.gms.internal.ads.zzare
    protected final /* bridge */ /* synthetic */ void zzo(Object r1) {
        zzz((String) r1);
    }

    @Override // com.google.android.gms.internal.ads.zzare
    public final byte[] zzx() throws zzaqm {
        byte[] r0 = this.zza;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    protected final void zzz(String r2) {
        this.zzc.zzg(r2);
        super.zzz(r2);
    }
}
