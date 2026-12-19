package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapd {
    private final List zza;
    private final zzafa[] zzb;

    public zzapd(List r1) {
        this.zza = r1;
        this.zzb = new zzafa[r1.size()];
    }

    public final void zza(long r2, zzfu r4) {
        zzadf.zza(r2, r4, this.zzb);
    }

    public final void zzb(zzadx r9, zzapo r10) {
        int r1 = 0;
    L4:
        if (r1 >= this.zzb.length) goto L15;
        r10.zzc();
        zzafa r2 = r9.zzw(r10.zza(), 3);
        zzan r3 = (zzan) this.zza.get(r1);
        String r4 = r3.zzn;
        boolean r6 = true;
        if ("application/cea-608".equals(r4) == false) goto L8;
    L11:
        zzeq.zze(r6, "Invalid closed caption MIME type provided: ".concat(String.valueOf(r4)));
        String r5 = r3.zzb;
        if (r5 != null) goto L14;
        r5 = r10.zzb();
    L14:
        zzal r7 = new zzal();
        r7.zzK(r5);
        r7.zzX(r4);
        r7.zzZ(r3.zzf);
        r7.zzO(r3.zze);
        r7.zzw(r3.zzF);
        r7.zzL(r3.zzp);
        r2.zzl(r7.zzad());
        this.zzb[r1] = r2;
        r1 = r1 + 1;
        goto L4
    L8:
        if ("application/cea-708".equals(r4) == true) goto L11;
        r6 = false;
        goto L11
    }
}
