package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl extends zzam {
    private final zzab zzb;

    public zzl(zzab r1) {
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.measurement.zzam, com.google.android.gms.internal.measurement.zzap
    public final zzap zzbQ(String r17, zzg r18, List r19) {
        switch(r17.hashCode()) {
            case 21624207: goto L21;
            case 45521504: goto L18;
            case 146575578: goto L15;
            case 700587132: goto L12;
            case 920706790: goto L9;
            case 1570616835: goto L6;
            default: goto L23;
        };
    L23:
        byte r4 = -1;
    L24:
        if (r4 == 0) goto L52;
        if (r4 == 1) goto L50;
        if (r4 == 2) goto L45;
        if (r4 == 3) goto L43;
        if (r4 != 4) goto L30;
        zzh.zzh("setEventName", 1, r19);
        zzap r1 = r18.zzb((zzap) r19.get(0));
        if (zzap.zzf.equals(r1) == true) goto L42;
        if (zzap.zzg.equals(r1) == true) goto L42;
        this.zzb.zzb().zzf(r1.zzi());
        return new zzat(r1.zzi());
    L42:
        throw new IllegalArgumentException("Illegal event name");
    L30:
        if (r4 != 5) goto L32;
        zzh.zzh("setParamValue", 2, r19);
        String r2 = r18.zzb((zzap) r19.get(0)).zzi();
        zzap r3 = r18.zzb((zzap) r19.get(1));
        this.zzb.zzb().zzg(r2, zzh.zzf(r3));
        return r3;
    L32:
        return super.zzbQ(r17, r18, r19);
    L43:
        zzh.zzh("getTimestamp", 0, r19);
        return new zzah(Double.valueOf(this.zzb.zzb().zza()));
    L45:
        zzh.zzh("getParams", 0, r19);
        Map r5 = this.zzb.zzb().zze();
        zzam r6 = new zzam();
        Iterator r7 = r5.keySet().iterator();
    L47:
        if (r7.hasNext() == false) goto L49;
        String r8 = (String) r7.next();
        r6.zzr(r8, zzi.zzb(r5.get(r8)));
        goto L47
    L49:
        return r6;
    L50:
        zzh.zzh("getParamValue", 1, r19);
        return zzi.zzb(this.zzb.zzb().zzc(r18.zzb((zzap) r19.get(0)).zzi()));
    L52:
        zzh.zzh("getEventName", 0, r19);
        return new zzat(this.zzb.zzb().zzd());
    L6:
        if (r17.equals("setEventName") == false) goto L23;
        r4 = 4;
        goto L24
    L9:
        if (r17.equals("setParamValue") == false) goto L23;
        r4 = 5;
        goto L24
    L12:
        if (r17.equals("getParams") == false) goto L23;
        r4 = 2;
        goto L24
    L15:
        if (r17.equals("getParamValue") == false) goto L23;
        r4 = 1;
        goto L24
    L18:
        if (r17.equals("getTimestamp") == false) goto L23;
        r4 = 3;
        goto L24
    L21:
        if (r17.equals("getEventName") == false) goto L23;
        r4 = 0;
        goto L24
    }
}
