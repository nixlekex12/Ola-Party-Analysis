package com.squareup.wire;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ProtoReader {
    public static final Companion Companion = null;
    private static final int FIELD_ENCODING_MASK = 7;
    private static final int RECURSION_LIMIT = 65;
    private static final int STATE_END_GROUP = 4;
    private static final int STATE_FIXED32 = 5;
    private static final int STATE_FIXED64 = 1;
    private static final int STATE_LENGTH_DELIMITED = 2;
    private static final int STATE_PACKED_TAG = 7;
    private static final int STATE_START_GROUP = 3;
    private static final int STATE_TAG = 6;
    private static final int STATE_VARINT = 0;
    public static final int TAG_FIELD_ENCODING_BITS = 3;
    private final List<Buffer> bufferStack;
    private long limit;
    private FieldEncoding nextFieldEncoding;
    private long pos;
    private long pushedLimit;
    private int recursionDepth;
    private final BufferedSource source;
    private int state;
    private int tag;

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

    public ProtoReader(@NotNull BufferedSource r3) {
        Intrinsics.g(r3, "source");
        this.source = r3;
        this.limit = Long.MAX_VALUE;
        this.state = 2;
        this.tag = -1;
        this.pushedLimit = -1;
        this.bufferStack = new ArrayList();
    }

    private final void afterPackableScalar(int r7) throws IOException {
        if (this.state != r7) goto L5;
    L4:
        this.state = 6;
        return;
    L5:
        long r2 = this.pos;
        long r4 = this.limit;
        if (r2 > r4) goto L13;
        if (r2 != r4) goto L10;
        this.limit = this.pushedLimit;
        this.pushedLimit = -1;
        goto L4
    L10:
        this.state = 7;
        return;
    L13:
        throw new IOException("Expected to end at " + this.limit + " but was " + this.pos);
    }

    private final long beforeLengthDelimitedScalar() throws IOException {
        if (this.state != 2) goto L7;
        long r0 = this.limit - this.pos;
        this.source.require(r0);
        this.state = 6;
        this.pos = this.limit;
        this.limit = this.pushedLimit;
        this.pushedLimit = -1;
        return r0;
    L7:
        throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.state);
    }

    private final int internalReadVarint32() {
        this.source.require(1);
        this.pos++;
        byte r0 = this.source.readByte();
        if (r0 < 0) goto L5;
        return r0;
    L5:
        int r1 = r0 & 127;
        this.source.require(1);
        this.pos++;
        byte r3 = this.source.readByte();
        if (r3 < 0) goto L9;
        int r2 = r3 << 7;
    L25:
        return r1 | r2;
    L9:
        r1 = r1 | ((r3 & 127) << 7);
        this.source.require(1);
        this.pos++;
        byte r4 = this.source.readByte();
        if (r4 < 0) goto L12;
        r2 = r4 << 14;
        goto L25
    L12:
        r1 = r1 | ((r4 & 127) << 14);
        this.source.require(1);
        this.pos++;
        byte r5 = this.source.readByte();
        if (r5 < 0) goto L15;
        r2 = r5 << 21;
        goto L25
    L15:
        int r6 = r1 | ((r5 & 127) << 21);
        this.source.require(1);
        this.pos++;
        byte r7 = this.source.readByte();
        int r8 = r6 | (r7 << 28);
        if (r7 >= 0) goto L28;
        int r9 = 0;
    L18:
        if (r9 > 4) goto L24;
        this.source.require(1);
        this.pos++;
        if (this.source.readByte() >= 0) goto L21;
        r9 = r9 + 1;
        goto L18
    L21:
        return r8;
    L24:
        throw new ProtocolException("Malformed VARINT");
    L28:
        return r8;
    }

    private final void skipGroup(int r6) {
    L3:
        if (this.pos >= this.limit) goto L33;
        if (this.source.exhausted() == true) goto L33;
        int r0 = internalReadVarint32();
        if (r0 == 0) goto L31;
        int r1 = r0 >> 3;
        int r2 = r0 & 7;
        if (r2 == 3) goto L10;
        if (r2 == 4) goto L13;
        if (r2 == 2) goto L19;
        if (r2 == 0) goto L21;
        if (r2 == 1) goto L24;
        if (r2 != 5) goto L29;
        this.state = 5;
        readFixed32();
        goto L3
    L29:
        throw new ProtocolException("Unexpected field encoding: " + r2);
    L24:
        this.state = 1;
        readFixed64();
        goto L3
    L21:
        this.state = 0;
        readVarint64();
        goto L3
    L19:
        long r3 = internalReadVarint32();
        this.pos += r3;
        this.source.skip(r3);
        goto L3
    L13:
        if (r1 != r6) goto L16;
        return;
    L16:
        throw new ProtocolException("Unexpected end group");
    L10:
        skipGroup(r1);
        goto L3
    L31:
        throw new ProtocolException("Unexpected tag 0");
    L33:
        throw new EOFException();
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -forEachTag, reason: not valid java name */
    public final ByteString m33forEachTag(@NotNull Function1<? super Integer, ? extends Object> r5) {
        Intrinsics.g(r5, "tagHandler");
        long r0 = beginMessage();
    L3:
        int r2 = nextTag();
        if (r2 == (-1)) goto L6;
        r5.invoke(Integer.valueOf(r2));
        goto L3
    L6:
        return endMessageAndGetUnknownFields(r0);
    }

    public final void addUnknownField(int r4, @NotNull FieldEncoding r5, @Nullable Object r6) {
        Intrinsics.g(r5, "fieldEncoding");
        ProtoWriter r0 = new ProtoWriter(this.bufferStack.get(this.recursionDepth - 1));
        ProtoAdapter<?> r7 = r5.rawProtoAdapter();
        if (r7 == null) goto L7;
        r7.encodeWithTag(r0, r4, r6);
        return;
    L7:
        throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
    }

    public final long beginMessage() throws IOException {
        if (this.state != 2) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L17;
        int r1 = this.recursionDepth + 1;
        this.recursionDepth = r1;
        if (r1 > RECURSION_LIMIT) goto L15;
        if (r1 <= this.bufferStack.size()) goto L12;
        this.bufferStack.add(new Buffer());
    L12:
        long r2 = this.pushedLimit;
        this.pushedLimit = -1;
        this.state = 6;
        return r2;
    L15:
        throw new IOException("Wire recursion limit exceeded");
    L17:
        throw new IllegalStateException("Unexpected call to beginMessage()".toString());
    L5:
        r0 = false;
        goto L6
    }

    @Deprecated
    public final void endMessage(long r1) throws IOException {
        endMessageAndGetUnknownFields(r1);
    }

    @NotNull
    public final ByteString endMessageAndGetUnknownFields(long r9) throws IOException {
        boolean r1 = true;
        if (this.state != 6) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L28;
        int r2 = this.recursionDepth - 1;
        this.recursionDepth = r2;
        if (r2 >= 0) goto L10;
    L12:
        r1 = false;
    L13:
        if (r1 == false) goto L26;
        if (this.pos == this.limit) goto L20;
        if (r2 == 0) goto L20;
        throw new IOException("Expected to end at " + this.limit + " but was " + this.pos);
    L20:
        this.limit = r9;
        Buffer r10 = this.bufferStack.get(r2);
        if (r10.size() <= 0) goto L24;
        return r10.readByteString();
    L24:
        return ByteString.EMPTY;
    L26:
        throw new IllegalStateException("No corresponding call to beginMessage()".toString());
    L10:
        if (this.pushedLimit != (-1)) goto L12;
    L28:
        throw new IllegalStateException("Unexpected call to endMessage()".toString());
    L5:
        r0 = false;
        goto L6
    }

    public final int nextTag() throws IOException {
        int r0 = this.state;
        if (r0 != 7) goto L7;
        this.state = 2;
        return this.tag;
    L7:
        if (r0 != 6) goto L54;
    L9:
        if (this.pos >= this.limit) goto L51;
        if (this.source.exhausted() == true) goto L59;
        int r1 = internalReadVarint32();
        if (r1 == 0) goto L50;
        int r2 = r1 >> 3;
        this.tag = r2;
        int r3 = r1 & 7;
        if (r3 != 3) goto L18;
        skipGroup(r2);
        goto L9
    L18:
        if (r3 == 4) goto L48;
        if (r3 != 2) goto L34;
        this.nextFieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        this.state = 2;
        int r4 = internalReadVarint32();
        if (r4 < 0) goto L33;
        if (this.pushedLimit != (-1)) goto L31;
        long r5 = this.limit;
        this.pushedLimit = r5;
        long r6 = this.pos + ((long) r4);
        this.limit = r6;
        if (r6 > r5) goto L29;
        return this.tag;
    L29:
        throw new EOFException();
    L31:
        throw new IllegalStateException();
    L33:
        throw new ProtocolException("Negative length: " + r4);
    L34:
        if (r3 != 0) goto L38;
        this.nextFieldEncoding = FieldEncoding.VARINT;
        this.state = 0;
        return r2;
    L38:
        if (r3 != 1) goto L42;
        this.nextFieldEncoding = FieldEncoding.FIXED64;
        this.state = 1;
        return r2;
    L42:
        if (r3 != 5) goto L46;
        this.nextFieldEncoding = FieldEncoding.FIXED32;
        this.state = 5;
        return r2;
    L46:
        throw new ProtocolException("Unexpected field encoding: " + r3);
    L48:
        throw new ProtocolException("Unexpected end group");
    L50:
        throw new ProtocolException("Unexpected tag 0");
    L59:
        return -1;
    L51:
        return -1;
    L54:
        throw new IllegalStateException("Unexpected call to nextTag()");
    }

    @Nullable
    public final FieldEncoding peekFieldEncoding() {
        return this.nextFieldEncoding;
    }

    @NotNull
    public final ByteString readBytes() throws IOException {
        long r0 = beforeLengthDelimitedScalar();
        this.source.require(r0);
        return this.source.readByteString(r0);
    }

    public final int readFixed32() throws IOException {
        int r0 = this.state;
        if (r0 != 5) goto L5;
    L9:
        this.source.require(4);
        this.pos += (long) 4;
        int r1 = this.source.readIntLe();
        afterPackableScalar(5);
        return r1;
    L5:
        if (r0 == 2) goto L9;
        throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.state);
    }

    public final long readFixed64() throws IOException {
        int r0 = this.state;
        if (r0 != 1) goto L5;
    L9:
        this.source.require(8);
        this.pos += (long) 8;
        long r2 = this.source.readLongLe();
        afterPackableScalar(1);
        return r2;
    L5:
        if (r0 == 2) goto L9;
        throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.state);
    }

    @NotNull
    public final String readString() throws IOException {
        long r0 = beforeLengthDelimitedScalar();
        this.source.require(r0);
        return this.source.readUtf8(r0);
    }

    public final void readUnknownField(int r3) {
        FieldEncoding r0 = peekFieldEncoding();
        if (r0 != null) goto L5;
        Intrinsics.r();
    L5:
        addUnknownField(r3, r0, r0.rawProtoAdapter().decode(this));
    }

    public final int readVarint32() throws IOException {
        int r0 = this.state;
        if (r0 != 0) goto L5;
    L9:
        int r1 = internalReadVarint32();
        afterPackableScalar(0);
        return r1;
    L5:
        if (r0 == 2) goto L9;
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
    }

    public final long readVarint64() throws IOException {
        int r0 = this.state;
        if (r0 != 0) goto L5;
    L9:
        long r1 = 0;
        int r3 = 0;
    L11:
        if (r3 >= 64) goto L18;
        this.source.require(1);
        this.pos++;
        byte r4 = this.source.readByte();
        r1 = r1 | (((long) (r4 & 127)) << r3);
        if ((r4 & 128) == 0) goto L14;
        r3 = r3 + 7;
        goto L11
    L14:
        afterPackableScalar(0);
        return r1;
    L18:
        throw new ProtocolException("WireInput encountered a malformed varint");
    L5:
        if (r0 == 2) goto L9;
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
    }

    public final void skip() throws IOException {
        int r0 = this.state;
        if (r0 != 0) goto L5;
        readVarint64();
        return;
    L5:
        if (r0 != 1) goto L7;
        readFixed64();
        return;
    L7:
        if (r0 != 2) goto L9;
        long r1 = beforeLengthDelimitedScalar();
        this.source.skip(r1);
        return;
    L9:
        if (r0 != 5) goto L12;
        readFixed32();
        return;
    L12:
        throw new IllegalStateException("Unexpected call to skip()");
    }
}
