package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpd implements zzph {
    public static final zzfyw zza = null;
    private static final Random zzb = null;
    private final zzdb zzc;
    private final zzcz zzd;
    private final HashMap zze;
    private final zzfyw zzf;
    private zzpg zzg;
    private zzdc zzh;

    @Nullable
    private String zzi;
    private long zzj;

    static {
        zza = new zzpb();
        zzb = new Random();
    }

    public zzpd() {
        throw null;
    }

    public zzpd(zzfyw r3) {
        this.zzf = r3;
        this.zzc = new zzdb();
        this.zzd = new zzcz();
        this.zze = new HashMap();
        this.zzh = zzdc.zza;
        this.zzj = -1;
    }

    static /* bridge */ /* synthetic */ long zza(zzpd r2) {
        return r2.zzl();
    }

    static /* bridge */ /* synthetic */ zzcz zzb(zzpd r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzdb zzc(zzpd r0) {
        return r0.zzc;
    }

    public static /* synthetic */ String zzd() {
        return zzn();
    }

    private final long zzl() {
        zzpc r0 = (zzpc) this.zze.get(this.zzi);
        if (r0 == null) goto L8;
        if (zzpc.zzb(r0) == (-1)) goto L8;
        return zzpc.zzb(r0);
    L8:
        return this.zzj + 1;
    }

    private final zzpc zzm(int r11, @Nullable zzvo r12) {
        Iterator r0 = this.zze.values().iterator();
        long r1 = Long.MAX_VALUE;
        zzpc r3 = null;
    L4:
        if (r0.hasNext() == false) goto L19;
        zzpc r4 = (zzpc) r0.next();
        r4.zzg(r11, r12);
        if (r4.zzj(r11, r12) == false) goto L4;
        long r5 = zzpc.zzb(r4);
        if (r5 == (-1)) goto L18;
        if (r5 < r1) goto L18;
        if (r5 != r1) goto L4;
        int r6 = zzgd.zza;
        if (zzpc.zzc(r3) == null) goto L4;
        if (zzpc.zzc(r4) == null) goto L4;
        r3 = r4;
    L18:
        r3 = r4;
        r1 = r5;
        goto L4
    L19:
        if (r3 != null) goto L22;
        String r2 = zzn();
        zzpc r7 = new zzpc(this, r2, r11, r12);
        this.zze.put(r2, r7);
        return r7;
    L22:
        return r3;
    }

    private static String zzn() {
        byte[] r0 = new byte[12];
        zzb.nextBytes(r0);
        return Base64.encodeToString(r0, 10);
    }

    private final void zzo(zzpc r6) {
        if (zzpc.zzb(r6) == (-1)) goto L5;
        this.zzj = zzpc.zzb(r6);
    L5:
        this.zzi = null;
    }

    @RequiresNonNull
    private final void zzp(zzmy r8) {
        if (r8.zzb.zzo() == false) goto L8;
        String r9 = this.zzi;
        if (r9 == null) goto L23;
        zzpc r10 = (zzpc) this.zze.get(r9);
        r10.getClass();
        zzo(r10);
        return;
    L23:
        return;
    L8:
        zzpc r0 = (zzpc) this.zze.get(this.zzi);
        zzpc r1 = zzm(r8.zzc, r8.zzd);
        this.zzi = zzpc.zzd(r1);
        zzi(r8);
        zzvo r2 = r8.zzd;
        if (r2 != null) goto L11;
        return;
    L11:
        if (r2.zzb() == false) goto L25;
        if (r0 == null) goto L21;
        long r3 = r2.zzd;
        if (zzpc.zzb(r0) != r3) goto L21;
        if (zzpc.zzc(r0) == null) goto L21;
        if (zzpc.zzc(r0).zzb != r8.zzd.zzb) goto L21;
        if (zzpc.zzc(r0).zzc != r8.zzd.zzc) goto L21;
        return;
    L21:
        zzvo r4 = r8.zzd;
        zzvo r5 = new zzvo(r4.zza, r4.zzd);
        zzpc.zzd(zzm(r8.zzc, r5));
        zzpc.zzd(r1);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzph
    @Nullable
    public final synchronized String zze() {
        monitor-enter(this);
        String r0 = this.zzi;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzph
    public final synchronized String zzf(zzdc r3, zzvo r4) {
        monitor-enter(this);
        String r5 = zzpc.zzd(zzm(r3.zzn(r4.zza, this.zzd).zzd, r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzph
    public final synchronized void zzg(zzmy r5) {
        monitor-enter(this);
        String r0 = this.zzi;     // Catch: Throwable -> L19
        if (r0 == null) goto L8;
        zzpc r1 = (zzpc) this.zze.get(r0);     // Catch: Throwable -> L19
        r1.getClass();
        zzo(r1);     // Catch: Throwable -> L19
    L8:
        Iterator r2 = this.zze.values().iterator();     // Catch: Throwable -> L19
    L9:
        if (r2.hasNext() == false) goto L17;
        zzpc r3 = (zzpc) r2.next();     // Catch: Throwable -> L19
        r2.remove();     // Catch: Throwable -> L19
        if (zzpc.zzi(r3) == false) goto L9;
        zzpg r4 = this.zzg;     // Catch: Throwable -> L19
        if (r4 == null) goto L9;
        r4.zzd(r5, zzpc.zzd(r3), false);     // Catch: Throwable -> L19
        goto L9
    L17:
        monitor-exit(this);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzph
    public final void zzh(zzpg r1) {
        this.zzg = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzph
    public final synchronized void zzi(zzmy r10) {
        monitor-enter(this);
    L40:
        th = move-exception;
        throw th;
    L4:
        this.zzg.getClass();
        if (r10.zzb.zzo() == true) goto L38;
        zzvo r0 = r10.zzd;     // Catch: Throwable -> L40
        if (r0 == null) goto L18;
        long r1 = zzl();     // Catch: Throwable -> L40
        if (r0.zzd < r1) goto L38;
        zzpc r2 = (zzpc) this.zze.get(this.zzi);     // Catch: Throwable -> L40
        if (r2 == null) goto L18;
        if (zzpc.zzb(r2) != (-1)) goto L18;
        if (zzpc.zza(r2) != r10.zzc) goto L38;
    L18:
        zzpc r3 = zzm(r10.zzc, r10.zzd);     // Catch: Throwable -> L40
        if (this.zzi != null) goto L21;
        this.zzi = zzpc.zzd(r3);     // Catch: Throwable -> L40
    L21:
        zzvo r4 = r10.zzd;     // Catch: Throwable -> L40
        if (r4 == null) goto L29;
        if (r4.zzb() == false) goto L29;
        zzvo r6 = new zzvo(r4.zza, r4.zzd, r4.zzb);     // Catch: Throwable -> L40
        zzpc r5 = zzm(r10.zzc, r6);     // Catch: Throwable -> L40
        if (zzpc.zzi(r5) == true) goto L29;
        zzpc.zzf(r5, true);     // Catch: Throwable -> L40
        zzdc r7 = r10.zzb;     // Catch: Throwable -> L40
        zzvo r8 = r10.zzd;     // Catch: Throwable -> L40
        zzcz r9 = this.zzd;     // Catch: Throwable -> L40
        r7.zzn(r8.zza, r9);     // Catch: Throwable -> L40
        this.zzd.zzi(r10.zzd.zzb);     // Catch: Throwable -> L40
        Math.max(0, zzgd.zzu(0) + zzgd.zzu(0));     // Catch: Throwable -> L40
        zzpc.zzd(r5);     // Catch: Throwable -> L40
    L29:
        if (zzpc.zzi(r3) == true) goto L32;
        zzpc.zzf(r3, true);     // Catch: Throwable -> L40
        zzpc.zzd(r3);     // Catch: Throwable -> L40
    L32:
        if (zzpc.zzd(r3).equals(this.zzi) == false) goto L38;
        if (zzpc.zzh(r3) == true) goto L38;
        zzpc.zze(r3, true);     // Catch: Throwable -> L40
        this.zzg.zzc(r10, zzpc.zzd(r3));     // Catch: Throwable -> L40
        monitor-exit(this);
        return;
    L38:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzph
    public final synchronized void zzj(zzmy r6, int r7) {
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L4:
        this.zzg.getClass();
        Iterator r0 = this.zze.values().iterator();     // Catch: Throwable -> L24
    L7:
        if (r0.hasNext() == false) goto L21;
        zzpc r1 = (zzpc) r0.next();     // Catch: Throwable -> L24
        if (r1.zzk(r6) == false) goto L7;
        r0.remove();     // Catch: Throwable -> L24
        if (zzpc.zzi(r1) == false) goto L7;
        boolean r2 = zzpc.zzd(r1).equals(this.zzi);     // Catch: Throwable -> L24
        boolean r3 = false;
        if (r7 != 0) goto L18;
        if (r2 == false) goto L18;
        if (zzpc.zzh(r1) == false) goto L18;
        r3 = true;
    L18:
        if (r2 == false) goto L20;
        zzo(r1);     // Catch: Throwable -> L24
    L20:
        this.zzg.zzd(r6, zzpc.zzd(r1), r3);     // Catch: Throwable -> L24
        goto L7
    L21:
        zzp(r6);     // Catch: Throwable -> L24
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzph
    public final synchronized void zzk(zzmy r6) {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        this.zzg.getClass();
        zzdc r0 = this.zzh;     // Catch: Throwable -> L21
        this.zzh = r6.zzb;     // Catch: Throwable -> L21
        Iterator r1 = this.zze.values().iterator();     // Catch: Throwable -> L21
    L7:
        if (r1.hasNext() == false) goto L18;
        zzpc r2 = (zzpc) r1.next();     // Catch: Throwable -> L21
        if (r2.zzl(r0, this.zzh) == false) goto L12;
        if (r2.zzk(r6) == false) goto L7;
    L12:
        r1.remove();     // Catch: Throwable -> L21
        if (zzpc.zzi(r2) == false) goto L7;
        if (zzpc.zzd(r2).equals(this.zzi) == false) goto L17;
        zzo(r2);     // Catch: Throwable -> L21
    L17:
        this.zzg.zzd(r6, zzpc.zzd(r2), false);     // Catch: Throwable -> L21
        goto L7
    L18:
        zzp(r6);     // Catch: Throwable -> L21
        monitor-exit(this);
    }
}
