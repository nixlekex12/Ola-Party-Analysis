package kotlinx.serialization.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class MapEntrySerializer<K, V> extends r0<K, V, Map.Entry<? extends K, ? extends V>> {

    @NotNull
    private final kotlinx.serialization.descriptors.f c;

    @Metadata
    private static final class a<K, V> implements Map.Entry<K, V>, kotlin.jvm.internal.markers.a {
        private final K a;
        private final V b;

        public a(K r1, V r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(getKey(), r6.getKey()) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(getValue(), r6.getValue()) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int r1 = 0;
            if (getKey() != null) goto L5;
            int r0 = 0;
        L6:
            int r2 = r0 * 31;
            if (getValue() == null) goto L11;
            r1 = getValue().hashCode();
        L11:
            return r2 + r1;
        L5:
            r0 = getKey().hashCode();
            goto L6
        }

        @Override // java.util.Map.Entry
        public V setValue(V r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @NotNull
        public String toString() {
            return "MapEntry(key=" + getKey() + ", value=" + getValue() + ')';
        }
    }

    public MapEntrySerializer(@NotNull final kotlinx.serialization.c<K> r4, @NotNull final kotlinx.serialization.c<V> r5) {
        Intrinsics.checkNotNullParameter(r4, "keySerializer");
        Intrinsics.checkNotNullParameter(r5, "valueSerializer");
        super(r4, r5, null);
        this.c = SerialDescriptorsKt.c("kotlin.collections.Map.Entry", kotlinx.serialization.descriptors.i.c.a, new kotlinx.serialization.descriptors.f[0], new MapEntrySerializer$descriptor$1(r4, r5));
    }

    @Override // kotlinx.serialization.internal.r0
    public /* bridge */ /* synthetic */ Object a(Object r1) {
        return d((Map.Entry) r1);
    }

    @Override // kotlinx.serialization.internal.r0
    public /* bridge */ /* synthetic */ Object b(Object r1) {
        return e((Map.Entry) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.r0
    public /* bridge */ /* synthetic */ Object c(Object r1, Object r2) {
        return f(r1, r2);
    }

    protected K d(@NotNull Map.Entry<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.getKey();
    }

    protected V e(@NotNull Map.Entry<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.getValue();
    }

    @NotNull
    protected Map.Entry<K, V> f(K r2, V r3) {
        return new a(r2, r3);
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.c;
    }
}
