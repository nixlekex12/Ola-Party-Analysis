package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.nonagon.util.logging.csi.CsiParamDefaults;
import com.google.android.gms.ads.nonagon.util.logging.csi.CsiUrlBuilder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvh extends zzdvk {
    private final CsiParamDefaults zzg;

    public zzdvh(Executor r1, com.google.android.gms.ads.internal.util.client.zzr r2, CsiParamDefaults r3, CsiUrlBuilder r4, Context r5) {
        super(r1, r2, r4, r5);
        this.zzg = r3;
        r3.set(this.zzb);
    }

    public final Map zza() {
        return new HashMap(this.zzb);
    }
}
