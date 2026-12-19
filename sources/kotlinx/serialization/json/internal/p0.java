package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class p0 {
    @InternalSerializationApi
    public static final <T> T a(@NotNull kotlinx.serialization.json.a r8, @NotNull kotlinx.serialization.json.g r9, @NotNull kotlinx.serialization.b<T> r10) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "element");
        Intrinsics.checkNotNullParameter(r10, "deserializer");
        if ((r9 instanceof JsonObject) == false) goto L6;
        kotlinx.serialization.encoding.e r0 = new JsonTreeDecoder(r8, (JsonObject) r9, null, null, 12, null);
    L15:
        return (T) r0.j0(r10);
    L6:
        if ((r9 instanceof kotlinx.serialization.json.b) == false) goto L9;
        r0 = new d0(r8, (kotlinx.serialization.json.b) r9);
        goto L15
    L9:
        if ((r9 instanceof kotlinx.serialization.json.n) == false) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L17;
        r0 = new y(r8, (kotlinx.serialization.json.s) r9);
        goto L15
    L17:
        throw new NoWhenBranchMatchedException();
    L11:
        r1 = Intrinsics.c(r9, JsonNull.INSTANCE);
        goto L12
    }

    public static final <T> T b(@NotNull kotlinx.serialization.json.a r2, @NotNull String r3, @NotNull JsonObject r4, @NotNull kotlinx.serialization.b<T> r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "discriminator");
        Intrinsics.checkNotNullParameter(r4, "element");
        Intrinsics.checkNotNullParameter(r5, "deserializer");
        return (T) new JsonTreeDecoder(r2, r4, r3, r5.getDescriptor()).j0(r5);
    }
}
