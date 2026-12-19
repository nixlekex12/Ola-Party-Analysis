package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzaxa implements zzawz {
    protected static volatile zzaye zza;
    protected MotionEvent zzb;
    protected final LinkedList zzc;
    protected long zzd;
    protected long zze;
    protected long zzf;
    protected long zzg;
    protected long zzh;
    protected long zzi;
    protected long zzj;
    protected double zzk;
    protected float zzl;
    protected float zzm;
    protected float zzn;
    protected float zzo;
    protected boolean zzp;
    protected DisplayMetrics zzq;

    @Nullable
    protected zzaxw zzr;
    private double zzs;
    private double zzt;
    private boolean zzu;

    static {
    }

    protected zzaxa(Context r3) {
        this.zzc = new LinkedList();
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zzj = 0;
        this.zzu = false;
        this.zzp = false;
        zzavs.zze();     // Catch: Throwable -> L7
        this.zzq = r3.getResources().getDisplayMetrics();     // Catch: Throwable -> L7
        zzbeg r4 = zzbep.zzcH;     // Catch: Throwable -> L7
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L10;
        this.zzr = new zzaxw();     // Catch: Throwable -> L7
        return;
    L10:
        return;
    }

    private final void zzj() {
        this.zzh = 0;
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzj = 0;
        if (this.zzc.isEmpty() == true) goto L9;
        Iterator r0 = this.zzc.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        ((MotionEvent) r0.next()).recycle();
        goto L6
    L8:
        this.zzc.clear();
    L12:
        this.zzb = null;
        return;
    L9:
        MotionEvent r1 = this.zzb;
        if (r1 == null) goto L12;
        r1.recycle();
        goto L12
    }

    private final String zzm(Context r20, String r21, int r22, View r23, Activity r24, byte[] r25) {
        int r2 = r22;
        long r5 = System.currentTimeMillis();
        boolean r7 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcz)).booleanValue();
        zzatp r8 = null;
        if (r7 == true) goto L5;
        zzawy r9 = null;
        String r10 = null;
    L71:
        if (r2 != 3) goto L19;
        r8 = zzb(r20, r23, r24);     // Catch: Exception -> L17
        this.zzu = true;     // Catch: Exception -> L15
        int r12 = 1002;
    L22:
        if (r7 == false) goto L30;
        if (r9 == null) goto L30;
        int r1 = 3;
        r9.zzc(r12, -1, System.currentTimeMillis() - r5, r10, null);     // Catch: Exception -> L28
    L31:
        int r3 = 2;
    L42:
        long r4 = System.currentTimeMillis();
        if (r8 != null) goto L74;
    L56:
        String r0 = Integer.toString(5);     // Catch: Exception -> L58
    L73:
    L68:
        return r0;
    L58:
        e = move-exception;
        r0 = Integer.toString(7);
        if (r7 == false) goto L68;
        if (r9 == null) goto L68;
        if (r2 != r1) goto L64;
        int r13 = 1007;
    L67:
        r9.zzc(r13, -1, System.currentTimeMillis() - r4, r10, e);
        goto L68
    L64:
        if (r2 != r3) goto L66;
        r13 = 1011;
        goto L67
    L66:
        r13 = 1005;
        goto L67
    L74:
        if (((zzaus) r8.zzbn()).zzaY() == 0) goto L56;
        zzaus r6 = (zzaus) r8.zzbn();     // Catch: Exception -> L58
        int r11 = zzavs.zzc;     // Catch: Exception -> L58
        r0 = zzavs.zzb(r6.zzaV(), r21);     // Catch: Exception -> L58
        if (r7 == false) goto L73;
        if (r9 == null) goto L73;
        if (r2 != r1) goto L52;
        int r14 = 1006;
    L55:
        r9.zzc(r14, -1, System.currentTimeMillis() - r4, r10, null);     // Catch: Exception -> L58
        goto L73
    L52:
        if (r2 != r3) goto L54;
        r14 = 1010;
        goto L55
    L54:
        r14 = 1004;
    L28:
        e = e;
    L32:
        Exception r17 = e;
    L33:
        if (r7 == false) goto L31;
        if (r9 == null) goto L31;
        if (r2 != r1) goto L37;
        r3 = 2;
        int r15 = 1003;
    L41:
        r9.zzc(r15, -1, System.currentTimeMillis() - r5, r10, r17);
        goto L42
    L37:
        r3 = 2;
        if (r2 != 2) goto L40;
        r15 = 1009;
        goto L41
    L40:
        r2 = 1;
        r15 = 1001;
    L30:
        r1 = 3;
    L15:
        e = move-exception;
        r17 = e;
        r1 = 3;
        goto L33
    L19:
        if (r2 != 2) goto L21;
        r8 = zzd(r20, r23, r24);     // Catch: Exception -> L17
        r12 = 1008;
        goto L22
    L21:
        r8 = zzc(r20, null);     // Catch: Exception -> L17
        r12 = 1000;
    L17:
        e = e;
        r1 = 3;
        goto L32
    L5:
        if (zza == null) goto L7;
        r9 = zza.zzd();
    L8:
        r10 = "be";
        goto L71
    L7:
        r9 = null;
        goto L8
    }

    protected abstract long zza(StackTraceElement[] r1) throws zzaxu;

    protected abstract zzatp zzb(Context r1, View r2, Activity r3);

    protected abstract zzatp zzc(Context r1, zzatg r2);

    protected abstract zzatp zzd(Context r1, View r2, Activity r3);

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zze(Context r8, @Nullable String r9, @Nullable View r10) {
        return zzm(r8, r9, 3, r10, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzf(Context r8, @Nullable String r9, @Nullable View r10, @Nullable Activity r11) {
        return zzm(r8, r9, 3, r10, r11, null);
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzg(Context r9) {
        if (zzayh.zzc() == true) goto L7;
        return zzm(r9, null, 1, null, null, null);
    L7:
        throw new IllegalStateException("The caller must not be called from the UI thread.");
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final String zzh(Context r8, @Nullable View r9, @Nullable Activity r10) {
        return zzm(r8, null, 2, r9, r10, null);
    }

    protected abstract zzayg zzi(MotionEvent r1) throws zzaxu;

    @Override // com.google.android.gms.internal.ads.zzawz
    public final synchronized void zzk(@Nullable MotionEvent r14) {
        monitor-enter(this);
    L45:
        th = move-exception;
        throw th;
    L4:
        if (this.zzu == false) goto L6;
        zzj();     // Catch: Throwable -> L45
        this.zzu = false;     // Catch: Throwable -> L45
    L6:
        int r0 = r14.getAction();     // Catch: Throwable -> L45
        if (r0 == 0) goto L12;
        if (r0 == 1) goto L11;
        if (r0 == 2) goto L11;
    L13:
        int r1 = r14.getAction();     // Catch: Throwable -> L45
        if (r1 != 0) goto L51;
        this.zzl = r14.getX();     // Catch: Throwable -> L45
        this.zzm = r14.getY();     // Catch: Throwable -> L45
        this.zzn = r14.getRawX();     // Catch: Throwable -> L45
        this.zzo = r14.getRawY();     // Catch: Throwable -> L45
        this.zzd++;     // Catch: Throwable -> L45
    L42:
        this.zzp = true;     // Catch: Throwable -> L45
        monitor-exit(this);
        return;
    L51:
        if (r1 == 1) goto L35;
        if (r1 != 2) goto L18;
        this.zze += (long) (r14.getHistorySize() + 1);     // Catch: Throwable -> L45
        zzayg r15 = zzi(r14);     // Catch: zzaxu -> L48 Throwable -> L45
        Long r2 = r15.zzd;     // Catch: zzaxu -> L48 Throwable -> L45
        if (r2 == null) goto L28;
        if (r15.zzg == null) goto L28;
        this.zzi += r2.longValue() + r15.zzg.longValue();     // Catch: zzaxu -> L48 Throwable -> L45
    L28:
        if (this.zzq == null) goto L42;
        Long r3 = r15.zze;     // Catch: zzaxu -> L48 Throwable -> L45
        if (r3 == null) goto L42;
        if (r15.zzh == null) goto L42;
        this.zzj += r3.longValue() + r15.zzh.longValue();     // Catch: zzaxu -> L48 Throwable -> L45
        goto L42
    L18:
        if (r1 != 3) goto L42;
        this.zzg++;     // Catch: Throwable -> L45
        goto L42
    L35:
        MotionEvent r16 = MotionEvent.obtain(r14);     // Catch: Throwable -> L45
        this.zzb = r16;     // Catch: Throwable -> L45
        this.zzc.add(r16);     // Catch: Throwable -> L45
        if (this.zzc.size() <= 6) goto L38;
        ((MotionEvent) this.zzc.remove()).recycle();     // Catch: Throwable -> L45
    L38:
        this.zzf++;     // Catch: Throwable -> L45
        this.zzh = zza(new Throwable().getStackTrace());     // Catch: zzaxu -> L48 Throwable -> L45
    L11:
        double r4 = r14.getRawX();     // Catch: Throwable -> L45
        double r5 = r14.getRawY();     // Catch: Throwable -> L45
        double r7 = r4 - this.zzs;     // Catch: Throwable -> L45
        double r9 = r5 - this.zzt;     // Catch: Throwable -> L45
        this.zzk += Math.sqrt((r7 * r7) + (r9 * r9));     // Catch: Throwable -> L45
        this.zzs = r4;     // Catch: Throwable -> L45
        this.zzt = r5;     // Catch: Throwable -> L45
        goto L13
    L12:
        this.zzk = 0.0d;     // Catch: Throwable -> L45
        this.zzs = r14.getRawX();     // Catch: Throwable -> L45
        this.zzt = r14.getRawY();     // Catch: Throwable -> L45
        goto L13
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final synchronized void zzl(int r17, int r18, int r19) {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb != null) goto L7;
    L10:
        DisplayMetrics r0 = this.zzq;     // Catch: Throwable -> L17
        if (r0 == null) goto L13;
        float r1 = r0.density;     // Catch: Throwable -> L17
        this.zzb = MotionEvent.obtain(0, r19, 1, r17 * r1, r18 * r1, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);     // Catch: Throwable -> L17
    L14:
        this.zzp = false;     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L13:
        this.zzb = null;     // Catch: Throwable -> L17
        goto L14
    L7:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcx)).booleanValue() == false) goto L9;
        zzj();     // Catch: Throwable -> L17
        goto L10
    L9:
        this.zzb.recycle();     // Catch: Throwable -> L17
        goto L10
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public final void zzn(StackTraceElement[] r3) {
        zzbeg r0 = zzbep.zzcH;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        zzaxw r1 = this.zzr;
        if (r1 == null) goto L9;
        r1.zzb(Arrays.asList(r3));
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzawz
    public void zzo(View r1) {
    }
}
