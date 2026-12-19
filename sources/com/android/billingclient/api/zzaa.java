package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzb;

/* JADX INFO: loaded from: classes.dex */
final class zzaa extends ResultReceiver {
    final /* synthetic */ j zza;

    zzaa(e r1, Handler r2, j r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int r2, @Nullable Bundle r3) {
        this.zza.a(zzb.zze(r3, "BillingClient"));
    }
}
