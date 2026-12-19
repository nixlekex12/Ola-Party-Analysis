package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class z extends AbstractJsonTreeEncoder {

    @Nullable
    private kotlinx.serialization.json.g f;

    public z(@NotNull kotlinx.serialization.json.a r2, @NotNull Function1<? super kotlinx.serialization.json.g, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "nodeConsumer");
        super(r2, r3, null);
        S("primitive");
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    @NotNull
    public kotlinx.serialization.json.g r0() {
        kotlinx.serialization.json.g r0 = this.f;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?".toString());
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void s0(@NotNull String r4, @NotNull kotlinx.serialization.json.g r5) {
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "element");
        boolean r0 = true;
        if (r4 != "primitive") goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L17;
        if (this.f == null) goto L11;
        r0 = false;
    L11:
        if (r0 == false) goto L15;
        this.f = r5;
        return;
    L15:
        throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?".toString());
    L17:
        throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag".toString());
    L5:
        r6 = false;
        goto L6
    }
}
