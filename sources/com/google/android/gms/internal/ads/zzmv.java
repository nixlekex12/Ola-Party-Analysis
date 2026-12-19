package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzmv {

    @Nullable
    private final PowerManager zza;

    public zzmv(Context r2) {
        this.zza = (PowerManager) r2.getApplicationContext().getSystemService("power");
    }
}
