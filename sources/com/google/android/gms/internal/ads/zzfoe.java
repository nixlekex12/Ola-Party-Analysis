package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfoe {
    private final Context zza;
    private final Executor zzb;
    private final com.google.android.gms.ads.internal.util.client.zzr zzc;
    private final zzfmq zzd;

    zzfoe(Context r1, Executor r2, com.google.android.gms.ads.internal.util.client.zzr r3, zzfmq r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    final /* synthetic */ void zza(String r2) {
        this.zzc.zza(r2);
    }

    final /* synthetic */ void zzb(String r3, zzfmn r4) {
        zzfmc r0 = zzfmb.zza(this.zza, zzfmu.zzF);
        r0.zzj();
        r0.zzh(this.zzc.zza(r3));
        if (r4 != null) goto L6;
        this.zzd.zzb(r0.zzn());
        return;
    L6:
        r4.zza(r0);
        r4.zzi();
    }

    public final void zzc(final String r3, @Nullable final zzfmn r4) {
        if (zzfmq.zza() == true) goto L5;
    L9:
        this.zzb.execute(new zzfoc(this, r3));
        return;
    L5:
        if (((Boolean) zzbgd.zzd.zze()).booleanValue() == false) goto L9;
        this.zzb.execute(new zzfod(this, r3, r4));
    }

    public final void zzd(List r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        zzc((String) r4.next(), null);
        goto L4
    }
}
