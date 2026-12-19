package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzaww;
import com.google.android.gms.internal.ads.zzawz;
import com.google.android.gms.internal.ads.zzaxc;
import com.google.android.gms.internal.ads.zzazw;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzfre;
import com.google.android.gms.internal.ads.zzfsk;
import com.google.android.gms.internal.ads.zzfte;
import com.yy.base.taskexecutor.hook.a;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj implements Runnable, zzawz {

    @VisibleForTesting
    protected boolean zza;
    final CountDownLatch zzb;
    private final List zzc;
    private final AtomicReference zzd;
    private final AtomicReference zze;
    private final boolean zzf;
    private final boolean zzg;
    private final Executor zzh;
    private final zzfre zzi;
    private Context zzj;
    private final Context zzk;
    private VersionInfoParcel zzl;
    private final VersionInfoParcel zzm;
    private final boolean zzn;
    private int zzo;

    public zzj(Context r4, VersionInfoParcel r5) {
        this.zzc = new Vector();
        this.zzd = new AtomicReference();
        this.zze = new AtomicReference();
        this.zzb = new CountDownLatch(1);
        this.zzj = r4;
        this.zzk = r4;
        this.zzl = r5;
        this.zzm = r5;
        ExecutorService r6 = a.b("\u200bcom.google.android.gms.ads.internal.zzj", "com.google.android.gms.ads.internal.zzj#<init>");
        this.zzh = r6;
        zzbeg r0 = zzbep.zzcr;
        boolean r1 = ((Boolean) zzba.zzc().zza(r0)).booleanValue();
        this.zzn = r1;
        this.zzi = zzfre.zza(r4, r6, r1);
        zzbeg r7 = zzbep.zzcn;
        this.zzf = ((Boolean) zzba.zzc().zza(r7)).booleanValue();
        zzbeg r8 = zzbep.zzcs;
        this.zzg = ((Boolean) zzba.zzc().zza(r8)).booleanValue();
        zzbeg r9 = zzbep.zzcq;
        if (((Boolean) zzba.zzc().zza(r9)).booleanValue() == false) goto L5;
        this.zzo = 2;
    L6:
        zzbeg r10 = zzbep.zzdu;
        if (((Boolean) zzba.zzc().zza(r10)).booleanValue() == true) goto L9;
        this.zza = zzc();
    L9:
        zzbeg r11 = zzbep.zzdn;
        if (((Boolean) zzba.zzc().zza(r11)).booleanValue() == false) goto L13;
    L11:
        zzcci.zza.execute(this);
        return;
    L13:
        zzay.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzv() == true) goto L11;
        run();
        return;
    L5:
        this.zzo = 1;
        goto L6
    }

    static /* bridge */ /* synthetic */ zzfre zza(zzj r0) {
        return r0.zzi;
    }

    @Nullable
    private final zzawz zzm() {
        if (zzi() != 2) goto L7;
        AtomicReference r0 = this.zze;
    L6:
        return (zzawz) r0.get();
    L7:
        r0 = this.zzd;
        goto L6
    }

    private final void zzp() {
        List r0 = this.zzc;
        zzawz r1 = zzm();
        if (r0.isEmpty() == true) goto L25;
        if (r1 == null) goto L26;
        Iterator r2 = this.zzc.iterator();
    L8:
        if (r2.hasNext() == false) goto L15;
        Object[] r3 = (Object[]) r2.next();
        int r4 = r3.length;
        if (r4 == 1) goto L11;
        if (r4 != 3) goto L8;
        r1.zzl(((Integer) r3[0]).intValue(), ((Integer) r3[1]).intValue(), ((Integer) r3[2]).intValue());
        goto L8
    L11:
        r1.zzk((MotionEvent) r3[0]);
        goto L8
    L15:
        this.zzc.clear();
        return;
    L26:
        return;
    }

    private final void zzq(boolean r4) {
        zzaxc r5 = zzaxc.zzu(this.zzl.afmaVersion, zzr(this.zzj), r4, this.zzo);
        this.zzd.set(r5);
    }

    private static final Context zzr(Context r1) {
        Context r0 = r1.getApplicationContext();
        if (r0 != null) goto L5;
        return r1;
    L5:
        return r0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbeg r1 = zzbep.zzdu;     // Catch: Throwable -> L26
        if (((Boolean) zzba.zzc().zza(r1)).booleanValue() == false) goto L6;
        this.zza = zzc();     // Catch: Throwable -> L26
    L6:
        boolean r2 = this.zzl.isClientJar;     // Catch: Throwable -> L26
        zzbeg r3 = zzbep.zzaX;     // Catch: Throwable -> L26
        final boolean r4 = false;
        if (((Boolean) zzba.zzc().zza(r3)).booleanValue() == true) goto L11;
        if (r2 == false) goto L11;
        r4 = true;
    L11:
        if (zzi() != 1) goto L15;
        zzq(r4);     // Catch: Throwable -> L26
        if (this.zzo != 2) goto L24;
        this.zzh.execute(new zzh(this, r4));     // Catch: Throwable -> L26
    L24:
        this.zzb.countDown();
        this.zzj = null;
        this.zzl = null;
        return;
    L15:
        long r5 = System.currentTimeMillis();     // Catch: Throwable -> L26
        zzaww r6 = zzaww.zza(this.zzl.afmaVersion, zzr(this.zzj), r4, this.zzn);     // Catch: NullPointerException -> L22 Throwable -> L26
        this.zze.set(r6);     // Catch: NullPointerException -> L22 Throwable -> L26
        if (this.zzg == false) goto L24;
        if (r6.zzr() == true) goto L24;
        this.zzo = 1;     // Catch: NullPointerException -> L22 Throwable -> L26
        zzq(r4);     // Catch: NullPointerException -> L22 Throwable -> L26
    L22:
        e = move-exception;
        this.zzo = 1;     // Catch: Throwable -> L26
        zzq(r4);     // Catch: Throwable -> L26
        this.zzi.zzc(2031, System.currentTimeMillis() - r5, e);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        this.zzb.countDown();
        this.zzj = null;
        this.zzl = null;
        throw th;
    }

    final /* synthetic */ void zzb(boolean r7) {
        long r0 = System.currentTimeMillis();
        zzaww.zza(this.zzm.afmaVersion, zzr(this.zzk), r7, this.zzn).zzp();     // Catch: NullPointerException -> L5
        return;
    L5:
        e = move-exception;
        this.zzi.zzc(2027, System.currentTimeMillis() - r0, e);
    }

    protected final boolean zzc() {
        Context r0 = this.zzj;
        zzi r1 = new zzi(this);
        zzfre r2 = this.zzi;
        Context r4 = this.zzj;
        zzazw r3 = zzfsk.zzb(r0, r2);
        zzbeg r5 = zzbep.zzco;
        return new zzfte(r4, r3, r1, ((Boolean) zzba.zzc().zza(r5)).booleanValue()).zzd(1);
    }

    public final boolean zzd() {
        this.zzb.await();     // Catch: InterruptedException -> L5
        return true;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Interrupted during GADSignals creation.", e);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zze(Context r2, String r3, View r4) {
        return zzf(r2, r3, r4, null);
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzf(Context r4, String r5, View r6, Activity r7) {
        if (zzd() == false) goto L10;
        zzawz r0 = zzm();
        zzbeg r1 = zzbep.zzkH;
        if (((Boolean) zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
        zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzJ(r6, 4, null);
    L7:
        if (r0 == null) goto L12;
        zzp();
        return r0.zzf(zzr(r4), r5, r6, r7);
    L12:
        return "";
    L10:
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzg(Context r2) {
        if (zzd() == false) goto L7;
        zzawz r0 = zzm();
        if (r0 == null) goto L7;
        zzp();
        return r0.zzg(zzr(r2));
    L7:
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzh(Context r6, View r7, Activity r8) {
        zzbeg r0 = zzbep.zzkG;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        zzawz r1 = zzm();
        zzbeg r3 = zzbep.zzkH;
        if (((Boolean) zzba.zzc().zza(r3)).booleanValue() == false) goto L15;
        zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzJ(r7, 2, null);
    L15:
        if (r1 != null) goto L17;
        return "";
    L17:
        return r1.zzh(r6, r7, r8);
    L5:
        if (zzd() == false) goto L18;
        zzawz r2 = zzm();
        zzbeg r4 = zzbep.zzkH;
        if (((Boolean) zzba.zzc().zza(r4)).booleanValue() == false) goto L9;
        zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzJ(r7, 2, null);
    L9:
        if (r2 != null) goto L11;
        return "";
    L11:
        return r2.zzh(r6, r7, r8);
    L18:
        return "";
    }

    protected final int zzi() {
        if (this.zzf == false) goto L9;
        if (this.zza == true) goto L9;
        return 1;
    L9:
        return this.zzo;
    }

    public final int zzj() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzk(MotionEvent r4) {
        zzawz r0 = zzm();
        if (r0 == null) goto L6;
        zzp();
        r0.zzk(r4);
        return;
    L6:
        this.zzc.add(new Object[]{r4});
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzl(int r4, int r5, int r6) {
        zzawz r0 = zzm();
        if (r0 == null) goto L6;
        zzp();
        r0.zzl(r4, r5, r6);
        return;
    L6:
        this.zzc.add(new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzn(StackTraceElement[] r2) {
        if (zzd() == false) goto L8;
        zzawz r0 = zzm();
        if (r0 == null) goto L9;
        r0.zzn(r2);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzo(View r2) {
        zzawz r0 = zzm();
        if (r0 == null) goto L6;
        r0.zzo(r2);
        return;
    }
}
