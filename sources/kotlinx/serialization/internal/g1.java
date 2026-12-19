package kotlinx.serialization.internal;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class g1<T> {

    @NotNull
    private final ConcurrentHashMap<List<kotlin.reflect.p>, Result<kotlinx.serialization.c<T>>> a;

    public g1() {
        this.a = new ConcurrentHashMap();
    }

    public static final /* synthetic */ ConcurrentHashMap a(g1 r0) {
        return r0.a;
    }
}
