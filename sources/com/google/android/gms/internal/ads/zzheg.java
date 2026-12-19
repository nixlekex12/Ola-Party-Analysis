package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzheg implements Map.Entry, Comparable {
    final /* synthetic */ zzhem zza;
    private final Comparable zzb;
    private Object zzc;

    zzheg(zzhem r1, Comparable r2, Object r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    private static final boolean zzb(Object r0, Object r1) {
        if (r0 != null) goto L8;
        if (r1 == null) goto L5;
        return false;
    L5:
        return true;
    L8:
        return r0.equals(r1);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r2) {
        Comparable r3 = ((zzheg) r2).zzb;
        return this.zzb.compareTo(r3);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Map.Entry) == true) goto L8;
        return false;
    L8:
        Map.Entry r6 = (Map.Entry) r5;
        if (zzb(this.zzb, r6.getKey()) == true) goto L11;
    L13:
        return false;
    L11:
        if (zzb(this.zzc, r6.getValue()) == false) goto L13;
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.zzb;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.zzc;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable r0 = this.zzb;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        Object r3 = this.zzc;
        if (r3 == null) goto L11;
        r1 = r3.hashCode();
    L11:
        return r2 ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r2) {
        zzhem.zzi(this.zza);
        Object r0 = this.zzc;
        this.zzc = r2;
        return r0;
    }

    public final String toString() {
        return String.valueOf(this.zzb) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(this.zzc);
    }

    public final Comparable zza() {
        return this.zzb;
    }
}
