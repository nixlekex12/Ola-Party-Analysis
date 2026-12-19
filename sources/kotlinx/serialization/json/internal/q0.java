package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class q0 {
    @NotNull
    public static final kotlinx.serialization.descriptors.f a(@NotNull kotlinx.serialization.descriptors.f r2, @NotNull kotlinx.serialization.modules.d r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "module");
        if (Intrinsics.c(r2.e(), kotlinx.serialization.descriptors.h.a.a) == false) goto L11;
        kotlinx.serialization.descriptors.f r0 = kotlinx.serialization.descriptors.b.b(r3, r2);
        if (r0 == null) goto L14;
        kotlinx.serialization.descriptors.f r4 = a(r0, r3);
        if (r4 != null) goto L15;
        return r2;
    L15:
        return r4;
    L14:
        return r2;
    L11:
        if (r2.isInline() == true) goto L13;
        return r2;
    L13:
        return a(r2.d(0), r3);
    }

    @NotNull
    public static final WriteMode b(@NotNull kotlinx.serialization.json.a r2, @NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "desc");
        kotlinx.serialization.descriptors.h r0 = r3.e();
        if ((r0 instanceof kotlinx.serialization.descriptors.d) == false) goto L6;
        return WriteMode.POLY_OBJ;
    L6:
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.b.a) == false) goto L9;
    L24:
        return WriteMode.LIST;
    L9:
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.c.a) == false) goto L22;
        kotlinx.serialization.descriptors.f r4 = a(r3.d(0), r2.a());
        kotlinx.serialization.descriptors.h r1 = r4.e();
        if ((r1 instanceof kotlinx.serialization.descriptors.e) == true) goto L25;
        if (Intrinsics.c(r1, kotlinx.serialization.descriptors.h.b.a) == true) goto L25;
        if (r2.g().b() == true) goto L24;
        throw w.d(r4);
    L25:
        return WriteMode.MAP;
    L22:
        return WriteMode.OBJ;
    }
}
