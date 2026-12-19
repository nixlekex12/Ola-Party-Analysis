package tv.athena.util;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class e {
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    @JvmStatic
    @Nullable
    public static final <T> T a(@NotNull String r1, @NotNull Class<T> r2) {
        Intrinsics.g(r1, "jsonStr");
        Intrinsics.g(r2, "clazz");
        return (T) new com.google.gson.e().l(r1, r2);
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull Object r1) {
        Intrinsics.g(r1, "any");
        return new com.google.gson.e().u(r1);
    }
}
