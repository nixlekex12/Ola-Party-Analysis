package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbbc {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final boolean zzd;
    private final zzbbr zze;
    private final zzbbz zzf;
    private final Object zzg;
    private final ArrayList zzh;
    private final ArrayList zzi;
    private final ArrayList zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private String zzo;
    private String zzp;
    private String zzq;

    public zzbbc(int r2, int r3, int r4, int r5, int r6, int r7, int r8, boolean r9) {
        this.zzg = new Object();
        this.zzh = new ArrayList();
        this.zzi = new ArrayList();
        this.zzj = new ArrayList();
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 0;
        this.zzo = "";
        this.zzp = "";
        this.zzq = "";
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r9;
        this.zze = new zzbbr(r5);
        this.zzf = new zzbbz(r6, r7, r8);
    }

    private final void zzp(@Nullable String r8, boolean r9, float r10, float r11, float r12, float r13) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.length() < this.zzc) goto L19;
        Object r0 = this.zzg;
        monitor-enter(r0);
        this.zzh.add(r8);     // Catch: Throwable -> L13
        this.zzk += r8.length();     // Catch: Throwable -> L13
        if (r9 == false) goto L11;
        this.zzi.add(r8);     // Catch: Throwable -> L13
        this.zzj.add(new zzbbn(r10, r11, r12, r13, this.zzi.size() - 1));     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private static final String zzq(ArrayList r5, int r6) {
        if (r5.isEmpty() == false) goto L6;
        return "";
    L6:
        StringBuilder r7 = new StringBuilder();
        int r0 = r5.size();
        int r2 = 0;
    L8:
        if (r2 >= r0) goto L11;
        r7.append((String) r5.get(r2));
        r7.append(' ');
        r2 = r2 + 1;
        if (r7.length() <= 100) goto L8;
    L11:
        r7.deleteCharAt(r7.length() - 1);
        String r8 = r7.toString();
        if (r8.length() >= 100) goto L15;
        return r8;
    L15:
        return r8.substring(0, 100);
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzbbc) == true) goto L6;
        return false;
    L6:
        if (r4 != this) goto L8;
        return true;
    L8:
        String r5 = ((zzbbc) r4).zzo;
        if (r5 != null) goto L11;
    L13:
        return false;
    L11:
        if (r5.equals(this.zzo) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return this.zzo.hashCode();
    }

    public final String toString() {
        ArrayList r0 = this.zzh;
        return "ActivityContent fetchId: " + this.zzl + " score:" + this.zzn + " total_length:" + this.zzk + "\n text: " + zzq(r0, 100) + "\n viewableText" + zzq(this.zzi, 100) + "\n signture: " + this.zzo + "\n viewableSignture: " + this.zzp + "\n viewableSignatureForVertical: " + this.zzq;
    }

    @VisibleForTesting
    final int zza(int r2, int r3) {
        if (this.zzd == false) goto L7;
        return this.zzb;
    L7:
        return (r2 * this.zza) + (r3 * this.zzb);
    }

    public final int zzb() {
        return this.zzn;
    }

    @VisibleForTesting
    final int zzc() {
        return this.zzk;
    }

    public final String zzd() {
        return this.zzo;
    }

    public final String zze() {
        return this.zzp;
    }

    public final String zzf() {
        return this.zzq;
    }

    public final void zzg() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        this.zzm--;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzh() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        this.zzm++;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzi() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        this.zzn -= 100;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzj(int r1) {
        this.zzl = r1;
    }

    public final void zzk(String r1, boolean r2, float r3, float r4, float r5, float r6) {
        zzp(r1, r2, r3, r4, r5, r6);
    }

    public final void zzl(String r1, boolean r2, float r3, float r4, float r5, float r6) {
        zzp(r1, r2, r3, r4, r5, r6);
        Object r7 = this.zzg;
        monitor-enter(r7);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzm >= 0) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zze("ActivityContent: negative number of WebViews.");     // Catch: Throwable -> L10
    L7:
        zzm();     // Catch: Throwable -> L10
        monitor-exit(r7);     // Catch: Throwable -> L10
    }

    public final void zzm() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        int r1 = zza(this.zzk, this.zzl);     // Catch: Throwable -> L14
        if (r1 <= this.zzn) goto L12;
        this.zzn = r1;     // Catch: Throwable -> L14
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzP() == true) goto L10;
        this.zzo = this.zze.zza(this.zzh);     // Catch: Throwable -> L14
        this.zzp = this.zze.zza(this.zzi);     // Catch: Throwable -> L14
    L10:
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzQ() == true) goto L12;
        this.zzq = this.zzf.zza(this.zzi, this.zzj);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public final void zzn() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        int r1 = zza(this.zzk, this.zzl);     // Catch: Throwable -> L9
        if (r1 <= this.zzn) goto L7;
        this.zzn = r1;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final boolean zzo() {
        Object r0 = this.zzg;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzm != 0) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }
}
