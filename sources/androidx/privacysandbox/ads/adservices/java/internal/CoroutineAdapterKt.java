package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.m;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class CoroutineAdapterKt {
    public static /* synthetic */ Object a(l0 r0, Object r1, CallbackToFutureAdapter.a r2) {
        return d(r0, r1, r2);
    }

    @NotNull
    public static final <T> m<T> b(@NotNull final l0<? extends T> r1, @Nullable final Object r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        m<T> r3 = CallbackToFutureAdapter.a(new a(r1, r2));
        Intrinsics.checkNotNullExpressionValue(r3, "getFuture { completer ->…        }\n    }\n    tag\n}");
        return r3;
    }

    public static /* synthetic */ m c(l0 r0, Object r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = "Deferred.asListenableFuture";
    L6:
        return b(r0, r1);
    }

    private static final Object d(final l0 r1, Object r2, final CallbackToFutureAdapter.a r3) {
        Intrinsics.checkNotNullParameter(r1, "$this_asListenableFuture");
        Intrinsics.checkNotNullParameter(r3, "completer");
        r1.j(new CoroutineAdapterKt$asListenableFuture$1$1(r3, r1));
        return r2;
    }
}
