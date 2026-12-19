package kotlinx.serialization.internal;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public abstract class v<E, C extends Collection<? extends E>, B> extends u<E, C, B> {
    public v(@NotNull kotlinx.serialization.c<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        super(r2, null);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Iterator d(Object r1) {
        return o((Collection) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return p((Collection) r1);
    }

    @NotNull
    protected Iterator<E> o(@NotNull C r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.iterator();
    }

    protected int p(@NotNull C r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.size();
    }
}
