package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgaf extends AbstractSet {
    final /* synthetic */ zzgal zza;

    zzgaf(zzgal r1) {
        this.zza = r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object r4) {
        Map r0 = this.zza.zzl();
        if (r0 == null) goto L7;
        return r0.entrySet().contains(r4);
    L7:
        if ((r4 instanceof Map.Entry) == false) goto L14;
        Map.Entry r5 = (Map.Entry) r4;
        int r1 = zzgal.zzd(this.zza, r5.getKey());
        if (r1 == (-1)) goto L14;
        if (zzfya.zza(zzgal.zzj(this.zza, r1), r5.getValue()) == false) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzgal r0 = this.zza;
        Map r1 = r0.zzl();
        if (r1 == null) goto L6;
        return r1.entrySet().iterator();
    L6:
        return new zzgad(r0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object r10) {
        Map r0 = this.zza.zzl();
        if (r0 == null) goto L7;
        return r0.entrySet().remove(r10);
    L7:
        if ((r10 instanceof Map.Entry) == false) goto L15;
        Map.Entry r11 = (Map.Entry) r10;
        zzgal r1 = this.zza;
        if (r1.zzr() == true) goto L18;
        int r2 = zzgal.zzc(r1);
        Object r3 = r11.getKey();
        Object r4 = r11.getValue();
        zzgal r12 = this.zza;
        int r13 = zzgam.zzb(r3, r4, r2, zzgal.zzi(r12), zzgal.zzs(r12), zzgal.zzt(r12), zzgal.zzu(r12));
        if (r13 == (-1)) goto L17;
        this.zza.zzq(r13, r2);
        zzgal r14 = this.zza;
        zzgal.zzm(r14, zzgal.zzb(r14) - 1);
        this.zza.zzo();
        return true;
    L17:
        return false;
    L18:
        return false;
    L15:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }
}
