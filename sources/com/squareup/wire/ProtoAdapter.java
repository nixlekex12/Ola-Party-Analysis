package com.squareup.wire;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.internal.RuntimeMessageAdapter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.c;
import kotlin.text.h;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class ProtoAdapter<E> {

    @JvmField
    @NotNull
    public static final ProtoAdapter<Boolean> BOOL = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<ByteString> BYTES = null;
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Double> DOUBLE = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Integer> FIXED32 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Long> FIXED64 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Float> FLOAT = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Integer> INT32 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Long> INT64 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Integer> SFIXED32 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Long> SFIXED64 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Integer> SINT32 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Long> SINT64 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<String> STRING = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Integer> UINT32 = null;

    @JvmField
    @NotNull
    public static final ProtoAdapter<Long> UINT64 = null;

    @NotNull
    private final FieldEncoding fieldEncoding;

    @Nullable
    private final ProtoAdapter<List<E>> packedAdapter;

    @Nullable
    private final ProtoAdapter<List<E>> repeatedAdapter;

    @Nullable
    private final c<?> type;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <M extends Message<?, ?>> ProtoAdapter<M> get(@NotNull M r2) {
            Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
            return get(r2.getClass());
        }

        @JvmStatic
        @NotNull
        public final <M> ProtoAdapter<M> get(@NotNull Class<M> r6) {
            Intrinsics.g(r6, "type");
            Object r2 = r6.getField("ADAPTER").get(null);     // Catch: NoSuchFieldException -> L9 IllegalAccessException -> L12
            if (r2 == null) goto L8;
            return (ProtoAdapter) r2;
        L8:
            throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<M>");     // Catch: NoSuchFieldException -> L9 IllegalAccessException -> L12
        L12:
            e = move-exception;
            throw new IllegalArgumentException("failed to access " + r6.getName() + "#ADAPTER", e);
        L9:
            e = move-exception;
            throw new IllegalArgumentException("failed to access " + r6.getName() + "#ADAPTER", e);
        }

        @JvmStatic
        @NotNull
        public final ProtoAdapter<?> get(@NotNull String r9) {
            Intrinsics.g(r9, "adapterString");
            int r1 = h.g0(r9, '#', 0, false, 6, null);     // Catch: ClassNotFoundException -> L9 NoSuchFieldException -> L12 IllegalAccessException -> L15
            String r2 = r9.substring(0, r1);     // Catch: ClassNotFoundException -> L9 NoSuchFieldException -> L12 IllegalAccessException -> L15
            Intrinsics.d(r2, "(this as java.lang.Strin…ing(startIndex, endIndex)");     // Catch: ClassNotFoundException -> L9 NoSuchFieldException -> L12 IllegalAccessException -> L15
            String r3 = r9.substring(r1 + 1);     // Catch: ClassNotFoundException -> L9 NoSuchFieldException -> L12 IllegalAccessException -> L15
            Intrinsics.d(r3, "(this as java.lang.String).substring(startIndex)");     // Catch: ClassNotFoundException -> L9 NoSuchFieldException -> L12 IllegalAccessException -> L15
            Object r4 = Class.forName(r2).getField(r3).get(null);     // Catch: ClassNotFoundException -> L9 NoSuchFieldException -> L12 IllegalAccessException -> L15
            if (r4 == null) goto L8;
            return (ProtoAdapter) r4;
        L8:
            throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");     // Catch: ClassNotFoundException -> L9 NoSuchFieldException -> L12 IllegalAccessException -> L15
        L9:
            e = move-exception;
            throw new IllegalArgumentException("failed to access " + r9, e);
        L15:
            e = move-exception;
            throw new IllegalArgumentException("failed to access " + r9, e);
        L12:
            e = move-exception;
            throw new IllegalArgumentException("failed to access " + r9, e);
        }

        @JvmStatic
        @NotNull
        public final <E extends WireEnum> EnumAdapter<E> newEnumAdapter(@NotNull Class<E> r2) {
            Intrinsics.g(r2, "type");
            return new RuntimeEnumAdapter(r2);
        }

        @JvmStatic
        @NotNull
        public final <K, V> ProtoAdapter<Map<K, V>> newMapAdapter(@NotNull ProtoAdapter<K> r2, @NotNull ProtoAdapter<V> r3) {
            Intrinsics.g(r2, "keyAdapter");
            Intrinsics.g(r3, "valueAdapter");
            return new MapProtoAdapter(r2, r3);
        }

        @JvmStatic
        @NotNull
        public final <M extends Message<M, B>, B extends Message.Builder<M, B>> ProtoAdapter<M> newMessageAdapter(@NotNull Class<M> r2) {
            Intrinsics.g(r2, "type");
            return RuntimeMessageAdapter.Companion.create(r2);
        }
    }

    @Metadata
    public static final class EnumConstantNotFoundException extends IllegalArgumentException {

        @JvmField
        public final int value;

        public EnumConstantNotFoundException(int r2, @NotNull Class<?> r3) {
            Intrinsics.g(r3, "type");
            this(r2, a.c(r3));
        }

        public EnumConstantNotFoundException(int r3, @Nullable c<?> r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("Unknown enum tag ");
            r0.append(r3);
            r0.append(" for ");
            if (r4 == null) goto L7;
            Class r5 = a.a(r4);
            if (r5 == null) goto L7;
            String r6 = r5.getName();
        L8:
            r0.append(r6);
            super(r0.toString());
            this.value = r3;
            return;
        L7:
            r6 = null;
            goto L8
        }
    }

    static {
        Companion = new Companion(null);
        BOOL = ProtoAdapterKt.commonBool();
        INT32 = ProtoAdapterKt.commonInt32();
        UINT32 = ProtoAdapterKt.commonUint32();
        SINT32 = ProtoAdapterKt.commonSint32();
        FIXED32 = ProtoAdapterKt.commonFixed32();
        SFIXED32 = ProtoAdapterKt.commonSfixed32();
        INT64 = ProtoAdapterKt.commonInt64();
        UINT64 = ProtoAdapterKt.commonUint64();
        SINT64 = ProtoAdapterKt.commonSint64();
        FIXED64 = ProtoAdapterKt.commonFixed64();
        SFIXED64 = ProtoAdapterKt.commonSfixed64();
        FLOAT = ProtoAdapterKt.commonFloat();
        DOUBLE = ProtoAdapterKt.commonDouble();
        BYTES = ProtoAdapterKt.commonBytes();
        STRING = ProtoAdapterKt.commonString();
    }

    public ProtoAdapter(@NotNull FieldEncoding r2, @NotNull Class<?> r3) {
        Intrinsics.g(r2, "fieldEncoding");
        Intrinsics.g(r3, "type");
        this(r2, a.c(r3));
    }

    public ProtoAdapter(@NotNull FieldEncoding r3, @Nullable c<?> r4) {
        Intrinsics.g(r3, "fieldEncoding");
        this.fieldEncoding = r3;
        this.type = r4;
        boolean r5 = this instanceof PackedProtoAdapter;
        RepeatedProtoAdapter r0 = null;
        if (r5 == false) goto L5;
    L18:
        PackedProtoAdapter r6 = null;
    L19:
        this.packedAdapter = r6;
        if ((this instanceof RepeatedProtoAdapter) == true) goto L24;
        if (r5 == true) goto L24;
        r0 = new RepeatedProtoAdapter(this);
    L24:
        this.repeatedAdapter = r0;
        return;
    L5:
        if ((this instanceof RepeatedProtoAdapter) == true) goto L18;
        FieldEncoding r1 = FieldEncoding.LENGTH_DELIMITED;
        if (r3 == r1) goto L18;
        if (getFieldEncoding$wire_runtime() == r1) goto L13;
        boolean r7 = true;
    L14:
        if (r7 == false) goto L17;
        r6 = new PackedProtoAdapter(this);
        goto L19
    L17:
        throw new IllegalArgumentException("Unable to pack a length-delimited type.".toString());
    L13:
        r7 = false;
        goto L14
    }

    @JvmStatic
    @NotNull
    public static final <M extends Message<?, ?>> ProtoAdapter<M> get(@NotNull M r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @NotNull
    public static final <M> ProtoAdapter<M> get(@NotNull Class<M> r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @NotNull
    public static final ProtoAdapter<?> get(@NotNull String r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @NotNull
    public static final <E extends WireEnum> EnumAdapter<E> newEnumAdapter(@NotNull Class<E> r1) {
        return Companion.newEnumAdapter(r1);
    }

    @JvmStatic
    @NotNull
    public static final <K, V> ProtoAdapter<Map<K, V>> newMapAdapter(@NotNull ProtoAdapter<K> r1, @NotNull ProtoAdapter<V> r2) {
        return Companion.newMapAdapter(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> ProtoAdapter<M> newMessageAdapter(@NotNull Class<M> r1) {
        return Companion.newMessageAdapter(r1);
    }

    @NotNull
    public final ProtoAdapter<List<E>> asPacked() {
        if (this.fieldEncoding == FieldEncoding.LENGTH_DELIMITED) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        ProtoAdapter<List<E>> r1 = this.packedAdapter;
        if (r1 == null) goto L11;
        return r1;
    L11:
        throw new UnsupportedOperationException("Can't create a packed adapter from a packed or repeated adapter.");
    L13:
        throw new IllegalArgumentException("Unable to pack a length-delimited type.".toString());
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final ProtoAdapter<List<E>> asRepeated() {
        ProtoAdapter<List<E>> r0 = this.repeatedAdapter;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new UnsupportedOperationException("Can't create a repeated adapter from a repeated or packed adapter.");
    }

    public abstract E decode(@NotNull ProtoReader r1) throws IOException;

    public final E decode(@NotNull InputStream r2) throws IOException {
        Intrinsics.g(r2, "stream");
        return decode(Okio.buffer(Okio.source(r2)));
    }

    public final E decode(@NotNull BufferedSource r2) throws IOException {
        Intrinsics.g(r2, "source");
        return decode(new ProtoReader(r2));
    }

    public final E decode(@NotNull ByteString r2) throws IOException {
        Intrinsics.g(r2, "bytes");
        return decode(new Buffer().write(r2));
    }

    public final E decode(@NotNull byte[] r2) throws IOException {
        Intrinsics.g(r2, "bytes");
        return decode(new Buffer().write(r2));
    }

    public abstract void encode(@NotNull ProtoWriter r1, E r2) throws IOException;

    public final void encode(@NotNull OutputStream r2, E r3) throws IOException {
        Intrinsics.g(r2, "stream");
        BufferedSink r4 = Okio.buffer(Okio.sink(r2));
        encode(r4, r3);
        r4.emit();
    }

    public final void encode(@NotNull BufferedSink r2, E r3) throws IOException {
        Intrinsics.g(r2, "sink");
        encode(new ProtoWriter(r2), r3);
    }

    @NotNull
    public final byte[] encode(E r2) {
        Buffer r0 = new Buffer();
        encode(r0, r2);
        return r0.readByteArray();
    }

    public void encodeWithTag(@NotNull ProtoWriter r2, int r3, @Nullable E r4) throws IOException {
        Intrinsics.g(r2, "writer");
        if (r4 == null) goto L10;
        r2.writeTag(r3, getFieldEncoding$wire_runtime());
        if (getFieldEncoding$wire_runtime() != FieldEncoding.LENGTH_DELIMITED) goto L8;
        r2.writeVarint32(encodedSize(r4));
    L8:
        encode(r2, r4);
        return;
    }

    public abstract int encodedSize(E r1);

    public int encodedSizeWithTag(int r3, @Nullable E r4) {
        if (r4 != null) goto L4;
        return 0;
    L4:
        int r5 = encodedSize(r4);
        if (getFieldEncoding$wire_runtime() != FieldEncoding.LENGTH_DELIMITED) goto L8;
        r5 = r5 + ProtoWriter.Companion.varint32Size$wire_runtime(r5);
    L8:
        return ProtoWriter.Companion.tagSize$wire_runtime(r3) + r5;
    }

    @NotNull
    public final FieldEncoding getFieldEncoding$wire_runtime() {
        return this.fieldEncoding;
    }

    @Nullable
    public final ProtoAdapter<List<E>> getPackedAdapter$wire_runtime() {
        return this.packedAdapter;
    }

    @Nullable
    public final ProtoAdapter<List<E>> getRepeatedAdapter$wire_runtime() {
        return this.repeatedAdapter;
    }

    @Nullable
    public final c<?> getType() {
        return this.type;
    }

    public abstract E redact(E r1);

    @NotNull
    public String toString(E r1) {
        return String.valueOf(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ProtoAdapter<?> withLabel$wire_runtime(@NotNull WireField.Label r2) {
        Intrinsics.g(r2, "label");
        if (r2.isRepeated() == false) goto L9;
        if (r2.isPacked() == false) goto L11;
        return asPacked();
    L11:
        return asRepeated();
    L9:
        return this;
    }
}
