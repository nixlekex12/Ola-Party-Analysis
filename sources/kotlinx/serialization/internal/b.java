package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@InternalSerializationApi
public abstract class b<T> implements kotlinx.serialization.c<T> {
    public b() {
    }

    public static final /* synthetic */ Object a(b r0, kotlinx.serialization.encoding.c r1) {
        return r0.b(r1);
    }

    private final T b(kotlinx.serialization.encoding.c r9) {
        kotlinx.serialization.b r4 = kotlinx.serialization.d.a(this, r9, r9.k(getDescriptor(), 0));
        return (T) kotlinx.serialization.encoding.c.a.c(r9, getDescriptor(), 1, r4, null, 8, null);
    }

    @InternalSerializationApi
    @Nullable
    public kotlinx.serialization.b<? extends T> c(@NotNull kotlinx.serialization.encoding.c r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return r2.a().d(e(), r3);
    }

    @InternalSerializationApi
    @Nullable
    public kotlinx.serialization.g<T> d(@NotNull kotlinx.serialization.encoding.f r2, @NotNull T r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        return r2.a().e(e(), r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.b
    @NotNull
    public final T deserialize(@NotNull kotlinx.serialization.encoding.e r10) {
        Intrinsics.checkNotNullParameter(r10, "decoder");
        kotlinx.serialization.descriptors.f r0 = getDescriptor();
        kotlinx.serialization.encoding.c r11 = r10.b(r0);
        Ref$ObjectRef r8 = new Ref$ObjectRef();
        if (r11.m() == false) goto L5;
        T r1 = (T) a(this, r11);
    L24:
        r11.c(r0);
        return r1;
    L5:
        r1 = null;
    L6:
        int r3 = r11.S(getDescriptor());
        if (r3 == (-1)) goto L22;
        if (r3 != 0) goto L10;
        r8.element = (T) r11.k(getDescriptor(), r3);
        goto L6
    L10:
        if (r3 != 1) goto L11;
        T r2 = r8.element;
        if (r2 == 0) goto L20;
        r8.element = r2;
        r1 = (T) kotlinx.serialization.encoding.c.a.c(r11, getDescriptor(), r3, kotlinx.serialization.d.a(this, r11, (String) r2), null, 8, null);
        goto L6
    L20:
        throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
    L11:
        StringBuilder r4 = new StringBuilder();
        r4.append("Invalid index in polymorphic deserialization of ");
        String r5 = (String) r8.element;
        if (r5 != null) goto L14;
        r5 = "unknown class";
    L14:
        r4.append(r5);
        r4.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
        r4.append(r3);
        throw new SerializationException(r4.toString());
    L22:
        if (r1 == null) goto L27;
        Intrinsics.f(r1, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer.deserialize$lambda$3");
        goto L24
    L27:
        throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) r8.element)).toString());
    }

    @NotNull
    public abstract kotlin.reflect.c<T> e();

    @Override // kotlinx.serialization.g
    public final void serialize(@NotNull kotlinx.serialization.encoding.f r6, @NotNull T r7) {
        Intrinsics.checkNotNullParameter(r6, "encoder");
        Intrinsics.checkNotNullParameter(r7, "value");
        kotlinx.serialization.g<? super T> r0 = kotlinx.serialization.d.b(this, r6, r7);
        kotlinx.serialization.descriptors.f r1 = getDescriptor();
        kotlinx.serialization.encoding.d r8 = r6.b(r1);
        r8.C(getDescriptor(), 0, r0.getDescriptor().i());
        kotlinx.serialization.descriptors.f r2 = getDescriptor();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        r8.h0(r2, 1, r0, r7);
        r8.c(r1);
    }
}
