package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i1 {
    public static /* bridge */ /* synthetic */ Intent a(Context r0, BroadcastReceiver r1, IntentFilter r2, int r3) {
        return r0.registerReceiver(r1, r2, r3);
    }
}
