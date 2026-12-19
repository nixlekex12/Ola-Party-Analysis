package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcif extends com.google.android.gms.ads.internal.client.zzdp {
    private final zzcee zza;
    private final Object zzb;
    private final boolean zzc;
    private final boolean zzd;
    private int zze;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzdt zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private boolean zzl;
    private boolean zzm;
    private zzbjd zzn;

    public zzcif(zzcee r2, float r3, boolean r4, boolean r5) {
        this.zzb = new Object();
        this.zzh = true;
        this.zza = r2;
        this.zzi = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    private final void zzw(final int r9, final int r10, final boolean r11, final boolean r12) {
        zzcci.zze.execute(new zzcie(this, r9, r10, r11, r12));
    }

    private final void zzx(String r2, @Nullable Map r3) {
        if (r3 != null) goto L4;
        final HashMap r4 = new HashMap();
    L5:
        r4.put("action", r2);
        zzcci.zze.execute(new zzcid(this, r4));
        return;
    L4:
        r4 = new HashMap(r3);
        goto L5
    }

    public final void zzc(float r4, float r5, int r6, boolean r7, float r8) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        boolean r2 = true;
        if (r5 == this.zzi) goto L7;
    L10:
        this.zzi = r5;     // Catch: Throwable -> L24
        this.zzj = r4;     // Catch: Throwable -> L24
        boolean r9 = this.zzh;     // Catch: Throwable -> L24
        this.zzh = r7;     // Catch: Throwable -> L24
        int r10 = this.zze;     // Catch: Throwable -> L24
        this.zze = r6;     // Catch: Throwable -> L24
        float r1 = this.zzk;     // Catch: Throwable -> L24
        this.zzk = r8;     // Catch: Throwable -> L24
        if (Math.abs(r8 - r1) <= 1.0E-4f) goto L13;
        this.zza.zzF().invalidate();     // Catch: Throwable -> L24
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L24
        if (r2 == true) goto L27;
    L22:
        zzw(r10, r6, r9, r7);
        return;
    L27:
        zzbjd r11 = this.zzn;     // Catch: RemoteException -> L20
        if (r11 == null) goto L22;
        r11.zze();     // Catch: RemoteException -> L20
    L20:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L22
    L7:
        if (r8 != this.zzk) goto L10;
        r2 = false;
    L24:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzd(int r8, int r9, boolean r10, boolean r11) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        boolean r1 = this.zzg;     // Catch: Throwable -> L57
        boolean r2 = false;
        if (r1 == true) goto L8;
        if (r9 != 1) goto L8;
        r9 = 1;
        int r4 = 1;
        boolean r5 = true;
    L9:
        if (r8 == r9) goto L11;
        boolean r12 = true;
    L12:
        if (r12 == false) goto L15;
        if (r4 != 1) goto L15;
        boolean r13 = true;
        r4 = 1;
    L16:
        if (r12 == true) goto L18;
    L20:
        boolean r6 = false;
    L21:
        if (r12 == true) goto L23;
    L25:
        boolean r14 = false;
    L26:
        if (r1 == true) goto L28;
        if (r5 == true) goto L28;
    L29:
        this.zzg = r2;     // Catch: Throwable -> L57
        if (r5 == true) goto L62;
    L36:
        if (r13 == false) goto L40;
        com.google.android.gms.ads.internal.client.zzdt r15 = this.zzf;     // Catch: RemoteException -> L34 Throwable -> L57
        if (r15 == null) goto L40;
        r15.zzh();     // Catch: RemoteException -> L34 Throwable -> L57
    L40:
        if (r6 == false) goto L44;
        com.google.android.gms.ads.internal.client.zzdt r16 = this.zzf;     // Catch: RemoteException -> L34 Throwable -> L57
        if (r16 == null) goto L44;
        r16.zzg();     // Catch: RemoteException -> L34 Throwable -> L57
    L44:
        if (r14 == false) goto L49;
        com.google.android.gms.ads.internal.client.zzdt r17 = this.zzf;     // Catch: RemoteException -> L34 Throwable -> L57
        if (r17 == null) goto L48;
        r17.zze();     // Catch: RemoteException -> L34 Throwable -> L57
    L48:
        this.zza.zzw();     // Catch: RemoteException -> L34 Throwable -> L57
    L49:
        if (r10 == r11) goto L55;
        com.google.android.gms.ads.internal.client.zzdt r18 = this.zzf;     // Catch: RemoteException -> L34 Throwable -> L57
        if (r18 == null) goto L55;
        r18.zzf(r11);     // Catch: RemoteException -> L34 Throwable -> L57
    L34:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);     // Catch: Throwable -> L57
    L55:
        monitor-exit(r0);     // Catch: Throwable -> L57
        return;
    L62:
        com.google.android.gms.ads.internal.client.zzdt r3 = this.zzf;     // Catch: RemoteException -> L34 Throwable -> L57
        if (r3 == null) goto L36;
        r3.zzi();     // Catch: RemoteException -> L34 Throwable -> L57
    L28:
        r2 = true;
        goto L29
    L23:
        if (r4 != 3) goto L25;
        r14 = true;
        goto L26
    L18:
        if (r4 != 2) goto L20;
        r6 = true;
    L15:
        r13 = false;
        goto L16
    L11:
        r12 = false;
    L8:
        r4 = r9;
        r5 = false;
    L57:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zze() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        float r1 = this.zzk;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zzf() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        float r1 = this.zzj;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zzg() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        float r1 = this.zzi;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final int zzh() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        int r1 = this.zze;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdt zzi() throws RemoteException {
        Object r0 = this.zzb;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.client.zzdt r1 = this.zzf;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzj(boolean r2) {
        if (true == r2) goto L5;
        String r3 = "unmute";
    L6:
        zzx(r3, null);
        return;
    L5:
        r3 = "mute";
        goto L6
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzk() {
        zzx("pause", null);
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzl() {
        zzx("play", null);
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzm(@Nullable com.google.android.gms.ads.internal.client.zzdt r2) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        this.zzf = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzn() {
        zzx("stop", null);
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzo() {
        Object r0 = this.zzb;
        boolean r1 = zzp();
        monitor-enter(r0);
        boolean r2 = false;
        if (r1 == false) goto L17;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L17:
        if (this.zzm == false) goto L13;
        if (this.zzd == false) goto L13;
        r2 = true;
        goto L13
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzp() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        boolean r2 = false;
        if (this.zzc == true) goto L7;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L7:
        if (this.zzl == false) goto L9;
        r2 = true;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzq() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        boolean r1 = this.zzh;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzr(Map r3) {
        this.zza.zzd("pubVideoCmd", r3);
    }

    public final void zzs(com.google.android.gms.ads.internal.client.zzfk r10) {
        Object r0 = this.zzb;
        boolean r1 = r10.zza;
        boolean r2 = r10.zzb;
        boolean r11 = r10.zzc;
        monitor-enter(r0);
        this.zzl = r2;     // Catch: Throwable -> L20
        this.zzm = r11;     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        if (true == r1) goto L9;
        String r3 = "0";
    L10:
        String r4 = r3;
        if (true == r2) goto L13;
        String r5 = "0";
    L14:
        String r6 = r5;
        if (true == r11) goto L17;
        String r12 = "0";
    L18:
        zzx("initialState", CollectionUtils.mapOf("muteStart", r4, "customControlsRequested", r6, "clickToExpandRequested", r12));
        return;
    L17:
        r12 = "1";
        goto L18
    L13:
        r5 = "1";
        goto L14
    L9:
        r3 = "1";
    L20:
        th = move-exception;
        throw th;
    }

    public final void zzt(float r2) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        this.zzj = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzu() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        boolean r1 = this.zzh;     // Catch: Throwable -> L8
        int r2 = this.zze;     // Catch: Throwable -> L8
        this.zze = 3;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        zzw(r2, 3, r1, r1);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zzv(zzbjd r2) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        this.zzn = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
