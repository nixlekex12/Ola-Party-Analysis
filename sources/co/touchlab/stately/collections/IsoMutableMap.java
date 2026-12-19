package co.touchlab.stately.collections;

import co.touchlab.stately.isolate.IsoStateKt;
import co.touchlab.stately.isolate.IsolateState;
import co.touchlab.stately.isolate.f;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public class IsoMutableMap<K, V> extends IsolateState<Map<K, V>> implements Map<K, V>, e {
    public IsoMutableMap(@Nullable f r2, @NotNull Function0<? extends Map<K, V>> r3) {
        Intrinsics.checkNotNullParameter(r3, "producer");
        super(IsoStateKt.a(r2, r3));
    }

    public /* synthetic */ IsoMutableMap(f r1, Function0 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = AnonymousClass1.INSTANCE;
    L8:
        this(r1, r2);
    }

    @Override // java.util.Map
    public void clear() {
        a(C29111.INSTANCE);
    }

    @Override // java.util.Map
    public boolean containsKey(final Object r2) {
        return ((Boolean) a(new C29121(r2))).booleanValue();
    }

    @Override // java.util.Map
    public boolean containsValue(final Object r2) {
        return ((Boolean) a(new C29131(r2))).booleanValue();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return g();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable final Object r2) {
        return ((Boolean) a(new C29141(r2))).booleanValue();
    }

    @NotNull
    public Set<Map.Entry<K, V>> g() {
        throw new UnsupportedOperationException("Can't leak mutable reference");
    }

    @Override // java.util.Map
    @Nullable
    public V get(final Object r2) {
        return (V) a(new C29151(r2));
    }

    @NotNull
    public Set<K> h() {
        return (Set) a(new IsoMutableMap$keys$1(this));
    }

    @Override // java.util.Map
    public int hashCode() {
        return ((Number) a(C29161.INSTANCE)).intValue();
    }

    public int i() {
        return ((Number) a(C29211.INSTANCE)).intValue();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return ((Boolean) a(C29171.INSTANCE)).booleanValue();
    }

    @NotNull
    public Collection<V> j() {
        return (Collection) a(new C29221(this));
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return h();
    }

    @Override // java.util.Map
    @Nullable
    public V put(final K r2, final V r3) {
        return (V) a(new C29181(r2, r3));
    }

    @Override // java.util.Map
    public void putAll(@NotNull final Map<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        a(new C29191(r2));
    }

    @Override // java.util.Map
    @Nullable
    public V remove(final Object r2) {
        return (V) a(new C29201(r2));
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return i();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return j();
    }
}
