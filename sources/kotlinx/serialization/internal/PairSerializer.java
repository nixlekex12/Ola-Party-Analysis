package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class PairSerializer<K, V> extends r0<K, V, Pair<? extends K, ? extends V>> {

    @NotNull
    private final kotlinx.serialization.descriptors.f c;

    public PairSerializer(@NotNull final kotlinx.serialization.c<K> r3, @NotNull final kotlinx.serialization.c<V> r4) {
        Intrinsics.checkNotNullParameter(r3, "keySerializer");
        Intrinsics.checkNotNullParameter(r4, "valueSerializer");
        super(r3, r4, null);
        this.c = SerialDescriptorsKt.b("kotlin.Pair", new kotlinx.serialization.descriptors.f[0], new PairSerializer$descriptor$1(r3, r4));
    }

    @Override // kotlinx.serialization.internal.r0
    public /* bridge */ /* synthetic */ Object a(Object r1) {
        return d((Pair) r1);
    }

    @Override // kotlinx.serialization.internal.r0
    public /* bridge */ /* synthetic */ Object b(Object r1) {
        return e((Pair) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.r0
    public /* bridge */ /* synthetic */ Object c(Object r1, Object r2) {
        return f(r1, r2);
    }

    protected K d(@NotNull Pair<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.getFirst();
    }

    protected V e(@NotNull Pair<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.getSecond();
    }

    @NotNull
    protected Pair<K, V> f(K r1, V r2) {
        return kotlin.o.a(r1, r2);
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.c;
    }
}
