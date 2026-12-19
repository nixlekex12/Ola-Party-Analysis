package kotlinx.serialization.modules;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.z;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c extends d {

    @NotNull
    private final Map<kotlin.reflect.c<?>, a> a;

    @JvmField
    @NotNull
    public final Map<kotlin.reflect.c<?>, Map<kotlin.reflect.c<?>, kotlinx.serialization.c<?>>> b;

    @NotNull
    private final Map<kotlin.reflect.c<?>, Function1<?, g<?>>> c;

    @NotNull
    private final Map<kotlin.reflect.c<?>, Map<String, kotlinx.serialization.c<?>>> d;

    @NotNull
    private final Map<kotlin.reflect.c<?>, Function1<String, kotlinx.serialization.b<?>>> e;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull Map<kotlin.reflect.c<?>, ? extends a> r2, @NotNull Map<kotlin.reflect.c<?>, ? extends Map<kotlin.reflect.c<?>, ? extends kotlinx.serialization.c<?>>> r3, @NotNull Map<kotlin.reflect.c<?>, ? extends Function1<?, ? extends g<?>>> r4, @NotNull Map<kotlin.reflect.c<?>, ? extends Map<String, ? extends kotlinx.serialization.c<?>>> r5, @NotNull Map<kotlin.reflect.c<?>, ? extends Function1<? super String, ? extends kotlinx.serialization.b<?>>> r6) {
        Intrinsics.checkNotNullParameter(r2, "class2ContextualFactory");
        Intrinsics.checkNotNullParameter(r3, "polyBase2Serializers");
        Intrinsics.checkNotNullParameter(r4, "polyBase2DefaultSerializerProvider");
        Intrinsics.checkNotNullParameter(r5, "polyBase2NamedSerializers");
        Intrinsics.checkNotNullParameter(r6, "polyBase2DefaultDeserializerProvider");
        super(null);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    @Override // kotlinx.serialization.modules.d
    public void a(@NotNull SerializersModuleCollector r8) {
        Intrinsics.checkNotNullParameter(r8, "collector");
        Iterator<Map.Entry<kotlin.reflect.c<?>, a>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Map.Entry<kotlin.reflect.c<?>, a> r1 = r0.next();
        kotlin.reflect.c<?> r3 = r1.getKey();
        a r2 = r1.getValue();
        if ((r2 instanceof a.C2803a) == true) goto L7;
        if ((r2 instanceof a.b) == false) goto L4;
        r8.e(r3, ((a.b) r2).b());
        goto L4
    L7:
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        kotlinx.serialization.c<?> r4 = ((a.C2803a) r2).b();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        r8.d(r3, r4);
        goto L4
    L11:
        Iterator<Map.Entry<kotlin.reflect.c<?>, Map<kotlin.reflect.c<?>, kotlinx.serialization.c<?>>>> r5 = this.b.entrySet().iterator();
    L13:
        if (r5.hasNext() == false) goto L18;
        Map.Entry<kotlin.reflect.c<?>, Map<kotlin.reflect.c<?>, kotlinx.serialization.c<?>>> r6 = r5.next();
        kotlin.reflect.c<?> r7 = r6.getKey();
        Iterator<Map.Entry<kotlin.reflect.c<?>, kotlinx.serialization.c<?>>> r9 = r6.getValue().entrySet().iterator();
    L16:
        if (r9.hasNext() == false) goto L13;
        Map.Entry<kotlin.reflect.c<?>, kotlinx.serialization.c<?>> r10 = r9.next();
        kotlin.reflect.c<?> r11 = r10.getKey();
        kotlinx.serialization.c<?> r12 = r10.getValue();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        r8.c(r7, r11, r12);
        goto L16
    L18:
        Iterator<Map.Entry<kotlin.reflect.c<?>, Function1<?, g<?>>>> r13 = this.c.entrySet().iterator();
    L20:
        if (r13.hasNext() == false) goto L22;
        Map.Entry<kotlin.reflect.c<?>, Function1<?, g<?>>> r14 = r13.next();
        kotlin.reflect.c<?> r15 = r14.getKey();
        Function1<?, g<?>> r16 = r14.getValue();
        Intrinsics.f(r15, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        Intrinsics.f(r16, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'value')] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicSerializerProvider<kotlin.Any> }");
        r8.b(r15, (Function1) e0.f(r16, 1));
        goto L20
    L22:
        Iterator<Map.Entry<kotlin.reflect.c<?>, Function1<String, kotlinx.serialization.b<?>>>> r17 = this.e.entrySet().iterator();
    L24:
        if (r17.hasNext() == false) goto L26;
        Map.Entry<kotlin.reflect.c<?>, Function1<String, kotlinx.serialization.b<?>>> r18 = r17.next();
        kotlin.reflect.c<?> r19 = r18.getKey();
        Function1<String, kotlinx.serialization.b<?>> r20 = r18.getValue();
        Intrinsics.f(r19, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        Intrinsics.f(r20, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'className')] kotlin.String?, kotlinx.serialization.DeserializationStrategy<out kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicDeserializerProvider<out kotlin.Any> }");
        r8.a(r19, (Function1) e0.f(r20, 1));
        goto L24
    }

    @Override // kotlinx.serialization.modules.d
    @Nullable
    public <T> kotlinx.serialization.c<T> b(@NotNull kotlin.reflect.c<T> r2, @NotNull List<? extends kotlinx.serialization.c<?>> r3) {
        Intrinsics.checkNotNullParameter(r2, "kClass");
        Intrinsics.checkNotNullParameter(r3, "typeArgumentsSerializers");
        a r4 = this.a.get(r2);
        if (r4 == null) goto L5;
        kotlinx.serialization.c<?> r5 = r4.a(r3);
    L7:
        if ((r5 instanceof kotlinx.serialization.c) == true) goto L9;
        return null;
    L9:
        return (kotlinx.serialization.c<T>) r5;
    L5:
        r5 = null;
        goto L7
    }

    @Override // kotlinx.serialization.modules.d
    @Nullable
    public <T> kotlinx.serialization.b<? extends T> d(@NotNull kotlin.reflect.c<? super T> r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "baseClass");
        Map<String, kotlinx.serialization.c<?>> r0 = this.d.get(r4);
        if (r0 == null) goto L5;
        kotlinx.serialization.c<?> r1 = r0.get(r5);
    L7:
        if ((r1 instanceof kotlinx.serialization.c) == true) goto L10;
        r1 = null;
    L10:
        if (r1 == null) goto L12;
        return r1;
    L12:
        Function1<String, kotlinx.serialization.b<?>> r6 = this.e.get(r4);
        if (e0.m(r6, 1) == false) goto L15;
        Function1<String, kotlinx.serialization.b<?>> r7 = r6;
    L16:
        if (r7 != null) goto L18;
        return null;
    L18:
        return (kotlinx.serialization.b) r7.invoke(r5);
    L15:
        r7 = null;
        goto L16
    L5:
        r1 = null;
        goto L7
    }

    @Override // kotlinx.serialization.modules.d
    @Nullable
    public <T> g<T> e(@NotNull kotlin.reflect.c<? super T> r4, @NotNull T r5) {
        Intrinsics.checkNotNullParameter(r4, "baseClass");
        Intrinsics.checkNotNullParameter(r5, "value");
        if (i1.i(r5, r4) == true) goto L5;
        return null;
    L5:
        Map<kotlin.reflect.c<?>, kotlinx.serialization.c<?>> r0 = this.b.get(r4);
        if (r0 == null) goto L8;
        kotlinx.serialization.c<?> r1 = r0.get(z.b(r5.getClass()));
    L10:
        if ((r1 instanceof g) == true) goto L13;
        r1 = null;
    L13:
        if (r1 == null) goto L15;
        return r1;
    L15:
        Function1<?, g<?>> r6 = this.c.get(r4);
        if (e0.m(r6, 1) == false) goto L18;
        Function1<?, g<?>> r7 = r6;
    L19:
        if (r7 != null) goto L21;
        return null;
    L21:
        return (g) r7.invoke(r5);
    L18:
        r7 = null;
        goto L19
    L8:
        r1 = null;
        goto L10
    }
}
