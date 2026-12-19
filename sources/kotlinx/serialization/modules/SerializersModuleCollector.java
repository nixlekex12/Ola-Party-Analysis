package kotlinx.serialization.modules;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public interface SerializersModuleCollector {

    @Metadata
    public static final class DefaultImpls {
        public static <T> void a(@NotNull SerializersModuleCollector r1, @NotNull kotlin.reflect.c<T> r2, @NotNull final kotlinx.serialization.c<T> r3) {
            Intrinsics.checkNotNullParameter(r2, "kClass");
            Intrinsics.checkNotNullParameter(r3, "serializer");
            r1.e(r2, new SerializersModuleCollector$contextual$1(r3));
        }
    }

    @ExperimentalSerializationApi
    <Base> void a(@NotNull kotlin.reflect.c<Base> r1, @NotNull Function1<? super String, ? extends kotlinx.serialization.b<? extends Base>> r2);

    @ExperimentalSerializationApi
    <Base> void b(@NotNull kotlin.reflect.c<Base> r1, @NotNull Function1<? super Base, ? extends g<? super Base>> r2);

    <Base, Sub extends Base> void c(@NotNull kotlin.reflect.c<Base> r1, @NotNull kotlin.reflect.c<Sub> r2, @NotNull kotlinx.serialization.c<Sub> r3);

    <T> void d(@NotNull kotlin.reflect.c<T> r1, @NotNull kotlinx.serialization.c<T> r2);

    <T> void e(@NotNull kotlin.reflect.c<T> r1, @NotNull Function1<? super List<? extends kotlinx.serialization.c<?>>, ? extends kotlinx.serialization.c<?>> r2);
}
