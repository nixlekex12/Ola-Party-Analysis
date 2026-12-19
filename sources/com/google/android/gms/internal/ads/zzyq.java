package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzyq extends zzdk {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private final SparseArray zzh;
    private final SparseBooleanArray zzi;

    @Deprecated
    public zzyq() {
        this.zzh = new SparseArray();
        this.zzi = new SparseBooleanArray();
        zzx();
    }

    public zzyq(Context r3) {
        super.zze(r3);
        Point r4 = zzgd.zzv(r3);
        super.zzf(r4.x, r4.y, true);
        this.zzh = new SparseArray();
        this.zzi = new SparseBooleanArray();
        zzx();
    }

    /* synthetic */ zzyq(zzys r6, zzyp r7) {
        super(r6);
        this.zza = r6.zzI;
        this.zzb = r6.zzK;
        this.zzc = r6.zzM;
        this.zzd = r6.zzR;
        this.zze = r6.zzS;
        this.zzf = r6.zzT;
        this.zzg = r6.zzV;
        SparseArray r8 = zzys.zza(r6);
        SparseArray r0 = new SparseArray();
        int r1 = 0;
    L4:
        if (r1 >= r8.size()) goto L6;
        r0.put(r8.keyAt(r1), new HashMap((Map) r8.valueAt(r1)));
        r1 = r1 + 1;
        goto L4
    L6:
        this.zzh = r0;
        this.zzi = zzys.zzb(r6).clone();
    }

    static /* bridge */ /* synthetic */ SparseArray zzn(zzyq r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ SparseBooleanArray zzo(zzyq r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ boolean zzq(zzyq r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ boolean zzr(zzyq r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ boolean zzs(zzyq r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ boolean zzt(zzyq r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ boolean zzu(zzyq r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ boolean zzv(zzyq r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ boolean zzw(zzyq r0) {
        return r0.zza;
    }

    private final void zzx() {
        this.zza = true;
        this.zzb = true;
        this.zzc = true;
        this.zzd = true;
        this.zze = true;
        this.zzf = true;
        this.zzg = true;
    }

    public final zzyq zzp(int r2, boolean r3) {
        if (this.zzi.get(r2) == r3) goto L8;
        if (r3 == false) goto L7;
        this.zzi.put(r2, true);
        goto L8
    L7:
        this.zzi.delete(r2);
    L8:
        return this;
    }
}
