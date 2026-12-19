package com.yy.appbase.util;

import android.os.Looper;
import androidx.annotation.MainThread;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 {

    @NotNull
    public static final h0 a = null;

    static {
        a = new h0();
    }

    private h0() {
    }

    @JvmStatic
    @MainThread
    public static final void a() {
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (Intrinsics.c(Looper.getMainLooper(), Looper.myLooper()) == false) goto L8;
        return;
    L8:
        throw new AssertionError("需要在ui线程执行");
    }
}
