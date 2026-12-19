package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface e {

    @Metadata
    public static final class a {
        public static <T> T a(@NotNull e r1, @NotNull kotlinx.serialization.b<T> r2) {
            Intrinsics.checkNotNullParameter(r2, "deserializer");
            return r2.deserialize(r1);
        }
    }

    @NotNull
    String A();

    int M(@NotNull kotlinx.serialization.descriptors.f r1);

    int P();

    @NotNull
    e T(@NotNull kotlinx.serialization.descriptors.f r1);

    float V();

    boolean Y();

    @NotNull
    kotlinx.serialization.modules.d a();

    @NotNull
    c b(@NotNull kotlinx.serialization.descriptors.f r1);

    @ExperimentalSerializationApi
    boolean e0();

    @ExperimentalSerializationApi
    @Nullable
    Void i();

    long j();

    <T> T j0(@NotNull kotlinx.serialization.b<T> r1);

    byte k0();

    short q();

    double s();

    char u();
}
