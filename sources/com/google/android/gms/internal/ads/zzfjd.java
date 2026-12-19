package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzfjd implements zzfjc {
    private final ConcurrentHashMap zza;
    private final zzfjj zzb;
    private final zzfjf zzc;

    public zzfjd(zzfjj r3) {
        this.zza = new ConcurrentHashMap(r3.zzd);
        this.zzb = r3;
        this.zzc = new zzfjf();
    }

    private final void zzf() {
        Parcelable.Creator<zzfjj> r0 = zzfjj.CREATOR;
        zzbeg r1 = zzbep.zzgB;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L25;
        StringBuilder r2 = new StringBuilder();
        r2.append(this.zzb.zzb);
        r2.append(" PoolCollection");
        r2.append(this.zzc.zzb());
        Iterator r3 = this.zza.entrySet().iterator();
        int r4 = 0;
    L6:
        if (r3.hasNext() == false) goto L17;
        Map.Entry r5 = (Map.Entry) r3.next();
        r4 = r4 + 1;
        r2.append(r4);
        r2.append(". ");
        r2.append(r5.getValue());
        r2.append("#");
        r2.append(((zzfjm) r5.getKey()).hashCode());
        r2.append("    ");
        int r6 = 0;
    L9:
        if (r6 >= ((zzfjb) r5.getValue()).zzb()) goto L11;
        r2.append("[O]");
        r6 = r6 + 1;
        goto L9
    L11:
        int r7 = ((zzfjb) r5.getValue()).zzb();
    L13:
        if (r7 >= this.zzb.zzd) goto L15;
        r2.append("[ ]");
        r7 = r7 + 1;
        goto L13
    L15:
        r2.append("\n");
        r2.append(((zzfjb) r5.getValue()).zzg());
        r2.append("\n");
    L17:
        if (r4 >= this.zzb.zzc) goto L19;
        r4 = r4 + 1;
        r2.append(r4);
        r2.append(".\n");
        goto L17
    L19:
        com.google.android.gms.ads.internal.util.client.zzm.zze(r2.toString());
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzfjc
    public final zzfjj zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfjc
    @Nullable
    public final synchronized zzfjl zzb(zzfjm r6) {
        monitor-enter(this);
        zzfjb r7 = (zzfjb) this.zza.get(r6);     // Catch: Throwable -> L16
        if (r7 == null) goto L12;
        zzfjl r0 = r7.zze();     // Catch: Throwable -> L16
        if (r0 != null) goto L8;
        this.zzc.zze();     // Catch: Throwable -> L16
    L8:
        zzfjz r8 = r7.zzf();     // Catch: Throwable -> L16
        if (r0 == null) goto L11;
        zzbdv.zzb.zzc r1 = zzbdv.zzb.zzd();     // Catch: Throwable -> L16
        zzbdv.zzb.zza.C0354zza r2 = zzbdv.zzb.zza.zza();     // Catch: Throwable -> L16
        r2.zzf(zzbdv.zzb.zzd.zzb);     // Catch: Throwable -> L16
        zzbdv.zzb.zze.zza r3 = zzbdv.zzb.zze.zzc();     // Catch: Throwable -> L16
        r3.zzd(r8.zza);     // Catch: Throwable -> L16
        r3.zze(r8.zzb);     // Catch: Throwable -> L16
        r2.zzg(r3);     // Catch: Throwable -> L16
        r1.zzd(r2);     // Catch: Throwable -> L16
        zzbdv.zzb r9 = r1.zzbn();     // Catch: Throwable -> L16
        r0.zza.zzb().zzc().zzi(r9);     // Catch: Throwable -> L16
    L11:
        zzf();     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return r0;
    L12:
        this.zzc.zzf();     // Catch: Throwable -> L16
        zzf();     // Catch: Throwable -> L16
        r0 = null;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfjc
    @Deprecated
    public final zzfjm zzc(com.google.android.gms.ads.internal.client.zzl r8, String r9, com.google.android.gms.ads.internal.client.zzw r10) {
        return new zzfjn(r8, r9, new zzbxy(this.zzb.zza).zza().zzk, this.zzb.zzf, r10);
    }

    @Override // com.google.android.gms.internal.ads.zzfjc
    public final synchronized boolean zzd(zzfjm r10, zzfjl r11) {
        monitor-enter(this);
        zzfjb r0 = (zzfjb) this.zza.get(r10);     // Catch: Throwable -> L47
        r11.zzd = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Throwable -> L47
        if (r0 != null) goto L44;
        zzfjj r1 = this.zzb;     // Catch: Throwable -> L47
        zzfjb r2 = new zzfjb(r1.zzd, r1.zze * 1000);     // Catch: Throwable -> L47
        if (this.zza.size() != this.zzb.zzc) goto L43;
        int r3 = this.zzb.zzg;     // Catch: Throwable -> L47
        int r4 = r3 - 1;     // Catch: Throwable -> L47
        zzfjm r5 = null;
        if (r3 == 0) goto L42;
        long r6 = Long.MAX_VALUE;
        if (r4 != 0) goto L12;
        Iterator r7 = this.zza.entrySet().iterator();     // Catch: Throwable -> L47
    L35:
        if (r7.hasNext() == false) goto L39;
        Map.Entry r8 = (Map.Entry) r7.next();     // Catch: Throwable -> L47
        if (((zzfjb) r8.getValue()).zzc() >= r6) goto L35;
        r6 = ((zzfjb) r8.getValue()).zzc();     // Catch: Throwable -> L47
        r5 = (zzfjm) r8.getKey();     // Catch: Throwable -> L47
        goto L35
    L39:
        if (r5 == null) goto L41;
        ConcurrentHashMap r9 = this.zza;     // Catch: Throwable -> L47
    L24:
        r9.remove(r5);     // Catch: Throwable -> L47
    L41:
        this.zzc.zzg();     // Catch: Throwable -> L47
        goto L43
    L12:
        if (r4 != 1) goto L14;
        Iterator r12 = this.zza.entrySet().iterator();     // Catch: Throwable -> L47
    L27:
        if (r12.hasNext() == false) goto L31;
        Map.Entry r13 = (Map.Entry) r12.next();     // Catch: Throwable -> L47
        if (((zzfjb) r13.getValue()).zzd() >= r6) goto L27;
        r6 = ((zzfjb) r13.getValue()).zzd();     // Catch: Throwable -> L47
        r5 = (zzfjm) r13.getKey();     // Catch: Throwable -> L47
        goto L27
    L31:
        if (r5 == null) goto L41;
        r9 = this.zza;     // Catch: Throwable -> L47
        goto L24
    L14:
        if (r4 != 2) goto L41;
        Iterator r14 = this.zza.entrySet().iterator();     // Catch: Throwable -> L47
        int r15 = Integer.MAX_VALUE;
    L18:
        if (r14.hasNext() == false) goto L22;
        Map.Entry r16 = (Map.Entry) r14.next();     // Catch: Throwable -> L47
        if (((zzfjb) r16.getValue()).zza() >= r15) goto L18;
        r15 = ((zzfjb) r16.getValue()).zza();     // Catch: Throwable -> L47
        r5 = (zzfjm) r16.getKey();     // Catch: Throwable -> L47
        goto L18
    L22:
        if (r5 == null) goto L41;
        r9 = this.zza;     // Catch: Throwable -> L47
        goto L24
    L42:
        throw null;     // Catch: Throwable -> L47
    L43:
        this.zza.put(r10, r2);     // Catch: Throwable -> L47
        this.zzc.zzd();     // Catch: Throwable -> L47
        r0 = r2;
    L44:
        boolean r17 = r0.zzh(r11);     // Catch: Throwable -> L47
        this.zzc.zzc();     // Catch: Throwable -> L47
        zzfje r18 = this.zzc.zza();     // Catch: Throwable -> L47
        zzfjz r19 = r0.zzf();     // Catch: Throwable -> L47
        zzbdv.zzb.zzc r20 = zzbdv.zzb.zzd();     // Catch: Throwable -> L47
        zzbdv.zzb.zza.C0354zza r21 = zzbdv.zzb.zza.zza();     // Catch: Throwable -> L47
        r21.zzf(zzbdv.zzb.zzd.zzb);     // Catch: Throwable -> L47
        zzbdv.zzb.zzg.zza r22 = zzbdv.zzb.zzg.zzc();     // Catch: Throwable -> L47
        r22.zze(r18.zza);     // Catch: Throwable -> L47
        r22.zzf(r18.zzb);     // Catch: Throwable -> L47
        r22.zzg(r19.zzb);     // Catch: Throwable -> L47
        r21.zzi(r22);     // Catch: Throwable -> L47
        r20.zzd(r21);     // Catch: Throwable -> L47
        r11.zza.zzb().zzc().zzj(r20.zzbn());     // Catch: Throwable -> L47
        zzf();     // Catch: Throwable -> L47
        monitor-exit(this);
        return r17;
    L47:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfjc
    public final synchronized boolean zze(zzfjm r3) {
        monitor-enter(this);
        zzfjb r4 = (zzfjb) this.zza.get(r3);     // Catch: Throwable -> L14
        if (r4 == null) goto L12;
        zzfjj r1 = this.zzb;     // Catch: Throwable -> L14
        if (r4.zzb() >= r1.zzd) goto L10;
        monitor-exit(this);
        return true;
    L10:
        monitor-exit(this);
        return false;
    L12:
        monitor-exit(this);
        return true;
    L14:
        th = move-exception;
        throw th;
    }
}
