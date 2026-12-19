package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgbf implements Map, Serializable {

    @CheckForNull
    private transient zzgbh zza;

    @CheckForNull
    private transient zzgbh zzb;

    @CheckForNull
    private transient zzgax zzc;

    zzgbf() {
    }

    public static zzgbf zzc(Map r2) {
        Set r3 = r2.entrySet();
        if ((r3 instanceof Collection) == false) goto L5;
        int r0 = r3.size();
    L6:
        zzgbe r1 = new zzgbe(r0);
        r1.zzb(r3);
        return r1.zzc();
    L5:
        r0 = 4;
        goto L6
    }

    public static zzgbf zzd() {
        return zzgct.zza;
    }

    public static zzgbf zze(Object r2, Object r3) {
        zzfzz.zzb("dialog_not_shown_reason", r3);
        return zzgct.zzj(1, new Object[]{"dialog_not_shown_reason", r3}, null);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@CheckForNull Object r1) {
        if (get(r1) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(@CheckForNull Object r2) {
        return zzb().contains(r2);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return zzh();
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object r1) {
        return zzgbz.zzb(this, r1);
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract Object get(@CheckForNull Object r1);

    @Override // java.util.Map
    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object r1, @CheckForNull Object r2) {
        Object r3 = get(r1);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return r2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzgde.zza(zzh());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return zzi();
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object put(Object r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object r1) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int r0 = size();
        zzfzz.zza(r0, "size");
        StringBuilder r2 = new StringBuilder((int) Math.min(((long) r0) * 8, 1073741824));
        r2.append('{');
        Iterator r1 = entrySet().iterator();
        boolean r3 = true;
    L4:
        if (r1.hasNext() == false) goto L9;
        Map.Entry r4 = (Map.Entry) r1.next();
        if (r3 == true) goto L8;
        r2.append(", ");
    L8:
        r2.append(r4.getKey());
        r2.append('=');
        r2.append(r4.getValue());
        r3 = false;
        goto L4
    L9:
        r2.append('}');
        return r2.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return zzb();
    }

    abstract zzgax zza();

    public final zzgax zzb() {
        zzgax r0 = this.zzc;
        if (r0 != null) goto L6;
        zzgax r1 = zza();
        this.zzc = r1;
        return r1;
    L6:
        return r0;
    }

    abstract zzgbh zzf();

    abstract zzgbh zzg();

    public final zzgbh zzh() {
        zzgbh r0 = this.zza;
        if (r0 != null) goto L6;
        zzgbh r1 = zzf();
        this.zza = r1;
        return r1;
    L6:
        return r0;
    }

    public final zzgbh zzi() {
        zzgbh r0 = this.zzb;
        if (r0 != null) goto L6;
        zzgbh r1 = zzg();
        this.zzb = r1;
        return r1;
    L6:
        return r0;
    }
}
