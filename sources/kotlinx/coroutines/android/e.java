package kotlinx.coroutines.android;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.Constructor;
import kotlin.Result;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class e {

    @JvmField
    @Nullable
    public static final d a = null;

    @Nullable
    private static volatile Choreographer choreographer;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object r0 = null;
        Object[] r1 = 0;
        Object[] r2 = 0;
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L5
        Object[] r4 = r2 == true ? 1 : 0;
        Object r5 = Result.m826constructorimpl(new HandlerContext(a(Looper.getMainLooper(), true), r4, 2, r1 == true ? 1 : 0));     // Catch: Throwable -> L5
    L8:
        if (Result.m832isFailureimpl(r5) == true) goto L11;
        r0 = r5;
    L11:
        a = (d) r0;
        return;
    L5:
        th = move-exception;
        Result.a r6 = Result.Companion;
        r5 = Result.m826constructorimpl(n.a(th));
        goto L8
    }

    @VisibleForTesting
    @NotNull
    public static final Handler a(@NotNull Looper r7, boolean r8) {
        if (r8 == false) goto L13;
        if (Build.VERSION.SDK_INT < 28) goto L14;
        Object r9 = Handler.class.getDeclaredMethod("createAsync", new Class[]{Looper.class}).invoke(null, new Object[]{r7});
        Intrinsics.f(r9, "null cannot be cast to non-null type android.os.Handler");
    L7:
        return (Handler) r9;
    L14:
        Constructor r10 = Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE});     // Catch: NoSuchMethodException -> L10
        r9 = r10.newInstance(new Object[]{r7, null, Boolean.TRUE});
    L11:
        return new Handler(r7);
    L13:
        return new Handler(r7);
    }
}
