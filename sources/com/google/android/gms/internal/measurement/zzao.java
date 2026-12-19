package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzao extends zzai {
    protected final List zza;
    protected final List zzb;
    protected zzg zzc;

    private zzao(zzao r3) {
        super(r3.zzd);
        ArrayList r0 = new ArrayList(r3.zza.size());
        this.zza = r0;
        r0.addAll(r3.zza);
        ArrayList r1 = new ArrayList(r3.zzb.size());
        this.zzb = r1;
        r1.addAll(r3.zzb);
        this.zzc = r3.zzc;
    }

    public zzao(String r1, List r2, List r3, zzg r4) {
        super(r1);
        this.zza = new ArrayList();
        this.zzc = r4;
        if (r2.isEmpty() == true) goto L8;
        Iterator r5 = r2.iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        zzap r6 = (zzap) r5.next();
        this.zza.add(r6.zzi());
    L8:
        this.zzb = new ArrayList(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r5, List r6) {
        zzg r0 = this.zzc.zza();
        int r1 = 0;
    L4:
        if (r1 >= this.zza.size()) goto L10;
        if (r1 >= r6.size()) goto L8;
        String r2 = (String) this.zza.get(r1);
        zzap r3 = r5.zzb((zzap) r6.get(r1));
    L9:
        r0.zze(r2, r3);
        r1 = r1 + 1;
        goto L4
    L8:
        r2 = (String) this.zza.get(r1);
        r3 = zzap.zzf;
        goto L9
    L10:
        Iterator r7 = this.zzb.iterator();
    L12:
        if (r7.hasNext() == false) goto L21;
        zzap r8 = (zzap) r7.next();
        zzap r4 = r0.zzb(r8);
        if ((r4 instanceof zzaq) == false) goto L17;
        r4 = r0.zzb(r8);
    L17:
        if ((r4 instanceof zzag) == false) goto L12;
        return ((zzag) r4).zzb();
    L21:
        return zzap.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzai, com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        return new zzao(this);
    }
}
