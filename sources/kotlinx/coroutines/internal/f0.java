package kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class f0 {
    private static final int a = 0;

    static {
        a = Runtime.getRuntime().availableProcessors();
    }

    public static final int a() {
        return a;
    }

    @Nullable
    public static final String b(@NotNull String r0) {
        return System.getProperty(r0);
    L4:
        return null;
    }
}
