package com.google.android.libraries.places.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzle {
    private static final zzli zza = null;
    private static final zzlh zzb = null;
    private final Map zzc;
    private final Map zzd;
    private final zzli zze;
    private zzlh zzf;

    static {
        zza = new zzlb();
        zzb = new zzlc();
    }

    /* synthetic */ zzle(zzli r1, zzld r2) {
        this.zzc = new HashMap();
        this.zzd = new HashMap();
        this.zzf = null;
        this.zze = r1;
    }

    static /* bridge */ /* synthetic */ zzlh zzb(zzle r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzli zzc(zzle r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ Map zze(zzle r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ Map zzf(zzle r0) {
        return r0.zzc;
    }

    public final zzle zza(zzlh r1) {
        this.zzf = r1;
        return this;
    }

    public final zzlj zzd() {
        return new zzlg(this, null);
    }

    final void zzg(zzkv r3) {
        zzms.zza(r3, "key");
        if (r3.zzb() == false) goto L11;
        Object r1 = zzb;
        zzms.zza(r3, "key");
        if (r3.zzb() == false) goto L10;
        this.zzc.remove(r3);
        Map r0 = this.zzd;
    L7:
        r0.put(r3, r1);
        return;
    L10:
        throw new IllegalArgumentException("key must be repeating");
    L11:
        r1 = zza;
        zzms.zza(r3, "key");
        this.zzd.remove(r3);
        r0 = this.zzc;
        goto L7
    }
}
