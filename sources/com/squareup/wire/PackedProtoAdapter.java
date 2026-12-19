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
public final class PackedProtoAdapter<E> extends ProtoAdapter<List<? extends E>> {
    private final ProtoAdapter<E> originalAdapter;

    public PackedProtoAdapter(@NotNull ProtoAdapter<E> r3) {
        Intrinsics.g(r3, "originalAdapter");
        super(FieldEncoding.LENGTH_DELIMITED, z.b(List.class));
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

    public void encode(@NotNull ProtoWriter r5, @NotNull List<? extends E> r6) throws IOException {
        Intrinsics.g(r5, "writer");
        Intrinsics.g(r6, "value");
        int r0 = r6.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.originalAdapter.encode(r5, r6.get(r1));
        r1 = r1 + 1;
        goto L3
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encodeWithTag(ProtoWriter r1, int r2, Object r3) {
        encodeWithTag(r1, r2, (List) r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void encodeWithTag(@NotNull ProtoWriter r2, int r3, @Nullable List<? extends E> r4) throws IOException {
        Intrinsics.g(r2, "writer");
        if (r4 != 0) goto L5;
        return;
    L5:
        if ((!r4.isEmpty()) == false) goto L9;
        super.encodeWithTag(r2, r3, r4);
        return;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSize(Object r1) {
        return encodedSize((List) r1);
    }

    public int encodedSize(@NotNull List<? extends E> r6) {
        Intrinsics.g(r6, "value");
        int r0 = r6.size();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r2 = r2 + this.originalAdapter.encodedSize(r6.get(r1));
        r1 = r1 + 1;
        goto L3
    L5:
        return r2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSizeWithTag(int r1, Object r2) {
        return encodedSizeWithTag(r1, (List) r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int encodedSizeWithTag(int r2, @Nullable List<? extends E> r3) {
        if (r3 != 0) goto L4;
    L7:
        return 0;
    L4:
        if (r3.isEmpty() == true) goto L7;
        return super.encodedSizeWithTag(r2, r3);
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
