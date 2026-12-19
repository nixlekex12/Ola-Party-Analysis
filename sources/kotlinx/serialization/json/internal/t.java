package kotlinx.serialization.json.internal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class t {
    @NotNull
    public static final <K, V> Map<K, V> a(int r1) {
        return new ConcurrentHashMap(r1);
    }
}
