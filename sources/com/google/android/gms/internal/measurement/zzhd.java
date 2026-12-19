package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzhd extends ContentObserver {
    final /* synthetic */ zzhe zza;

    zzhd(zzhe r1, Handler r2) {
        this.zza = r1;
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r1) {
        this.zza.zzf();
    }
}
