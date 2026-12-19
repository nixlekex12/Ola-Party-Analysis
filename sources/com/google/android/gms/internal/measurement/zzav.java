package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzav extends zzaw {
    public zzav() {
        this.zza.add(zzbl.zze);
        this.zza.add(zzbl.zzf);
        this.zza.add(zzbl.zzg);
        this.zza.add(zzbl.zzh);
        this.zza.add(zzbl.zzi);
        this.zza.add(zzbl.zzj);
        this.zza.add(zzbl.zzk);
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String r8, zzg r9, List r10) {
        zzbl r0 = zzbl.zza;
        switch(zzh.zze(r8).ordinal()) {
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L5;
        };
    L6:
        zzh.zzh(zzbl.zzk.name(), 2, r10);
        return new zzah(Double.valueOf(zzh.zzb(r9.zzb((zzap) r10.get(0)).zzh().doubleValue()) ^ zzh.zzb(r9.zzb((zzap) r10.get(1)).zzh().doubleValue())));
    L8:
        zzh.zzh(zzbl.zzj.name(), 2, r10);
        return new zzah(Double.valueOf(zzh.zzd(r9.zzb((zzap) r10.get(0)).zzh().doubleValue()) >>> ((int) (zzh.zzd(r9.zzb((zzap) r10.get(1)).zzh().doubleValue()) & 31))));
    L10:
        zzh.zzh(zzbl.zzi.name(), 2, r10);
        return new zzah(Double.valueOf(zzh.zzb(r9.zzb((zzap) r10.get(0)).zzh().doubleValue()) >> ((int) (zzh.zzd(r9.zzb((zzap) r10.get(1)).zzh().doubleValue()) & 31))));
    L12:
        zzh.zzh(zzbl.zzh.name(), 2, r10);
        return new zzah(Double.valueOf(zzh.zzb(r9.zzb((zzap) r10.get(0)).zzh().doubleValue()) | zzh.zzb(r9.zzb((zzap) r10.get(1)).zzh().doubleValue())));
    L14:
        zzh.zzh(zzbl.zzg.name(), 1, r10);
        return new zzah(Double.valueOf(~zzh.zzb(r9.zzb((zzap) r10.get(0)).zzh().doubleValue())));
    L16:
        zzh.zzh(zzbl.zzf.name(), 2, r10);
        return new zzah(Double.valueOf(zzh.zzb(r9.zzb((zzap) r10.get(0)).zzh().doubleValue()) << ((int) (zzh.zzd(r9.zzb((zzap) r10.get(1)).zzh().doubleValue()) & 31))));
    L18:
        zzh.zzh(zzbl.zze.name(), 2, r10);
        return new zzah(Double.valueOf(zzh.zzb(r9.zzb((zzap) r10.get(0)).zzh().doubleValue()) & zzh.zzb(r9.zzb((zzap) r10.get(1)).zzh().doubleValue())));
    L5:
        return super.zzb(r8);
    }
}
