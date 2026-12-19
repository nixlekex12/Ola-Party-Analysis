package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class l0 extends PluginGeneratedSerialDescriptor {
    private final boolean m;

    public l0(@NotNull String r2, @NotNull g0<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "generatedSerializer");
        super(r2, r3, 1);
        this.m = true;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof l0) == true) goto L8;
    L7:
        return false;
    L8:
        kotlinx.serialization.descriptors.f r3 = (kotlinx.serialization.descriptors.f) r7;
        if (Intrinsics.c(i(), r3.i()) == false) goto L7;
        l0 r8 = (l0) r7;
        if (r8.isInline() == true) goto L14;
    L16:
        boolean r9 = false;
    L17:
        if (r9 == false) goto L7;
        if (f() != r3.f()) goto L7;
        int r10 = f();
        int r2 = 0;
    L23:
        if (r2 >= r10) goto L36;
        if (Intrinsics.c(d(r2).i(), r3.d(r2).i()) == false) goto L7;
        if (Intrinsics.c(d(r2).e(), r3.d(r2).e()) == false) goto L7;
        r2 = r2 + 1;
        goto L23
    L36:
        return true;
    L14:
        if (Arrays.equals(p(), r8.p()) == false) goto L16;
        r9 = true;
        goto L17
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return this.m;
    }
}
