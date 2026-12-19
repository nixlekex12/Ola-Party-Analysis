package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqi {
    private JSONObject zza;
    private final zzfqr zzb;

    public zzfqi(zzfqr r1) {
        this.zzb = r1;
    }

    @VisibleForTesting
    public final JSONObject zza() {
        return this.zza;
    }

    public final void zzb() {
        zzfqs r0 = new zzfqs(this);
        this.zzb.zzb(r0);
    }

    public final void zzc(JSONObject r8, HashSet r9, long r10) {
        zzfqt r6 = new zzfqt(this, r9, r8, r10);
        this.zzb.zzb(r6);
    }

    public final void zzd(JSONObject r8, HashSet r9, long r10) {
        zzfqu r6 = new zzfqu(this, r9, r8, r10);
        this.zzb.zzb(r6);
    }

    @VisibleForTesting
    public final void zze(JSONObject r1) {
        this.zza = r1;
    }
}
