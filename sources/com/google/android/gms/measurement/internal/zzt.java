package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import androidx.collection.a;
import com.google.android.gms.internal.measurement.zzoi;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzt {
    final /* synthetic */ zzz zza;
    private String zzb;
    private boolean zzc;
    private com.google.android.gms.internal.measurement.zzgh zzd;
    private BitSet zze;
    private BitSet zzf;
    private Map zzg;
    private Map zzh;

    /* synthetic */ zzt(zzz r1, String r2, com.google.android.gms.internal.measurement.zzgh r3, BitSet r4, BitSet r5, Map r6, Map r7, zzs r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = new a();
        Iterator r9 = r7.keySet().iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        Integer r10 = (Integer) r9.next();
        ArrayList r11 = new ArrayList();
        r11.add((Long) r7.get(r10));
        this.zzh.put(r10, r11);
        goto L4
    L6:
        this.zzc = false;
        this.zzd = r3;
    }

    /* synthetic */ zzt(zzz r1, String r2, zzs r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = true;
        this.zze = new BitSet();
        this.zzf = new BitSet();
        this.zzg = new a();
        this.zzh = new a();
    }

    static /* bridge */ /* synthetic */ BitSet zzb(zzt r0) {
        return r0.zze;
    }

    @NonNull
    final com.google.android.gms.internal.measurement.zzfo zza(int r7) {
        com.google.android.gms.internal.measurement.zzfn r0 = com.google.android.gms.internal.measurement.zzfo.zzb();
        r0.zza(r7);
        r0.zzc(this.zzc);
        com.google.android.gms.internal.measurement.zzgh r8 = this.zzd;
        if (r8 == null) goto L5;
        r0.zzd(r8);
    L5:
        com.google.android.gms.internal.measurement.zzgg r9 = com.google.android.gms.internal.measurement.zzgh.zzf();
        r9.zzb(zzlk.zzr(this.zze));
        r9.zzd(zzlk.zzr(this.zzf));
        Map r1 = this.zzg;
        if (r1 != null) goto L8;
        ArrayList r2 = null;
    L15:
        if (r2 == null) goto L17;
        r9.zza(r2);
    L17:
        Map r3 = this.zzh;
        if (r3 != null) goto L20;
        List r4 = Collections.emptyList();
    L28:
        r9.zzc(r4);
        r0.zzb(r9);
        return (com.google.android.gms.internal.measurement.zzfo) r0.zzaE();
    L20:
        ArrayList r5 = new ArrayList(r3.size());
        Iterator r6 = this.zzh.keySet().iterator();
    L22:
        if (r6.hasNext() == false) goto L27;
        Integer r10 = (Integer) r6.next();
        com.google.android.gms.internal.measurement.zzgi r11 = com.google.android.gms.internal.measurement.zzgj.zzd();
        r11.zzb(r10.intValue());
        List r12 = (List) this.zzh.get(r10);
        if (r12 == null) goto L26;
        Collections.sort(r12);
        r11.zza(r12);
    L26:
        r5.add((com.google.android.gms.internal.measurement.zzgj) r11.zzaE());
        goto L22
    L27:
        r4 = r5;
        goto L28
    L8:
        ArrayList r13 = new ArrayList(r1.size());
        Iterator r14 = this.zzg.keySet().iterator();
    L10:
        if (r14.hasNext() == false) goto L14;
        int r15 = ((Integer) r14.next()).intValue();
        Long r16 = (Long) this.zzg.get(Integer.valueOf(r15));
        if (r16 == null) goto L10;
        com.google.android.gms.internal.measurement.zzfp r17 = com.google.android.gms.internal.measurement.zzfq.zzc();
        r17.zzb(r15);
        r17.zza(r16.longValue());
        r13.add((com.google.android.gms.internal.measurement.zzfq) r17.zzaE());
        goto L10
    L14:
        r2 = r13;
        goto L15
    }

    final void zzc(@NonNull zzx r10) {
        int r0 = r10.zza();
        Boolean r1 = r10.zzd;
        if (r1 == null) goto L5;
        this.zzf.set(r0, r1.booleanValue());
    L5:
        Boolean r2 = r10.zze;
        if (r2 == null) goto L9;
        this.zze.set(r0, r2.booleanValue());
    L9:
        if (r10.zzf == null) goto L16;
        Map r3 = this.zzg;
        Integer r4 = Integer.valueOf(r0);
        Long r5 = (Long) r3.get(r4);
        long r6 = r10.zzf.longValue() / 1000;
        if (r5 != null) goto L13;
    L14:
        this.zzg.put(r4, Long.valueOf(r6));
        goto L16
    L13:
        if (r6 > r5.longValue()) goto L14;
    L16:
        if (r10.zzg == null) goto L36;
        Map r7 = this.zzh;
        Integer r8 = Integer.valueOf(r0);
        List r9 = (List) r7.get(r8);
        if (r9 != null) goto L21;
        r9 = new ArrayList();
        this.zzh.put(r8, r9);
    L21:
        if (r10.zzc() == false) goto L23;
        r9.clear();
    L23:
        zzoi.zzc();
        zzaf r11 = this.zza.zzs.zzf();
        String r12 = this.zzb;
        zzek r13 = zzel.zzX;
        if (r11.zzs(r12, r13) == true) goto L26;
    L28:
        zzoi.zzc();
        boolean r14 = this.zza.zzs.zzf().zzs(this.zzb, r13);
        Long r15 = Long.valueOf(r10.zzg.longValue() / 1000);
        if (r14 == true) goto L31;
        r9.add(r15);
        return;
    L31:
        if (r9.contains(r15) == true) goto L37;
        r9.add(r15);
        return;
    L37:
        return;
    L26:
        if (r10.zzb() == false) goto L28;
        r9.clear();
        goto L28
    }
}
