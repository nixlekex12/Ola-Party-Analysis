package co.touchlab.stately.isolate;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class IsoStateKt {

    @NotNull
    private static final b a = null;

    static {
        a = new b();
    }

    @NotNull
    public static final <T> e<T> a(@Nullable final f r1, @NotNull final Function0<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "producer");
        if (r1 != null) goto L6;
        r1 = a;
    L6:
        return (e) r1.a(new IsoStateKt$createState$1(r2, r1));
    }
}
