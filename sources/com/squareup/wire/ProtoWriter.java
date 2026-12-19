package com.squareup.wire;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ProtoWriter {
    public static final Companion Companion = null;
    private final BufferedSink sink;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int access$makeTag(Companion r0, int r1, FieldEncoding r2) {
            return r0.makeTag(r1, r2);
        }

        private final int makeTag(int r1, FieldEncoding r2) {
            return (r1 << 3) | r2.getValue$wire_runtime();
        }

        public final int decodeZigZag32$wire_runtime(int r2) {
            int r0 = r2 >>> 1;
            return (-(r2 & 1)) ^ r0;
        }

        public final long decodeZigZag64$wire_runtime(long r5) {
            long r0 = r5 >>> 1;
            return (-(r5 & 1)) ^ r0;
        }

        public final int encodeZigZag32$wire_runtime(int r2) {
            int r0 = r2 << 1;
            return (r2 >> 31) ^ r0;
        }

        public final long encodeZigZag64$wire_runtime(long r4) {
            long r0 = r4 << 1;
            return (r4 >> 63) ^ r0;
        }

        public final int int32Size$wire_runtime(int r1) {
            if (r1 >= 0) goto L6;
            return 10;
        L6:
            return varint32Size$wire_runtime(r1);
        }

        public final int tagSize$wire_runtime(int r2) {
            return varint32Size$wire_runtime(makeTag(r2, FieldEncoding.VARINT));
        }

        public final int varint32Size$wire_runtime(int r2) {
            if ((r2 & (-128)) != 0) goto L7;
            return 1;
        L7:
            if ((r2 & (-16384)) != 0) goto L11;
            return 2;
        L11:
            if (((-2097152) & r2) != 0) goto L15;
            return 3;
        L15:
            if ((r2 & (-268435456)) != 0) goto L17;
            return 4;
        L17:
            return 5;
        }

        public final int varint64Size$wire_runtime(long r6) {
            if (((-128) & r6) != 0) goto L7;
            return 1;
        L7:
            if (((-16384) & r6) != 0) goto L11;
            return 2;
        L11:
            if (((-2097152) & r6) != 0) goto L15;
            return 3;
        L15:
            if (((-268435456) & r6) != 0) goto L19;
            return 4;
        L19:
            if (((-34359738368L) & r6) != 0) goto L23;
            return 5;
        L23:
            if (((-4398046511104L) & r6) != 0) goto L27;
            return 6;
        L27:
            if (((-562949953421312L) & r6) != 0) goto L31;
            return 7;
        L31:
            if (((-72057594037927936L) & r6) != 0) goto L35;
            return 8;
        L35:
            if ((r6 & Long.MIN_VALUE) != 0) goto L37;
            return 9;
        L37:
            return 10;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public ProtoWriter(@NotNull BufferedSink r2) {
        Intrinsics.g(r2, "sink");
        this.sink = r2;
    }

    public final void writeBytes(@NotNull ByteString r2) throws IOException {
        Intrinsics.g(r2, "value");
        this.sink.write(r2);
    }

    public final void writeFixed32(int r2) throws IOException {
        this.sink.writeIntLe(r2);
    }

    public final void writeFixed64(long r2) throws IOException {
        this.sink.writeLongLe(r2);
    }

    public final void writeSignedVarint32$wire_runtime(int r3) throws IOException {
        if (r3 < 0) goto L4;
        writeVarint32(r3);
        return;
    L4:
        writeVarint64(r3);
    }

    public final void writeString(@NotNull String r2) throws IOException {
        Intrinsics.g(r2, "value");
        this.sink.writeUtf8(r2);
    }

    public final void writeTag(int r2, @NotNull FieldEncoding r3) throws IOException {
        Intrinsics.g(r3, "fieldEncoding");
        writeVarint32(Companion.access$makeTag(Companion, r2, r3));
    }

    public final void writeVarint32(int r3) throws IOException {
    L3:
        if ((r3 & (-128)) == 0) goto L5;
        this.sink.writeByte((r3 & 127) | TJ.FLAG_FORCESSE3);
        r3 = r3 >>> 7;
        goto L3
    L5:
        this.sink.writeByte(r3);
    }

    public final void writeVarint64(long r6) throws IOException {
    L2:
        long r0 = (-128) & r6;
        BufferedSink r1 = this.sink;
        if (r0 == 0) goto L5;
        r1.writeByte((((int) r6) & 127) | TJ.FLAG_FORCESSE3);
        r6 = r6 >>> 7;
        goto L2
    L5:
        r1.writeByte((int) r6);
    }
}
