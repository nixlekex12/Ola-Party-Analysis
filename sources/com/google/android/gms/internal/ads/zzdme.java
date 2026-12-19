package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdme {
    public static final zzdme zza = null;

    @Nullable
    private final zzbiw zzb;

    @Nullable
    private final zzbit zzc;

    @Nullable
    private final zzbjj zzd;

    @Nullable
    private final zzbjg zze;

    @Nullable
    private final zzboi zzf;
    private final androidx.collection.h zzg;
    private final androidx.collection.h zzh;

    static {
        zza = new zzdme(new zzdmc());
    }

    private zzdme(zzdmc r3) {
        this.zzb = r3.zza;
        this.zzc = r3.zzb;
        this.zzd = r3.zzc;
        this.zzg = new androidx.collection.h(r3.zzf);
        this.zzh = new androidx.collection.h(r3.zzg);
        this.zze = r3.zzd;
        this.zzf = r3.zze;
    }

    /* synthetic */ zzdme(zzdmc r1, zzdmd r2) {
        this(r1);
    }

    @Nullable
    public final zzbit zza() {
        return this.zzc;
    }

    @Nullable
    public final zzbiw zzb() {
        return this.zzb;
    }

    @Nullable
    public final zzbiz zzc(String r2) {
        return (zzbiz) this.zzh.get(r2);
    }

    @Nullable
    public final zzbjc zzd(String r2) {
        return (zzbjc) this.zzg.get(r2);
    }

    @Nullable
    public final zzbjg zze() {
        return this.zze;
    }

    @Nullable
    public final zzbjj zzf() {
        return this.zzd;
    }

    @Nullable
    public final zzboi zzg() {
        return this.zzf;
    }

    public final ArrayList zzh() {
        ArrayList r1 = new ArrayList(this.zzg.size());
        int r0 = 0;
    L4:
        if (r0 >= this.zzg.size()) goto L6;
        r1.add((String) this.zzg.l(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        return r1;
    }

    public final ArrayList zzi() {
        ArrayList r0 = new ArrayList();
        if (this.zzd == null) goto L6;
        r0.add(Integer.toString(6));
    L6:
        if (this.zzb == null) goto L9;
        r0.add(Integer.toString(1));
    L9:
        if (this.zzc == null) goto L12;
        r0.add(Integer.toString(2));
    L12:
        if (this.zzg.isEmpty() == true) goto L15;
        r0.add(Integer.toString(3));
    L15:
        if (this.zzf == null) goto L17;
        r0.add(Integer.toString(7));
    L17:
        return r0;
    }
}
