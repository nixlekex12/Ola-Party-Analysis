package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface f {

    @Metadata
    public static final class a {
        @NotNull
        public static List<Annotation> a(@NotNull f r0) {
            return r.m();
        }

        public static boolean b(@NotNull f r0) {
            return false;
        }

        public static boolean c(@NotNull f r0) {
            return false;
        }
    }

    boolean b();

    @ExperimentalSerializationApi
    int c(@NotNull String r1);

    @ExperimentalSerializationApi
    @NotNull
    f d(int r1);

    @NotNull
    h e();

    int f();

    @ExperimentalSerializationApi
    @NotNull
    String g(int r1);

    @NotNull
    List<Annotation> getAnnotations();

    @ExperimentalSerializationApi
    @NotNull
    List<Annotation> h(int r1);

    @NotNull
    String i();

    boolean isInline();

    @ExperimentalSerializationApi
    boolean j(int r1);
}
