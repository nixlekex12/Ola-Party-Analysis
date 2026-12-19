package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhcy extends LinkedHashMap {
    private static final zzhcy zza = null;
    private boolean zzb;

    static {
        zzhcy r0 = new zzhcy();
        zza = r0;
        r0.zzb = false;
    }

    private zzhcy() {
        this.zzb = true;
    }

    private zzhcy(Map r1) {
        super(r1);
        this.zzb = true;
    }

    public static zzhcy zza() {
        return zza;
    }

    private static int zzf(Object r2) {
        if ((r2 instanceof byte[]) == false) goto L9;
        byte[] r3 = (byte[]) r2;
        byte[] r1 = zzhcb.zzd;
        int r4 = r3.length;
        int r5 = zzhcb.zzb(r4, r3, 0, r4);
        if (r5 != 0) goto L14;
        return 1;
    L14:
        return r5;
    L9:
        if ((r2 instanceof zzhbs) == true) goto L13;
        return r2.hashCode();
    L13:
        throw new UnsupportedOperationException();
    }

    private final void zzg() {
        if (this.zzb == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzg();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (isEmpty() == false) goto L6;
        return Collections.emptySet();
    L6:
        return super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r5) {
        if ((r5 instanceof Map) == false) goto L25;
        Map r6 = (Map) r5;
        if (this != r6) goto L8;
        return true;
    L8:
        if (size() != r6.size()) goto L34;
        Iterator r0 = entrySet().iterator();
    L12:
        if (r0.hasNext() == false) goto L33;
        Map.Entry r1 = (Map.Entry) r0.next();
        if (r6.containsKey(r1.getKey()) == false) goto L36;
        Object r2 = r1.getValue();
        Object r3 = r6.get(r1.getKey());
        if ((r2 instanceof byte[]) == true) goto L18;
    L20:
        boolean r4 = r2.equals(r3);
    L21:
        if (r4 == true) goto L12;
        return false;
    L18:
        if ((r3 instanceof byte[]) == false) goto L20;
        r4 = Arrays.equals((byte[]) r2, (byte[]) r3);
        goto L21
    L36:
        return false;
    L33:
        return true;
    L34:
        return false;
    L25:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator r0 = entrySet().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry r2 = (Map.Entry) r0.next();
        int r3 = zzf(r2.getKey());
        r1 = r1 + (zzf(r2.getValue()) ^ r3);
        goto L4
    L6:
        return r1;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object r2, Object r3) {
        zzg();
        byte[] r0 = zzhcb.zzd;
        r2.getClass();
        r3.getClass();
        return super.put(r2, r3);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map r4) {
        zzg();
        Iterator r0 = r4.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Object r1 = r0.next();
        byte[] r2 = zzhcb.zzd;
        r1.getClass();
        r4.get(r1).getClass();
        goto L4
    L6:
        super.putAll(r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object r1) {
        zzg();
        return super.remove(r1);
    }

    public final zzhcy zzb() {
        if (isEmpty() == false) goto L6;
        return new zzhcy();
    L6:
        return new zzhcy(this);
    }

    public final void zzc() {
        this.zzb = false;
    }

    public final void zzd(zzhcy r2) {
        zzg();
        if (r2.isEmpty() == true) goto L6;
        putAll(r2);
        return;
    }

    public final boolean zze() {
        return this.zzb;
    }
}
