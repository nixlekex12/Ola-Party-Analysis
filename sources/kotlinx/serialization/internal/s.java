package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@SuppressAnimalSniffer
final class s<T> implements v1<T> {

    @NotNull
    private final Function1<kotlin.reflect.c<?>, kotlinx.serialization.c<T>> a;

    @NotNull
    private final a b;

    @Metadata
    public static final class a extends ClassValue<m<T>> {
        final /* synthetic */ s<T> a;

        a(s<T> r1) {
            this.a = r1;
        }

        @NotNull
        protected m<T> a(@NotNull Class<?> r3) {
            Intrinsics.checkNotNullParameter(r3, "type");
            return new m((kotlinx.serialization.c) s.b(this.a).invoke(kotlin.jvm.a.c(r3)));
        }

        @Override // java.lang.ClassValue
        public /* bridge */ /* synthetic */ Object computeValue(Class r1) {
            return a(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s(@NotNull Function1<? super kotlin.reflect.c<?>, ? extends kotlinx.serialization.c<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "compute");
        this.a = r2;
        this.b = c();
    }

    public static final /* synthetic */ Function1 b(s r0) {
        return r0.a;
    }

    private final a c() {
        return new a(this);
    }

    @Override // kotlinx.serialization.internal.v1
    @Nullable
    public kotlinx.serialization.c<T> a(@NotNull kotlin.reflect.c<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.b.get(kotlin.jvm.a.a(r2)).a;
    }
}
