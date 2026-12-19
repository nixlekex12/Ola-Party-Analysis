package kotlinx.serialization.internal;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class l1 {
    public static final int a(@NotNull kotlinx.serialization.descriptors.f r5, @NotNull kotlinx.serialization.descriptors.f[] r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "typeParams");
        int r0 = (r5.i().hashCode() * 31) + Arrays.hashCode(r6);
        Iterable<kotlinx.serialization.descriptors.f> r7 = kotlinx.serialization.descriptors.g.a(r5);
        Iterator<kotlinx.serialization.descriptors.f> r8 = r7.iterator();
        int r1 = 1;
        int r2 = 1;
    L3:
        int r4 = 0;
        if (r8.hasNext() == false) goto L9;
        int r3 = r2 * 31;
        String r9 = r8.next().i();
        if (r9 == null) goto L8;
        r4 = r9.hashCode();
    L8:
        r2 = r3 + r4;
        goto L3
    L9:
        Iterator<kotlinx.serialization.descriptors.f> r10 = r7.iterator();
    L11:
        if (r10.hasNext() == false) goto L18;
        int r11 = r1 * 31;
        kotlinx.serialization.descriptors.h r12 = r10.next().e();
        if (r12 == null) goto L15;
        int r13 = r12.hashCode();
    L16:
        r1 = r11 + r13;
        goto L11
    L15:
        r13 = 0;
        goto L16
    L18:
        return (((r0 * 31) + r2) * 31) + r1;
    }
}
