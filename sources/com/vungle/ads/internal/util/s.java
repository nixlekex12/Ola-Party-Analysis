package com.vungle.ads.internal.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class s {

    @NotNull
    public static final s INSTANCE = null;

    @NotNull
    private static final Handler UI_HANDLER = null;

    @Nullable
    private static Executor uiExecutor;

    static {
        INSTANCE = new s();
        UI_HANDLER = new Handler(Looper.getMainLooper());
    }

    private s() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getUiExecutor$vungle_ads_release$annotations() {
    }

    @Nullable
    public final Executor getUiExecutor$vungle_ads_release() {
        return uiExecutor;
    }

    public final boolean isMainThread() {
        Looper r0 = Looper.getMainLooper();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT >= 23) goto L8;
        Looper r2 = Looper.myLooper();
        if (r2 != null) goto L12;
        return false;
    L12:
        if (Intrinsics.c(r0.getThread(), r2.getThread()) == false) goto L16;
        return true;
    L16:
        return false;
    L8:
        return com.snapchat.kit.sdk.util.a.a(r0);
    }

    public final void runOnUiThread(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        if (isMainThread() == false) goto L5;
        r2.run();
        return;
    L5:
        Executor r0 = uiExecutor;
        if (r0 == null) goto L9;
        if (r0 == null) goto L12;
        r0.execute(r2);
        return;
    L12:
        return;
    L9:
        UI_HANDLER.post(r2);
    }

    public final void setUiExecutor$vungle_ads_release(@Nullable Executor r1) {
        uiExecutor = r1;
    }
}
