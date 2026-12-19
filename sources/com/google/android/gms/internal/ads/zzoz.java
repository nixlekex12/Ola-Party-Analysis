package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzoz {
    private final zzcz zza;
    private zzgbc zzb;
    private zzgbf zzc;

    @Nullable
    private zzvo zzd;
    private zzvo zze;
    private zzvo zzf;

    public zzoz(zzcz r1) {
        this.zza = r1;
        this.zzb = zzgbc.zzm();
        this.zzc = zzgbf.zzd();
    }

    static /* bridge */ /* synthetic */ zzgbc zzf(zzoz r0) {
        return r0.zzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private static zzvo zzj(zzct r10, zzgbc r11, @Nullable zzvo r12, zzcz r13) {
        zzdc r0 = r10.zzn();
        int r1 = r10.zze();
        if (r0.zzo() == false) goto L5;
        Object r2 = null;
    L7:
        if (r10.zzx() == false) goto L9;
    L12:
        int r14 = -1;
    L13:
        int r3 = 0;
    L15:
        if (r3 >= r11.size()) goto L21;
        zzvo r4 = (zzvo) r11.get(r3);
        if (zzm(r4, r2, r10.zzx(), r10.zzb(), r10.zzc(), r14) == true) goto L18;
        r3 = r3 + 1;
        goto L15
    L18:
        return r4;
    L21:
        if (r11.isEmpty() == false) goto L26;
        if (r12 == null) goto L26;
        if (zzm(r12, r2, r10.zzx(), r10.zzb(), r10.zzc(), r14) == false) goto L26;
        return r12;
    L26:
        return null;
    L9:
        if (r0.zzo() == true) goto L12;
        r14 = r0.zzd(r1, r13, false).zzc(zzgd.zzr(r10.zzk()));
        goto L13
    L5:
        r2 = r0.zzf(r1);
        goto L7
    }

    private final void zzk(zzgbe r3, @Nullable zzvo r4, zzdc r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r5.zza(r4.zza) == (-1)) goto L8;
        r3.zza(r4, r5);
        return;
    L8:
        zzdc r6 = (zzdc) this.zzc.get(r4);
        if (r6 == null) goto L12;
        r3.zza(r4, r6);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzl(zzdc r4) {
        zzgbe r0 = new zzgbe();
        if (this.zzb.isEmpty() == false) goto L12;
        zzk(r0, this.zze, r4);
        if (zzfya.zza(this.zzf, this.zze) == true) goto L8;
        zzk(r0, this.zzf, r4);
    L8:
        if (zzfya.zza(this.zzd, this.zze) == false) goto L10;
    L19:
        this.zzc = r0.zzc();
        return;
    L10:
        if (zzfya.zza(this.zzd, this.zzf) == true) goto L19;
    L18:
        zzk(r0, this.zzd, r4);
        goto L19
    L12:
        int r1 = 0;
    L14:
        if (r1 >= this.zzb.size()) goto L17;
        zzk(r0, (zzvo) this.zzb.get(r1), r4);
        r1 = r1 + 1;
        goto L14
    L17:
        if (this.zzb.contains(this.zzd) == true) goto L19;
        goto L18
    }

    private static boolean zzm(zzvo r1, @Nullable Object r2, boolean r3, int r4, int r5, int r6) {
        if (r1.zza.equals(r2) == true) goto L6;
        return false;
    L6:
        if (r3 == false) goto L14;
        if (r1.zzb == r4) goto L10;
        return false;
    L10:
        if (r1.zzc == r5) goto L17;
        return false;
    L17:
        return true;
    L14:
        if (r1.zzb == (-1)) goto L16;
        return false;
    L16:
        if (r1.zze == r6) goto L17;
        return false;
    }

    @Nullable
    public final zzdc zza(zzvo r2) {
        return (zzdc) this.zzc.get(r2);
    }

    @Nullable
    public final zzvo zzb() {
        return this.zzd;
    }

    @Nullable
    public final zzvo zzc() {
        if (this.zzb.isEmpty() == false) goto L6;
        return null;
    L6:
        zzgbc r0 = this.zzb;
        if ((r0 instanceof List) == true) goto L9;
        Iterator<E> r1 = r0.iterator();
    L14:
        Object r2 = r1.next();
        if (r1.hasNext() == true) goto L14;
        Object r3 = r2;
    L18:
        return (zzvo) r3;
    L9:
        if (r0.isEmpty() == true) goto L12;
        r3 = r0.get(r0.size() - 1);
        goto L18
    L12:
        throw new NoSuchElementException();
    }

    @Nullable
    public final zzvo zzd() {
        return this.zze;
    }

    @Nullable
    public final zzvo zze() {
        return this.zzf;
    }

    public final void zzg(zzct r4) {
        this.zzd = zzj(r4, this.zzb, this.zze, this.zza);
    }

    public final void zzh(List r2, @Nullable zzvo r3, zzct r4) {
        this.zzb = zzgbc.zzk(r2);
        if (r2.isEmpty() == true) goto L6;
        this.zze = (zzvo) r2.get(0);
        r3.getClass();
        this.zzf = r3;
    L6:
        if (this.zzd != null) goto L8;
        this.zzd = zzj(r4, this.zzb, this.zze, this.zza);
    L8:
        zzl(r4.zzn());
    }

    public final void zzi(zzct r4) {
        this.zzd = zzj(r4, this.zzb, this.zze, this.zza);
        zzl(r4.zzn());
    }
}
