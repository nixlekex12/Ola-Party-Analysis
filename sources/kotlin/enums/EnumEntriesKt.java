package kotlin.enums;

import kotlin.ExperimentalStdlibApi;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class EnumEntriesKt {
    @SinceKotlin
    @ExperimentalStdlibApi
    @NotNull
    @PublishedApi
    public static final <E extends Enum<E>> a<E> a(@NotNull final E[] r2) {
        Intrinsics.checkNotNullParameter(r2, "entries");
        EnumEntriesList r0 = new EnumEntriesList(new EnumEntriesKt$enumEntries$1(r2));
        r0.size();
        return r0;
    }
}
