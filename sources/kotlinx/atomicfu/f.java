package kotlinx.atomicfu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class f {

    @Metadata
    public static final class a extends f {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
        }
    }

    public f() {
    }

    public void a(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
    }
}
