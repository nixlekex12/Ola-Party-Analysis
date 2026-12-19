package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModuleCollector;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j0 implements SerializersModuleCollector {
    private final boolean a;

    @NotNull
    private final String b;

    public j0(boolean r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "discriminator");
        this.a = r2;
        this.b = r3;
    }

    private final void f(kotlinx.serialization.descriptors.f r5, kotlin.reflect.c<?> r6) {
        int r0 = r5.f();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        String r2 = r5.g(r1);
        if (Intrinsics.c(r2, this.b) == true) goto L8;
        r1 = r1 + 1;
        goto L3
    L8:
        throw new IllegalArgumentException("Polymorphic serializer for " + r6 + " has property '" + r2 + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
    }

    private final void g(kotlinx.serialization.descriptors.f r4, kotlin.reflect.c<?> r5) {
        kotlinx.serialization.descriptors.h r6 = r4.e();
        if ((r6 instanceof kotlinx.serialization.descriptors.d) == true) goto L21;
        if (Intrinsics.c(r6, kotlinx.serialization.descriptors.h.a.a) == true) goto L21;
        if (this.a == false) goto L10;
        return;
    L10:
        if (Intrinsics.c(r6, kotlinx.serialization.descriptors.i.b.a) == true) goto L19;
        if (Intrinsics.c(r6, kotlinx.serialization.descriptors.i.c.a) == true) goto L19;
        if ((r6 instanceof kotlinx.serialization.descriptors.e) == true) goto L19;
        if ((r6 instanceof kotlinx.serialization.descriptors.h.b) == true) goto L19;
        return;
    L19:
        throw new IllegalArgumentException("Serializer for " + r5.f() + " of kind " + r6 + " cannot be serialized polymorphically with class discriminator.");
    L21:
        throw new IllegalArgumentException("Serializer for " + r5.f() + " can't be registered as a subclass for polymorphic serialization because its kind " + r6 + " is not concrete. To work with multiple hierarchies, register it as a base class.");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <Base> void a(@NotNull kotlin.reflect.c<Base> r2, @NotNull Function1<? super String, ? extends kotlinx.serialization.b<? extends Base>> r3) {
        Intrinsics.checkNotNullParameter(r2, "baseClass");
        Intrinsics.checkNotNullParameter(r3, "defaultDeserializerProvider");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <Base> void b(@NotNull kotlin.reflect.c<Base> r2, @NotNull Function1<? super Base, ? extends kotlinx.serialization.g<? super Base>> r3) {
        Intrinsics.checkNotNullParameter(r2, "baseClass");
        Intrinsics.checkNotNullParameter(r3, "defaultSerializerProvider");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <Base, Sub extends Base> void c(@NotNull kotlin.reflect.c<Base> r2, @NotNull kotlin.reflect.c<Sub> r3, @NotNull kotlinx.serialization.c<Sub> r4) {
        Intrinsics.checkNotNullParameter(r2, "baseClass");
        Intrinsics.checkNotNullParameter(r3, "actualClass");
        Intrinsics.checkNotNullParameter(r4, "actualSerializer");
        kotlinx.serialization.descriptors.f r5 = r4.getDescriptor();
        g(r5, r3);
        if (this.a == true) goto L6;
        f(r5, r3);
        return;
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <T> void d(@NotNull kotlin.reflect.c<T> r1, @NotNull kotlinx.serialization.c<T> r2) {
        SerializersModuleCollector.DefaultImpls.a(this, r1, r2);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <T> void e(@NotNull kotlin.reflect.c<T> r2, @NotNull Function1<? super List<? extends kotlinx.serialization.c<?>>, ? extends kotlinx.serialization.c<?>> r3) {
        Intrinsics.checkNotNullParameter(r2, "kClass");
        Intrinsics.checkNotNullParameter(r3, "provider");
    }
}
