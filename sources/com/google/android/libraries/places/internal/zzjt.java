package com.google.android.libraries.places.internal;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzjt implements Map, Serializable {

    @CheckForNull
    private transient zzju zza;

    @CheckForNull
    private transient zzju zzb;

    @CheckForNull
    private transient zzjn zzc;

    zzjt() {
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
        return zze();
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object r2) {
        if (this != r2) goto L5;
        return true;
    L5:
        if ((r2 instanceof Map) == true) goto L9;
        return false;
    L9:
        return entrySet().equals(((Map) r2).entrySet());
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
        return zzkk.zza(zze());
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
        zzju r0 = this.zzb;
        if (r0 != null) goto L6;
        zzju r1 = zzd();
        this.zzb = r1;
        return r1;
    L6:
        return r0;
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
        if (r0 < 0) goto L14;
        StringBuilder r2 = new StringBuilder((int) Math.min(((long) r0) * 8, 1073741824));
        r2.append('{');
        Iterator r1 = entrySet().iterator();
        boolean r3 = true;
    L6:
        if (r1.hasNext() == false) goto L11;
        Map.Entry r4 = (Map.Entry) r1.next();
        if (r3 == true) goto L10;
        r2.append(", ");
    L10:
        r2.append(r4.getKey());
        r2.append('=');
        r2.append(r4.getValue());
        r3 = false;
        goto L6
    L11:
        r2.append('}');
        return r2.toString();
    L14:
        throw new IllegalArgumentException("size cannot be negative but was: " + r0);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return zzb();
    }

    abstract zzjn zza();

    public final zzjn zzb() {
        zzjn r0 = this.zzc;
        if (r0 != null) goto L6;
        zzjn r1 = zza();
        this.zzc = r1;
        return r1;
    L6:
        return r0;
    }

    abstract zzju zzc();

    abstract zzju zzd();

    public final zzju zze() {
        zzju r0 = this.zza;
        if (r0 != null) goto L6;
        zzju r1 = zzc();
        this.zza = r1;
        return r1;
    L6:
        return r0;
    }
}
