package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzmf {
    private final zzpj zza;
    private final List zzb;
    private final IdentityHashMap zzc;
    private final Map zzd;
    private final zzme zze;
    private final HashMap zzf;
    private final Set zzg;
    private final zzmx zzh;
    private final zzfb zzi;
    private boolean zzj;

    @Nullable
    private zzie zzk;
    private zzxi zzl;

    public zzmf(zzme r1, zzmx r2, zzfb r3, zzpj r4) {
        this.zza = r4;
        this.zze = r1;
        this.zzl = new zzxi(0);
        this.zzc = new IdentityHashMap();
        this.zzd = new HashMap();
        this.zzb = new ArrayList();
        this.zzh = r2;
        this.zzi = r3;
        this.zzf = new HashMap();
        this.zzg = new HashSet();
    }

    static /* bridge */ /* synthetic */ zzfb zzd(zzmf r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ zzmx zze(zzmf r0) {
        return r0.zzh;
    }

    private final void zzr(int r3, int r4) {
    L3:
        if (r3 >= this.zzb.size()) goto L5;
        ((zzmd) this.zzb.get(r3)).zzd += r4;
        r3 = r3 + 1;
        goto L3
    }

    private final void zzs(zzmd r2) {
        zzmc r3 = (zzmc) this.zzf.get(r2);
        if (r3 == null) goto L6;
        r3.zza.zzi(r3.zzb);
        return;
    }

    private final void zzt() {
        Iterator r0 = this.zzg.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        zzmd r1 = (zzmd) r0.next();
        if (r1.zzc.isEmpty() == false) goto L4;
        zzs(r1);
        r0.remove();
        goto L4
    }

    private final void zzu(zzmd r4) {
        if (r4.zze == true) goto L5;
        return;
    L5:
        if (r4.zzc.isEmpty() == false) goto L9;
        zzmc r0 = (zzmc) this.zzf.remove(r4);
        r0.getClass();
        zzvp r1 = r0.zzb;
        r0.zza.zzp(r1);
        zzmb r2 = r0.zzc;
        r0.zza.zzs(r2);
        zzmb r3 = r0.zzc;
        r0.zza.zzr(r3);
        this.zzg.remove(r4);
        return;
    }

    private final void zzv(zzmd r6) {
        zzvj r0 = r6.zza;
        zzvp r1 = new zzlv(this);
        zzmb r2 = new zzmb(this, r6);
        zzmc r3 = new zzmc(r0, r1, r2);
        this.zzf.put(r6, r3);
        r0.zzh(new Handler(zzgd.zzy(), null), r2);
        r0.zzg(new Handler(zzgd.zzy(), null), r2);
        r0.zzm(r1, this.zzk, this.zza);
    }

    private final void zzw(int r4, int r5) {
    L2:
        r5 = r5 - 1;
        if (r5 < r4) goto L7;
        zzmd r0 = (zzmd) this.zzb.remove(r5);
        this.zzd.remove(r0.zzb);
        zzr(r5, -r0.zza.zzC().zzc());
        r0.zze = true;
        if (this.zzj == false) goto L2;
        zzu(r0);
        goto L2
    }

    public final int zza() {
        return this.zzb.size();
    }

    public final zzdc zzb() {
        if (this.zzb.isEmpty() == true) goto L11;
        int r0 = 0;
        int r1 = 0;
    L6:
        if (r0 >= this.zzb.size()) goto L9;
        zzmd r2 = (zzmd) this.zzb.get(r0);
        r2.zzd = r1;
        r1 = r1 + r2.zza.zzC().zzc();
        r0 = r0 + 1;
        goto L6
    L9:
        return new zzml(this.zzb, this.zzl);
    L11:
        return zzdc.zza;
    }

    public final zzdc zzc(int r5, int r6, List r7) {
        boolean r0 = true;
        if (r5 < 0) goto L8;
        if (r5 > r6) goto L8;
        if (r6 > zza()) goto L8;
        boolean r2 = true;
    L9:
        zzeq.zzd(r2);
        if (r7.size() == (r6 - r5)) goto L13;
        r0 = false;
    L13:
        zzeq.zzd(r0);
        int r1 = r5;
    L14:
        if (r1 >= r6) goto L17;
        ((zzmd) this.zzb.get(r1)).zza.zzt((zzbu) r7.get(r1 - r5));
        r1 = r1 + 1;
        goto L14
    L17:
        return zzb();
    L8:
        r2 = false;
        goto L9
    }

    final /* synthetic */ void zzf(zzvq r1, zzdc r2) {
        this.zze.zzh();
    }

    public final void zzg(@Nullable zzie r4) {
        zzeq.zzf(!this.zzj);
        this.zzk = r4;
        int r5 = 0;
    L4:
        if (r5 >= this.zzb.size()) goto L6;
        zzmd r0 = (zzmd) this.zzb.get(r5);
        zzv(r0);
        this.zzg.add(r0);
        r5 = r5 + 1;
        goto L4
    L6:
        this.zzj = true;
    }

    public final void zzh() {
        Iterator r0 = this.zzf.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        zzmc r1 = (zzmc) r0.next();
        r1.zza.zzp(r1.zzb);     // Catch: RuntimeException -> L8
    L10:
        r1.zza.zzs(r1.zzc);
        r1.zza.zzr(r1.zzc);
    L8:
        e = move-exception;
        zzfk.zzd("MediaSourceList", "Failed to release child source.", e);
        goto L10
    L11:
        this.zzf.clear();
        this.zzg.clear();
        this.zzj = false;
    }

    public final void zzi(zzvm r3) {
        zzmd r0 = (zzmd) this.zzc.remove(r3);
        r0.getClass();
        r0.zza.zzG(r3);
        zzvo r4 = ((zzvg) r3).zza;
        r0.zzc.remove(r4);
        if (this.zzc.isEmpty() == true) goto L5;
        zzt();
    L5:
        zzu(r0);
    }

    public final boolean zzj() {
        return this.zzj;
    }

    public final zzdc zzk(int r4, List r5, zzxi r6) {
        if (r5.isEmpty() == true) goto L19;
        this.zzl = r6;
        int r7 = r4;
    L6:
        if (r7 >= (r5.size() + r4)) goto L19;
        zzmd r0 = (zzmd) r5.get(r7 - r4);
        if (r7 <= 0) goto L10;
        zzmd r1 = (zzmd) this.zzb.get(r7 - 1);
        int r2 = r1.zzd + r1.zza.zzC().zzc();
    L11:
        r0.zzc(r2);
        zzr(r7, r0.zza.zzC().zzc());
        this.zzb.add(r7, r0);
        this.zzd.put(r0.zzb, r0);
        if (this.zzj == false) goto L17;
        zzv(r0);
        if (this.zzc.isEmpty() == false) goto L16;
        this.zzg.add(r0);
        goto L17
    L16:
        zzs(r0);
    L17:
        r7 = r7 + 1;
        goto L6
    L10:
        r2 = 0;
    L19:
        return zzb();
    }

    public final zzdc zzl(int r1, int r2, int r3, zzxi r4) {
        if (zza() < 0) goto L5;
        boolean r5 = true;
    L6:
        zzeq.zzd(r5);
        this.zzl = null;
        return zzb();
    L5:
        r5 = false;
        goto L6
    }

    public final zzdc zzm(int r3, int r4, zzxi r5) {
        boolean r0 = false;
        if (r3 < 0) goto L8;
        if (r3 > r4) goto L8;
        if (r4 > zza()) goto L8;
        r0 = true;
    L8:
        zzeq.zzd(r0);
        this.zzl = r5;
        zzw(r3, r4);
        return zzb();
    }

    public final zzdc zzn(List r3, zzxi r4) {
        zzw(0, this.zzb.size());
        return zzk(this.zzb.size(), r3, r4);
    }

    public final zzdc zzo(zzxi r3) {
        int r0 = zza();
        if (r3.zzc() == r0) goto L5;
        r3 = r3.zzf().zzg(0, r0);
    L5:
        this.zzl = r3;
        return zzb();
    }

    public final zzvm zzp(zzvo r4, zzzv r5, long r6) {
        int r0 = zzml.zzc;
        Object r1 = r4.zza;
        Object r2 = ((Pair) r1).first;
        zzvo r7 = r4.zza(((Pair) r1).second);
        zzmd r3 = (zzmd) this.zzd.get(r2);
        r3.getClass();
        this.zzg.add(r3);
        zzmc r8 = (zzmc) this.zzf.get(r3);
        if (r8 == null) goto L5;
        r8.zza.zzk(r8.zzb);
    L5:
        r3.zzc.add(r7);
        zzvg r9 = r3.zza.zzH(r7, r5, r6);
        this.zzc.put(r9, r3);
        zzt();
        return r9;
    }

    public final zzxi zzq() {
        return this.zzl;
    }
}
