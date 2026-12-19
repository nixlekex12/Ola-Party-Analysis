package kshark;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class z {

    @NotNull
    public static final z a = null;

    @Nullable
    private static volatile a b;

    @Metadata
    public interface a {
        void a(@NotNull String r1);
    }

    static {
        a = new z();
    }

    private z() {
    }

    @Nullable
    public final a a() {
        return b;
    }

    public final void b(@Nullable a r1) {
        b = r1;
    }
}
