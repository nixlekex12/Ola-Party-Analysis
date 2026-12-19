package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface d {

    @Metadata
    public static final class a {
        @ExperimentalSerializationApi
        public static boolean a(@NotNull d r0, @NotNull kotlinx.serialization.descriptors.f r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "descriptor");
            return true;
        }
    }

    void B(@NotNull kotlinx.serialization.descriptors.f r1, int r2, boolean r3);

    void C(@NotNull kotlinx.serialization.descriptors.f r1, int r2, @NotNull String r3);

    @ExperimentalSerializationApi
    boolean E(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    void H(@NotNull kotlinx.serialization.descriptors.f r1, int r2, short r3);

    void I(@NotNull kotlinx.serialization.descriptors.f r1, int r2, long r3);

    @NotNull
    f K(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    @ExperimentalSerializationApi
    <T> void N(@NotNull kotlinx.serialization.descriptors.f r1, int r2, @NotNull g<? super T> r3, @Nullable T r4);

    void Z(@NotNull kotlinx.serialization.descriptors.f r1, int r2, float r3);

    void c(@NotNull kotlinx.serialization.descriptors.f r1);

    <T> void h0(@NotNull kotlinx.serialization.descriptors.f r1, int r2, @NotNull g<? super T> r3, T r4);

    void i0(@NotNull kotlinx.serialization.descriptors.f r1, int r2, double r3);

    void r(@NotNull kotlinx.serialization.descriptors.f r1, int r2, char r3);

    void t(@NotNull kotlinx.serialization.descriptors.f r1, int r2, byte r3);

    void y(@NotNull kotlinx.serialization.descriptors.f r1, int r2, int r3);
}
