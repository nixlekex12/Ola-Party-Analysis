package kotlin.jvm.internal;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h {
    @NotNull
    public static final <T> Iterator<T> a(@NotNull T[] r1) {
        Intrinsics.checkNotNullParameter(r1, "array");
        return new g(r1);
    }
}
