package com.google.android.gms.internal.ads;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o {
    public static /* bridge */ /* synthetic */ void a(TelephonyManager r0, Executor r1, TelephonyCallback r2) {
        r0.registerTelephonyCallback(r1, r2);
    }
}
