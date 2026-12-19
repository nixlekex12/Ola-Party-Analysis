package androidx.core.os;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @RequiresApi
    private static class a {
        public static Handler a(Looper r0) {
            return androidx.arch.core.executor.b.a(r0);
        }
    }

    @NonNull
    public static Handler a(@NonNull Looper r7) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return (Handler) Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{r7, null, Boolean.TRUE});
    L23:
        e = e;
    L24:
        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
        return new Handler(r7);
    L21:
        e = e;
    L19:
        e = e;
    L8:
        e = move-exception;
        Throwable r8 = e.getCause();
        if ((r8 instanceof RuntimeException) == true) goto L18;
        if ((r8 instanceof Error) == false) goto L16;
        throw ((Error) r8);
    L16:
        throw new RuntimeException(r8);
    L18:
        throw ((RuntimeException) r8);
    L5:
        return a.a(r7);
    }
}
