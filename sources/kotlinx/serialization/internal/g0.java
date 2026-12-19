package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@InternalSerializationApi
public interface g0<T> extends kotlinx.serialization.c<T> {

    @Metadata
    public static final class a {
        @NotNull
        public static <T> kotlinx.serialization.c<?>[] a(@NotNull g0<T> r0) {
            return m1.a;
        }
    }

    @NotNull
    kotlinx.serialization.c<?>[] childSerializers();

    @NotNull
    kotlinx.serialization.c<?>[] typeParametersSerializers();
}
