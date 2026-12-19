package kotlinx.serialization.json;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.json.internal.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i {
    @NotNull
    public static final s a(@Nullable Boolean r2) {
        if (r2 != null) goto L6;
        return JsonNull.INSTANCE;
    L6:
        return new n(r2, false);
    }

    @NotNull
    public static final s b(@Nullable Number r2) {
        if (r2 != null) goto L6;
        return JsonNull.INSTANCE;
    L6:
        return new n(r2, false);
    }

    @NotNull
    public static final s c(@Nullable String r2) {
        if (r2 != null) goto L6;
        return JsonNull.INSTANCE;
    L6:
        return new n(r2, true);
    }

    private static final Void d(g r3, String r4) {
        throw new IllegalArgumentException("Element " + z.b(r3.getClass()) + " is not a " + r4);
    }

    @Nullable
    public static final Boolean e(@NotNull s r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return o0.d(r1.a());
    }

    @Nullable
    public static final String f(@NotNull s r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof JsonNull) == false) goto L6;
        return null;
    L6:
        return r1.a();
    }

    public static final double g(@NotNull s r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return Double.parseDouble(r2.a());
    }

    @Nullable
    public static final Double h(@NotNull s r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return kotlin.text.h.l(r1.a());
    }

    public static final float i(@NotNull s r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Float.parseFloat(r1.a());
    }

    public static final int j(@NotNull s r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Integer.parseInt(r1.a());
    }

    @NotNull
    public static final JsonObject k(@NotNull g r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof JsonObject) == false) goto L5;
        JsonObject r0 = (JsonObject) r1;
    L6:
        if (r0 == null) goto L8;
        return r0;
    L8:
        d(r1, "JsonObject");
        throw new KotlinNothingValueException();
    L5:
        r0 = null;
        goto L6
    }

    @NotNull
    public static final s l(@NotNull g r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof s) == false) goto L5;
        s r0 = (s) r1;
    L6:
        if (r0 == null) goto L8;
        return r0;
    L8:
        d(r1, "JsonPrimitive");
        throw new KotlinNothingValueException();
    L5:
        r0 = null;
        goto L6
    }

    public static final long m(@NotNull s r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return Long.parseLong(r2.a());
    }

    @Nullable
    public static final Long n(@NotNull s r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return kotlin.text.h.p(r1.a());
    }
}
