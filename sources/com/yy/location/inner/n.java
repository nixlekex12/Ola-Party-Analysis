package com.yy.location.inner;

import android.location.LocationManager;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class n {
    public static /* bridge */ /* synthetic */ void a(LocationManager r0, String r1, CancellationSignal r2, Executor r3, Consumer r4) {
        r0.getCurrentLocation(r1, r2, r3, r4);
    }
}
