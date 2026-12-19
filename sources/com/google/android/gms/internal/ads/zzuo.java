package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzuo implements zzvq {
    private final ArrayList zza;
    private final HashSet zzb;
    private final zzvx zzc;
    private final zzso zzd;

    @Nullable
    private Looper zze;

    @Nullable
    private zzdc zzf;

    @Nullable
    private zzpj zzg;

    public zzuo() {
        this.zza = new ArrayList(1);
        this.zzb = new HashSet(1);
        this.zzc = new zzvx();
        this.zzd = new zzso();
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public /* synthetic */ zzdc zzM() {
        return null;
    }

    protected final zzpj zzb() {
        zzpj r0 = this.zzg;
        zzeq.zzb(r0);
        return r0;
    }

    protected final zzso zzc(@Nullable zzvo r3) {
        return this.zzd.zza(0, r3);
    }

    protected final zzso zzd(int r2, @Nullable zzvo r3) {
        return this.zzd.zza(0, r3);
    }

    protected final zzvx zze(@Nullable zzvo r3) {
        return this.zzc.zza(0, r3);
    }

    protected final zzvx zzf(int r2, @Nullable zzvo r3) {
        return this.zzc.zza(0, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzg(Handler r2, zzsp r3) {
        this.zzd.zzb(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzh(Handler r2, zzvy r3) {
        this.zzc.zzb(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzi(zzvp r3) {
        boolean r0 = !this.zzb.isEmpty();
        this.zzb.remove(r3);
        if (r0 == true) goto L5;
        return;
    L5:
        if (this.zzb.isEmpty() == false) goto L9;
        zzj();
        return;
    }

    protected void zzj() {
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzk(zzvp r3) {
        this.zze.getClass();
        HashSet r0 = this.zzb;
        boolean r1 = r0.isEmpty();
        r0.add(r3);
        if (r1 == false) goto L6;
        zzl();
        return;
    }

    protected void zzl() {
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzm(zzvp r4, @Nullable zzie r5, zzpj r6) {
        Looper r0 = Looper.myLooper();
        Looper r1 = this.zze;
        boolean r2 = true;
        if (r1 == null) goto L7;
        if (r1 == r0) goto L7;
        r2 = false;
    L7:
        zzeq.zzd(r2);
        this.zzg = r6;
        zzdc r7 = this.zzf;
        this.zza.add(r4);
        if (this.zze != null) goto L11;
        this.zze = r0;
        this.zzb.add(r4);
        zzn(r5);
        return;
    L11:
        if (r7 == null) goto L14;
        zzk(r4);
        r4.zza(this, r7);
        return;
    }

    protected abstract void zzn(@Nullable zzie r1);

    protected final void zzo(zzdc r5) {
        this.zzf = r5;
        ArrayList r0 = this.zza;
        int r1 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        ((zzvp) r0.get(r2)).zza(this, r5);
        r2 = r2 + 1;
        goto L3
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzp(zzvp r2) {
        this.zza.remove(r2);
        if (this.zza.isEmpty() == false) goto L6;
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        this.zzb.clear();
        zzq();
        return;
    L6:
        zzi(r2);
    }

    protected abstract void zzq();

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzr(zzsp r2) {
        this.zzd.zzc(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzs(zzvy r2) {
        this.zzc.zzh(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public /* synthetic */ void zzt(zzbu r1) {
        throw null;
    }

    protected final boolean zzu() {
        if (this.zzb.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public /* synthetic */ boolean zzv() {
        return true;
    }
}
