package com.google.android.play.core.splitcompat;

import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd {

    @Nullable
    private static ThreadPoolExecutor zza;

    public static Executor zza() {
        if (zza != null) goto L6;
        g r0 = new g(1, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzc(), "\u200bcom.google.android.play.core.splitcompat.zzd", "com.google.android.play.core.splitcompat.zzd#zza");
        zza = r0;
        r0.allowCoreThreadTimeOut(true);
    L6:
        return zza;
    }
}
