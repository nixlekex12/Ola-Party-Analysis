package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializer;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
@Serializer
public final class JsonElementSerializer implements kotlinx.serialization.c<g> {

    @NotNull
    public static final JsonElementSerializer a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new JsonElementSerializer();
        b = SerialDescriptorsKt.c("kotlinx.serialization.json.JsonElement", kotlinx.serialization.descriptors.d.b.a, new kotlinx.serialization.descriptors.f[0], JsonElementSerializer$descriptor$1.INSTANCE);
    }

    private JsonElementSerializer() {
    }

    @NotNull
    public g a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return j.d(r2).O();
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull g r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        j.c(r2);
        if ((r3 instanceof s) == false) goto L7;
        kotlinx.serialization.b r0 = t.a;
    L5:
        r2.e(r0, r3);
        return;
    L7:
        if ((r3 instanceof JsonObject) == false) goto L10;
        r0 = r.a;
        goto L5
    L10:
        if ((r3 instanceof b) == false) goto L13;
        r0 = c.a;
        goto L5
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return a(r1);
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        b(r1, (g) r2);
    }
}
