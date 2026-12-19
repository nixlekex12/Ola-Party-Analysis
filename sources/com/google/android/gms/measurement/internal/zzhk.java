package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
final class zzhk implements zzes {
    final /* synthetic */ zzgi zza;

    zzhk(zzhl r1, zzgi r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.measurement.internal.zzes
    public final boolean zza() {
        if (this.zza.zzL() == true) goto L5;
        return false;
    L5:
        if (Log.isLoggable(this.zza.zzaz().zzq(), 3) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
