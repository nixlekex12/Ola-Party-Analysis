package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzmw {

    @Nullable
    private final WifiManager zza;

    public zzmw(Context r2) {
        this.zza = (WifiManager) r2.getApplicationContext().getSystemService("wifi");
    }
}
