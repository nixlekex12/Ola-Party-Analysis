package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3430Kx {
    public static Intent A00(Context r0, BroadcastReceiver r1, IntentFilter r2) {
        return r0.registerReceiver(r1, r2);
    }
}
