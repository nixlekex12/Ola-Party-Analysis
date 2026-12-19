package kotlinx.serialization.modules;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class a {

    /* JADX INFO: renamed from: kotlinx.serialization.modules.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2803a extends a {

        @NotNull
        private final kotlinx.serialization.c<?> a;

        @Override // kotlinx.serialization.modules.a
        @NotNull
        public kotlinx.serialization.c<?> a(@NotNull List<? extends kotlinx.serialization.c<?>> r2) {
            Intrinsics.checkNotNullParameter(r2, "typeArgumentsSerializers");
            return this.a;
        }

        @NotNull
        public final kotlinx.serialization.c<?> b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r2) {
            if ((r2 instanceof C2803a) == true) goto L5;
        L7:
            return false;
        L5:
            if (Intrinsics.c(((C2803a) r2).a, this.a) == false) goto L7;
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    @Metadata
    public static final class b extends a {

        @NotNull
        private final Function1<List<? extends kotlinx.serialization.c<?>>, kotlinx.serialization.c<?>> a;

        @Override // kotlinx.serialization.modules.a
        @NotNull
        public kotlinx.serialization.c<?> a(@NotNull List<? extends kotlinx.serialization.c<?>> r2) {
            Intrinsics.checkNotNullParameter(r2, "typeArgumentsSerializers");
            return this.a.invoke(r2);
        }

        @NotNull
        public final Function1<List<? extends kotlinx.serialization.c<?>>, kotlinx.serialization.c<?>> b() {
            return this.a;
        }
    }

    private a() {
    }

    @NotNull
    public abstract kotlinx.serialization.c<?> a(@NotNull List<? extends kotlinx.serialization.c<?>> r1);
}
