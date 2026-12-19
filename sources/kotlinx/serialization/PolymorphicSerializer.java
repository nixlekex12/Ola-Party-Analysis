package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class PolymorphicSerializer<T> extends kotlinx.serialization.internal.b<T> {

    @NotNull
    private final kotlin.reflect.c<T> a;

    @NotNull
    private List<? extends Annotation> b;

    @NotNull
    private final kotlin.j c;

    public PolymorphicSerializer(@NotNull kotlin.reflect.c<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "baseClass");
        this.a = r2;
        this.b = r.m();
        this.c = k.a(LazyThreadSafetyMode.PUBLICATION, new PolymorphicSerializer$descriptor$2(this));
    }

    @PublishedApi
    public PolymorphicSerializer(@NotNull kotlin.reflect.c<T> r2, @NotNull Annotation[] r3) {
        Intrinsics.checkNotNullParameter(r2, "baseClass");
        Intrinsics.checkNotNullParameter(r3, "classAnnotations");
        this(r2);
        this.b = kotlin.collections.j.d(r3);
    }

    public static final /* synthetic */ List f(PolymorphicSerializer r0) {
        return r0.b;
    }

    @Override // kotlinx.serialization.internal.b
    @NotNull
    public kotlin.reflect.c<T> e() {
        return this.a;
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return (kotlinx.serialization.descriptors.f) this.c.getValue();
    }

    @NotNull
    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + e() + ')';
    }
}
