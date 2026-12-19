package kotlinx.serialization.protobuf.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import kotlinx.serialization.protobuf.ProtoNumber;
import kotlinx.serialization.protobuf.ProtoPacked;
import kotlinx.serialization.protobuf.ProtoType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {
    public static final long a(@NotNull kotlinx.serialization.descriptors.f r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        List<Annotation> r9 = r7.h(r8);
        int r10 = r8 + 1;
        ProtoIntegerType r1 = ProtoIntegerType.DEFAULT;
        int r2 = r9.size();
        int r3 = 0;
        boolean r4 = false;
    L3:
        if (r3 >= r2) goto L14;
        Annotation r5 = r9.get(r3);
        if ((r5 instanceof ProtoNumber) == false) goto L8;
        r10 = ((ProtoNumber) r5).number();
    L13:
        r3 = r3 + 1;
        goto L3
    L8:
        if ((r5 instanceof ProtoType) == false) goto L11;
        r1 = ((ProtoType) r5).type();
        goto L13
    L11:
        if ((r5 instanceof ProtoPacked) == false) goto L13;
        r4 = true;
        goto L13
    L14:
        if (r4 == false) goto L16;
        long r6 = 4294967296L;
    L18:
        return r10 | (r1.getSignature$kotlinx_serialization_protobuf() | r6);
    L16:
        r6 = 0;
        goto L18
    }

    public static final int b(@NotNull kotlinx.serialization.descriptors.f r4, int r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, "descriptor");
        List<Annotation> r7 = r4.h(r5);
        int r0 = r7.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        Annotation r2 = r7.get(r1);
        if ((r2 instanceof ProtoNumber) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return ((ProtoNumber) r2).number();
    L9:
        if (r6 == false) goto L12;
        return r5;
    L12:
        return r5 + 1;
    }

    @NotNull
    public static final ProtoIntegerType c(long r4) {
        long r5 = r4 & 9223372028264841216L;
        ProtoIntegerType r0 = ProtoIntegerType.DEFAULT;
        if (r5 == r0.getSignature$kotlinx_serialization_protobuf()) goto L10;
        ProtoIntegerType r1 = ProtoIntegerType.SIGNED;
        if (r5 != r1.getSignature$kotlinx_serialization_protobuf()) goto L9;
        return r1;
    L9:
        return ProtoIntegerType.FIXED;
    L10:
        return r0;
    }

    public static final boolean d(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        kotlinx.serialization.descriptors.h r3 = r2.e();
        if (Intrinsics.c(r3, kotlinx.serialization.descriptors.e.i.a) == false) goto L6;
    L4:
        boolean r4 = true;
    L10:
        return !r4;
    L6:
        if ((r3 instanceof kotlinx.serialization.descriptors.e) == false) goto L4;
        r4 = false;
        goto L10
    }

    public static final boolean e(long r3) {
        if ((r3 & 4294967296L) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
