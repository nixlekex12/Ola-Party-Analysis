package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface f {

    @Metadata
    public static final class a {
        @NotNull
        public static d a(@NotNull f r0, @NotNull kotlinx.serialization.descriptors.f r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "descriptor");
            return r0.b(r1);
        }

        @ExperimentalSerializationApi
        public static void b(@NotNull f r0) {
        }

        @ExperimentalSerializationApi
        public static <T> void c(@NotNull f r1, @NotNull g<? super T> r2, @Nullable T r3) {
            Intrinsics.checkNotNullParameter(r2, "serializer");
            if (r2.getDescriptor().b() == false) goto L6;
            r1.e(r2, r3);
            return;
        L6:
            if (r3 != null) goto L8;
            r1.X();
            return;
        L8:
            r1.b0();
            r1.e(r2, r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <T> void d(@NotNull f r1, @NotNull g<? super T> r2, T r3) {
            Intrinsics.checkNotNullParameter(r2, "serializer");
            r2.serialize(r1, r3);
        }
    }

    void G(int r1);

    void J(@NotNull String r1);

    void L(double r1);

    @NotNull
    d R(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    void U(long r1);

    @ExperimentalSerializationApi
    void X();

    @NotNull
    kotlinx.serialization.modules.d a();

    void a0(char r1);

    @NotNull
    d b(@NotNull kotlinx.serialization.descriptors.f r1);

    @ExperimentalSerializationApi
    void b0();

    <T> void e(@NotNull g<? super T> r1, T r2);

    void f(byte r1);

    void n(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    @NotNull
    f o(@NotNull kotlinx.serialization.descriptors.f r1);

    void v(short r1);

    void w(boolean r1);

    void x(float r1);
}
