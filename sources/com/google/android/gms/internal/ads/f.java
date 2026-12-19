package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;
import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f {
    public static /* bridge */ /* synthetic */ void a(AppOpsManager r0, String[] r1, Executor r2, AppOpsManager$OnOpActiveChangedListener r3) {
        r0.startWatchingActive(r1, r2, r3);
    }
}
