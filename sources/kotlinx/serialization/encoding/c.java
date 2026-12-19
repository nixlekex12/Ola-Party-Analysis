package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface c {

    @Metadata
    public static final class a {
        public static int a(@NotNull c r0, @NotNull kotlinx.serialization.descriptors.f r1) {
            Intrinsics.checkNotNullParameter(r1, "descriptor");
            return -1;
        }

        @ExperimentalSerializationApi
        public static boolean b(@NotNull c r0) {
            return false;
        }

        public static /* synthetic */ Object c(c r0, kotlinx.serialization.descriptors.f r1, int r2, kotlinx.serialization.b r3, Object r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 8) == 0) goto L7;
            r4 = null;
        L7:
            return r0.z(r1, r2, r3, r4);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
        }
    }

    char D(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    int Q(@NotNull kotlinx.serialization.descriptors.f r1);

    int S(@NotNull kotlinx.serialization.descriptors.f r1);

    float W(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    @NotNull
    kotlinx.serialization.modules.d a();

    void c(@NotNull kotlinx.serialization.descriptors.f r1);

    byte c0(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    boolean d0(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    short f0(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    long g(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    double g0(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    int h(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    @NotNull
    String k(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    @ExperimentalSerializationApi
    @Nullable
    <T> T l(@NotNull kotlinx.serialization.descriptors.f r1, int r2, @NotNull kotlinx.serialization.b<T> r3, @Nullable T r4);

    @ExperimentalSerializationApi
    boolean m();

    @NotNull
    e p(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    <T> T z(@NotNull kotlinx.serialization.descriptors.f r1, int r2, @NotNull kotlinx.serialization.b<T> r3, @Nullable T r4);
}
