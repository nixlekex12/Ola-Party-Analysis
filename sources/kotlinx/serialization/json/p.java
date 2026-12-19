package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializer;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.json.internal.JsonDecodingException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
@Serializer
public final class p implements kotlinx.serialization.c<JsonNull> {

    @NotNull
    public static final p a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new p();
        b = SerialDescriptorsKt.d("kotlinx.serialization.json.JsonNull", kotlinx.serialization.descriptors.h.b.a, new kotlinx.serialization.descriptors.f[0], null, 8, null);
    }

    private p() {
    }

    @NotNull
    public JsonNull a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        j.b(r2);
        if (r2.e0() == true) goto L7;
        r2.i();
        return JsonNull.INSTANCE;
    L7:
        throw new JsonDecodingException("Expected 'null' literal");
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull JsonNull r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        j.c(r2);
        r2.X();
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
        b(r1, (JsonNull) r2);
    }
}
