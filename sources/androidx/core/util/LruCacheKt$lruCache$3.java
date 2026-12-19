package androidx.core.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class LruCacheKt$lruCache$3 extends Lambda implements o {
    public static final LruCacheKt$lruCache$3 INSTANCE = null;

    static {
        INSTANCE = new LruCacheKt$lruCache$3();
    }

    public LruCacheKt$lruCache$3() {
        super(4);
    }

    @Override // kotlin.jvm.functions.o
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
        invoke(((Boolean) r1).booleanValue(), r2, r3, r4);
        return Unit.a;
    }

    public final void invoke(boolean r1, @NotNull Object r2, @NotNull Object r3, @Nullable Object r4) {
        Intrinsics.checkNotNullParameter(r2, "<anonymous parameter 1>");
        Intrinsics.checkNotNullParameter(r3, "<anonymous parameter 2>");
    }
}
