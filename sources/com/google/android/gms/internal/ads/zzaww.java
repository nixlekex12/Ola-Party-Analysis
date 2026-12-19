package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaww implements zzawz {

    @Nullable
    private static zzaww zzb;

    @VisibleForTesting
    volatile long zza;
    private final Context zzc;
    private final zzfsx zzd;
    private final zzfte zze;
    private final zzftg zzf;
    private final zzaxy zzg;
    private final zzfre zzh;
    private final Executor zzi;
    private final zzazw zzj;
    private final zzftd zzk;
    private final CountDownLatch zzl;
    private final zzayn zzm;

    @Nullable
    private final zzayf zzn;

    @Nullable
    private final zzaxw zzo;
    private final Object zzp;
    private volatile boolean zzq;
    private volatile boolean zzr;

    @VisibleForTesting
    zzaww(@NonNull Context r2, @NonNull zzfre r3, @NonNull zzfsx r4, @NonNull zzfte r5, @NonNull zzftg r6, @NonNull zzaxy r7, @NonNull Executor r8, @NonNull zzfqx r9, zzazw r10, @Nullable zzayn r11, @Nullable zzayf r12, @Nullable zzaxw r13) {
        this.zzp = new Object();
        this.zzr = false;
        this.zzc = r2;
        this.zzh = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzi = r8;
        this.zzj = r10;
        this.zzm = r11;
        this.zzn = r12;
        this.zzo = r13;
        this.zzr = false;
        this.zzl = new CountDownLatch(1);
        this.zzk = new zzawu(this, r9);
    }

    public static synchronized zzaww zza(@NonNull String r3, @NonNull Context r4, boolean r5, boolean r6) {
        monitor-enter(zzaww.class);
        zzaww r7 = zzb(r3, r4, com.yy.base.taskexecutor.hook.a.b("\u200bcom.google.android.gms.internal.ads.zzaww", "com.google.android.gms.internal.ads.zzaww#zza"), r5, r6);     // Catch: Throwable -> L7
        monitor-exit(zzaww.class);
        return r7;
    L7:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public static synchronized zzaww zzb(@NonNull String r24, @NonNull Context r25, @NonNull Executor r26, boolean r27, boolean r28) {
        monitor-enter(zzaww.class);
    L26:
        th = move-exception;
        throw th;
    L5:
        if (zzb != null) goto L23;
        zzfrf r1 = zzfrg.zza();     // Catch: Throwable -> L26
        r1.zza(r24);     // Catch: Throwable -> L26
        r1.zzc(r27);     // Catch: Throwable -> L26
        zzfrg r2 = r1.zzd();     // Catch: Throwable -> L26
        zzfre r3 = zzfre.zza(r25, r26, r28);     // Catch: Throwable -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdq)).booleanValue() == false) goto L9;
        zzaxh r20 = zzaxh.zzc(r25);     // Catch: Throwable -> L26
    L11:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdr)).booleanValue() == false) goto L13;
        zzayn r11 = zzayn.zzd(r25, r26);     // Catch: Throwable -> L26
    L15:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcF)).booleanValue() == false) goto L17;
        zzayf r12 = new zzayf();     // Catch: Throwable -> L26
    L19:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcH)).booleanValue() == false) goto L21;
        zzaxw r13 = new zzaxw();     // Catch: Throwable -> L26
    L22:
        zzfrx r17 = zzfrx.zze(r25, r26, r3, r2);     // Catch: Throwable -> L26
        zzaxx r4 = new zzaxx(r25);     // Catch: Throwable -> L26
        zzaxy r7 = new zzaxy(r2, r17, new zzayl(r25, r4), r4, r20, r11, r12, r13);     // Catch: Throwable -> L26
        zzazw r10 = zzfsk.zzb(r25, r3);     // Catch: Throwable -> L26
        zzfqx r9 = new zzfqx();     // Catch: Throwable -> L26
        zzaww r15 = new zzaww(r25, r3, new zzfsx(r25, r10), new zzfte(r25, r10, new zzawt(r3), ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzco)).booleanValue()), new zzftg(r25, r7, r3, r9), r7, r26, r9, r10, r11, r12, r13);     // Catch: Throwable -> L26
        zzb = r15;     // Catch: Throwable -> L26
        r15.zzm();     // Catch: Throwable -> L26
        zzb.zzp();     // Catch: Throwable -> L26
        goto L23
    L21:
        r13 = null;
        goto L22
    L17:
        r12 = null;
        goto L19
    L13:
        r11 = null;
        goto L15
    L9:
        r20 = null;
    L23:
        zzaww r0 = zzb;     // Catch: Throwable -> L26
        monitor-exit(zzaww.class);
        return r0;
    }

    static /* bridge */ /* synthetic */ zzfre zzc(zzaww r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ Object zzd(zzaww r0) {
        return r0.zzp;
    }

    static /* bridge */ /* synthetic */ void zzi(zzaww r0, boolean r1) {
        r0.zzq = r1;
    }

    static /* bridge */ /* synthetic */ void zzj(zzaww r12) {
        long r0 = System.currentTimeMillis();
        zzfsw r3 = r12.zzt(1);
        if (r3 == null) goto L5;
        String r4 = r3.zza().zzk();
        String r9 = r3.zza().zzj();
        String r8 = r4;
    L59:
        zzftb r5 = zzfro.zza(r12.zzc, 1, r12.zzj, r8, r9, "1", r12.zzh);     // Catch: Throwable -> L49 zzhcd -> L51
        byte[] r6 = r5.zzb;     // Catch: Throwable -> L49 zzhcd -> L51
        if (r6 == null) goto L47;
        int r7 = r6.length;     // Catch: Throwable -> L49 zzhcd -> L51
        if (r7 == 0) goto L47;
        zzazz r10 = zzazz.zzc(zzhac.zzv(r6, 0, r7), zzhay.zza());     // Catch: NullPointerException -> L46 Throwable -> L49 zzhcd -> L51
        if (r10.zzd().zzk().isEmpty() == false) goto L16;
    L45:
        zzfre r2 = r12.zzh;     // Catch: Throwable -> L49 zzhcd -> L51
        int r11 = 5010;
        long r13 = System.currentTimeMillis();     // Catch: Throwable -> L49 zzhcd -> L51
    L38:
        r2.zzd(r11, r13 - r0);     // Catch: Throwable -> L49 zzhcd -> L51
    L53:
        r12.zzl.countDown();
        return;
    L16:
        if (r10.zzd().zzj().isEmpty() == true) goto L45;
        if (r10.zze().zzB().length == 0) goto L45;
        zzfsw r14 = r12.zzt(1);     // Catch: Throwable -> L49 zzhcd -> L51
        if (r14 == null) goto L27;
        zzbac r15 = r14.zza();     // Catch: Throwable -> L49 zzhcd -> L51
        if (r10.zzd().zzk().equals(r15.zzk()) == false) goto L27;
        if (r10.zzd().zzj().equals(r15.zzj()) == true) goto L45;
    L27:
        zzftd r16 = r12.zzk;     // Catch: Throwable -> L49 zzhcd -> L51
        int r17 = r5.zzc;     // Catch: Throwable -> L49 zzhcd -> L51
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcm)).booleanValue() == true) goto L30;
        boolean r18 = r12.zzd.zza(r10, r16);     // Catch: Throwable -> L49 zzhcd -> L51
    L36:
        if (r18 == true) goto L39;
    L37:
        r2 = r12.zzh;     // Catch: Throwable -> L49 zzhcd -> L51
        r11 = 4009;
        r13 = System.currentTimeMillis();     // Catch: Throwable -> L49 zzhcd -> L51
        goto L38
    L39:
        zzfsw r19 = r12.zzt(1);     // Catch: Throwable -> L49 zzhcd -> L51
        if (r19 == null) goto L53;
        if (r12.zzf.zzc(r19) == false) goto L44;
        r12.zzr = true;     // Catch: Throwable -> L49 zzhcd -> L51
    L44:
        r12.zza = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L49 zzhcd -> L51
        goto L53
    L30:
        if (r17 != 3) goto L33;
        r18 = r12.zze.zza(r10);     // Catch: Throwable -> L49 zzhcd -> L51
        goto L36
    L33:
        if (r17 != 4) goto L37;
        r18 = r12.zze.zzb(r10, r16);     // Catch: Throwable -> L49 zzhcd -> L51
    L46:
        r2 = r12.zzh;     // Catch: Throwable -> L49 zzhcd -> L51
        r11 = 2030;
        r13 = System.currentTimeMillis();     // Catch: Throwable -> L49 zzhcd -> L51
    L47:
        r2 = r12.zzh;     // Catch: Throwable -> L49 zzhcd -> L51
        r11 = 5009;
        r13 = System.currentTimeMillis();     // Catch: Throwable -> L49 zzhcd -> L51
    L49:
        th = move-exception;
        r12.zzl.countDown();
        throw th;
    L51:
        e = move-exception;
        r12.zzh.zzc(4002, System.currentTimeMillis() - r0, e);     // Catch: Throwable -> L49
        goto L53
    L5:
        r8 = null;
        r9 = null;
        goto L59
    }

    static /* bridge */ /* synthetic */ boolean zzq(zzaww r0) {
        return r0.zzq;
    }

    private final void zzs() {
        zzayn r0 = this.zzm;
        if (r0 == null) goto L6;
        r0.zzh();
        return;
    }

    private final zzfsw zzt(int r2) {
        if (zzfsk.zza(this.zzj) == true) goto L6;
        return null;
    L6:
        zzbeg r3 = zzbep.zzcm;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L11;
        return this.zze.zzc(1);
    L11:
        return this.zzd.zzc(1);
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zze(Context r2, @Nullable String r3, @Nullable View r4) {
        return zzf(r2, r3, r4, null);
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzf(Context r17, String r18, @Nullable View r19, @Nullable Activity r20) {
        zzs();
        zzbeg r1 = zzbep.zzcF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L5;
        this.zzn.zzi();
    L5:
        zzp();
        zzfrh r2 = this.zzf.zza();
        if (r2 == null) goto L9;
        long r8 = System.currentTimeMillis();
        String r3 = r2.zza(r17, null, r18, r19, r20);
        this.zzh.zzf(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, System.currentTimeMillis() - r8, r3, null);
        return r3;
    L9:
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzg(Context r11) {
        zzs();
        zzbeg r0 = zzbep.zzcF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        this.zzn.zzj();
    L5:
        zzp();
        zzfrh r1 = this.zzf.zza();
        if (r1 == null) goto L9;
        long r2 = System.currentTimeMillis();
        String r12 = r1.zzc(r11, null);
        this.zzh.zzf(5001, System.currentTimeMillis() - r2, r12, null);
        return r12;
    L9:
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzh(Context r11, @Nullable View r12, @Nullable Activity r13) {
        zzs();
        zzbeg r0 = zzbep.zzcF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        this.zzn.zzk(r11, r12);
    L5:
        zzp();
        zzfrh r1 = this.zzf.zza();
        if (r1 == null) goto L9;
        long r2 = System.currentTimeMillis();
        String r14 = r1.zzb(r11, null, r12, r13);
        this.zzh.zzf(5002, System.currentTimeMillis() - r2, r14, null);
        return r14;
    L9:
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzk(@Nullable MotionEvent r5) {
        zzfrh r0 = this.zzf.zza();
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zzd(null, r5);     // Catch: zzftf -> L7
        return;
    L7:
        e = move-exception;
        this.zzh.zzc(e.zza(), -1, e);
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzl(int r21, int r22, int r23) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlU)).booleanValue() == false) goto L9;
        DisplayMetrics r1 = this.zzc.getResources().getDisplayMetrics();
        if (r1 == null) goto L10;
        float r2 = r21;
        float r8 = r1.density;
        float r15 = r22;
        MotionEvent r3 = MotionEvent.obtain(0, 0, 0, r2 * r8, r15 * r8, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(r3);
        r3.recycle();
        float r4 = r1.density;
        MotionEvent r5 = MotionEvent.obtain(0, 0, 2, r2 * r4, r15 * r4, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(r5);
        r5.recycle();
        float r6 = r1.density;
        MotionEvent r7 = MotionEvent.obtain(0, r23, 1, r2 * r6, r15 * r6, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(r7);
        r7.recycle();
        return;
    L10:
        return;
    }

    final synchronized void zzm() {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L15
        zzfsw r3 = zzt(1);     // Catch: Throwable -> L15
        if (r3 != null) goto L6;
        this.zzh.zzd(4013, System.currentTimeMillis() - r0);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L6:
        if (this.zzf.zzc(r3) == false) goto L10;
        this.zzr = true;     // Catch: Throwable -> L15
        this.zzl.countDown();     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L10:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzn(StackTraceElement[] r2) {
        zzaxw r0 = this.zzo;
        if (r0 == null) goto L6;
        r0.zzb(Arrays.asList(r2));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzo(@Nullable View r2) {
        this.zzg.zzd(r2);
    }

    public final void zzp() {
        if (this.zzq == true) goto L24;
        Object r0 = this.zzp;
        monitor-enter(r0);
    L21:
        th = move-exception;
        throw th;
    L7:
        if (this.zzq == false) goto L9;
    L19:
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L9:
        if (((System.currentTimeMillis() / 1000) - this.zza) >= 3600) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L12:
        zzfsw r1 = this.zzf.zzb();     // Catch: Throwable -> L21
        if (r1 == null) goto L17;
        if (r1.zzd(3600) == false) goto L19;
    L17:
        if (zzfsk.zza(this.zzj) == false) goto L19;
        this.zzi.execute(new zzawv(this));     // Catch: Throwable -> L21
        goto L19
    }

    public final synchronized boolean zzr() {
        monitor-enter(this);
        boolean r0 = this.zzr;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
