package kotlinx.serialization.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {
    @JvmName
    @NotNull
    public static final Void a(@Nullable String r3, @NotNull kotlin.reflect.c<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "baseClass");
        String r5 = "in the scope of '" + r4.f() + '\'';
        if (r3 != null) goto L5;
        String r6 = "Class discriminator was missing and no default polymorphic serializers were registered " + r5;
    L7:
        throw new SerializationException(r6);
    L5:
        r6 = "Class '" + r3 + "' is not registered for polymorphic serialization " + r5 + ".\nMark the base class as 'sealed' or register the serializer explicitly.";
        goto L7
    }

    @JvmName
    @NotNull
    public static final Void b(@NotNull kotlin.reflect.c<?> r1, @NotNull kotlin.reflect.c<?> r2) {
        Intrinsics.checkNotNullParameter(r1, "subClass");
        Intrinsics.checkNotNullParameter(r2, "baseClass");
        String r0 = r1.f();
        if (r0 != null) goto L5;
        r0 = String.valueOf(r1);
    L5:
        a(r0, r2);
        throw new KotlinNothingValueException();
    }
}
