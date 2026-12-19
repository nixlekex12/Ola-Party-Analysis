package com.squareup.wire;

import com.squareup.wire.WireEnum;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class EnumAdapter<E extends WireEnum> extends ProtoAdapter<E> {
    public EnumAdapter(@NotNull Class<E> r2) {
        Intrinsics.g(r2, "type");
        this(a.c(r2));
    }

    protected EnumAdapter(@NotNull c<E> r2) {
        Intrinsics.g(r2, "type");
        super(FieldEncoding.VARINT, r2);
    }

    @NotNull
    public final E decode(int r3) {
        E r0 = (E) fromValue(r3);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new ProtoAdapter.EnumConstantNotFoundException(r3, getType());
    }

    @Override // com.squareup.wire.ProtoAdapter
    @NotNull
    public E decode(@NotNull ProtoReader r3) throws IOException {
        Intrinsics.g(r3, "reader");
        int r4 = r3.readVarint32();
        E r0 = (E) fromValue(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new ProtoAdapter.EnumConstantNotFoundException(r4, getType());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object decode(ProtoReader r1) {
        return decode(r1);
    }

    public void encode(@NotNull ProtoWriter r2, @NotNull E r3) throws IOException {
        Intrinsics.g(r2, "writer");
        Intrinsics.g(r3, "value");
        r2.writeVarint32(r3.getValue());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, Object r2) {
        encode(r1, (WireEnum) r2);
    }

    public final void encodeWithTag(@NotNull ProtoWriter r2, int r3, @Nullable Integer r4) {
        Intrinsics.g(r2, "writer");
        if (r4 != null) goto L5;
        return;
    L5:
        r2.writeTag(r3, getFieldEncoding$wire_runtime());
        r2.writeVarint32(r4.intValue());
    }

    public final int encodedSize(int r2) {
        return ProtoWriter.Companion.varint32Size$wire_runtime(r2);
    }

    public int encodedSize(@NotNull E r2) {
        Intrinsics.g(r2, "value");
        return ProtoWriter.Companion.varint32Size$wire_runtime(r2.getValue());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSize(Object r1) {
        return encodedSize((WireEnum) r1);
    }

    public final int encodedSizeWithTag(int r2, @Nullable Integer r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return encodedSize(r3.intValue()) + ProtoWriter.Companion.tagSize$wire_runtime(r2);
    }

    @Nullable
    protected abstract E fromValue(int r1);

    @NotNull
    public E redact(@NotNull E r2) {
        Intrinsics.g(r2, "value");
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object redact(Object r1) {
        return redact((WireEnum) r1);
    }
}
