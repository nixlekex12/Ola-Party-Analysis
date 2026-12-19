package kotlinx.serialization.json.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class u {

    @NotNull
    private final Map<kotlinx.serialization.descriptors.f, Map<a<Object>, Object>> a;

    @Metadata
    public static final class a<T> {
        public a() {
        }
    }

    public u() {
        this.a = t.a(1);
    }

    @Nullable
    public final <T> T a(@NotNull kotlinx.serialization.descriptors.f r2, @NotNull a<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r3, "key");
        Map<a<Object>, Object> r4 = this.a.get(r2);
        if (r4 == null) goto L5;
        Object r5 = r4.get(r3);
    L6:
        if (r5 != null) goto L9;
        return null;
    L9:
        return (T) r5;
    L5:
        r5 = null;
        goto L6
    }

    @NotNull
    public final <T> T b(@NotNull kotlinx.serialization.descriptors.f r2, @NotNull a<T> r3, @NotNull Function0<? extends T> r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "defaultValue");
        T r0 = (T) a(r2, r3);
        if (r0 == null) goto L5;
        return r0;
    L5:
        T r5 = r4.invoke();
        c(r2, r3, r5);
        return r5;
    }

    public final <T> void c(@NotNull kotlinx.serialization.descriptors.f r3, @NotNull a<T> r4, @NotNull T r5) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "value");
        Map<kotlinx.serialization.descriptors.f, Map<a<Object>, Object>> r0 = this.a;
        Map<a<Object>, Object> r1 = r0.get(r3);
        if (r1 != null) goto L5;
        r1 = t.a(1);
        r0.put(r3, r1);
    L5:
        r1.put(r4, r5);
    }
}
