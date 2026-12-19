package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.m2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class n<E> implements m2 {

    @JvmField
    @NotNull
    public final kotlinx.coroutines.m<g<? extends E>> a;

    /* JADX WARN: Multi-variable type inference failed */
    public n(@NotNull kotlinx.coroutines.m<? super g<? extends E>> r1) {
        this.a = r1;
    }

    @Override // kotlinx.coroutines.m2
    public void b(@NotNull a0<?> r2, int r3) {
        this.a.b(r2, r3);
    }
}
