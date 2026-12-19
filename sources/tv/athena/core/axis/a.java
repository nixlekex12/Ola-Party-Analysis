package tv.athena.core.axis;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    public static final C2840a a = null;

    /* JADX INFO: renamed from: tv.athena.core.axis.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2840a {
        private C2840a() {
        }

        public /* synthetic */ C2840a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final <T> T a(@NotNull Class<T> r2) {
            Intrinsics.g(r2, "serviceInterface");
            return (T) b.b.a(r2);
        }
    }

    static {
        a = new C2840a(null);
    }
}
