package kotlinx.serialization.json;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable(with = r.class)
public final class JsonObject extends g implements Map<String, g>, kotlin.jvm.internal.markers.a {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final Map<String, g> a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<JsonObject> serializer() {
            return r.a;
        }
    }

    static {
        Companion = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonObject(@NotNull Map<String, ? extends g> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        super(null);
        this.a = r2;
    }

    public boolean a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.containsKey(r2);
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ g compute(String r1, BiFunction<? super String, ? super g, ? extends g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ g computeIfAbsent(String r1, Function<? super String, ? extends g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ g computeIfPresent(String r1, BiFunction<? super String, ? super g, ? extends g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object r2) {
        if ((r2 instanceof String) == true) goto L7;
        return false;
    L7:
        return a((String) r2);
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object r2) {
        if ((r2 instanceof g) == true) goto L7;
        return false;
    L7:
        return d((g) r2);
    }

    public boolean d(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        return this.a.containsValue(r2);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, g>> entrySet() {
        return g();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object r2) {
        return Intrinsics.c(this.a, r2);
    }

    @Nullable
    public g f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.get(r2);
    }

    @NotNull
    public Set<Map.Entry<String, g>> g() {
        return this.a.entrySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ g get(Object r2) {
        if ((r2 instanceof String) == true) goto L7;
        return null;
    L7:
        return f((String) r2);
    }

    @NotNull
    public Set<String> h() {
        return this.a.keySet();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.a.hashCode();
    }

    public int i() {
        return this.a.size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @NotNull
    public Collection<g> j() {
        return this.a.values();
    }

    public g k(Object r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return h();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ g merge(String r1, g r2, BiFunction<? super g, ? super g, ? extends g> r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ g put(String r1, g r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ g putIfAbsent(String r1, g r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ g remove(Object r1) {
        return k(r1);
    }

    @Override // java.util.Map
    public boolean remove(Object r1, Object r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ g replace(String r1, g r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ boolean replace(String r1, g r2, g r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super String, ? super g, ? extends g> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return i();
    }

    @NotNull
    public String toString() {
        return kotlin.collections.r.r0(this.a.entrySet(), ",", "{", "}", 0, null, AnonymousClass1.INSTANCE, 24, null);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<g> values() {
        return j();
    }
}
