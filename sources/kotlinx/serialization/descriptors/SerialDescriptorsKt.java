package kotlinx.serialization.descriptors;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.internal.r1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class SerialDescriptorsKt {
    @NotNull
    public static final f a(@NotNull String r1, @NotNull e r2) {
        Intrinsics.checkNotNullParameter(r1, "serialName");
        Intrinsics.checkNotNullParameter(r2, "kind");
        if ((!kotlin.text.h.C(r1)) == false) goto L7;
        return r1.a(r1, r2);
    L7:
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    @NotNull
    public static final f b(@NotNull String r7, @NotNull f[] r8, @NotNull Function1<? super a, Unit> r9) {
        Intrinsics.checkNotNullParameter(r7, "serialName");
        Intrinsics.checkNotNullParameter(r8, "typeParameters");
        Intrinsics.checkNotNullParameter(r9, "builderAction");
        if ((!kotlin.text.h.C(r7)) == false) goto L7;
        a r6 = new a(r7);
        r9.invoke(r6);
        return new SerialDescriptorImpl(r7, i.a.a, r6.f().size(), j.h0(r8), r6);
    L7:
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    @InternalSerializationApi
    @NotNull
    public static final f c(@NotNull String r7, @NotNull h r8, @NotNull f[] r9, @NotNull Function1<? super a, Unit> r10) {
        Intrinsics.checkNotNullParameter(r7, "serialName");
        Intrinsics.checkNotNullParameter(r8, "kind");
        Intrinsics.checkNotNullParameter(r9, "typeParameters");
        Intrinsics.checkNotNullParameter(r10, "builder");
        if ((!kotlin.text.h.C(r7)) == false) goto L11;
        if ((!Intrinsics.c(r8, i.a.a)) == false) goto L9;
        a r6 = new a(r7);
        r10.invoke(r6);
        return new SerialDescriptorImpl(r7, r8, r6.f().size(), j.h0(r9), r6);
    L9:
        throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead".toString());
    L11:
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static /* synthetic */ f d(String r0, h r1, f[] r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 8) == 0) goto L6;
        r3 = SerialDescriptorsKt$buildSerialDescriptor$1.INSTANCE;
    L6:
        return c(r0, r1, r2, r3);
    }
}
