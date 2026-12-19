package androidx.emoji2.text;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class b {

    @RequiresApi
    static class a {
        @DoNotInline
        public static Handler a(Looper r0) {
            return androidx.arch.core.executor.b.a(r0);
        }
    }

    public static /* synthetic */ Thread a(String r0, Runnable r1) {
        return c(r0, r1);
    }

    static ThreadPoolExecutor b(@NonNull final String r10) {
        ThreadFactory r7 = new androidx.emoji2.text.a(r10);
        com.yy.base.taskexecutor.hook.g r11 = new com.yy.base.taskexecutor.hook.g(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), r7, "\u200bandroidx.emoji2.text.ConcurrencyHelpers", "androidx.emoji2.text.ConcurrencyHelpers#createBackgroundPriorityExecutor");
        r11.allowCoreThreadTimeOut(true);
        return r11;
    }

    private static /* synthetic */ Thread c(String r3, Runnable r4) {
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, r3, "\u200bandroidx.emoji2.text.ConcurrencyHelpers", "androidx.emoji2.text.ConcurrencyHelpers#lambda$createBackgroundPriorityExecutor$0");
        r0.setPriority(10);
        return r0;
    }

    static Handler d() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return a.a(Looper.getMainLooper());
    L7:
        return new Handler(Looper.getMainLooper());
    }
}
