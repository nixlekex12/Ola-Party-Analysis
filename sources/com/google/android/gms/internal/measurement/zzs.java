package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzs extends zzai {
    final boolean zza;
    final boolean zzb;
    final /* synthetic */ zzt zzc;

    public zzs(zzt r1, boolean r2, boolean r3) {
        this.zzc = r1;
        super("log");
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r12, List r13) {
        zzh.zzi("log", 1, r13);
        if (r13.size() != 1) goto L7;
        zzt.zzb(this.zzc).zza(3, r12.zzb((zzap) r13.get(0)).zzi(), Collections.emptyList(), this.zza, this.zzb);
    L6:
        return zzap.zzf;
    L7:
        int r0 = zzh.zzb(r12.zzb((zzap) r13.get(0)).zzh().doubleValue());
        int r4 = 2;
        if (r0 == 2) goto L17;
        if (r0 == 3) goto L16;
        if (r0 != 5) goto L12;
        int r6 = 5;
    L18:
        String r7 = r12.zzb((zzap) r13.get(1)).zzi();
        if (r13.size() != 2) goto L22;
        zzr r5 = zzt.zzb(this.zzc);
        List r8 = Collections.emptyList();
    L21:
        r5.zza(r6, r7, r8, this.zza, this.zzb);
        goto L6
    L22:
        r8 = new ArrayList();
    L24:
        if (r4 >= Math.min(r13.size(), 5)) goto L26;
        r8.add(r12.zzb((zzap) r13.get(r4)).zzi());
        r4 = r4 + 1;
        goto L24
    L26:
        r5 = zzt.zzb(this.zzc);
        goto L21
    L12:
        if (r0 == 6) goto L14;
        r6 = 3;
        goto L18
    L14:
        r6 = 2;
        goto L18
    L16:
        r6 = 1;
        goto L18
    L17:
        r6 = 4;
        goto L18
    }
}
