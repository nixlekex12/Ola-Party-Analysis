package com.google.android.gms.internal.fido;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzax extends zzau {
    static final zzax zza = null;
    private static final Object[] zzd = null;
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zze;
    private final transient int zzf;
    private final transient int zzg;

    static {
        Object[] r4 = new Object[0];
        zzd = r4;
        zza = new zzax(r4, 0, r4, 0, 0);
    }

    zzax(Object[] r1, int r2, Object[] r3, int r4, int r5) {
        this.zzb = r1;
        this.zze = r2;
        this.zzc = r3;
        this.zzf = r4;
        this.zzg = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object r5) {
        Object[] r0 = this.zzc;
        if (r5 != null) goto L5;
    L16:
        return false;
    L5:
        if (r0.length == 0) goto L16;
        int r2 = zzap.zza(r5.hashCode());
    L8:
        int r3 = r2 & this.zzf;
        Object r4 = r0[r3];
        if (r4 == null) goto L10;
        if (r4.equals(r5) == true) goto L13;
        r2 = r3 + 1;
        goto L8
    L13:
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.fido.zzau, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.fido.zzau, com.google.android.gms.internal.fido.zzaq, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzg().zzh(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.zzaq
    final int zza(Object[] r3, int r4) {
        System.arraycopy(this.zzb, 0, r3, 0, this.zzg);
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.zzaq
    final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.zzaq
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.fido.zzau, com.google.android.gms.internal.fido.zzaq
    public final zzaz zzd() {
        return zzg().zzh(0);
    }

    @Override // com.google.android.gms.internal.fido.zzaq
    final Object[] zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.zzau
    final zzat zzh() {
        return zzat.zzg(this.zzb, this.zzg);
    }

    @Override // com.google.android.gms.internal.fido.zzau
    final boolean zzj() {
        return true;
    }
}
