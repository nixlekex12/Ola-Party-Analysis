package com.google.android.libraries.places.internal;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
class zzaif extends AbstractMap {
    private final int zza;
    private List zzb;
    private Map zzc;
    private boolean zzd;
    private volatile zzaid zze;
    private Map zzf;

    /* synthetic */ zzaif(int r1, zzaie r2) {
        this.zza = r1;
        this.zzb = Collections.emptyList();
        this.zzc = Collections.emptyMap();
        this.zzf = Collections.emptyMap();
    }

    static /* bridge */ /* synthetic */ Object zzd(zzaif r0, int r1) {
        return r0.zzl(r1);
    }

    static /* bridge */ /* synthetic */ List zzf(zzaif r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ Map zzh(zzaif r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzi(zzaif r0) {
        r0.zzn();
    }

    private final int zzk(Comparable r5) {
        int r0 = this.zzb.size() - 1;
        int r1 = 0;
        if (r0 < 0) goto L11;
        int r2 = r5.compareTo(((zzahz) this.zzb.get(r0)).zza());
        if (r2 > 0) goto L7;
        if (r2 != 0) goto L11;
        return r0;
    L7:
        return -(r0 + 2);
    L11:
        if (r1 > r0) goto L19;
        int r3 = (r1 + r0) / 2;
        int r4 = r5.compareTo(((zzahz) this.zzb.get(r3)).zza());
        if (r4 < 0) goto L14;
        if (r4 <= 0) goto L17;
        r1 = r3 + 1;
        goto L11
    L17:
        return r3;
    L14:
        r0 = r3 - 1;
        goto L11
    L19:
        return -(r1 + 1);
    }

    private final Object zzl(int r6) {
        zzn();
        Object r7 = ((zzahz) this.zzb.remove(r6)).getValue();
        if (this.zzc.isEmpty() == true) goto L5;
        Iterator r0 = zzm().entrySet().iterator();
        List r1 = this.zzb;
        Map.Entry r3 = (Map.Entry) r0.next();
        r1.add(new zzahz(this, (Comparable) r3.getKey(), r3.getValue()));
        r0.remove();
    L5:
        return r7;
    }

    private final SortedMap zzm() {
        zzn();
        if (this.zzc.isEmpty() == false) goto L8;
        if ((this.zzc instanceof TreeMap) == true) goto L8;
        TreeMap r0 = new TreeMap();
        this.zzc = r0;
        this.zzf = r0.descendingMap();
    L8:
        return (SortedMap) this.zzc;
    }

    private final void zzn() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzn();
        if (this.zzb.isEmpty() == true) goto L6;
        this.zzb.clear();
    L6:
        if (this.zzc.isEmpty() == true) goto L9;
        this.zzc.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r2) {
        Comparable r3 = (Comparable) r2;
        if (zzk(r3) < 0) goto L5;
        return true;
    L5:
        if (this.zzc.containsKey(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.zze != null) goto L6;
        this.zze = new zzaid(this, null);
    L6:
        return this.zze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzaif) == false) goto L8;
        zzaif r9 = (zzaif) r8;
        int r1 = size();
        if (r1 == r9.size()) goto L12;
        return false;
    L12:
        int r2 = zzb();
        if (r2 != r9.zzb()) goto L25;
        int r4 = 0;
    L15:
        if (r4 >= r2) goto L20;
        if (zzg(r4).equals(r9.zzg(r4)) == false) goto L18;
        r4 = r4 + 1;
        goto L15
    L18:
        return false;
    L20:
        if (r2 == r1) goto L24;
        Object r0 = this.zzc;
        Object r10 = r9.zzc;
    L23:
        return r0.equals(r10);
    L24:
        return true;
    L25:
        r0 = entrySet();
        r10 = r9.entrySet();
        goto L23
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r2) {
        Comparable r3 = (Comparable) r2;
        int r0 = zzk(r3);
        if (r0 < 0) goto L7;
        return ((zzahz) this.zzb.get(r0)).getValue();
    L7:
        return this.zzc.get(r3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int r0 = zzb();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L6;
        r2 = r2 + ((zzahz) this.zzb.get(r1)).hashCode();
        r1 = r1 + 1;
        goto L3
    L6:
        if (this.zzc.size() > 0) goto L8;
        return r2;
    L8:
        return r2 + this.zzc.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object r1, Object r2) {
        return zze((Comparable) r1, r2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r2) {
        zzn();
        Comparable r3 = (Comparable) r2;
        int r0 = zzk(r3);
        if (r0 < 0) goto L7;
        return zzl(r0);
    L7:
        if (this.zzc.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.zzc.remove(r3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzb.size() + this.zzc.size();
    }

    public void zza() {
        if (this.zzd == false) goto L5;
        return;
    L5:
        if (this.zzc.isEmpty() == false) goto L7;
        Map r0 = Collections.emptyMap();
    L8:
        this.zzc = r0;
        if (this.zzf.isEmpty() == false) goto L11;
        Map r1 = Collections.emptyMap();
    L12:
        this.zzf = r1;
        this.zzd = true;
        return;
    L11:
        r1 = Collections.unmodifiableMap(this.zzf);
        goto L12
    L7:
        r0 = Collections.unmodifiableMap(this.zzc);
        goto L8
    }

    public final int zzb() {
        return this.zzb.size();
    }

    public final Iterable zzc() {
        if (this.zzc.isEmpty() == false) goto L6;
        return zzahy.zza();
    L6:
        return this.zzc.entrySet();
    }

    public final Object zze(Comparable r5, Object r6) {
        zzn();
        int r0 = zzk(r5);
        if (r0 >= 0) goto L5;
        zzn();
        if (this.zzb.isEmpty() == true) goto L9;
    L11:
        int r1 = -(r0 + 1);
        if (r1 >= this.zza) goto L14;
        int r2 = this.zzb.size();
        int r3 = this.zza;
        if (r2 != r3) goto L18;
        zzahz r4 = (zzahz) this.zzb.remove(r3 - 1);
        zzm().put(r4.zza(), r4.getValue());
    L18:
        this.zzb.add(r1, new zzahz(this, r5, r6));
        return null;
    L14:
        return zzm().put(r5, r6);
    L9:
        if ((this.zzb instanceof ArrayList) == true) goto L11;
        this.zzb = new ArrayList(this.zza);
        goto L11
    L5:
        return ((zzahz) this.zzb.get(r0)).setValue(r6);
    }

    public final Map.Entry zzg(int r2) {
        return (Map.Entry) this.zzb.get(r2);
    }

    public final boolean zzj() {
        return this.zzd;
    }
}
