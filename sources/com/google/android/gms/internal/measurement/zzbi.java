package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbi extends zzaw {
    protected zzbi() {
        this.zza.add(zzbl.zza);
        this.zza.add(zzbl.zzv);
        this.zza.add(zzbl.zzS);
        this.zza.add(zzbl.zzT);
        this.zza.add(zzbl.zzU);
        this.zza.add(zzbl.zzaa);
        this.zza.add(zzbl.zzab);
        this.zza.add(zzbl.zzad);
        this.zza.add(zzbl.zzae);
        this.zza.add(zzbl.zzah);
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String r6, zzg r7, List r8) {
        zzbl r0 = zzbl.zza;
        int r1 = zzh.zze(r6).ordinal();
        if (r1 != 0) goto L5;
        zzh.zzh(zzbl.zza.name(), 2, r8);
        zzap r9 = r7.zzb((zzap) r8.get(0));
        zzap r10 = r7.zzb((zzap) r8.get(1));
        if ((r9 instanceof zzal) == true) goto L44;
        if ((r9 instanceof zzat) == true) goto L44;
        if ((r10 instanceof zzal) == true) goto L44;
        if ((r10 instanceof zzat) == true) goto L44;
        return new zzah(Double.valueOf(r9.zzh().doubleValue() + r10.zzh().doubleValue()));
    L44:
        return new zzat(String.valueOf(r9.zzi()).concat(String.valueOf(r10.zzi())));
    L5:
        if (r1 != 21) goto L7;
        zzh.zzh(zzbl.zzv.name(), 2, r8);
        return new zzah(Double.valueOf(r7.zzb((zzap) r8.get(0)).zzh().doubleValue() / r7.zzb((zzap) r8.get(1)).zzh().doubleValue()));
    L7:
        if (r1 != 59) goto L9;
        zzh.zzh(zzbl.zzah.name(), 2, r8);
        zzap r11 = r7.zzb((zzap) r8.get(0));
        zzah r12 = new zzah(Double.valueOf(-r7.zzb((zzap) r8.get(1)).zzh().doubleValue()));
        return new zzah(Double.valueOf(r11.zzh().doubleValue() + r12.zzh().doubleValue()));
    L9:
        if (r1 != 52) goto L11;
    L27:
        zzh.zzh(r6, 2, r8);
        zzap r13 = r7.zzb((zzap) r8.get(0));
        r7.zzb((zzap) r8.get(1));
        return r13;
    L11:
        if (r1 == 53) goto L27;
        if (r1 != 55) goto L15;
    L25:
        zzh.zzh(r6, 1, r8);
        return r7.zzb((zzap) r8.get(0));
    L15:
        if (r1 == 56) goto L25;
        switch(r1) {
            case 44: goto L23;
            case 45: goto L21;
            case 46: goto L19;
            default: goto L18;
        };
    L19:
        zzh.zzh(zzbl.zzU.name(), 1, r8);
        return new zzah(Double.valueOf(-r7.zzb((zzap) r8.get(0)).zzh().doubleValue()));
    L21:
        zzh.zzh(zzbl.zzT.name(), 2, r8);
        return new zzah(Double.valueOf(r7.zzb((zzap) r8.get(0)).zzh().doubleValue() * r7.zzb((zzap) r8.get(1)).zzh().doubleValue()));
    L23:
        zzh.zzh(zzbl.zzS.name(), 2, r8);
        return new zzah(Double.valueOf(r7.zzb((zzap) r8.get(0)).zzh().doubleValue() % r7.zzb((zzap) r8.get(1)).zzh().doubleValue()));
    L18:
        return super.zzb(r6);
    }
}
