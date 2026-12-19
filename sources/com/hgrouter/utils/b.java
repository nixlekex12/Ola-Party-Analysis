package com.hgrouter.utils;

import android.os.Looper;
import com.hgrouter.HgRouter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final int a(int r1) {
        return kotlin.math.a.b(HgRouter.a.d().getResources().getDisplayMetrics().density * r1);
    }

    public static final int b() {
        return HgRouter.a.d().getResources().getDisplayMetrics().widthPixels;
    }

    public static final boolean c() {
        return Intrinsics.c(Looper.myLooper(), Looper.getMainLooper());
    }
}
