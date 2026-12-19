package com.squareup.wire;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class EnumAdapterKt {
    @NotNull
    public static final <E extends WireEnum> E commonDecode(@NotNull EnumAdapter<E> r1, int r2, @NotNull Function1<? super Integer, ? extends E> r3) {
        Intrinsics.g(r1, "$this$commonDecode");
        Intrinsics.g(r3, "fromValue");
        E r4 = r3.invoke(Integer.valueOf(r2));
        if (r4 == null) goto L6;
        return r4;
    L6:
        throw new ProtoAdapter.EnumConstantNotFoundException(r2, r1.getType());
    }

    @NotNull
    public static final <E extends WireEnum> E commonDecode(@NotNull EnumAdapter<E> r1, @NotNull ProtoReader r2, @NotNull Function1<? super Integer, ? extends E> r3) {
        Intrinsics.g(r1, "$this$commonDecode");
        Intrinsics.g(r2, "reader");
        Intrinsics.g(r3, "fromValue");
        int r4 = r2.readVarint32();
        E r5 = r3.invoke(Integer.valueOf(r4));
        if (r5 == null) goto L6;
        return r5;
    L6:
        throw new ProtoAdapter.EnumConstantNotFoundException(r4, r1.getType());
    }

    public static final <E extends WireEnum> void commonEncode(@NotNull ProtoWriter r1, @NotNull E r2) {
        Intrinsics.g(r1, "writer");
        Intrinsics.g(r2, "value");
        r1.writeVarint32(r2.getValue());
    }

    public static final int commonEncodedSize(int r1) {
        return ProtoWriter.Companion.varint32Size$wire_runtime(r1);
    }

    public static final <E extends WireEnum> int commonEncodedSize(@NotNull E r1) {
        Intrinsics.g(r1, "value");
        return ProtoWriter.Companion.varint32Size$wire_runtime(r1.getValue());
    }

    @NotNull
    public static final <E extends WireEnum> E commonRedact(@NotNull E r1) {
        Intrinsics.g(r1, "value");
        throw new UnsupportedOperationException();
    }

    public static final int tagSize(int r1) {
        return ProtoWriter.Companion.tagSize$wire_runtime(r1);
    }
}
