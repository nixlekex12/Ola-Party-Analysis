package com.yy.base.utils;

import android.os.StrictMode;
import android.os.StrictMode$OnVmViolationListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m1 {
    public static /* bridge */ /* synthetic */ StrictMode.VmPolicy.Builder a(StrictMode.VmPolicy.Builder r0, Executor r1, StrictMode$OnVmViolationListener r2) {
        return r0.penaltyListener(r1, r2);
    }
}
