package com.squareup.wire;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RepeatedProtoAdapter<E> extends ProtoAdapter<List<? extends E>> {
    private final ProtoAdapter<E> originalAdapter;

    public RepeatedProtoAdapter(@NotNull ProtoAdapter<E> r3) {
        Intrinsics.g(r3, "originalAdapter");
        super(r3.getFieldEncoding$wire_runtime(), z.b(List.class));
        this.originalAdapter = r3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object decode(ProtoReader r1) {
        return decode(r1);
    }

    @Override // com.squareup.wire.ProtoAdapter
    @NotNull
    public List<E> decode(@NotNull ProtoReader r2) throws IOException {
        Intrinsics.g(r2, "reader");
        return r.e(this.originalAdapter.decode(r2));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, Object r2) {
        encode(r1, (List) r2);
    }

    public void encode(@NotNull ProtoWriter r2, @NotNull List<? extends E> r3) {
        Intrinsics.g(r2, "writer");
        Intrinsics.g(r3, "value");
        throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encodeWithTag(ProtoWriter r1, int r2, Object r3) {
        encodeWithTag(r1, r2, (List) r3);
    }

    public void encodeWithTag(@NotNull ProtoWriter r5, int r6, @Nullable List<? extends E> r7) throws IOException {
        Intrinsics.g(r5, "writer");
        if (r7 != null) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = r7.size();
    L6:
        if (r0 >= r1) goto L8;
        this.originalAdapter.encodeWithTag(r5, r6, r7.get(r0));
        r0 = r0 + 1;
        goto L6
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSize(Object r1) {
        return encodedSize((List) r1);
    }

    public int encodedSize(@NotNull List<? extends E> r2) {
        Intrinsics.g(r2, "value");
        throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSizeWithTag(int r1, Object r2) {
        return encodedSizeWithTag(r1, (List) r2);
    }

    public int encodedSizeWithTag(int r6, @Nullable List<? extends E> r7) {
        int r0 = 0;
        if (r7 != null) goto L5;
        return 0;
    L5:
        int r1 = r7.size();
        int r2 = 0;
    L6:
        if (r0 >= r1) goto L8;
        r2 = r2 + this.originalAdapter.encodedSizeWithTag(r6, r7.get(r0));
        r0 = r0 + 1;
        goto L6
    L8:
        return r2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object redact(Object r1) {
        return redact((List) r1);
    }

    @NotNull
    public List<E> redact(@NotNull List<? extends E> r2) {
        Intrinsics.g(r2, "value");
        return r.m();
    }
}
