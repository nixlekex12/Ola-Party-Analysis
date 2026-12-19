package com.squareup.wire;

import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.OutputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class Message<M extends Message<M, B>, B extends Builder<M, B>> implements Serializable {
    public static final Companion Companion = null;
    private static final long serialVersionUID = 0;

    @NotNull
    private final transient ProtoAdapter<M> adapter;
    private transient int cachedSerializedSize;

    @JvmField
    protected transient int hashCode;

    @NotNull
    private final transient ByteString unknownFields;

    @Metadata
    public static abstract class Builder<M extends Message<M, B>, B extends Builder<M, B>> {

        @Nullable
        private transient Buffer unknownFieldsBuffer;

        @NotNull
        private transient ByteString unknownFieldsByteString;

        @Nullable
        private transient ProtoWriter unknownFieldsWriter;

        protected Builder() {
            this.unknownFieldsByteString = ByteString.EMPTY;
        }

        private final void prepareForNewUnknownFields() {
            if (this.unknownFieldsBuffer != null) goto L9;
            this.unknownFieldsBuffer = new Buffer();
            Buffer r1 = this.unknownFieldsBuffer;
            if (r1 != null) goto L7;
            Intrinsics.r();
        L7:
            ProtoWriter r0 = new ProtoWriter(r1);
            this.unknownFieldsWriter = r0;
            r0.writeBytes(this.unknownFieldsByteString);
            this.unknownFieldsByteString = ByteString.EMPTY;
            return;
        }

        @NotNull
        public final Builder<M, B> addUnknownField(int r2, @NotNull FieldEncoding r3, @Nullable Object r4) {
            Intrinsics.g(r3, "fieldEncoding");
            prepareForNewUnknownFields();
            ProtoAdapter<?> r5 = r3.rawProtoAdapter();
            if (r5 == null) goto L10;
            ProtoWriter r0 = this.unknownFieldsWriter;
            if (r0 != null) goto L7;
            Intrinsics.r();
        L7:
            r5.encodeWithTag(r0, r2, r4);
            return this;
        L10:
            throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        }

        @NotNull
        public final Builder<M, B> addUnknownFields(@NotNull ByteString r2) {
            Intrinsics.g(r2, "unknownFields");
            if (r2.size() <= 0) goto L8;
            prepareForNewUnknownFields();
            ProtoWriter r0 = this.unknownFieldsWriter;
            if (r0 != null) goto L7;
            Intrinsics.r();
        L7:
            r0.writeBytes(r2);
        L8:
            return this;
        }

        @NotNull
        public abstract M build();

        @NotNull
        public final ByteString buildUnknownFields() {
            Buffer r0 = this.unknownFieldsBuffer;
            if (r0 == null) goto L8;
            if (r0 != null) goto L6;
            Intrinsics.r();
        L6:
            this.unknownFieldsByteString = r0.readByteString();
            this.unknownFieldsBuffer = null;
            this.unknownFieldsWriter = null;
        L8:
            return this.unknownFieldsByteString;
        }

        @NotNull
        public final Builder<M, B> clearUnknownFields() {
            this.unknownFieldsByteString = ByteString.EMPTY;
            Buffer r0 = this.unknownFieldsBuffer;
            if (r0 == null) goto L7;
            if (r0 != null) goto L6;
            Intrinsics.r();
        L6:
            r0.clear();
            this.unknownFieldsBuffer = null;
        L7:
            this.unknownFieldsWriter = null;
            return this;
        }

        @Nullable
        public final Buffer getUnknownFieldsBuffer$wire_runtime() {
            return this.unknownFieldsBuffer;
        }

        @NotNull
        public final ByteString getUnknownFieldsByteString$wire_runtime() {
            return this.unknownFieldsByteString;
        }

        @Nullable
        public final ProtoWriter getUnknownFieldsWriter$wire_runtime() {
            return this.unknownFieldsWriter;
        }

        public final void setUnknownFieldsBuffer$wire_runtime(@Nullable Buffer r1) {
            this.unknownFieldsBuffer = r1;
        }

        public final void setUnknownFieldsByteString$wire_runtime(@NotNull ByteString r2) {
            Intrinsics.g(r2, "<set-?>");
            this.unknownFieldsByteString = r2;
        }

        public final void setUnknownFieldsWriter$wire_runtime(@Nullable ProtoWriter r1) {
            this.unknownFieldsWriter = r1;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    protected Message(@NotNull ProtoAdapter<M> r2, @NotNull ByteString r3) {
        Intrinsics.g(r2, "adapter");
        Intrinsics.g(r3, "unknownFields");
        this.adapter = r2;
        this.unknownFields = r3;
    }

    @JvmName
    @NotNull
    public final ProtoAdapter<M> adapter() {
        return this.adapter;
    }

    public final void encode(@NotNull OutputStream r2) throws IOException {
        Intrinsics.g(r2, "stream");
        this.adapter.encode(r2, this);
    }

    public final void encode(@NotNull BufferedSink r2) throws IOException {
        Intrinsics.g(r2, "sink");
        this.adapter.encode(r2, this);
    }

    @NotNull
    public final byte[] encode() {
        return this.adapter.encode(this);
    }

    public final int getCachedSerializedSize$wire_runtime() {
        return this.cachedSerializedSize;
    }

    @NotNull
    public abstract B newBuilder();

    public final void setCachedSerializedSize$wire_runtime(int r1) {
        this.cachedSerializedSize = r1;
    }

    @NotNull
    public String toString() {
        return "";
    }

    @JvmName
    @NotNull
    public final ByteString unknownFields() {
        ByteString r0 = this.unknownFields;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return ByteString.EMPTY;
    }

    @NotNull
    public final M withoutUnknownFields() {
        return (M) newBuilder().clearUnknownFields().build();
    }

    @NotNull
    protected final Object writeReplace() throws ObjectStreamException {
        return new MessageSerializedForm(encode(), getClass());
    }
}
