package com.google.android.gms.internal.auth;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzdc {
    private static final Object zza = null;
    public static final /* synthetic */ int zzd = 0;

    @Nullable
    private static volatile zzda zze;
    private static volatile boolean zzf;
    private static final AtomicReference zzg = null;
    private static final zzde zzh = null;
    private static final AtomicInteger zzi = null;
    final zzcz zzb;
    final String zzc;
    private final Object zzj;
    private volatile int zzk;
    private volatile Object zzl;
    private final boolean zzm;

    static {
        zza = new Object();
        zzg = new AtomicReference();
        zzh = new zzde(zzcu.zza, null);
        zzi = new AtomicInteger();
    }

    /* synthetic */ zzdc(zzcz r1, String r2, Object r3, boolean r4, zzdb r5) {
        this.zzk = -1;
        if (r1.zzb == null) goto L7;
        this.zzb = r1;
        this.zzc = r2;
        this.zzj = r3;
        this.zzm = true;
        return;
    L7:
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context r3) {
        if (zze != null) goto L26;
        Object r0 = zza;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L7:
        if (zze != null) goto L21;
        monitor-enter(r0);     // Catch: Throwable -> L23
        zzda r1 = zze;     // Catch: Throwable -> L18
        Context r2 = r3.getApplicationContext();     // Catch: Throwable -> L18
        if (r2 == null) goto L12;
        r3 = r2;
    L12:
        if (r1 != null) goto L14;
    L15:
        zzcg.zzd();     // Catch: Throwable -> L18
        zzdd.zzc();     // Catch: Throwable -> L18
        zzco.zze();     // Catch: Throwable -> L18
        zze = new zzcd(r3, zzdn.zza(new zzct(r3)));     // Catch: Throwable -> L18
        zzi.incrementAndGet();     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
    L14:
        if (r1.zza() == r3) goto L16;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    }

    abstract Object zza(Object r1);

    public final Object zzb() {
        if (this.zzm == false) goto L5;
    L9:
        int r0 = zzi.get();
        if (this.zzk >= r0) goto L57;
        monitor-enter(this);
    L53:
        th = move-exception;
        throw th;
    L13:
        if (this.zzk >= r0) goto L51;
        zzda r1 = zze;     // Catch: Throwable -> L53
        if (r1 == null) goto L50;
        zzcz r2 = this.zzb;     // Catch: Throwable -> L53
        boolean r3 = r2.zzf;     // Catch: Throwable -> L53
        if (r2.zzb != null) goto L19;
        Context r4 = r1.zza();     // Catch: Throwable -> L53
        String r5 = this.zzb.zza;     // Catch: Throwable -> L53
        zzcl r6 = zzdd.zza(r4, null, zzcs.zza);     // Catch: Throwable -> L53
    L23:
        if (r6 == null) goto L27;
        Object r7 = r6.zzb(zzc());     // Catch: Throwable -> L53
        if (r7 == null) goto L27;
        Object r8 = zza(r7);     // Catch: Throwable -> L53
    L28:
        if (r8 == null) goto L31;
    L42:
        zzdh r9 = (zzdh) r1.zzb().zza();     // Catch: Throwable -> L53
        if (r9.zzb() == false) goto L48;
        zzci r10 = (zzci) r9.zza();     // Catch: Throwable -> L53
        zzcz r11 = this.zzb;     // Catch: Throwable -> L53
        String r12 = r10.zza(r11.zzb, null, r11.zzd, this.zzc);     // Catch: Throwable -> L53
        if (r12 != null) goto L47;
        r8 = this.zzj;     // Catch: Throwable -> L53
        goto L48
    L47:
        r8 = zza(r12);     // Catch: Throwable -> L53
    L48:
        this.zzl = r8;     // Catch: Throwable -> L53
        this.zzk = r0;     // Catch: Throwable -> L53
        goto L51
    L31:
        if (this.zzb.zze == true) goto L39;
        zzco r13 = zzco.zza(r1.zza());     // Catch: Throwable -> L53
        if (this.zzb.zze == false) goto L35;
        String r14 = null;
    L36:
        String r15 = r13.zzc(r14);     // Catch: Throwable -> L53
        if (r15 == null) goto L39;
        r8 = zza(r15);     // Catch: Throwable -> L53
    L40:
        if (r8 != null) goto L42;
        r8 = this.zzj;     // Catch: Throwable -> L53
        goto L42
    L35:
        r14 = this.zzc;     // Catch: Throwable -> L53
    L39:
        r8 = null;
    L27:
        r8 = null;
        goto L28
    L19:
        if (zzcq.zza(r1.zza(), this.zzb.zzb) == false) goto L21;
        boolean r16 = this.zzb.zzh;     // Catch: Throwable -> L53
        r6 = zzcg.zza(r1.zza().getContentResolver(), this.zzb.zzb, zzcs.zza);     // Catch: Throwable -> L53
        goto L23
    L21:
        r6 = null;
        goto L23
    L50:
        throw new IllegalStateException("Must call PhenotypeFlag.init() first");     // Catch: Throwable -> L53
    L51:
        monitor-exit(this);     // Catch: Throwable -> L53
    L57:
        return this.zzl;
    L5:
        if (this.zzc != null) goto L9;
        throw new NullPointerException("flagName must not be null");
    }

    public final String zzc() {
        String r0 = this.zzb.zzd;
        return this.zzc;
    }
}
