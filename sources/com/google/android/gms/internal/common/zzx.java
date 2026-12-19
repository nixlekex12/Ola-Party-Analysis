package com.google.android.gms.internal.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes3.dex */
@NullMarked
public final class zzx {
    private final zzo zza;
    private final boolean zzb;
    private final zzu zzc;

    private zzx(zzu r1, boolean r2, zzo r3, int r4) {
        this.zzc = r1;
        this.zzb = r2;
        this.zza = r3;
    }

    static /* bridge */ /* synthetic */ zzo zza(zzx r0) {
        return r0.zza;
    }

    public static zzx zzc(zzo r4) {
        return new zzx(new zzu(r4), false, zzn.zza, Integer.MAX_VALUE);
    }

    static /* bridge */ /* synthetic */ Iterator zze(zzx r0, CharSequence r1) {
        return r0.zzh(r1);
    }

    static /* bridge */ /* synthetic */ boolean zzg(zzx r0) {
        return r0.zzb;
    }

    private final Iterator zzh(CharSequence r3) {
        return new zzt(this.zzc, this, r3);
    }

    public final zzx zzb() {
        zzo r0 = this.zza;
        return new zzx(this.zzc, true, r0, Integer.MAX_VALUE);
    }

    public final Iterable zzd(CharSequence r2) {
        return new zzv(this, r2);
    }

    public final List zzf(CharSequence r3) {
        r3.getClass();
        Iterator r4 = zzh(r3);
        ArrayList r0 = new ArrayList();
    L4:
        if (r4.hasNext() == false) goto L7;
        r0.add((String) r4.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r0);
    }
}
