package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbc extends zzaw {
    protected zzbc() {
        this.zza.add(zzbl.zzb);
        this.zza.add(zzbl.zzV);
        this.zza.add(zzbl.zzY);
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String r6, zzg r7, List r8) {
        zzbl r0 = zzbl.zza;
        int r1 = zzh.zze(r6).ordinal();
        if (r1 != 1) goto L5;
        zzh.zzh(zzbl.zzb.name(), 2, r8);
        zzap r9 = r7.zzb((zzap) r8.get(0));
        if (r9.zzg().booleanValue() == true) goto L14;
        return r9;
    L14:
        return r7.zzb((zzap) r8.get(1));
    L5:
        if (r1 != 47) goto L7;
        zzh.zzh(zzbl.zzV.name(), 1, r8);
        return new zzaf(Boolean.valueOf(!r7.zzb((zzap) r8.get(0)).zzg().booleanValue()));
    L7:
        if (r1 != 50) goto L9;
        zzh.zzh(zzbl.zzY.name(), 2, r8);
        zzap r10 = r7.zzb((zzap) r8.get(0));
        if (r10.zzg().booleanValue() == false) goto L14;
        return r10;
    L9:
        return super.zzb(r6);
    }
}
