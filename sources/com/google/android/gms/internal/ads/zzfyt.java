package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfyt {
    private final zzfxr zza;
    private final zzfys zzb;

    private zzfyt(zzfys r2) {
        zzfxr r0 = zzfxq.zza;
        this.zzb = r2;
        this.zza = r0;
    }

    static /* bridge */ /* synthetic */ zzfxr zza(zzfyt r0) {
        return r0.zza;
    }

    public static zzfyt zzb(int r2) {
        return new zzfyt(new zzfyp(4000));
    }

    public static zzfyt zzc(zzfxr r2) {
        return new zzfyt(new zzfyn(r2));
    }

    static /* bridge */ /* synthetic */ Iterator zze(zzfyt r0, CharSequence r1) {
        return r0.zzg(r1);
    }

    private final Iterator zzg(CharSequence r2) {
        return this.zzb.zza(this, r2);
    }

    public final Iterable zzd(CharSequence r2) {
        r2.getClass();
        return new zzfyq(this, r2);
    }

    public final List zzf(CharSequence r3) {
        r3.getClass();
        Iterator r4 = zzg(r3);
        ArrayList r0 = new ArrayList();
    L4:
        if (r4.hasNext() == false) goto L7;
        r0.add((String) r4.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r0);
    }
}
