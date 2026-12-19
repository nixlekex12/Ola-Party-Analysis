package com.squareup.wire;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.reflect.c;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ProtoAdapterKt {
    private static final int FIXED_32_SIZE = 4;
    private static final int FIXED_64_SIZE = 8;
    private static final int FIXED_BOOL_SIZE = 1;

    @NotNull
    public static final ProtoAdapter<Boolean> commonBool() {
        final FieldEncoding r1 = FieldEncoding.VARINT;
        final c r2 = z.b(Boolean.TYPE);
        return new AnonymousClass1(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<ByteString> commonBytes() {
        final FieldEncoding r1 = FieldEncoding.LENGTH_DELIMITED;
        final c r2 = z.b(ByteString.class);
        return new C39931(r1, r2);
    }

    @NotNull
    public static final <E> ProtoAdapter<List<E>> commonCreatePacked(@NotNull ProtoAdapter<E> r2) {
        Intrinsics.g(r2, "$this$commonCreatePacked");
        if (r2.getFieldEncoding$wire_runtime() == FieldEncoding.LENGTH_DELIMITED) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return new PackedProtoAdapter(r2);
    L10:
        throw new IllegalArgumentException("Unable to pack a length-delimited type.".toString());
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static final <E> ProtoAdapter<List<E>> commonCreateRepeated(@NotNull ProtoAdapter<E> r1) {
        Intrinsics.g(r1, "$this$commonCreateRepeated");
        return new RepeatedProtoAdapter(r1);
    }

    public static final <E> E commonDecode(@NotNull ProtoAdapter<E> r1, @NotNull BufferedSource r2) {
        Intrinsics.g(r1, "$this$commonDecode");
        Intrinsics.g(r2, "source");
        return r1.decode(new ProtoReader(r2));
    }

    public static final <E> E commonDecode(@NotNull ProtoAdapter<E> r1, @NotNull ByteString r2) {
        Intrinsics.g(r1, "$this$commonDecode");
        Intrinsics.g(r2, "bytes");
        return r1.decode(new Buffer().write(r2));
    }

    public static final <E> E commonDecode(@NotNull ProtoAdapter<E> r1, @NotNull byte[] r2) {
        Intrinsics.g(r1, "$this$commonDecode");
        Intrinsics.g(r2, "bytes");
        return r1.decode(new Buffer().write(r2));
    }

    @NotNull
    public static final ProtoAdapter<Double> commonDouble() {
        final FieldEncoding r1 = FieldEncoding.FIXED64;
        final c r2 = z.b(Double.TYPE);
        return new C39941(r1, r2);
    }

    public static final <E> void commonEncode(@NotNull ProtoAdapter<E> r1, @NotNull BufferedSink r2, E r3) {
        Intrinsics.g(r1, "$this$commonEncode");
        Intrinsics.g(r2, "sink");
        r1.encode(new ProtoWriter(r2), r3);
    }

    @NotNull
    public static final <E> byte[] commonEncode(@NotNull ProtoAdapter<E> r1, E r2) {
        Intrinsics.g(r1, "$this$commonEncode");
        Buffer r0 = new Buffer();
        r1.encode(r0, r2);
        return r0.readByteArray();
    }

    public static final <E> void commonEncodeWithTag(@NotNull ProtoAdapter<E> r1, @NotNull ProtoWriter r2, int r3, @Nullable E r4) {
        Intrinsics.g(r1, "$this$commonEncodeWithTag");
        Intrinsics.g(r2, "writer");
        if (r4 != null) goto L5;
        return;
    L5:
        r2.writeTag(r3, r1.getFieldEncoding$wire_runtime());
        if (r1.getFieldEncoding$wire_runtime() != FieldEncoding.LENGTH_DELIMITED) goto L8;
        r2.writeVarint32(r1.encodedSize(r4));
    L8:
        r1.encode(r2, r4);
    }

    public static final <E> int commonEncodedSizeWithTag(@NotNull ProtoAdapter<E> r1, int r2, @Nullable E r3) {
        Intrinsics.g(r1, "$this$commonEncodedSizeWithTag");
        if (r3 != null) goto L6;
        return 0;
    L6:
        int r4 = r1.encodedSize(r3);
        if (r1.getFieldEncoding$wire_runtime() != FieldEncoding.LENGTH_DELIMITED) goto L10;
        r4 = r4 + ProtoWriter.Companion.varint32Size$wire_runtime(r4);
    L10:
        return r4 + ProtoWriter.Companion.tagSize$wire_runtime(r2);
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonFixed32() {
        final FieldEncoding r1 = FieldEncoding.FIXED32;
        final c r2 = z.b(Integer.TYPE);
        return new C39951(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<Long> commonFixed64() {
        final FieldEncoding r1 = FieldEncoding.FIXED64;
        final c r2 = z.b(Long.TYPE);
        return new C39961(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<Float> commonFloat() {
        final FieldEncoding r1 = FieldEncoding.FIXED32;
        final c r2 = z.b(Float.TYPE);
        return new C39971(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonInt32() {
        final FieldEncoding r1 = FieldEncoding.VARINT;
        final c r2 = z.b(Integer.TYPE);
        return new C39981(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<Long> commonInt64() {
        final FieldEncoding r1 = FieldEncoding.VARINT;
        final c r2 = z.b(Long.TYPE);
        return new C39991(r1, r2);
    }

    @NotNull
    public static final <K, V> ProtoAdapter<Map<K, V>> commonNewMapAdapter(@NotNull ProtoAdapter<K> r1, @NotNull ProtoAdapter<V> r2) {
        Intrinsics.g(r1, "keyAdapter");
        Intrinsics.g(r2, "valueAdapter");
        return new MapProtoAdapter(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonSfixed32() {
        return commonFixed32();
    }

    @NotNull
    public static final ProtoAdapter<Long> commonSfixed64() {
        return commonFixed64();
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonSint32() {
        final FieldEncoding r1 = FieldEncoding.VARINT;
        final c r2 = z.b(Integer.TYPE);
        return new C40001(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<Long> commonSint64() {
        final FieldEncoding r1 = FieldEncoding.VARINT;
        final c r2 = z.b(Long.TYPE);
        return new C40011(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<String> commonString() {
        final FieldEncoding r1 = FieldEncoding.LENGTH_DELIMITED;
        final c r2 = z.b(String.class);
        return new C40021(r1, r2);
    }

    @NotNull
    public static final <E> String commonToString(E r0) {
        return String.valueOf(r0);
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonUint32() {
        final FieldEncoding r1 = FieldEncoding.VARINT;
        final c r2 = z.b(Integer.TYPE);
        return new C40031(r1, r2);
    }

    @NotNull
    public static final ProtoAdapter<Long> commonUint64() {
        final FieldEncoding r1 = FieldEncoding.VARINT;
        final c r2 = z.b(Long.TYPE);
        return new C40041(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <E> ProtoAdapter<?> commonWithLabel(@NotNull ProtoAdapter<E> r1, @NotNull WireField.Label r2) {
        Intrinsics.g(r1, "$this$commonWithLabel");
        Intrinsics.g(r2, "label");
        if (r2.isRepeated() == true) goto L5;
        return r1;
    L5:
        if (r2.isPacked() == false) goto L8;
        return r1.asPacked();
    L8:
        return r1.asRepeated();
    }
}
