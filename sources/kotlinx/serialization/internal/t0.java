package kotlinx.serialization.internal;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class t0<K, V> extends b1<K, V, Map<K, ? extends V>, LinkedHashMap<K, V>> {

    @NotNull
    private final kotlinx.serialization.descriptors.f c;

    public t0(@NotNull kotlinx.serialization.c<K> r2, @NotNull kotlinx.serialization.c<V> r3) {
        Intrinsics.checkNotNullParameter(r2, "kSerializer");
        Intrinsics.checkNotNullParameter(r3, "vSerializer");
        super(r2, r3, null);
        this.c = new s0(r2.getDescriptor(), r3.getDescriptor());
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object a() {
        return q();
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int b(Object r1) {
        return r((LinkedHashMap) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void c(Object r1, int r2) {
        s((LinkedHashMap) r1, r2);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Iterator d(Object r1) {
        return t((Map) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int e(Object r1) {
        return u((Map) r1);
    }

    @Override // kotlinx.serialization.internal.b1, kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.c;
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object k(Object r1) {
        return v((Map) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object l(Object r1) {
        return w((LinkedHashMap) r1);
    }

    @NotNull
    protected LinkedHashMap<K, V> q() {
        return new LinkedHashMap();
    }

    protected int r(@NotNull LinkedHashMap<K, V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.size() * 2;
    }

    protected void s(@NotNull LinkedHashMap<K, V> r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
    }

    @NotNull
    protected Iterator<Map.Entry<K, V>> t(@NotNull Map<K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.entrySet().iterator();
    }

    protected int u(@NotNull Map<K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.size();
    }

    @NotNull
    protected LinkedHashMap<K, V> v(@NotNull Map<K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof LinkedHashMap) == false) goto L5;
        LinkedHashMap<K, V> r0 = (LinkedHashMap) r2;
    L6:
        if (r0 == null) goto L8;
        return r0;
    L8:
        return new LinkedHashMap(r2);
    L5:
        r0 = null;
        goto L6
    }

    @NotNull
    protected Map<K, V> w(@NotNull LinkedHashMap<K, V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2;
    }
}
