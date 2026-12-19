package kotlinx.serialization.json;

import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable(with = p.class)
public final class JsonNull extends s {

    @NotNull
    public static final JsonNull INSTANCE = null;

    @NotNull
    private static final String a = null;
    private static final /* synthetic */ kotlin.j<kotlinx.serialization.c<Object>> b = null;

    static {
        INSTANCE = new JsonNull();
        a = "null";
        b = kotlin.k.a(LazyThreadSafetyMode.PUBLICATION, JsonNull$$cachedSerializer$delegate$1.INSTANCE);
    }

    private JsonNull() {
        super(null);
    }

    private final /* synthetic */ kotlin.j d() {
        return b;
    }

    @Override // kotlinx.serialization.json.s
    @NotNull
    public String a() {
        return a;
    }

    @NotNull
    public final kotlinx.serialization.c<JsonNull> serializer() {
        return (kotlinx.serialization.c) d().getValue();
    }
}
