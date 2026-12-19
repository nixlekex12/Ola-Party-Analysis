package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.ads.query.UpdateClickUrlCallback;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbvz extends zzbvu {
    final /* synthetic */ UpdateClickUrlCallback zza;

    zzbvz(zzbwd r1, UpdateClickUrlCallback r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final void zze(String r2) {
        this.zza.onFailure(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final void zzf(List r2) {
        Uri r3 = (Uri) r2.get(0);
        this.zza.onSuccess(r3);
    }
}
