package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjb extends zzf {

    @VisibleForTesting
    protected zziu zza;
    private volatile zziu zzb;
    private volatile zziu zzc;
    private final Map zzd;

    @GuardedBy
    private Activity zze;

    @GuardedBy
    private volatile boolean zzf;
    private volatile zziu zzg;
    private zziu zzh;

    @GuardedBy
    private boolean zzi;
    private final Object zzj;

    @GuardedBy
    private zziu zzk;

    @GuardedBy
    private String zzl;

    public zzjb(zzgi r1) {
        super(r1);
        this.zzj = new Object();
        this.zzd = new ConcurrentHashMap();
    }

    @MainThread
    private final void zzA(Activity r17, zziu r18, boolean r19) {
        if (this.zzb != null) goto L5;
        zziu r1 = this.zzc;
    L6:
        zziu r3 = r1;
        if (r18.zzb != null) goto L12;
        if (r17 == null) goto L10;
        String r2 = zzl(r17.getClass(), "Activity");
    L11:
        String r9 = r18.zza;
        zziu r4 = new zziu(r9, r2, r18.zzc, r18.zze, r18.zzf);
    L13:
        this.zzc = this.zzb;
        this.zzb = r4;
        long r5 = this.zzs.zzaw().elapsedRealtime();
        this.zzs.zzaA().zzp(new zziw(this, r4, r3, r5, r19));
        return;
    L10:
        r2 = null;
        goto L11
    L12:
        r4 = r18;
        goto L13
    L5:
        r1 = this.zzb;
        goto L6
    }

    @WorkerThread
    private final void zzB(zziu r16, zziu r17, long r18, boolean r20, Bundle r21) {
        zzg();
        boolean r6 = false;
        if (r17 != null) goto L5;
    L12:
        boolean r8 = true;
    L13:
        if (r20 == true) goto L15;
    L17:
        if (r8 == true) goto L19;
    L51:
        if (r6 == false) goto L53;
        zzC(this.zza, true, r18);
    L53:
        this.zza = r16;
        if (r16.zze == false) goto L56;
        this.zzh = r16;
    L56:
        this.zzs.zzt().zzG(r16);
        return;
    L19:
        if (r21 == null) goto L21;
        Bundle r9 = new Bundle(r21);
    L22:
        zzlp.zzK(r16, r9, true);
        if (r17 == null) goto L32;
        String r5 = r17.zza;
        if (r5 == null) goto L27;
        r9.putString("_pn", r5);
    L27:
        String r7 = r17.zzb;
        if (r7 == null) goto L30;
        r9.putString("_pc", r7);
    L30:
        r9.putLong("_pi", r17.zzc);
    L32:
        if (r6 == false) goto L37;
        zzkp r2 = this.zzs.zzu().zzb;
        long r10 = r18 - r2.zzb;
        r2.zzb = r18;
        if (r10 <= 0) goto L37;
        this.zzs.zzv().zzI(r9, r10);
    L37:
        if (this.zzs.zzf().zzu() == true) goto L40;
        r9.putLong("_mst", 1);
    L40:
        if (true == r16.zze) goto L42;
        String r3 = "auto";
    L43:
        String r11 = r3;
        long r12 = this.zzs.zzaw().currentTimeMillis();
        if (r16.zze == false) goto L49;
        long r13 = r16.zzf;
        if (r13 == 0) goto L49;
        long r14 = r13;
    L50:
        this.zzs.zzq().zzI(r11, "_vs", r14, r9);
    L49:
        r14 = r12;
        goto L50
    L42:
        r3 = "app";
        goto L43
    L21:
        r9 = new Bundle();
        goto L22
    L15:
        if (this.zza == null) goto L17;
        r6 = true;
        goto L17
    L5:
        if (r17.zzc != r16.zzc) goto L12;
        if (zzlp.zzal(r17.zzb, r16.zzb) == false) goto L12;
        if (zzlp.zzal(r17.zza, r16.zza) == false) goto L12;
        r8 = false;
        goto L13
    }

    @WorkerThread
    private final void zzC(zziu r4, boolean r5, long r6) {
        this.zzs.zzd().zzf(this.zzs.zzaw().elapsedRealtime());
        if (r4 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (this.zzs.zzu().zzb.zzd(r1, r5, r6) == false) goto L13;
        if (r4 == null) goto L14;
        r4.zzd = false;
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r4.zzd == false) goto L7;
        r1 = true;
        goto L9
    }

    static /* bridge */ /* synthetic */ zziu zzh(zzjb r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ void zzm(zzjb r0, zziu r1) {
        r0.zzh = null;
    }

    static /* bridge */ /* synthetic */ void zzo(zzjb r7, zziu r8, zziu r9, long r10, boolean r12, Bundle r13) {
        r7.zzB(r8, r9, r10, r12, null);
    }

    static /* bridge */ /* synthetic */ void zzp(zzjb r8, Bundle r9, zziu r10, zziu r11, long r12) {
        r9.remove("screen_name");
        r9.remove("screen_class");
        r8.zzB(r10, r11, r12, true, r8.zzs.zzv().zzy(null, "screen_view", r9, null, false));
    }

    static /* bridge */ /* synthetic */ void zzq(zzjb r0, zziu r1, boolean r2, long r3) {
        r0.zzC(r1, false, r3);
    }

    @MainThread
    private final zziu zzz(@NonNull Activity r6) {
        Preconditions.checkNotNull(r6);
        zziu r0 = (zziu) this.zzd.get(r6);
        if (r0 != null) goto L6;
        zziu r1 = new zziu(null, zzl(r6.getClass(), "Activity"), this.zzs.zzv().zzq());
        this.zzd.put(r6, r1);
        r0 = r1;
    L6:
        if (this.zzg != null) goto L8;
        return r0;
    L8:
        return this.zzg;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return false;
    }

    public final zziu zzi() {
        return this.zzb;
    }

    @WorkerThread
    public final zziu zzj(boolean r1) {
        zza();
        zzg();
        if (r1 == false) goto L5;
        zziu r2 = this.zza;
        if (r2 == null) goto L10;
        return r2;
    L10:
        return this.zzh;
    L5:
        return this.zza;
    }

    @VisibleForTesting
    final String zzl(Class r2, String r3) {
        String r4 = r2.getCanonicalName();
        if (r4 != null) goto L6;
        return "Activity";
    L6:
        String[] r5 = r4.split("\\.");
        int r6 = r5.length;
        if (r6 <= 0) goto L9;
        String r7 = r5[r6 - 1];
    L10:
        int r8 = r7.length();
        this.zzs.zzf();
        if (r8 <= 100) goto L14;
        this.zzs.zzf();
        return r7.substring(0, 100);
    L14:
        return r7;
    L9:
        r7 = "";
        goto L10
    }

    @MainThread
    public final void zzr(Activity r6, Bundle r7) {
        if (this.zzs.zzf().zzu() == true) goto L5;
        return;
    L5:
        if (r7 != null) goto L7;
        return;
    L7:
        Bundle r8 = r7.getBundle("com.google.app_measurement.screen_service");
        if (r8 != null) goto L10;
        return;
    L10:
        zziu r0 = new zziu(r8.getString("name"), r8.getString("referrer_name"), r8.getLong("id"));
        this.zzd.put(r6, r0);
    }

    @MainThread
    public final void zzs(Activity r3) {
        Object r0 = this.zzj;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (r3 != this.zze) goto L7;
        this.zze = null;     // Catch: Throwable -> L13
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L13
        if (this.zzs.zzf().zzu() == true) goto L11;
        return;
    L11:
        this.zzd.remove(r3);
    }

    @MainThread
    public final void zzt(Activity r5) {
        Object r0 = this.zzj;
        monitor-enter(r0);
        this.zzi = false;     // Catch: Throwable -> L13
        this.zzf = true;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        long r1 = this.zzs.zzaw().elapsedRealtime();
        if (this.zzs.zzf().zzu() == true) goto L11;
        this.zzb = null;
        this.zzs.zzaA().zzp(new zziy(this, r1));
        return;
    L11:
        zziu r6 = zzz(r5);
        this.zzc = this.zzb;
        this.zzb = null;
        this.zzs.zzaA().zzp(new zziz(this, r6, r1));
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @MainThread
    public final void zzu(Activity r5) {
        Object r0 = this.zzj;
        monitor-enter(r0);
        this.zzi = true;     // Catch: Throwable -> L25
        if (r5 == this.zze) goto L18;
        Object r1 = this.zzj;     // Catch: Throwable -> L25
        monitor-enter(r1);     // Catch: Throwable -> L25
        this.zze = r5;     // Catch: Throwable -> L15
        this.zzf = false;     // Catch: Throwable -> L15
        monitor-exit(r1);     // Catch: Throwable -> L15
    L12:
        if (this.zzs.zzf().zzu() == false) goto L18;
        this.zzg = null;     // Catch: Throwable -> L25
        this.zzs.zzaA().zzp(new zzja(this));     // Catch: Throwable -> L25
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L25
        if (this.zzs.zzf().zzu() == true) goto L23;
        this.zzb = this.zzg;
        this.zzs.zzaA().zzp(new zzix(this));
        return;
    L23:
        zzA(r5, zzz(r5), false);
        zzd r6 = this.zzs.zzd();
        long r2 = r6.zzs.zzaw().elapsedRealtime();
        r6.zzs.zzaA().zzp(new zzc(r6, r2));
        return;
    L25:
        th = move-exception;
        throw th;
    }

    @MainThread
    public final void zzv(Activity r5, Bundle r6) {
        if (this.zzs.zzf().zzu() == true) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
        return;
    L7:
        zziu r7 = (zziu) this.zzd.get(r5);
        if (r7 != null) goto L10;
        return;
    L10:
        Bundle r0 = new Bundle();
        r0.putLong("id", r7.zzc);
        r0.putString("name", r7.zza);
        r0.putString("referrer_name", r7.zzb);
        r6.putBundle("com.google.app_measurement.screen_service", r0);
    }

    @Deprecated
    public final void zzw(@NonNull Activity r4, @Size String r5, @Size String r6) {
        if (this.zzs.zzf().zzu() == true) goto L6;
        this.zzs.zzaz().zzl().zza("setCurrentScreen cannot be called while screen reporting is disabled.");
        return;
    L6:
        zziu r0 = this.zzb;
        if (r0 != null) goto L11;
        this.zzs.zzaz().zzl().zza("setCurrentScreen cannot be called while no activity active");
        return;
    L11:
        if (this.zzd.get(r4) != null) goto L14;
        this.zzs.zzaz().zzl().zza("setCurrentScreen must be called with an activity in the activity lifecycle");
        return;
    L14:
        if (r6 != null) goto L16;
        r6 = zzl(r4.getClass(), "Activity");
    L16:
        boolean r1 = zzlp.zzal(r0.zzb, r6);
        boolean r2 = zzlp.zzal(r0.zza, r5);
        if (r1 == false) goto L23;
        if (r2 == false) goto L23;
        this.zzs.zzaz().zzl().zza("setCurrentScreen cannot be called with the same class and name");
        return;
    L23:
        if (r5 != null) goto L25;
    L31:
        if (r6 != null) goto L33;
    L39:
        zzew r3 = this.zzs.zzaz().zzj();
        if (r5 != null) goto L42;
        String r7 = "null";
    L43:
        r3.zzc("Setting current screen to name, class", r7, r6);
        zziu r8 = new zziu(r5, r6, this.zzs.zzv().zzq());
        this.zzd.put(r4, r8);
        zzA(r4, r8, true);
        return;
    L42:
        r7 = r5;
        goto L43
    L33:
        if (r6.length() <= 0) goto L37;
        this.zzs.zzf();
        if (r6.length() <= 100) goto L39;
    L37:
        this.zzs.zzaz().zzl().zzb("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(r6.length()));
        return;
    L25:
        if (r5.length() <= 0) goto L29;
        this.zzs.zzf();
        if (r5.length() <= 100) goto L31;
    L29:
        this.zzs.zzaz().zzl().zzb("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(r5.length()));
    }

    public final void zzx(Bundle r13, long r14) {
        Object r0 = this.zzj;
        monitor-enter(r0);
    L57:
        th = move-exception;
        throw th;
    L5:
        if (this.zzi == true) goto L9;
        this.zzs.zzaz().zzl().zza("Cannot log screen view event when the app is in the background.");     // Catch: Throwable -> L57
        monitor-exit(r0);     // Catch: Throwable -> L57
        return;
    L9:
        String r3 = r13.getString("screen_name");     // Catch: Throwable -> L57
        if (r3 != null) goto L12;
    L18:
        String r2 = r13.getString("screen_class");     // Catch: Throwable -> L57
        if (r2 != null) goto L21;
    L27:
        if (r2 != null) goto L33;
        Activity r1 = this.zze;     // Catch: Throwable -> L57
        if (r1 == null) goto L31;
        String r4 = zzl(r1.getClass(), "Activity");     // Catch: Throwable -> L57
    L32:
        String r5 = r4;
    L34:
        zziu r6 = this.zzb;     // Catch: Throwable -> L57
        if (this.zzf == false) goto L43;
        if (r6 == null) goto L43;
        this.zzf = false;     // Catch: Throwable -> L57
        boolean r7 = zzlp.zzal(r6.zzb, r5);     // Catch: Throwable -> L57
        boolean r8 = zzlp.zzal(r6.zza, r3);     // Catch: Throwable -> L57
        if (r7 == false) goto L43;
        if (r8 == false) goto L43;
        this.zzs.zzaz().zzl().zza("Ignoring call to log screen view event with duplicate parameters.");     // Catch: Throwable -> L57
        monitor-exit(r0);     // Catch: Throwable -> L57
        return;
    L43:
        monitor-exit(r0);     // Catch: Throwable -> L57
        zzew r9 = this.zzs.zzaz().zzj();
        if (r3 != null) goto L47;
        String r10 = "null";
    L48:
        if (r5 != null) goto L50;
        String r11 = "null";
    L51:
        r9.zzc("Logging screen view with name, class", r10, r11);
        if (this.zzb != null) goto L54;
        zziu r12 = this.zzc;
    L55:
        zziu r15 = new zziu(r3, r5, this.zzs.zzv().zzq(), true, r14);
        this.zzb = r15;
        this.zzc = r12;
        this.zzg = r15;
        long r16 = this.zzs.zzaw().elapsedRealtime();
        this.zzs.zzaA().zzp(new zziv(this, r13, r15, r12, r16));
        return;
    L54:
        r12 = this.zzb;
        goto L55
    L50:
        r11 = r5;
        goto L51
    L47:
        r10 = r3;
        goto L48
    L31:
        r4 = "Activity";
        goto L32
    L33:
        r5 = r2;
        goto L34
    L21:
        if (r2.length() <= 0) goto L24;
        int r17 = r2.length();     // Catch: Throwable -> L57
        this.zzs.zzf();     // Catch: Throwable -> L57
        if (r17 <= 100) goto L27;
    L24:
        this.zzs.zzaz().zzl().zzb("Invalid screen class length for screen view. Length", Integer.valueOf(r2.length()));     // Catch: Throwable -> L57
        monitor-exit(r0);     // Catch: Throwable -> L57
        return;
    L12:
        if (r3.length() <= 0) goto L15;
        int r18 = r3.length();     // Catch: Throwable -> L57
        this.zzs.zzf();     // Catch: Throwable -> L57
        if (r18 <= 100) goto L18;
    L15:
        this.zzs.zzaz().zzl().zzb("Invalid screen name length for screen view. Length", Integer.valueOf(r3.length()));     // Catch: Throwable -> L57
        monitor-exit(r0);     // Catch: Throwable -> L57
    }

    @WorkerThread
    public final void zzy(String r2, zziu r3) {
        zzg();
        monitor-enter(this);
        String r0 = this.zzl;     // Catch: Throwable -> L12
        if (r0 != null) goto L7;
    L9:
        this.zzl = r2;     // Catch: Throwable -> L12
        this.zzk = r3;     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L7:
        if (r0.equals(r2) == true) goto L9;
        if (r3 == null) goto L10;
    L12:
        th = move-exception;
        throw th;
    }
}
