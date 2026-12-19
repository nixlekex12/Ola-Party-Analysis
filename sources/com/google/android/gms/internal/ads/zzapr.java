package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzapr {
    private final List zza;
    private final zzafa[] zzb;

    public zzapr(List r1) {
        this.zza = r1;
        this.zzb = new zzafa[r1.size()];
    }

    public final void zza(long r5, zzfu r7) {
        if (r7.zzb() < 9) goto L16;
        int r0 = r7.zzg();
        int r1 = r7.zzg();
        int r2 = r7.zzm();
        if (r0 == 434) goto L8;
        return;
    L8:
        if (r1 == 1195456820) goto L10;
        return;
    L10:
        if (r2 != 3) goto L15;
        zzadf.zzb(r5, r7, this.zzb);
        return;
    L15:
        return;
    }

    public final void zzb(zzadx r9, zzapo r10) {
        int r1 = 0;
    L4:
        if (r1 >= this.zzb.length) goto L12;
        r10.zzc();
        zzafa r2 = r9.zzw(r10.zza(), 3);
        zzan r3 = (zzan) this.zza.get(r1);
        String r4 = r3.zzn;
        boolean r6 = true;
        if ("application/cea-608".equals(r4) == true) goto L11;
        if ("application/cea-708".equals(r4) == true) goto L11;
        r6 = false;
    L11:
        zzeq.zze(r6, "Invalid closed caption MIME type provided: ".concat(String.valueOf(r4)));
        zzal r5 = new zzal();
        r5.zzK(r10.zzb());
        r5.zzX(r4);
        r5.zzZ(r3.zzf);
        r5.zzO(r3.zze);
        r5.zzw(r3.zzF);
        r5.zzL(r3.zzp);
        r2.zzl(r5.zzad());
        this.zzb[r1] = r2;
        r1 = r1 + 1;
        goto L4
    }
}
