package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SafeCollector_commonKt {
    @JvmName
    public static final void a(@NotNull final SafeCollector<?> r3, @NotNull CoroutineContext r4) {
        if (((Number) r4.fold(0, new SafeCollector_commonKt$checkContext$result$1(r3))).intValue() != r3.collectContextSize) goto L6;
        return;
    L6:
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + r3.collectContext + ",\n\t\tbut emission happened in " + r4 + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    @Nullable
    public static final l1 b(@Nullable l1 r1, @Nullable l1 r2) {
    L2:
        if (r1 == null) goto L3;
        if (r1 == r2) goto L6;
        if ((r1 instanceof z) == false) goto L9;
        r1 = r1.getParent();
        goto L2
    L9:
        return r1;
    L6:
        return r1;
    L3:
        return null;
    }
}
