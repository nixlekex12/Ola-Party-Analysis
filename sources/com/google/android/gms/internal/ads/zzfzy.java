package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzfzy implements zzgca {

    @CheckForNull
    private transient Set zza;

    @CheckForNull
    private transient Collection zzb;

    @CheckForNull
    private transient Map zzc;

    zzfzy() {
    }

    public final boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L5;
        return true;
    L5:
        if ((r2 instanceof zzgca) == true) goto L9;
        return false;
    L9:
        return zzs().equals(((zzgca) r2).zzs());
    }

    public final int hashCode() {
        return zzs().hashCode();
    }

    public final String toString() {
        return zzs().toString();
    }

    abstract Collection zzf();

    Iterator zzg() {
        throw null;
    }

    abstract Map zzj();

    abstract Set zzl();

    @Override // com.google.android.gms.internal.ads.zzgca
    public boolean zzq(Object r1, Object r2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    public final Collection zzr() {
        Collection r0 = this.zzb;
        if (r0 != null) goto L6;
        Collection r1 = zzf();
        this.zzb = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    public final Map zzs() {
        Map r0 = this.zzc;
        if (r0 != null) goto L6;
        Map r1 = zzj();
        this.zzc = r1;
        return r1;
    L6:
        return r0;
    }

    public final Set zzt() {
        Set r0 = this.zza;
        if (r0 != null) goto L6;
        Set r1 = zzl();
        this.zza = r1;
        return r1;
    L6:
        return r0;
    }
}
