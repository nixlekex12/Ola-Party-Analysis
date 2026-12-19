package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.Serializer;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.json.internal.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
@Serializer
public final class t implements kotlinx.serialization.c<s> {

    @NotNull
    public static final t a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new t();
        b = SerialDescriptorsKt.d("kotlinx.serialization.json.JsonPrimitive", kotlinx.serialization.descriptors.e.i.a, new kotlinx.serialization.descriptors.f[0], null, 8, null);
    }

    private t() {
    }

    @NotNull
    public s a(@NotNull kotlinx.serialization.encoding.e r4) {
        Intrinsics.checkNotNullParameter(r4, "decoder");
        g r5 = j.d(r4).O();
        if ((r5 instanceof s) == false) goto L7;
        return (s) r5;
    L7:
        throw w.f(-1, "Unexpected JSON element, expected JsonPrimitive, had " + z.b(r5.getClass()), r5.toString());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull s r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        j.c(r2);
        if ((r3 instanceof JsonNull) == false) goto L5;
        r2.e(p.a, JsonNull.INSTANCE);
        return;
    L5:
        r2.e(o.a, (n) r3);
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
        b(r1, (s) r2);
    }
}
