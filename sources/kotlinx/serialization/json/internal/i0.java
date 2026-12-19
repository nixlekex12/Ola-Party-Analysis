package kotlinx.serialization.json.internal;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonClassDiscriminator;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i0 {
    public static final /* synthetic */ void a(kotlinx.serialization.g r0, kotlinx.serialization.g r1, String r2) {
        f(r0, r1, r2);
    }

    public static final void b(@NotNull kotlinx.serialization.descriptors.h r1) {
        Intrinsics.checkNotNullParameter(r1, "kind");
        if ((r1 instanceof kotlinx.serialization.descriptors.h.b) == true) goto L14;
        if ((r1 instanceof kotlinx.serialization.descriptors.e) == true) goto L12;
        if ((r1 instanceof kotlinx.serialization.descriptors.d) == true) goto L10;
        return;
    L10:
        throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself".toString());
    L12:
        throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
    L14:
        throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
    }

    @NotNull
    public static final String c(@NotNull kotlinx.serialization.descriptors.f r2, @NotNull kotlinx.serialization.json.a r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "json");
        Iterator<Annotation> r4 = r2.getAnnotations().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        Annotation r0 = r4.next();
        if ((r0 instanceof JsonClassDiscriminator) == false) goto L4;
        return ((JsonClassDiscriminator) r0).discriminator();
    L10:
        return r3.g().c();
    }

    public static final <T> T d(@NotNull kotlinx.serialization.json.f r4, @NotNull kotlinx.serialization.b<T> r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "deserializer");
        if ((r5 instanceof kotlinx.serialization.internal.b) == false) goto L24;
        if (r4.d().g().k() == true) goto L24;
        String r0 = c(r5.getDescriptor(), r4.d());
        kotlinx.serialization.json.g r1 = r4.O();
        kotlinx.serialization.descriptors.f r2 = r5.getDescriptor();
        if ((r1 instanceof JsonObject) == false) goto L22;
        JsonObject r3 = (JsonObject) r1;
        kotlinx.serialization.json.g r6 = (kotlinx.serialization.json.g) r3.get(r0);
        if (r6 == null) goto L14;
        kotlinx.serialization.json.s r7 = kotlinx.serialization.json.i.l(r6);
        if (r7 == null) goto L14;
        String r8 = r7.a();
    L15:
        kotlinx.serialization.b<? extends T> r9 = ((kotlinx.serialization.internal.b) r5).c(r4, r8);
        if (r9 != null) goto L18;
        e(r8, r3);
        throw new KotlinNothingValueException();
    L18:
        return (T) p0.b(r4.d(), r0, r3, r9);
    L14:
        r8 = null;
        goto L15
    L22:
        throw w.e(-1, "Expected " + kotlin.jvm.internal.z.b(JsonObject.class) + " as the serialized body of " + r2.i() + ", but had " + kotlin.jvm.internal.z.b(r1.getClass()));
    L24:
        return r5.deserialize(r4);
    }

    @JvmName
    @NotNull
    public static final Void e(@Nullable String r3, @NotNull JsonObject r4) {
        Intrinsics.checkNotNullParameter(r4, "jsonTree");
        if (r3 != null) goto L5;
        String r5 = "missing class discriminator ('null')";
    L7:
        throw w.f(-1, "Polymorphic serializer was not found for " + r5, r4.toString());
    L5:
        r5 = "class discriminator '" + r3 + '\'';
        goto L7
    }

    private static final void f(kotlinx.serialization.g<?> r0, kotlinx.serialization.g<Object> r1, String r2) {
    }
}
