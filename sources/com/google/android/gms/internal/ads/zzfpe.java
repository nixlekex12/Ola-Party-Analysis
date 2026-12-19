package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpe {
    private static final zzfpe zza = null;
    private final ArrayList zzb;
    private final ArrayList zzc;

    static {
        zza = new zzfpe();
    }

    private zzfpe() {
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    public static zzfpe zza() {
        return zza;
    }

    public final Collection zzb() {
        return Collections.unmodifiableCollection(this.zzc);
    }

    public final Collection zzc() {
        return Collections.unmodifiableCollection(this.zzb);
    }

    public final void zzd(zzfon r2) {
        this.zzb.add(r2);
    }

    public final void zze(zzfon r3) {
        ArrayList r0 = this.zzb;
        boolean r1 = zzg();
        r0.remove(r3);
        this.zzc.remove(r3);
        if (r1 == true) goto L5;
        return;
    L5:
        if (zzg() == true) goto L9;
        zzfpm.zzb().zzg();
        return;
    }

    public final void zzf(zzfon r3) {
        ArrayList r0 = this.zzc;
        boolean r1 = zzg();
        r0.add(r3);
        if (r1 == true) goto L6;
        zzfpm.zzb().zzf();
        return;
    }

    public final boolean zzg() {
        if (this.zzc.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }
}
