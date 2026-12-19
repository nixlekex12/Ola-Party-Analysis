package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
final class zzxl {
    private int zza;
    private final SparseArray zzb;
    private final zzev zzc;

    public zzxl() {
        this(new zzxk());
    }

    public zzxl(zzev r2) {
        this.zzb = new SparseArray();
        this.zzc = r2;
        this.zza = -1;
    }

    public final Object zza(int r4) {
        if (this.zza != (-1)) goto L7;
        this.zza = 0;
    L7:
        int r0 = this.zza;
        if (r0 <= 0) goto L14;
        if (r4 >= this.zzb.keyAt(r0)) goto L14;
        this.zza--;
    L14:
        if (this.zza >= (this.zzb.size() - 1)) goto L19;
        if (r4 < this.zzb.keyAt(this.zza + 1)) goto L19;
        this.zza++;
    L19:
        return this.zzb.valueAt(this.zza);
    }

    public final Object zzb() {
        return this.zzb.valueAt(this.zzb.size() - 1);
    }

    public final void zzc(int r6, Object r7) {
        boolean r1 = true;
        if (this.zza != (-1)) goto L10;
        if (this.zzb.size() != 0) goto L7;
        boolean r0 = true;
    L8:
        zzeq.zzf(r0);
        this.zza = 0;
        goto L10
    L7:
        r0 = false;
    L10:
        if (this.zzb.size() <= 0) goto L18;
        SparseArray r2 = this.zzb;
        int r3 = r2.keyAt(r2.size() - 1);
        if (r6 >= r3) goto L15;
        r1 = false;
    L15:
        zzeq.zzd(r1);
        if (r3 != r6) goto L18;
        zzev r4 = this.zzc;
        SparseArray r5 = this.zzb;
        r4.zza(r5.valueAt(r5.size() - 1));
    L18:
        this.zzb.append(r6, r7);
    }

    public final void zzd() {
        int r0 = 0;
    L4:
        if (r0 >= this.zzb.size()) goto L6;
        this.zzc.zza(this.zzb.valueAt(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        this.zza = -1;
        this.zzb.clear();
    }

    public final void zze(int r5) {
        int r0 = 0;
    L4:
        if (r0 >= (this.zzb.size() - 1)) goto L11;
        int r2 = r0 + 1;
        if (r5 < this.zzb.keyAt(r2)) goto L16;
        this.zzc.zza(this.zzb.valueAt(r0));
        this.zzb.removeAt(r0);
        int r1 = this.zza;
        if (r1 <= 0) goto L10;
        this.zza = r1 - 1;
    L10:
        r0 = r2;
        goto L4
    L16:
        return;
    }

    public final boolean zzf() {
        if (this.zzb.size() != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
