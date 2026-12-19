package kotlinx.serialization.json;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@JsonDslMarker
public final class q {

    @NotNull
    private final Map<String, g> a;

    @PublishedApi
    public q() {
        this.a = new LinkedHashMap();
    }

    @PublishedApi
    @NotNull
    public final JsonObject a() {
        return new JsonObject(this.a);
    }

    @Nullable
    public final g b(@NotNull String r2, @NotNull g r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "element");
        return this.a.put(r2, r3);
    }
}
