package kotlinx.serialization.json.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
class c0 extends AbstractJsonTreeEncoder {

    @NotNull
    private final Map<String, kotlinx.serialization.json.g> f;

    public c0(@NotNull kotlinx.serialization.json.a r2, @NotNull Function1<? super kotlinx.serialization.json.g, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "nodeConsumer");
        super(r2, r3, null);
        this.f = new LinkedHashMap();
    }

    @Override // kotlinx.serialization.internal.a2, kotlinx.serialization.encoding.d
    public <T> void N(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull kotlinx.serialization.g<? super T> r4, @Nullable T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "serializer");
        if (r5 == null) goto L5;
    L6:
        super.N(r2, r3, r4, r5);
        return;
    L5:
        if (this.d.f() == true) goto L6;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    @NotNull
    public kotlinx.serialization.json.g r0() {
        return new JsonObject(this.f);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void s0(@NotNull String r2, @NotNull kotlinx.serialization.json.g r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "element");
        this.f.put(r2, r3);
    }

    @NotNull
    protected final Map<String, kotlinx.serialization.json.g> t0() {
        return this.f;
    }
}
