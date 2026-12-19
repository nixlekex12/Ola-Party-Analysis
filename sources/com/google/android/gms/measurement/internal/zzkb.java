package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzkb extends zzf {
    private final zzka zza;
    private zzeo zzb;
    private volatile Boolean zzc;
    private final zzao zzd;
    private final zzks zze;
    private final List zzf;
    private final zzao zzg;

    protected zzkb(zzgi r3) {
        super(r3);
        this.zzf = new ArrayList();
        this.zze = new zzks(r3.zzaw());
        this.zza = new zzka(this);
        this.zzd = new zzjl(this, r3);
        this.zzg = new zzjn(this, r3);
    }

    @WorkerThread
    private final zzp zzO(boolean r4) {
        this.zzs.zzax();
        zzep r0 = this.zzs.zzh();
        String r1 = null;
        if (r4 == false) goto L14;
        zzey r5 = this.zzs.zzaz();
        if (r5.zzs.zzm().zzb == null) goto L14;
        Pair r6 = r5.zzs.zzm().zzb.zza();
        if (r6 == null) goto L14;
        if (r6 == zzfn.zza) goto L14;
        r1 = String.valueOf(r6.second) + ":" + ((String) r6.first);
    L14:
        return r0.zzj(r1);
    }

    @WorkerThread
    private final void zzP() {
        zzg();
        this.zzs.zzaz().zzj().zzb("Processing queued up service tasks", Integer.valueOf(this.zzf.size()));
        Iterator r0 = this.zzf.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        ((Runnable) r0.next()).run();     // Catch: RuntimeException -> L8
    L8:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Task exception while flushing queue", e);
        goto L4
    L10:
        this.zzf.clear();
        this.zzg.zzb();
    }

    @WorkerThread
    private final void zzQ() {
        zzg();
        this.zze.zzb();
        zzao r0 = this.zzd;
        this.zzs.zzf();
        r0.zzd(((Long) zzel.zzI.zza(null)).longValue());
    }

    @WorkerThread
    private final void zzR(Runnable r6) throws IllegalStateException {
        zzg();
        if (zzL() == false) goto L6;
        r6.run();
        return;
    L6:
        int r0 = this.zzf.size();
        this.zzs.zzf();
        if (r0 < 1000) goto L10;
        this.zzs.zzaz().zzd().zza("Discarding data. Max runnable queue size reached");
        return;
    L10:
        this.zzf.add(r6);
        this.zzg.zzd(60000);
        zzr();
    }

    private final boolean zzS() {
        this.zzs.zzax();
        return true;
    }

    static /* bridge */ /* synthetic */ zzeo zzh(zzkb r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzka zzi(zzkb r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ void zzl(zzkb r0, zzeo r1) {
        r0.zzb = null;
    }

    static /* bridge */ /* synthetic */ void zzm(zzkb r0) {
        r0.zzP();
    }

    static /* bridge */ /* synthetic */ void zzo(zzkb r2, ComponentName r3) {
        r2.zzg();
        if (r2.zzb == null) goto L6;
        r2.zzb = null;
        r2.zzs.zzaz().zzj().zzb("Disconnected from device MeasurementService", r3);
        r2.zzg();
        r2.zzr();
        return;
    }

    static /* bridge */ /* synthetic */ void zzp(zzkb r0) {
        r0.zzQ();
    }

    @WorkerThread
    protected final void zzA(zzav r9, String r10) {
        Preconditions.checkNotNull(r9);
        zzg();
        zza();
        zzS();
        boolean r5 = this.zzs.zzi().zzo(r9);
        zzR(new zzjq(this, true, zzO(true), r5, r9, r10));
    }

    @WorkerThread
    public final void zzB(com.google.android.gms.internal.measurement.zzcf r3, zzav r4, String r5) {
        zzg();
        zza();
        if (this.zzs.zzv().zzo(12451000) == 0) goto L6;
        this.zzs.zzaz().zzk().zza("Not bundling data. Service unavailable or out of date");
        this.zzs.zzv().zzS(r3, new byte[0]);
        return;
    L6:
        zzR(new zzjm(this, r4, r5, r3));
    }

    @WorkerThread
    protected final void zzC() {
        zzg();
        zza();
        zzp r0 = zzO(false);
        zzS();
        this.zzs.zzi().zzj();
        zzR(new zzjf(this, r0));
    }

    @VisibleForTesting
    @WorkerThread
    final void zzD(zzeo r11, AbstractSafeParcelable r12, zzp r13) {
        zzg();
        zza();
        zzS();
        this.zzs.zzf();
        int r2 = 0;
        int r3 = 100;
    L4:
        if (r2 >= 1001) goto L37;
        if (r3 != 100) goto L52;
        ArrayList r4 = new ArrayList();
        List r5 = this.zzs.zzi().zzi(100);
        if (r5 == null) goto L9;
        r4.addAll(r5);
        int r6 = r5.size();
    L10:
        if (r12 == null) goto L13;
        if (r6 >= 100) goto L13;
        r4.add(r12);
    L13:
        int r7 = r4.size();
        int r8 = 0;
    L14:
        if (r8 >= r7) goto L36;
        AbstractSafeParcelable r9 = (AbstractSafeParcelable) r4.get(r8);
        if ((r9 instanceof zzav) == false) goto L23;
        r11.zzk((zzav) r9, r13);     // Catch: RemoteException -> L19
    L35:
        r8 = r8 + 1;
    L19:
        e = e;
        zzew r10 = this.zzs.zzaz().zzd();
        String r14 = "Failed to send event to the service";
    L21:
        r10.zzb(r14, e);
        goto L35
    L23:
        if ((r9 instanceof zzll) == false) goto L29;
        r11.zzt((zzll) r9, r13);     // Catch: RemoteException -> L26
    L26:
        e = e;
        r10 = this.zzs.zzaz().zzd();
        r14 = "Failed to send user property to the service";
        goto L21
    L29:
        if ((r9 instanceof zzab) == true) goto L42;
        this.zzs.zzaz().zzd().zza("Discarding data. Unrecognized parcel type.");
        goto L35
    L42:
        r11.zzn((zzab) r9, r13);     // Catch: RemoteException -> L32
    L32:
        e = e;
        r10 = this.zzs.zzaz().zzd();
        r14 = "Failed to send conditional user property to the service";
        goto L21
    L36:
        r2 = r2 + 1;
        r3 = r6;
        goto L4
    L9:
        r6 = 0;
        goto L10
    L52:
        return;
    }

    @WorkerThread
    protected final void zzE(zzab r9) {
        Preconditions.checkNotNull(r9);
        zzg();
        zza();
        this.zzs.zzax();
        boolean r5 = this.zzs.zzi().zzn(r9);
        zzab r6 = new zzab(r9);
        zzR(new zzjr(this, true, zzO(true), r5, r6, r9));
    }

    @WorkerThread
    protected final void zzF(boolean r2) {
        zzg();
        zza();
        if (r2 == false) goto L6;
        zzS();
        this.zzs.zzi().zzj();
    L6:
        if (zzM() == false) goto L9;
        zzR(new zzjp(this, zzO(false)));
        return;
    }

    @WorkerThread
    protected final void zzG(zziu r2) {
        zzg();
        zza();
        zzR(new zzjj(this, r2));
    }

    @WorkerThread
    public final void zzH(Bundle r3) {
        zzg();
        zza();
        zzR(new zzjk(this, zzO(false), r3));
    }

    @WorkerThread
    protected final void zzI() {
        zzg();
        zza();
        zzR(new zzjo(this, zzO(true)));
    }

    @VisibleForTesting
    @WorkerThread
    protected final void zzJ(zzeo r1) {
        zzg();
        Preconditions.checkNotNull(r1);
        this.zzb = r1;
        zzQ();
        zzP();
    }

    @WorkerThread
    protected final void zzK(zzll r4) {
        zzg();
        zza();
        zzS();
        boolean r0 = this.zzs.zzi().zzp(r4);
        zzR(new zzjd(this, zzO(true), r0, r4));
    }

    @WorkerThread
    public final boolean zzL() {
        zzg();
        zza();
        if (this.zzb == null) goto L6;
        return true;
    L6:
        return false;
    }

    @WorkerThread
    final boolean zzM() {
        zzg();
        zza();
        if (zzN() == true) goto L5;
        return true;
    L5:
        if (this.zzs.zzv().zzm() < ((Integer) zzel.zzai.zza(null)).intValue()) goto L7;
        return true;
    L7:
        return false;
    }

    @WorkerThread
    final boolean zzN() {
        zzg();
        zza();
        if (this.zzc != null) goto L52;
        zzg();
        zza();
        zzfn r0 = this.zzs.zzm();
        r0.zzg();
        boolean r3 = false;
        if (r0.zza().contains("use_service") == true) goto L7;
        Boolean r1 = null;
    L8:
        boolean r2 = true;
        if (r1 != null) goto L11;
    L13:
        this.zzs.zzax();
        if (this.zzs.zzh().zzh() != 1) goto L16;
    L15:
        r3 = true;
    L43:
        if (r3 == false) goto L45;
    L47:
        if (r2 == false) goto L49;
        zzfn r4 = this.zzs.zzm();
        r4.zzg();
        SharedPreferences.Editor r5 = r4.zza().edit();
        r5.putBoolean("use_service", r3);
        r5.apply();
    L49:
        r2 = r3;
    L50:
        this.zzc = Boolean.valueOf(r2);
        goto L52
    L45:
        if (this.zzs.zzf().zzx() == false) goto L47;
        this.zzs.zzaz().zzd().zza("No way to upload. Consider using the full version of Analytics");
        goto L49
    L16:
        this.zzs.zzaz().zzj().zza("Checking service availability");
        int r6 = this.zzs.zzv().zzo(12451000);
        if (r6 == 0) goto L41;
        if (r6 != 1) goto L20;
        this.zzs.zzaz().zzj().zza("Service missing");
        goto L43
    L20:
        if (r6 != 2) goto L22;
        this.zzs.zzaz().zzc().zza("Service container out of date");
        if (this.zzs.zzv().zzm() < 17443) goto L43;
        if (r1 == null) goto L39;
        r2 = false;
    L39:
        r3 = r2;
    L32:
        r2 = false;
        goto L43
    L22:
        if (r6 != 3) goto L24;
        zzew r7 = this.zzs.zzaz().zzk();
        String r8 = "Service disabled";
    L31:
        r7.zza(r8);
        goto L32
    L24:
        if (r6 != 9) goto L26;
        r7 = this.zzs.zzaz().zzk();
        r8 = "Service invalid";
        goto L31
    L26:
        if (r6 == 18) goto L28;
        this.zzs.zzaz().zzk().zzb("Unexpected service status", Integer.valueOf(r6));
        goto L32
    L28:
        zzew r9 = this.zzs.zzaz().zzk();
        String r10 = "Service updating";
    L42:
        r9.zza(r10);
        goto L15
    L41:
        r9 = this.zzs.zzaz().zzj();
        r10 = "Service available";
        goto L42
    L11:
        if (r1.booleanValue() == false) goto L13;
    L7:
        r1 = Boolean.valueOf(r0.zza().getBoolean("use_service", false));
    L52:
        return this.zzc.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return false;
    }

    final Boolean zzj() {
        return this.zzc;
    }

    @WorkerThread
    protected final void zzq() {
        zzg();
        zza();
        zzp r0 = zzO(true);
        this.zzs.zzi().zzk();
        zzR(new zzji(this, r0));
    }

    @WorkerThread
    final void zzr() {
        zzg();
        zza();
        if (zzL() == false) goto L6;
        return;
    L6:
        if (zzN() == false) goto L8;
        this.zza.zzc();
        return;
    L8:
        if (this.zzs.zzf().zzx() == true) goto L19;
        this.zzs.zzax();
        List<ResolveInfo> r0 = this.zzs.zzav().getPackageManager().queryIntentServices(new Intent().setClassName(this.zzs.zzav(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (r0 != null) goto L12;
    L15:
        this.zzs.zzaz().zzd().zza("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
        return;
    L12:
        if (r0.isEmpty() == true) goto L15;
        Intent r1 = new Intent("com.google.android.gms.measurement.START");
        Context r2 = this.zzs.zzav();
        this.zzs.zzax();
        r1.setComponent(new ComponentName(r2, "com.google.android.gms.measurement.AppMeasurementService"));
        this.zza.zzb(r1);
        return;
    }

    @WorkerThread
    public final void zzs() {
        zzg();
        zza();
        this.zza.zzd();
        ConnectionTracker.getInstance().unbindService(this.zzs.zzav(), this.zza);     // Catch: Throwable -> L6
    L4:
        this.zzb = null;
    }

    @WorkerThread
    public final void zzt(com.google.android.gms.internal.measurement.zzcf r3) {
        zzg();
        zza();
        zzR(new zzjh(this, zzO(false), r3));
    }

    @WorkerThread
    public final void zzu(AtomicReference r3) {
        zzg();
        zza();
        zzR(new zzjg(this, r3, zzO(false)));
    }

    @WorkerThread
    protected final void zzv(com.google.android.gms.internal.measurement.zzcf r8, String r9, String r10) {
        zzg();
        zza();
        zzR(new zzjt(this, r9, r10, zzO(false), r8));
    }

    @WorkerThread
    protected final void zzw(AtomicReference r8, String r9, String r10, String r11) {
        zzg();
        zza();
        zzR(new zzjs(this, r8, null, r10, r11, zzO(false)));
    }

    @WorkerThread
    protected final void zzx(AtomicReference r3, boolean r4) {
        zzg();
        zza();
        zzR(new zzje(this, r3, zzO(false), r4));
    }

    @WorkerThread
    protected final void zzy(com.google.android.gms.internal.measurement.zzcf r9, String r10, String r11, boolean r12) {
        zzg();
        zza();
        zzR(new zzjc(this, r10, r11, zzO(false), r12, r9));
    }

    @WorkerThread
    protected final void zzz(AtomicReference r9, String r10, String r11, String r12, boolean r13) {
        zzg();
        zza();
        zzR(new zzju(this, r9, null, r11, r12, zzO(false), r13));
    }
}
