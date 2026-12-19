package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ boolean a(Context r0, Intent r1, int r2, Executor r3, ServiceConnection r4) {
        return r0.bindService(r1, r2, r3, r4);
    }
}
