package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzca extends ContentObserver {
    zzca(Handler r1) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r2) {
        zzcb.zzb().set(true);
    }
}
