package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class e0 extends AbstractJsonTreeEncoder {

    @NotNull
    private final ArrayList<kotlinx.serialization.json.g> f;

    public e0(@NotNull kotlinx.serialization.json.a r2, @NotNull Function1<? super kotlinx.serialization.json.g, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "nodeConsumer");
        super(r2, r3, null);
        this.f = new ArrayList();
    }

    @Override // kotlinx.serialization.internal.d1
    @NotNull
    protected String V(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return String.valueOf(r3);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    @NotNull
    public kotlinx.serialization.json.g r0() {
        return new kotlinx.serialization.json.b(this.f);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void s0(@NotNull String r2, @NotNull kotlinx.serialization.json.g r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "element");
        int r4 = Integer.parseInt(r2);
        this.f.add(r4, r3);
    }
}
