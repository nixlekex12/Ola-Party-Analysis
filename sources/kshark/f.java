package kshark;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f {

    @NotNull
    private final Map<String, Object> a;

    public f() {
        this.a = new LinkedHashMap();
    }

    public final <T> T a(@NotNull String r3, @NotNull Function0<? extends T> r4) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "defaultValue");
        Map<String, Object> r0 = this.a;
        T r1 = (T) r0.get(r3);
        if (r1 != null) goto L6;
        T r2 = r4.invoke();
        r0.put(r3, r2);
        return r2;
    L6:
        return r1;
    }

    public final <T> void b(@NotNull String r2, T r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        this.a.put(r2, r3);
    }
}
