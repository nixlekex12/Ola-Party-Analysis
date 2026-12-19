package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbwc {

    @Nonnull
    private View zza;
    private final Map zzb;

    public zzbwc() {
        this.zzb = new HashMap();
    }

    static /* bridge */ /* synthetic */ View zza(zzbwc r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Map zzd(zzbwc r0) {
        return r0.zzb;
    }

    public final zzbwc zzb(View r1) {
        this.zza = r1;
        return this;
    }

    public final zzbwc zzc(Map r5) {
        this.zzb.clear();
        Iterator r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        Map.Entry r0 = (Map.Entry) r6.next();
        View r1 = (View) r0.getValue();
        if (r1 == null) goto L4;
        this.zzb.put((String) r0.getKey(), new WeakReference(r1));
        goto L4
    L8:
        return this;
    }
}
