package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzhl extends ContentObserver {
    zzhl(zzhm r1, Handler r2) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r1) {
        zzhy.zzd();
    }
}
