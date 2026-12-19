package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgby extends AbstractMap {

    @CheckForNull
    private transient Set zza;

    @CheckForNull
    private transient Set zzb;

    @CheckForNull
    private transient Collection zzc;

    zzgby() {
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set r0 = this.zza;
        if (r0 != null) goto L6;
        Set r1 = zzb();
        this.zza = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set r0 = this.zzb;
        if (r0 != null) goto L6;
        Set r1 = zze();
        this.zzb = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection r0 = this.zzc;
        if (r0 != null) goto L6;
        zzgbx r1 = new zzgbx(this);
        this.zzc = r1;
        return r1;
    L6:
        return r0;
    }

    abstract Set zzb();

    Set zze() {
        return new zzgbw(this);
    }
}
