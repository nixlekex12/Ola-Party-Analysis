package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgas extends zzgat implements Map {
    protected zzgas() {
    }

    @Override // java.util.Map
    public final void clear() {
        zzb().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(@CheckForNull Object r2) {
        return zzb().containsKey(r2);
    }

    @Override // java.util.Map
    public boolean containsValue(@CheckForNull Object r2) {
        return zzb().containsValue(r2);
    }

    @Override // java.util.Map
    public Set entrySet() {
        return zzb().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L4;
        return true;
    L4:
        if (zzb().equals(r2) == true) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object r2) {
        return zzb().get(r2);
    }

    @Override // java.util.Map
    public int hashCode() {
        return zzb().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return zzb().isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        return zzb().keySet();
    }

    @Override // java.util.Map
    @CheckForNull
    public final Object put(Object r2, Object r3) {
        return zzb().put(r2, r3);
    }

    @Override // java.util.Map
    public final void putAll(Map r2) {
        zzb().putAll(r2);
    }

    @Override // java.util.Map
    @CheckForNull
    public final Object remove(@CheckForNull Object r2) {
        return zzb().remove(r2);
    }

    @Override // java.util.Map
    public int size() {
        return zzb().size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return zzb().values();
    }

    @Override // com.google.android.gms.internal.ads.zzgat
    protected /* bridge */ /* synthetic */ Object zza() {
        throw null;
    }

    protected abstract Map zzb();

    protected final int zzc() {
        return zzgde.zza(entrySet());
    }

    protected final boolean zzd(@CheckForNull Object r5) {
        zzgbu r1 = new zzgbu(entrySet().iterator());
        if (r5 != null) goto L11;
    L5:
        if (r1.hasNext() == false) goto L9;
        if (r1.next() != null) goto L5;
        return true;
    L9:
        return false;
    L11:
        if (r1.hasNext() == false) goto L9;
        if (r5.equals(r1.next()) == false) goto L11;
        return true;
    }

    protected final boolean zze(@CheckForNull Object r1) {
        return zzgbz.zzb(this, r1);
    }
}
