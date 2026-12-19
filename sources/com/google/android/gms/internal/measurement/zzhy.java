package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhy {
    public static final /* synthetic */ int zzc = 0;
    private static final Object zzd = null;

    @Nullable
    private static volatile zzhw zze;
    private static volatile boolean zzf;
    private static final AtomicReference zzg = null;
    private static final zzia zzh = null;
    private static final AtomicInteger zzi = null;
    final zzhv zza;
    final String zzb;
    private final Object zzj;
    private volatile int zzk;
    private volatile Object zzl;
    private final boolean zzm;

    static {
        zzd = new Object();
        zzg = new AtomicReference();
        zzh = new zzia(zzhp.zza, null);
        zzi = new AtomicInteger();
    }

    /* synthetic */ zzhy(zzhv r1, String r2, Object r3, boolean r4, zzhx r5) {
        this.zzk = -1;
        if (r1.zzb == null) goto L7;
        this.zza = r1;
        this.zzb = r2;
        this.zzj = r3;
        this.zzm = true;
        return;
    L7:
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context r3) {
        if (zze != null) goto L26;
        Object r0 = zzd;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L7:
        if (zze != null) goto L21;
        monitor-enter(r0);     // Catch: Throwable -> L23
        zzhw r1 = zze;     // Catch: Throwable -> L18
        Context r2 = r3.getApplicationContext();     // Catch: Throwable -> L18
        if (r2 == null) goto L12;
        r3 = r2;
    L12:
        if (r1 != null) goto L14;
    L15:
        zzhe.zze();     // Catch: Throwable -> L18
        zzhz.zzc();     // Catch: Throwable -> L18
        zzhm.zze();     // Catch: Throwable -> L18
        zze = new zzhb(r3, zzij.zza(new zzhq(r3)));     // Catch: Throwable -> L18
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
        if (this.zzk >= r0) goto L64;
        monitor-enter(this);
    L60:
        th = move-exception;
        throw th;
    L13:
        if (this.zzk >= r0) goto L58;
        zzhw r1 = zze;     // Catch: Throwable -> L60
        if (r1 == null) goto L57;
        zzhv r2 = this.zza;     // Catch: Throwable -> L60
        boolean r3 = r2.zzf;     // Catch: Throwable -> L60
        if (r2.zzg == true) goto L24;
        String r4 = zzhm.zza(r1.zza()).zzc("gms:phenotype:phenotype_flag:debug_bypass_phenotype");     // Catch: Throwable -> L60
        if (r4 == null) goto L24;
        if (zzgz.zzc.matcher(r4).matches() == false) goto L24;
        Log.isLoggable("PhenotypeFlag", 3);     // Catch: Throwable -> L60
    L34:
        Object r5 = null;
    L35:
        if (r5 == null) goto L38;
    L49:
        zzid r6 = (zzid) r1.zzb().zza();     // Catch: Throwable -> L60
        if (r6.zzb() == false) goto L55;
        zzhg r7 = (zzhg) r6.zza();     // Catch: Throwable -> L60
        zzhv r8 = this.zza;     // Catch: Throwable -> L60
        String r9 = r7.zza(r8.zzb, null, r8.zzd, this.zzb);     // Catch: Throwable -> L60
        if (r9 != null) goto L54;
        r5 = this.zzj;     // Catch: Throwable -> L60
        goto L55
    L54:
        r5 = zza(r9);     // Catch: Throwable -> L60
    L55:
        this.zzl = r5;     // Catch: Throwable -> L60
        this.zzk = r0;     // Catch: Throwable -> L60
        goto L58
    L38:
        if (this.zza.zze == true) goto L46;
        zzhm r10 = zzhm.zza(r1.zza());     // Catch: Throwable -> L60
        if (this.zza.zze == false) goto L42;
        String r11 = null;
    L43:
        String r12 = r10.zzc(r11);     // Catch: Throwable -> L60
        if (r12 == null) goto L46;
        r5 = zza(r12);     // Catch: Throwable -> L60
    L47:
        if (r5 != null) goto L49;
        r5 = this.zzj;     // Catch: Throwable -> L60
        goto L49
    L42:
        r11 = this.zzb;     // Catch: Throwable -> L60
    L46:
        r5 = null;
    L24:
        if (this.zza.zzb != null) goto L26;
        Context r13 = r1.zza();     // Catch: Throwable -> L60
        String r14 = this.zza.zza;     // Catch: Throwable -> L60
        zzhj r15 = zzhz.zza(r13, null);     // Catch: Throwable -> L60
    L30:
        if (r15 == null) goto L34;
        Object r16 = r15.zzb(zzc());     // Catch: Throwable -> L60
        if (r16 == null) goto L34;
        r5 = zza(r16);     // Catch: Throwable -> L60
        goto L35
    L26:
        if (zzhn.zza(r1.zza(), this.zza.zzb) == false) goto L28;
        boolean r17 = this.zza.zzh;     // Catch: Throwable -> L60
        r15 = zzhe.zza(r1.zza().getContentResolver(), this.zza.zzb);     // Catch: Throwable -> L60
        goto L30
    L28:
        r15 = null;
        goto L30
    L57:
        throw new IllegalStateException("Must call PhenotypeFlag.init() first");     // Catch: Throwable -> L60
    L58:
        monitor-exit(this);     // Catch: Throwable -> L60
    L64:
        return this.zzl;
    L5:
        if (this.zzb != null) goto L9;
        throw new NullPointerException("flagName must not be null");
    }

    public final String zzc() {
        String r0 = this.zza.zzd;
        return this.zzb;
    }
}
