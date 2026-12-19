package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgqk {
    private final Map zza;
    private final List zzb;
    private final zzgqi zzc;
    private final Class zzd;
    private final zzgtk zze;

    /* synthetic */ zzgqk(Map r1, List r2, zzgqi r3, zzgtk r4, Class r5, zzgqj r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r5;
        this.zze = r4;
    }

    public static zzgqg zza(Class r2) {
        return new zzgqg(r2, null);
    }

    @Nullable
    public final zzgqi zzb() {
        return this.zzc;
    }

    public final zzgtk zzc() {
        return this.zze;
    }

    public final Class zzd() {
        return this.zzd;
    }

    public final Collection zze() {
        return this.zza.values();
    }

    public final List zzf(byte[] r2) {
        List r3 = (List) this.zza.get(zzgze.zzb(r2));
        if (r3 == null) goto L6;
        return r3;
    L6:
        return Collections.emptyList();
    }

    public final boolean zzg() {
        if (this.zze.zza().isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }
}
