package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_SIZE_LIMIT = Integer.MAX_VALUE;
    private static volatile int defaultRecursionLimit = 100;
    int recursionDepth;
    int recursionLimit;
    private boolean shouldDiscardUnknownFields;
    int sizeLimit;
    j wrapper;

    static /* synthetic */ class a {
    }

    private static final class b extends i {
        private final byte[] buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private int limit;
        private int pos;
        private int startPos;

        private b(byte[] r2, int r3, int r4, boolean r5) {
            super(null);
            this.currentLimit = Integer.MAX_VALUE;
            this.buffer = r2;
            this.limit = r4 + r3;
            this.pos = r3;
            this.startPos = r3;
            this.immutable = r5;
        }

        /* synthetic */ b(byte[] r1, int r2, int r3, boolean r4, a r5) {
            this(r1, r2, r3, r4);
        }

        private void recomputeBufferSizeAfterLimit() {
            int r0 = this.limit + this.bufferSizeAfterLimit;
            this.limit = r0;
            int r1 = r0 - this.startPos;
            int r2 = this.currentLimit;
            if (r1 <= r2) goto L5;
            int r3 = r1 - r2;
            this.bufferSizeAfterLimit = r3;
            this.limit = r0 - r3;
            return;
        L5:
            this.bufferSizeAfterLimit = 0;
        }

        private void skipRawVarint() throws IOException {
            if ((this.limit - this.pos) < 10) goto L5;
            skipRawVarintFastPath();
            return;
        L5:
            skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath() throws IOException {
            int r0 = 0;
        L4:
            if (r0 >= 10) goto L10;
            byte[] r1 = this.buffer;
            int r2 = this.pos;
            this.pos = r2 + 1;
            if (r1[r2] >= 0) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws IOException {
            int r0 = 0;
        L4:
            if (r0 >= 10) goto L10;
            if (readRawByte() >= 0) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.i
        public void checkLastTagWas(int r2) throws InvalidProtocolBufferException {
            if (this.lastTag != r2) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // com.google.protobuf.i
        public void enableAliasing(boolean r1) {
            this.enableAliasing = r1;
        }

        @Override // com.google.protobuf.i
        public int getBytesUntilLimit() {
            int r0 = this.currentLimit;
            if (r0 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r0 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.i
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.protobuf.i
        public int getTotalBytesRead() {
            return this.pos - this.startPos;
        }

        @Override // com.google.protobuf.i
        public boolean isAtEnd() throws IOException {
            if (this.pos != this.limit) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.i
        public void popLimit(int r1) {
            this.currentLimit = r1;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.protobuf.i
        public int pushLimit(int r2) throws InvalidProtocolBufferException {
            if (r2 < 0) goto L14;
            int r3 = r2 + getTotalBytesRead();
            if (r3 < 0) goto L12;
            int r0 = this.currentLimit;
            if (r3 > r0) goto L10;
            this.currentLimit = r3;
            recomputeBufferSizeAfterLimit();
            return r0;
        L10:
            throw InvalidProtocolBufferException.truncatedMessage();
        L12:
            throw InvalidProtocolBufferException.parseFailure();
        L14:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.i
        public boolean readBool() throws IOException {
            if (readRawVarint64() == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.i
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.i
        public ByteBuffer readByteBuffer() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L14;
            int r1 = this.limit;
            int r2 = this.pos;
            if (r0 > (r1 - r2)) goto L14;
            if (this.immutable == false) goto L9;
        L11:
            ByteBuffer r3 = ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, r2, r2 + r0));
        L12:
            this.pos += r0;
            return r3;
        L9:
            if (this.enableAliasing == false) goto L11;
            r3 = ByteBuffer.wrap(this.buffer, r2, r0).slice();
        L14:
            if (r0 == 0) goto L16;
            if (r0 >= 0) goto L21;
            throw InvalidProtocolBufferException.negativeSize();
        L21:
            throw InvalidProtocolBufferException.truncatedMessage();
        L16:
            return x.EMPTY_BYTE_BUFFER;
        }

        @Override // com.google.protobuf.i
        public ByteString readBytes() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L14;
            int r1 = this.limit;
            int r2 = this.pos;
            if (r0 > (r1 - r2)) goto L14;
            if (this.immutable == true) goto L9;
        L11:
            ByteString r3 = ByteString.copyFrom(this.buffer, r2, r0);
        L12:
            this.pos += r0;
            return r3;
        L9:
            if (this.enableAliasing == false) goto L11;
            r3 = ByteString.wrap(this.buffer, r2, r0);
        L14:
            if (r0 != 0) goto L18;
            return ByteString.EMPTY;
        L18:
            return ByteString.wrap(readRawBytes(r0));
        }

        @Override // com.google.protobuf.i
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.i
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.i
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.i
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.i
        public <T extends m0> T readGroup(int r2, v0<T> r3, o r4) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T r5 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(WireFormat.makeTag(r2, 4));
            this.recursionDepth--;
            return r5;
        }

        @Override // com.google.protobuf.i
        public void readGroup(int r2, m0.a r3, o r4) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(WireFormat.makeTag(r2, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.i
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.i
        public <T extends m0> T readMessage(v0<T> r3, o r4) throws IOException {
            int r0 = readRawVarint32();
            checkRecursionLimit();
            int r1 = pushLimit(r0);
            this.recursionDepth++;
            T r5 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r1);
            return r5;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public void readMessage(m0.a r3, o r4) throws IOException {
            int r0 = readRawVarint32();
            checkRecursionLimit();
            int r1 = pushLimit(r0);
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r1);
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public byte readRawByte() throws IOException {
            int r0 = this.pos;
            if (r0 == this.limit) goto L7;
            byte[] r1 = this.buffer;
            this.pos = r0 + 1;
            return r1[r0];
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public byte[] readRawBytes(int r3) throws IOException {
            if (r3 <= 0) goto L7;
            int r0 = this.limit;
            int r1 = this.pos;
            if (r3 > (r0 - r1)) goto L7;
            int r4 = r3 + r1;
            this.pos = r4;
            return Arrays.copyOfRange(this.buffer, r1, r4);
        L7:
            if (r3 > 0) goto L14;
            if (r3 != 0) goto L12;
            return x.EMPTY_BYTE_ARRAY;
        L12:
            throw InvalidProtocolBufferException.negativeSize();
        L14:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public int readRawLittleEndian32() throws IOException {
            int r0 = this.pos;
            if ((this.limit - r0) < 4) goto L7;
            byte[] r1 = this.buffer;
            this.pos = r0 + 4;
            int r2 = ((r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r1[r0 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r1[r0 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r1[r0 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r2;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public long readRawLittleEndian64() throws IOException {
            int r0 = this.pos;
            if ((this.limit - r0) < 8) goto L7;
            byte[] r1 = this.buffer;
            this.pos = r0 + 8;
            long r2 = ((((((((long) r1[r0]) & 255) | ((((long) r1[r0 + 1]) & 255) << 8)) | ((((long) r1[r0 + 2]) & 255) << 16)) | ((((long) r1[r0 + 3]) & 255) << 24)) | ((((long) r1[r0 + 4]) & 255) << 32)) | ((((long) r1[r0 + 5]) & 255) << 40)) | ((((long) r1[r0 + 6]) & 255) << 48);
            return ((((long) r1[r0 + 7]) & 255) << 56) | r2;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public int readRawVarint32() throws IOException {
            int r0 = this.pos;
            int r1 = this.limit;
            if (r1 == r0) goto L35;
            byte[] r2 = this.buffer;
            int r3 = r0 + 1;
            byte r4 = r2[r0];
            if (r4 < 0) goto L10;
            this.pos = r3;
            return r4;
        L10:
            if ((r1 - r3) < 9) goto L35;
            int r5 = r3 + 1;
            int r6 = r4 ^ (r2[r3] << 7);
            if (r6 >= 0) goto L15;
            int r7 = r6 ^ (-128);
        L36:
            this.pos = r5;
            return r7;
        L15:
            int r8 = r5 + 1;
            int r9 = r6 ^ (r2[r5] << 14);
            if (r9 < 0) goto L19;
            r7 = r9 ^ 16256;
        L18:
            r5 = r8;
            goto L36
        L19:
            r5 = r8 + 1;
            int r10 = r9 ^ (r2[r8] << 21);
            if (r10 >= 0) goto L22;
            r7 = r10 ^ (-2080896);
            goto L36
        L22:
            r8 = r5 + 1;
            byte r11 = r2[r5];
            r7 = (r10 ^ (r11 << 28)) ^ 266354560;
            if (r11 >= 0) goto L18;
            r5 = r8 + 1;
            if (r2[r8] >= 0) goto L36;
            r8 = r5 + 1;
            if (r2[r5] >= 0) goto L18;
            r5 = r8 + 1;
            if (r2[r8] >= 0) goto L36;
            r8 = r5 + 1;
            if (r2[r5] >= 0) goto L18;
            r5 = r8 + 1;
            if (r2[r8] >= 0) goto L36;
        L35:
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.i
        public long readRawVarint64() throws IOException {
            int r0 = this.pos;
            int r1 = this.limit;
            if (r1 == r0) goto L41;
            byte[] r2 = this.buffer;
            int r3 = r0 + 1;
            byte r4 = r2[r0];
            if (r4 < 0) goto L10;
            this.pos = r3;
            return r4;
        L10:
            if ((r1 - r3) < 9) goto L41;
            int r5 = r3 + 1;
            int r6 = r4 ^ (r2[r3] << 7);
            if (r6 >= 0) goto L16;
            int r7 = r6 ^ (-128);
        L15:
            long r8 = r7;
        L44:
            this.pos = r5;
            return r8;
        L16:
            int r9 = r5 + 1;
            int r10 = r6 ^ (r2[r5] << 14);
            if (r10 < 0) goto L19;
            r5 = r9;
            r8 = r10 ^ 16256;
            goto L44
        L19:
            r5 = r9 + 1;
            int r11 = r10 ^ (r2[r9] << 21);
            if (r11 >= 0) goto L22;
            r7 = r11 ^ (-2080896);
            goto L15
        L22:
            long r12 = r11;
            int r13 = r5 + 1;
            long r14 = r12 ^ (((long) r2[r5]) << 28);
            if (r14 < 0) goto L26;
            long r15 = 266354560;
        L25:
            r8 = r14 ^ r15;
            r5 = r13;
            goto L44
        L26:
            r5 = r13 + 1;
            long r16 = r14 ^ (((long) r2[r13]) << 35);
            if (r16 >= 0) goto L30;
            long r17 = -34093383808L;
        L29:
            r8 = r16 ^ r17;
            goto L44
        L30:
            r13 = r5 + 1;
            r14 = r16 ^ (((long) r2[r5]) << 42);
            if (r14 < 0) goto L33;
            r15 = 4363953127296L;
            goto L25
        L33:
            r5 = r13 + 1;
            r16 = r14 ^ (((long) r2[r13]) << 49);
            if (r16 >= 0) goto L36;
            r17 = -558586000294016L;
            goto L29
        L36:
            int r18 = r5 + 1;
            long r19 = (r16 ^ (((long) r2[r5]) << 56)) ^ 71499008037633920L;
            if (r19 >= 0) goto L42;
            r5 = r18 + 1;
            if (r2[r18] < 0) goto L41;
        L43:
            r8 = r19;
            goto L44
        L42:
            r5 = r18;
        L41:
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.i
        long readRawVarint64SlowPath() throws IOException {
            long r0 = 0;
            int r2 = 0;
        L4:
            if (r2 >= 64) goto L10;
            byte r3 = readRawByte();
            r0 = r0 | (((long) (r3 & 127)) << r2);
            if ((r3 & 128) == 0) goto L7;
            r2 = r2 + 7;
            goto L4
        L7:
            return r0;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.i
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.i
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.i
        public int readSInt32() throws IOException {
            return i.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.i
        public long readSInt64() throws IOException {
            return i.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.i
        public String readString() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L8;
            int r1 = this.limit;
            int r2 = this.pos;
            if (r0 > (r1 - r2)) goto L8;
            String r3 = new String(this.buffer, r2, r0, x.UTF_8);
            this.pos += r0;
            return r3;
        L8:
            if (r0 != 0) goto L11;
            return "";
        L11:
            if (r0 >= 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public String readStringRequireUtf8() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L8;
            int r1 = this.limit;
            int r2 = this.pos;
            if (r0 > (r1 - r2)) goto L8;
            String r3 = Utf8.decodeUtf8(this.buffer, r2, r0);
            this.pos += r0;
            return r3;
        L8:
            if (r0 != 0) goto L11;
            return "";
        L11:
            if (r0 > 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public int readTag() throws IOException {
            if (isAtEnd() == false) goto L6;
            this.lastTag = 0;
            return 0;
        L6:
            int r0 = readRawVarint32();
            this.lastTag = r0;
            if (WireFormat.getTagFieldNumber(r0) == 0) goto L11;
            return this.lastTag;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.i
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.i
        @Deprecated
        public void readUnknownGroup(int r2, m0.a r3) throws IOException {
            readGroup(r2, r3, o.getEmptyRegistry());
        }

        @Override // com.google.protobuf.i
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override // com.google.protobuf.i
        public boolean skipField(int r5) throws IOException {
            int r0 = WireFormat.getTagWireType(r5);
            if (r0 == 0) goto L24;
            if (r0 != 1) goto L6;
            skipRawBytes(8);
            return true;
        L6:
            if (r0 != 2) goto L8;
            skipRawBytes(readRawVarint32());
            return true;
        L8:
            if (r0 == 3) goto L18;
            if (r0 != 4) goto L11;
            return false;
        L11:
            if (r0 != 5) goto L15;
            skipRawBytes(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4));
            return true;
        L24:
            skipRawVarint();
            return true;
        }

        @Override // com.google.protobuf.i
        public boolean skipField(int r5, CodedOutputStream r6) throws IOException {
            int r0 = WireFormat.getTagWireType(r5);
            if (r0 == 0) goto L24;
            if (r0 != 1) goto L6;
            long r2 = readRawLittleEndian64();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed64NoTag(r2);
            return true;
        L6:
            if (r0 != 2) goto L8;
            ByteString r1 = readBytes();
            r6.writeUInt32NoTag(r5);
            r6.writeBytesNoTag(r1);
            return true;
        L8:
            if (r0 == 3) goto L18;
            if (r0 != 4) goto L11;
            return false;
        L11:
            if (r0 != 5) goto L15;
            int r3 = readRawLittleEndian32();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed32NoTag(r3);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            r6.writeUInt32NoTag(r5);
            skipMessage(r6);
            int r7 = WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4);
            checkLastTagWas(r7);
            r6.writeUInt32NoTag(r7);
            return true;
        L24:
            long r4 = readInt64();
            r6.writeUInt32NoTag(r5);
            r6.writeUInt64NoTag(r4);
            return true;
        }

        @Override // com.google.protobuf.i
        public void skipMessage() throws IOException {
        L2:
            int r0 = readTag();
            if (r0 == 0) goto L6;
            if (skipField(r0) == true) goto L2;
            return;
        }

        @Override // com.google.protobuf.i
        public void skipMessage(CodedOutputStream r2) throws IOException {
        L2:
            int r0 = readTag();
            if (r0 == 0) goto L6;
            if (skipField(r0, r2) == true) goto L2;
            return;
        }

        @Override // com.google.protobuf.i
        public void skipRawBytes(int r3) throws IOException {
            if (r3 < 0) goto L7;
            int r0 = this.limit;
            int r1 = this.pos;
            if (r3 > (r0 - r1)) goto L7;
            this.pos = r1 + r3;
            return;
        L7:
            if (r3 >= 0) goto L11;
            throw InvalidProtocolBufferException.negativeSize();
        L11:
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private static final class c extends i {
        private int bufferSizeAfterCurrentLimit;
        private long currentAddress;
        private ByteBuffer currentByteBuffer;
        private long currentByteBufferLimit;
        private long currentByteBufferPos;
        private long currentByteBufferStartPos;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private final Iterable<ByteBuffer> input;
        private final Iterator<ByteBuffer> iterator;
        private int lastTag;
        private int startOffset;
        private int totalBufferSize;
        private int totalBytesRead;

        private c(Iterable<ByteBuffer> r2, int r3, boolean r4) {
            super(null);
            this.currentLimit = Integer.MAX_VALUE;
            this.totalBufferSize = r3;
            this.input = r2;
            this.iterator = r2.iterator();
            this.immutable = r4;
            this.totalBytesRead = 0;
            this.startOffset = 0;
            if (r3 != 0) goto L5;
            this.currentByteBuffer = x.EMPTY_BYTE_BUFFER;
            this.currentByteBufferPos = 0;
            this.currentByteBufferStartPos = 0;
            this.currentByteBufferLimit = 0;
            this.currentAddress = 0;
            return;
        L5:
            tryGetNextByteBuffer();
        }

        /* synthetic */ c(Iterable r1, int r2, boolean r3, a r4) {
            this(r1, r2, r3);
        }

        private long currentRemaining() {
            return this.currentByteBufferLimit - this.currentByteBufferPos;
        }

        private void getNextByteBuffer() throws InvalidProtocolBufferException {
            if (this.iterator.hasNext() == false) goto L7;
            tryGetNextByteBuffer();
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private void readRawBytesTo(byte[] r12, int r13, int r14) throws IOException {
            if (r14 >= 0) goto L4;
        L12:
            if (r14 > 0) goto L18;
            if (r14 != 0) goto L16;
            return;
        L16:
            throw InvalidProtocolBufferException.negativeSize();
        L18:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r14 > remaining()) goto L12;
            int r0 = r14;
        L6:
            if (r0 <= 0) goto L11;
            if (currentRemaining() != 0) goto L10;
            getNextByteBuffer();
        L10:
            int r1 = Math.min(r0, (int) currentRemaining());
            long r9 = r1;
            m1.copyMemory(this.currentByteBufferPos, r12, (r14 - r0) + r13, r9);
            r0 = r0 - r1;
            this.currentByteBufferPos += r9;
            goto L6
        }

        private void recomputeBufferSizeAfterLimit() {
            int r0 = this.totalBufferSize + this.bufferSizeAfterCurrentLimit;
            this.totalBufferSize = r0;
            int r1 = r0 - this.startOffset;
            int r2 = this.currentLimit;
            if (r1 <= r2) goto L5;
            int r3 = r1 - r2;
            this.bufferSizeAfterCurrentLimit = r3;
            this.totalBufferSize = r0 - r3;
            return;
        L5:
            this.bufferSizeAfterCurrentLimit = 0;
        }

        private int remaining() {
            return (int) ((((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos);
        }

        private void skipRawVarint() throws IOException {
            int r0 = 0;
        L4:
            if (r0 >= 10) goto L10;
            if (readRawByte() >= 0) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer slice(int r4, int r5) throws IOException {
            int r0 = this.currentByteBuffer.position();
            int r1 = this.currentByteBuffer.limit();
            ByteBuffer r2 = this.currentByteBuffer;
            r2.position(r4);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r2.limit(r5);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            ByteBuffer r6 = this.currentByteBuffer.slice();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r2.position(r0);
            r2.limit(r1);
            return r6;
        L6:
            th = move-exception;
            r2.position(r0);
            r2.limit(r1);
            throw th;
        L9:
            throw InvalidProtocolBufferException.truncatedMessage();     // Catch: Throwable -> L6
        }

        private void tryGetNextByteBuffer() {
            ByteBuffer r0 = this.iterator.next();
            this.currentByteBuffer = r0;
            this.totalBytesRead += (int) (this.currentByteBufferPos - this.currentByteBufferStartPos);
            long r1 = r0.position();
            this.currentByteBufferPos = r1;
            this.currentByteBufferStartPos = r1;
            this.currentByteBufferLimit = this.currentByteBuffer.limit();
            long r2 = m1.addressOffset(this.currentByteBuffer);
            this.currentAddress = r2;
            this.currentByteBufferPos += r2;
            this.currentByteBufferStartPos += r2;
            this.currentByteBufferLimit += r2;
        }

        @Override // com.google.protobuf.i
        public void checkLastTagWas(int r2) throws InvalidProtocolBufferException {
            if (this.lastTag != r2) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // com.google.protobuf.i
        public void enableAliasing(boolean r1) {
            this.enableAliasing = r1;
        }

        @Override // com.google.protobuf.i
        public int getBytesUntilLimit() {
            int r0 = this.currentLimit;
            if (r0 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r0 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.i
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.protobuf.i
        public int getTotalBytesRead() {
            return (int) ((((long) (this.totalBytesRead - this.startOffset)) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
        }

        @Override // com.google.protobuf.i
        public boolean isAtEnd() throws IOException {
            if (((((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos) != this.totalBufferSize) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.i
        public void popLimit(int r1) {
            this.currentLimit = r1;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.protobuf.i
        public int pushLimit(int r2) throws InvalidProtocolBufferException {
            if (r2 < 0) goto L10;
            int r3 = r2 + getTotalBytesRead();
            int r0 = this.currentLimit;
            if (r3 > r0) goto L8;
            this.currentLimit = r3;
            recomputeBufferSizeAfterLimit();
            return r0;
        L8:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.i
        public boolean readBool() throws IOException {
            if (readRawVarint64() == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.i
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.i
        public ByteBuffer readByteBuffer() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L14;
            long r8 = r0;
            if (r8 > currentRemaining()) goto L14;
            if (this.immutable == false) goto L9;
        L12:
            byte[] r1 = new byte[r0];
            m1.copyMemory(this.currentByteBufferPos, r1, 0, r8);
            this.currentByteBufferPos += r8;
            return ByteBuffer.wrap(r1);
        L9:
            if (this.enableAliasing == false) goto L12;
            long r2 = this.currentByteBufferPos + r8;
            this.currentByteBufferPos = r2;
            long r3 = this.currentAddress;
            return slice((int) ((r2 - r3) - r8), (int) (r2 - r3));
        L14:
            if (r0 > 0) goto L16;
        L19:
            if (r0 == 0) goto L21;
            if (r0 >= 0) goto L26;
            throw InvalidProtocolBufferException.negativeSize();
        L26:
            throw InvalidProtocolBufferException.truncatedMessage();
        L21:
            return x.EMPTY_BYTE_BUFFER;
        L16:
            if (r0 > remaining()) goto L19;
            byte[] r4 = new byte[r0];
            readRawBytesTo(r4, 0, r0);
            return ByteBuffer.wrap(r4);
        }

        @Override // com.google.protobuf.i
        public ByteString readBytes() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L14;
            long r8 = r0;
            long r1 = this.currentByteBufferLimit;
            long r3 = this.currentByteBufferPos;
            if (r8 > (r1 - r3)) goto L14;
            if (this.immutable == true) goto L9;
        L12:
            byte[] r2 = new byte[r0];
            m1.copyMemory(r3, r2, 0, r8);
            this.currentByteBufferPos += r8;
            return ByteString.wrap(r2);
        L9:
            if (this.enableAliasing == false) goto L12;
            int r4 = (int) (r3 - this.currentAddress);
            ByteString r5 = ByteString.wrap(slice(r4, r0 + r4));
            this.currentByteBufferPos += r8;
            return r5;
        L14:
            if (r0 > 0) goto L16;
        L31:
            if (r0 == 0) goto L33;
            if (r0 >= 0) goto L38;
            throw InvalidProtocolBufferException.negativeSize();
        L38:
            throw InvalidProtocolBufferException.truncatedMessage();
        L33:
            return ByteString.EMPTY;
        L16:
            if (r0 > remaining()) goto L31;
            if (this.immutable == true) goto L20;
        L29:
            byte[] r6 = new byte[r0];
            readRawBytesTo(r6, 0, r0);
            return ByteString.wrap(r6);
        L20:
            if (this.enableAliasing == false) goto L29;
            ArrayList r7 = new ArrayList();
        L22:
            if (r0 <= 0) goto L28;
            if (currentRemaining() != 0) goto L26;
            getNextByteBuffer();
        L26:
            int r9 = Math.min(r0, (int) currentRemaining());
            int r10 = (int) (this.currentByteBufferPos - this.currentAddress);
            r7.add(ByteString.wrap(slice(r10, r10 + r9)));
            r0 = r0 - r9;
            this.currentByteBufferPos += (long) r9;
            goto L22
        L28:
            return ByteString.copyFrom(r7);
        }

        @Override // com.google.protobuf.i
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.i
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.i
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.i
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.i
        public <T extends m0> T readGroup(int r2, v0<T> r3, o r4) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T r5 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(WireFormat.makeTag(r2, 4));
            this.recursionDepth--;
            return r5;
        }

        @Override // com.google.protobuf.i
        public void readGroup(int r2, m0.a r3, o r4) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(WireFormat.makeTag(r2, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.i
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.i
        public <T extends m0> T readMessage(v0<T> r3, o r4) throws IOException {
            int r0 = readRawVarint32();
            checkRecursionLimit();
            int r1 = pushLimit(r0);
            this.recursionDepth++;
            T r5 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r1);
            return r5;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public void readMessage(m0.a r3, o r4) throws IOException {
            int r0 = readRawVarint32();
            checkRecursionLimit();
            int r1 = pushLimit(r0);
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r1);
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public byte readRawByte() throws IOException {
            if (currentRemaining() != 0) goto L5;
            getNextByteBuffer();
        L5:
            long r0 = this.currentByteBufferPos;
            this.currentByteBufferPos = 1 + r0;
            return m1.getByte(r0);
        }

        @Override // com.google.protobuf.i
        public byte[] readRawBytes(int r10) throws IOException {
            if (r10 < 0) goto L7;
            long r7 = r10;
            if (r7 > currentRemaining()) goto L7;
            byte[] r11 = new byte[r10];
            m1.copyMemory(this.currentByteBufferPos, r11, 0, r7);
            this.currentByteBufferPos += r7;
            return r11;
        L7:
            if (r10 >= 0) goto L9;
        L12:
            if (r10 > 0) goto L19;
            if (r10 != 0) goto L17;
            return x.EMPTY_BYTE_ARRAY;
        L17:
            throw InvalidProtocolBufferException.negativeSize();
        L19:
            throw InvalidProtocolBufferException.truncatedMessage();
        L9:
            if (r10 > remaining()) goto L12;
            byte[] r0 = new byte[r10];
            readRawBytesTo(r0, 0, r10);
            return r0;
        }

        @Override // com.google.protobuf.i
        public int readRawLittleEndian32() throws IOException {
            if (currentRemaining() < 4) goto L7;
            long r0 = this.currentByteBufferPos;
            this.currentByteBufferPos = 4 + r0;
            int r2 = ((m1.getByte(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((m1.getByte(1 + r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((m1.getByte(2 + r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((m1.getByte(r0 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r2;
        L7:
            return (((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        }

        @Override // com.google.protobuf.i
        public long readRawLittleEndian64() throws IOException {
            if (currentRemaining() < 8) goto L7;
            long r0 = this.currentByteBufferPos;
            this.currentByteBufferPos = 8 + r0;
            long r3 = ((((((((long) m1.getByte(r0)) & 255) | ((((long) m1.getByte(1 + r0)) & 255) << 8)) | ((((long) m1.getByte(2 + r0)) & 255) << 16)) | ((((long) m1.getByte(3 + r0)) & 255) << 24)) | ((((long) m1.getByte(4 + r0)) & 255) << 32)) | ((((long) m1.getByte(5 + r0)) & 255) << 40)) | ((((long) m1.getByte(6 + r0)) & 255) << 48);
            return ((((long) m1.getByte(r0 + 7)) & 255) << 56) | r3;
        L7:
            return (((((((((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8)) | ((((long) readRawByte()) & 255) << 16)) | ((((long) readRawByte()) & 255) << 24)) | ((((long) readRawByte()) & 255) << 32)) | ((((long) readRawByte()) & 255) << 40)) | ((((long) readRawByte()) & 255) << 48)) | ((((long) readRawByte()) & 255) << 56);
        }

        @Override // com.google.protobuf.i
        public int readRawVarint32() throws IOException {
            long r0 = this.currentByteBufferPos;
            if (this.currentByteBufferLimit == r0) goto L35;
            long r4 = r0 + 1;
            byte r1 = m1.getByte(r0);
            if (r1 < 0) goto L10;
            this.currentByteBufferPos++;
            return r1;
        L10:
            if ((this.currentByteBufferLimit - this.currentByteBufferPos) < 10) goto L35;
            long r6 = r4 + 1;
            int r2 = r1 ^ (m1.getByte(r4) << 7);
            if (r2 >= 0) goto L15;
            int r3 = r2 ^ (-128);
        L36:
            this.currentByteBufferPos = r6;
            return r3;
        L15:
            long r5 = r6 + 1;
            int r7 = r2 ^ (m1.getByte(r6) << 14);
            if (r7 < 0) goto L19;
            r3 = r7 ^ 16256;
        L18:
            r6 = r5;
            goto L36
        L19:
            r6 = r5 + 1;
            int r8 = r7 ^ (m1.getByte(r5) << 21);
            if (r8 >= 0) goto L22;
            r3 = r8 ^ (-2080896);
            goto L36
        L22:
            r5 = r6 + 1;
            byte r9 = m1.getByte(r6);
            r3 = (r8 ^ (r9 << 28)) ^ 266354560;
            if (r9 >= 0) goto L18;
            r6 = r5 + 1;
            if (m1.getByte(r5) >= 0) goto L36;
            r5 = r6 + 1;
            if (m1.getByte(r6) >= 0) goto L18;
            r6 = r5 + 1;
            if (m1.getByte(r5) >= 0) goto L36;
            r5 = r6 + 1;
            if (m1.getByte(r6) >= 0) goto L18;
            r6 = r5 + 1;
            if (m1.getByte(r5) >= 0) goto L36;
        L35:
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.i
        public long readRawVarint64() throws IOException {
            long r0 = this.currentByteBufferPos;
            if (this.currentByteBufferLimit == r0) goto L42;
            long r4 = r0 + 1;
            byte r1 = m1.getByte(r0);
            if (r1 < 0) goto L10;
            this.currentByteBufferPos++;
            return r1;
        L10:
            if ((this.currentByteBufferLimit - this.currentByteBufferPos) < 10) goto L42;
            long r6 = r4 + 1;
            int r2 = r1 ^ (m1.getByte(r4) << 7);
            if (r2 >= 0) goto L16;
            int r3 = r2 ^ (-128);
        L15:
            long r5 = r3;
        L44:
            this.currentByteBufferPos = r6;
            return r5;
        L16:
            long r7 = r6 + 1;
            int r8 = r2 ^ (m1.getByte(r6) << 14);
            if (r8 < 0) goto L20;
            r5 = r8 ^ 16256;
        L19:
            r6 = r7;
            goto L44
        L20:
            r6 = r7 + 1;
            int r9 = r8 ^ (m1.getByte(r7) << 21);
            if (r9 >= 0) goto L23;
            r3 = r9 ^ (-2080896);
            goto L15
        L23:
            r7 = r6 + 1;
            long r10 = ((long) r9) ^ (((long) m1.getByte(r6)) << 28);
            if (r10 < 0) goto L27;
            long r11 = 266354560;
        L26:
            r5 = r10 ^ r11;
            goto L19
        L27:
            long r12 = r7 + 1;
            long r13 = r10 ^ (((long) m1.getByte(r7)) << 35);
            if (r13 >= 0) goto L31;
            long r14 = -34093383808L;
        L30:
            r5 = r13 ^ r14;
            r6 = r12;
            goto L44
        L31:
            r7 = r12 + 1;
            r10 = r13 ^ (((long) m1.getByte(r12)) << 42);
            if (r10 < 0) goto L34;
            r11 = 4363953127296L;
            goto L26
        L34:
            r12 = r7 + 1;
            r13 = r10 ^ (((long) m1.getByte(r7)) << 49);
            if (r13 >= 0) goto L37;
            r14 = -558586000294016L;
            goto L30
        L37:
            r7 = r12 + 1;
            r5 = (r13 ^ (((long) m1.getByte(r12)) << 56)) ^ 71499008037633920L;
            if (r5 >= 0) goto L19;
            long r15 = 1 + r7;
            if (m1.getByte(r7) < 0) goto L42;
            r6 = r15;
        L42:
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.i
        long readRawVarint64SlowPath() throws IOException {
            long r0 = 0;
            int r2 = 0;
        L4:
            if (r2 >= 64) goto L10;
            byte r3 = readRawByte();
            r0 = r0 | (((long) (r3 & 127)) << r2);
            if ((r3 & 128) == 0) goto L7;
            r2 = r2 + 7;
            goto L4
        L7:
            return r0;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.i
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.i
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.i
        public int readSInt32() throws IOException {
            return i.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.i
        public long readSInt64() throws IOException {
            return i.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.i
        public String readString() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L8;
            long r8 = r0;
            long r1 = this.currentByteBufferLimit;
            long r3 = this.currentByteBufferPos;
            if (r8 > (r1 - r3)) goto L8;
            byte[] r2 = new byte[r0];
            m1.copyMemory(r3, r2, 0, r8);
            String r4 = new String(r2, x.UTF_8);
            this.currentByteBufferPos += r8;
            return r4;
        L8:
            if (r0 > 0) goto L10;
        L13:
            if (r0 != 0) goto L16;
            return "";
        L16:
            if (r0 >= 0) goto L20;
            throw InvalidProtocolBufferException.negativeSize();
        L20:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            if (r0 > remaining()) goto L13;
            byte[] r5 = new byte[r0];
            readRawBytesTo(r5, 0, r0);
            return new String(r5, x.UTF_8);
        }

        @Override // com.google.protobuf.i
        public String readStringRequireUtf8() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L8;
            long r1 = r0;
            long r3 = this.currentByteBufferLimit;
            long r5 = this.currentByteBufferPos;
            if (r1 > (r3 - r5)) goto L8;
            String r2 = Utf8.decodeUtf8(this.currentByteBuffer, (int) (r5 - this.currentByteBufferStartPos), r0);
            this.currentByteBufferPos += r1;
            return r2;
        L8:
            if (r0 >= 0) goto L10;
        L13:
            if (r0 != 0) goto L16;
            return "";
        L16:
            if (r0 > 0) goto L20;
            throw InvalidProtocolBufferException.negativeSize();
        L20:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            if (r0 > remaining()) goto L13;
            byte[] r4 = new byte[r0];
            readRawBytesTo(r4, 0, r0);
            return Utf8.decodeUtf8(r4, 0, r0);
        }

        @Override // com.google.protobuf.i
        public int readTag() throws IOException {
            if (isAtEnd() == false) goto L6;
            this.lastTag = 0;
            return 0;
        L6:
            int r0 = readRawVarint32();
            this.lastTag = r0;
            if (WireFormat.getTagFieldNumber(r0) == 0) goto L11;
            return this.lastTag;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.i
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.i
        @Deprecated
        public void readUnknownGroup(int r2, m0.a r3) throws IOException {
            readGroup(r2, r3, o.getEmptyRegistry());
        }

        @Override // com.google.protobuf.i
        public void resetSizeCounter() {
            this.startOffset = (int) ((((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
        }

        @Override // com.google.protobuf.i
        public boolean skipField(int r5) throws IOException {
            int r0 = WireFormat.getTagWireType(r5);
            if (r0 == 0) goto L24;
            if (r0 != 1) goto L6;
            skipRawBytes(8);
            return true;
        L6:
            if (r0 != 2) goto L8;
            skipRawBytes(readRawVarint32());
            return true;
        L8:
            if (r0 == 3) goto L18;
            if (r0 != 4) goto L11;
            return false;
        L11:
            if (r0 != 5) goto L15;
            skipRawBytes(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4));
            return true;
        L24:
            skipRawVarint();
            return true;
        }

        @Override // com.google.protobuf.i
        public boolean skipField(int r5, CodedOutputStream r6) throws IOException {
            int r0 = WireFormat.getTagWireType(r5);
            if (r0 == 0) goto L24;
            if (r0 != 1) goto L6;
            long r2 = readRawLittleEndian64();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed64NoTag(r2);
            return true;
        L6:
            if (r0 != 2) goto L8;
            ByteString r1 = readBytes();
            r6.writeUInt32NoTag(r5);
            r6.writeBytesNoTag(r1);
            return true;
        L8:
            if (r0 == 3) goto L18;
            if (r0 != 4) goto L11;
            return false;
        L11:
            if (r0 != 5) goto L15;
            int r3 = readRawLittleEndian32();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed32NoTag(r3);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            r6.writeUInt32NoTag(r5);
            skipMessage(r6);
            int r7 = WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4);
            checkLastTagWas(r7);
            r6.writeUInt32NoTag(r7);
            return true;
        L24:
            long r4 = readInt64();
            r6.writeUInt32NoTag(r5);
            r6.writeUInt64NoTag(r4);
            return true;
        }

        @Override // com.google.protobuf.i
        public void skipMessage() throws IOException {
        L2:
            int r0 = readTag();
            if (r0 == 0) goto L6;
            if (skipField(r0) == true) goto L2;
            return;
        }

        @Override // com.google.protobuf.i
        public void skipMessage(CodedOutputStream r2) throws IOException {
        L2:
            int r0 = readTag();
            if (r0 == 0) goto L6;
            if (skipField(r0, r2) == true) goto L2;
            return;
        }

        @Override // com.google.protobuf.i
        public void skipRawBytes(int r7) throws IOException {
            if (r7 >= 0) goto L4;
        L11:
            if (r7 >= 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r7 > ((((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos)) goto L11;
        L5:
            if (r7 <= 0) goto L10;
            if (currentRemaining() != 0) goto L9;
            getNextByteBuffer();
        L9:
            int r0 = Math.min(r7, (int) currentRemaining());
            r7 = r7 - r0;
            this.currentByteBufferPos += (long) r0;
            goto L5
        }
    }

    private static final class d extends i {
        private final byte[] buffer;
        private int bufferSize;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private final InputStream input;
        private int lastTag;
        private int pos;
        private a refillCallback;
        private int totalBytesRetired;

        private interface a {
            void onRefill();
        }

        private d(InputStream r2, int r3) {
            super(null);
            this.currentLimit = Integer.MAX_VALUE;
            x.checkNotNull(r2, "input");
            this.input = r2;
            this.buffer = new byte[r3];
            this.bufferSize = 0;
            this.pos = 0;
            this.totalBytesRetired = 0;
        }

        /* synthetic */ d(InputStream r1, int r2, a r3) {
            this(r1, r2);
        }

        static /* synthetic */ int access$500(d r0) {
            return r0.pos;
        }

        static /* synthetic */ byte[] access$600(d r0) {
            return r0.buffer;
        }

        private static int available(InputStream r0) throws IOException {
            return r0.available();
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private static int read(InputStream r0, byte[] r1, int r2, int r3) throws IOException {
            return r0.read(r1, r2, r3);
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private ByteString readBytesSlowPath(int r6) throws IOException {
            byte[] r0 = readRawBytesSlowPathOneChunk(r6);
            if (r0 != null) goto L5;
            int r1 = this.pos;
            int r2 = this.bufferSize;
            int r3 = r2 - r1;
            this.totalBytesRetired += r2;
            this.pos = 0;
            this.bufferSize = 0;
            List<byte[]> r4 = readRawBytesSlowPathRemainingChunks(r6 - r3);
            byte[] r7 = new byte[r6];
            System.arraycopy(this.buffer, r1, r7, 0, r3);
            Iterator<byte[]> r5 = r4.iterator();
        L8:
            if (r5.hasNext() == false) goto L11;
            byte[] r8 = r5.next();
            System.arraycopy(r8, 0, r7, r3, r8.length);
            r3 = r3 + r8.length;
            goto L8
        L11:
            return ByteString.wrap(r7);
        L5:
            return ByteString.copyFrom(r0);
        }

        private byte[] readRawBytesSlowPath(int r5, boolean r6) throws IOException {
            byte[] r0 = readRawBytesSlowPathOneChunk(r5);
            if (r0 == null) goto L7;
            if (r6 == true) goto L6;
            return r0;
        L6:
            return (byte[]) r0.clone();
        L7:
            int r7 = this.pos;
            int r1 = this.bufferSize;
            int r2 = r1 - r7;
            this.totalBytesRetired += r1;
            this.pos = 0;
            this.bufferSize = 0;
            List<byte[]> r3 = readRawBytesSlowPathRemainingChunks(r5 - r2);
            byte[] r8 = new byte[r5];
            System.arraycopy(this.buffer, r7, r8, 0, r2);
            Iterator<byte[]> r9 = r3.iterator();
        L9:
            if (r9.hasNext() == false) goto L11;
            byte[] r4 = r9.next();
            System.arraycopy(r4, 0, r8, r2, r4.length);
            r2 = r2 + r4.length;
            goto L9
        L11:
            return r8;
        }

        private byte[] readRawBytesSlowPathOneChunk(int r6) throws IOException {
            if (r6 == 0) goto L4;
            if (r6 < 0) goto L30;
            int r0 = this.totalBytesRetired;
            int r1 = this.pos;
            int r2 = (r0 + r1) + r6;
            if ((r2 - this.sizeLimit) > 0) goto L28;
            int r3 = this.currentLimit;
            if (r2 > r3) goto L25;
            int r4 = this.bufferSize - r1;
            int r5 = r6 - r4;
            if (r5 >= 4096) goto L13;
        L17:
            byte[] r7 = new byte[r6];
            System.arraycopy(this.buffer, this.pos, r7, 0, r4);
            this.totalBytesRetired += this.bufferSize;
            this.pos = 0;
            this.bufferSize = 0;
        L18:
            if (r4 >= r6) goto L24;
            int r8 = read(this.input, r7, r4, r6 - r4);
            if (r8 == (-1)) goto L23;
            this.totalBytesRetired += r8;
            r4 = r4 + r8;
            goto L18
        L23:
            throw InvalidProtocolBufferException.truncatedMessage();
        L24:
            return r7;
        L13:
            if (r5 <= available(this.input)) goto L17;
            return null;
        L25:
            skipRawBytes((r3 - r0) - r1);
            throw InvalidProtocolBufferException.truncatedMessage();
        L28:
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        L30:
            throw InvalidProtocolBufferException.negativeSize();
        L4:
            return x.EMPTY_BYTE_ARRAY;
        }

        private List<byte[]> readRawBytesSlowPathRemainingChunks(int r7) throws IOException {
            ArrayList r0 = new ArrayList();
        L3:
            if (r7 <= 0) goto L12;
            int r1 = Math.min(r7, 4096);
            byte[] r2 = new byte[r1];
            int r3 = 0;
        L5:
            if (r3 >= r1) goto L11;
            int r4 = this.input.read(r2, r3, r1 - r3);
            if (r4 == (-1)) goto L10;
            this.totalBytesRetired += r4;
            r3 = r3 + r4;
            goto L5
        L10:
            throw InvalidProtocolBufferException.truncatedMessage();
        L11:
            r7 = r7 - r1;
            r0.add(r2);
            goto L3
        L12:
            return r0;
        }

        private void recomputeBufferSizeAfterLimit() {
            int r0 = this.bufferSize + this.bufferSizeAfterLimit;
            this.bufferSize = r0;
            int r1 = this.totalBytesRetired + r0;
            int r2 = this.currentLimit;
            if (r1 <= r2) goto L5;
            int r3 = r1 - r2;
            this.bufferSizeAfterLimit = r3;
            this.bufferSize = r0 - r3;
            return;
        L5:
            this.bufferSizeAfterLimit = 0;
        }

        private void refillBuffer(int r3) throws IOException {
            if (tryRefillBuffer(r3) == false) goto L5;
            return;
        L5:
            if (r3 <= ((this.sizeLimit - this.totalBytesRetired) - this.pos)) goto L9;
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        L9:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private static long skip(InputStream r0, long r1) throws IOException {
            return r0.skip(r1);
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private void skipRawBytesSlowPath(int r9) throws IOException {
            if (r9 < 0) goto L33;
            int r0 = this.totalBytesRetired;
            int r1 = this.pos;
            int r2 = (r0 + r1) + r9;
            int r3 = this.currentLimit;
            if (r2 > r3) goto L30;
            int r4 = 0;
            if (this.refillCallback != null) goto L23;
            this.totalBytesRetired = r0 + r1;
            int r5 = this.bufferSize - r1;
            this.bufferSize = 0;
            this.pos = 0;
            r4 = r5;
        L8:
            if (r4 >= r9) goto L22;
            long r6 = r9 - r4;
            long r7 = skip(this.input, r6);     // Catch: Throwable -> L19
            if (r7 < 0) goto L18;
            if (r7 > r6) goto L18;
            if (r7 == 0) goto L22;
            r4 = r4 + ((int) r7);     // Catch: Throwable -> L19
        L18:
            throw new IllegalStateException(this.input.getClass() + "#skip returned invalid result: " + r7 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L19
        L19:
            th = move-exception;
            this.totalBytesRetired += r4;
            recomputeBufferSizeAfterLimit();
            throw th;
        L22:
            this.totalBytesRetired += r4;
            recomputeBufferSizeAfterLimit();
        L23:
            if (r4 >= r9) goto L41;
            int r8 = this.bufferSize;
            int r10 = r8 - this.pos;
            this.pos = r8;
        L25:
            refillBuffer(1);
            int r11 = r9 - r10;
            int r12 = this.bufferSize;
            if (r11 <= r12) goto L28;
            r10 = r10 + r12;
            this.pos = r12;
            goto L25
        L28:
            this.pos = r11;
            return;
        L41:
            return;
        L30:
            skipRawBytes((r3 - r0) - r1);
            throw InvalidProtocolBufferException.truncatedMessage();
        L33:
            throw InvalidProtocolBufferException.negativeSize();
        }

        private void skipRawVarint() throws IOException {
            if ((this.bufferSize - this.pos) < 10) goto L5;
            skipRawVarintFastPath();
            return;
        L5:
            skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath() throws IOException {
            int r0 = 0;
        L4:
            if (r0 >= 10) goto L10;
            byte[] r1 = this.buffer;
            int r2 = this.pos;
            this.pos = r2 + 1;
            if (r1[r2] >= 0) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws IOException {
            int r0 = 0;
        L4:
            if (r0 >= 10) goto L10;
            if (readRawByte() >= 0) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private boolean tryRefillBuffer(int r8) throws IOException {
            int r0 = this.pos;
            if ((r0 + r8) <= this.bufferSize) goto L35;
            int r1 = this.sizeLimit;
            int r2 = this.totalBytesRetired;
            if (r8 <= ((r1 - r2) - r0)) goto L8;
            return false;
        L8:
            if (((r2 + r0) + r8) <= this.currentLimit) goto L10;
            return false;
        L10:
            a r3 = this.refillCallback;
            if (r3 == null) goto L13;
            r3.onRefill();
        L13:
            int r4 = this.pos;
            if (r4 <= 0) goto L19;
            int r5 = this.bufferSize;
            if (r5 <= r4) goto L18;
            byte[] r6 = this.buffer;
            System.arraycopy(r6, r4, r6, 0, r5 - r4);
        L18:
            this.totalBytesRetired += r4;
            this.bufferSize -= r4;
            this.pos = 0;
        L19:
            InputStream r7 = this.input;
            byte[] r9 = this.buffer;
            int r10 = this.bufferSize;
            int r11 = read(r7, r9, r10, Math.min(r9.length - r10, (this.sizeLimit - this.totalBytesRetired) - r10));
            if (r11 == 0) goto L33;
            if (r11 < (-1)) goto L33;
            if (r11 > this.buffer.length) goto L33;
            if (r11 <= 0) goto L31;
            this.bufferSize += r11;
            recomputeBufferSizeAfterLimit();
            if (this.bufferSize < r8) goto L30;
            return true;
        L30:
            return tryRefillBuffer(r8);
        L31:
            return false;
        L33:
            throw new IllegalStateException(this.input.getClass() + "#read(byte[]) returned invalid result: " + r11 + "\nThe InputStream implementation is buggy.");
        L35:
            throw new IllegalStateException("refillBuffer() called when " + r8 + " bytes were already available in buffer");
        }

        @Override // com.google.protobuf.i
        public void checkLastTagWas(int r2) throws InvalidProtocolBufferException {
            if (this.lastTag != r2) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // com.google.protobuf.i
        public void enableAliasing(boolean r1) {
        }

        @Override // com.google.protobuf.i
        public int getBytesUntilLimit() {
            int r0 = this.currentLimit;
            if (r0 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r0 - (this.totalBytesRetired + this.pos);
        }

        @Override // com.google.protobuf.i
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.protobuf.i
        public int getTotalBytesRead() {
            return this.totalBytesRetired + this.pos;
        }

        @Override // com.google.protobuf.i
        public boolean isAtEnd() throws IOException {
            if (this.pos == this.bufferSize) goto L5;
        L7:
            return false;
        L5:
            if (tryRefillBuffer(1) == true) goto L7;
            return true;
        }

        @Override // com.google.protobuf.i
        public void popLimit(int r1) {
            this.currentLimit = r1;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.protobuf.i
        public int pushLimit(int r3) throws InvalidProtocolBufferException {
            if (r3 < 0) goto L10;
            int r4 = r3 + (this.totalBytesRetired + this.pos);
            int r0 = this.currentLimit;
            if (r4 > r0) goto L8;
            this.currentLimit = r4;
            recomputeBufferSizeAfterLimit();
            return r0;
        L8:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.i
        public boolean readBool() throws IOException {
            if (readRawVarint64() == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.i
        public byte[] readByteArray() throws IOException {
            int r0 = readRawVarint32();
            int r1 = this.bufferSize;
            int r2 = this.pos;
            if (r0 > (r1 - r2)) goto L8;
            if (r0 <= 0) goto L8;
            byte[] r3 = Arrays.copyOfRange(this.buffer, r2, r2 + r0);
            this.pos += r0;
            return r3;
        L8:
            return readRawBytesSlowPath(r0, false);
        }

        @Override // com.google.protobuf.i
        public ByteBuffer readByteBuffer() throws IOException {
            int r0 = readRawVarint32();
            int r1 = this.bufferSize;
            int r2 = this.pos;
            if (r0 > (r1 - r2)) goto L7;
            if (r0 <= 0) goto L7;
            ByteBuffer r3 = ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, r2, r2 + r0));
            this.pos += r0;
            return r3;
        L7:
            if (r0 != 0) goto L11;
            return x.EMPTY_BYTE_BUFFER;
        L11:
            return ByteBuffer.wrap(readRawBytesSlowPath(r0, true));
        }

        @Override // com.google.protobuf.i
        public ByteString readBytes() throws IOException {
            int r0 = readRawVarint32();
            int r1 = this.bufferSize;
            int r2 = this.pos;
            if (r0 > (r1 - r2)) goto L7;
            if (r0 <= 0) goto L7;
            ByteString r3 = ByteString.copyFrom(this.buffer, r2, r0);
            this.pos += r0;
            return r3;
        L7:
            if (r0 != 0) goto L11;
            return ByteString.EMPTY;
        L11:
            return readBytesSlowPath(r0);
        }

        @Override // com.google.protobuf.i
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.i
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.i
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.i
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.i
        public <T extends m0> T readGroup(int r2, v0<T> r3, o r4) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T r5 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(WireFormat.makeTag(r2, 4));
            this.recursionDepth--;
            return r5;
        }

        @Override // com.google.protobuf.i
        public void readGroup(int r2, m0.a r3, o r4) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(WireFormat.makeTag(r2, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.i
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.i
        public <T extends m0> T readMessage(v0<T> r3, o r4) throws IOException {
            int r0 = readRawVarint32();
            checkRecursionLimit();
            int r1 = pushLimit(r0);
            this.recursionDepth++;
            T r5 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r1);
            return r5;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public void readMessage(m0.a r3, o r4) throws IOException {
            int r0 = readRawVarint32();
            checkRecursionLimit();
            int r1 = pushLimit(r0);
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r1);
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public byte readRawByte() throws IOException {
            if (this.pos != this.bufferSize) goto L5;
            refillBuffer(1);
        L5:
            byte[] r0 = this.buffer;
            int r1 = this.pos;
            this.pos = r1 + 1;
            return r0[r1];
        }

        @Override // com.google.protobuf.i
        public byte[] readRawBytes(int r3) throws IOException {
            int r0 = this.pos;
            if (r3 > (this.bufferSize - r0)) goto L8;
            if (r3 <= 0) goto L8;
            int r4 = r3 + r0;
            this.pos = r4;
            return Arrays.copyOfRange(this.buffer, r0, r4);
        L8:
            return readRawBytesSlowPath(r3, false);
        }

        @Override // com.google.protobuf.i
        public int readRawLittleEndian32() throws IOException {
            int r0 = this.pos;
            if ((this.bufferSize - r0) >= 4) goto L5;
            refillBuffer(4);
            r0 = this.pos;
        L5:
            byte[] r1 = this.buffer;
            this.pos = r0 + 4;
            int r2 = ((r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r1[r0 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r1[r0 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r1[r0 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r2;
        }

        @Override // com.google.protobuf.i
        public long readRawLittleEndian64() throws IOException {
            int r0 = this.pos;
            if ((this.bufferSize - r0) >= 8) goto L5;
            refillBuffer(8);
            r0 = this.pos;
        L5:
            byte[] r1 = this.buffer;
            this.pos = r0 + 8;
            long r2 = ((((((((long) r1[r0]) & 255) | ((((long) r1[r0 + 1]) & 255) << 8)) | ((((long) r1[r0 + 2]) & 255) << 16)) | ((((long) r1[r0 + 3]) & 255) << 24)) | ((((long) r1[r0 + 4]) & 255) << 32)) | ((((long) r1[r0 + 5]) & 255) << 40)) | ((((long) r1[r0 + 6]) & 255) << 48);
            return ((((long) r1[r0 + 7]) & 255) << 56) | r2;
        }

        @Override // com.google.protobuf.i
        public int readRawVarint32() throws IOException {
            int r0 = this.pos;
            int r1 = this.bufferSize;
            if (r1 == r0) goto L35;
            byte[] r2 = this.buffer;
            int r3 = r0 + 1;
            byte r4 = r2[r0];
            if (r4 < 0) goto L10;
            this.pos = r3;
            return r4;
        L10:
            if ((r1 - r3) < 9) goto L35;
            int r5 = r3 + 1;
            int r6 = r4 ^ (r2[r3] << 7);
            if (r6 >= 0) goto L15;
            int r7 = r6 ^ (-128);
        L36:
            this.pos = r5;
            return r7;
        L15:
            int r8 = r5 + 1;
            int r9 = r6 ^ (r2[r5] << 14);
            if (r9 < 0) goto L19;
            r7 = r9 ^ 16256;
        L18:
            r5 = r8;
            goto L36
        L19:
            r5 = r8 + 1;
            int r10 = r9 ^ (r2[r8] << 21);
            if (r10 >= 0) goto L22;
            r7 = r10 ^ (-2080896);
            goto L36
        L22:
            r8 = r5 + 1;
            byte r11 = r2[r5];
            r7 = (r10 ^ (r11 << 28)) ^ 266354560;
            if (r11 >= 0) goto L18;
            r5 = r8 + 1;
            if (r2[r8] >= 0) goto L36;
            r8 = r5 + 1;
            if (r2[r5] >= 0) goto L18;
            r5 = r8 + 1;
            if (r2[r8] >= 0) goto L36;
            r8 = r5 + 1;
            if (r2[r5] >= 0) goto L18;
            r5 = r8 + 1;
            if (r2[r8] >= 0) goto L36;
        L35:
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.i
        public long readRawVarint64() throws IOException {
            int r0 = this.pos;
            int r1 = this.bufferSize;
            if (r1 == r0) goto L41;
            byte[] r2 = this.buffer;
            int r3 = r0 + 1;
            byte r4 = r2[r0];
            if (r4 < 0) goto L10;
            this.pos = r3;
            return r4;
        L10:
            if ((r1 - r3) < 9) goto L41;
            int r5 = r3 + 1;
            int r6 = r4 ^ (r2[r3] << 7);
            if (r6 >= 0) goto L16;
            int r7 = r6 ^ (-128);
        L15:
            long r8 = r7;
        L44:
            this.pos = r5;
            return r8;
        L16:
            int r9 = r5 + 1;
            int r10 = r6 ^ (r2[r5] << 14);
            if (r10 < 0) goto L19;
            r5 = r9;
            r8 = r10 ^ 16256;
            goto L44
        L19:
            r5 = r9 + 1;
            int r11 = r10 ^ (r2[r9] << 21);
            if (r11 >= 0) goto L22;
            r7 = r11 ^ (-2080896);
            goto L15
        L22:
            long r12 = r11;
            int r13 = r5 + 1;
            long r14 = r12 ^ (((long) r2[r5]) << 28);
            if (r14 < 0) goto L26;
            long r15 = 266354560;
        L25:
            r8 = r14 ^ r15;
            r5 = r13;
            goto L44
        L26:
            r5 = r13 + 1;
            long r16 = r14 ^ (((long) r2[r13]) << 35);
            if (r16 >= 0) goto L30;
            long r17 = -34093383808L;
        L29:
            r8 = r16 ^ r17;
            goto L44
        L30:
            r13 = r5 + 1;
            r14 = r16 ^ (((long) r2[r5]) << 42);
            if (r14 < 0) goto L33;
            r15 = 4363953127296L;
            goto L25
        L33:
            r5 = r13 + 1;
            r16 = r14 ^ (((long) r2[r13]) << 49);
            if (r16 >= 0) goto L36;
            r17 = -558586000294016L;
            goto L29
        L36:
            int r18 = r5 + 1;
            long r19 = (r16 ^ (((long) r2[r5]) << 56)) ^ 71499008037633920L;
            if (r19 >= 0) goto L42;
            r5 = r18 + 1;
            if (r2[r18] < 0) goto L41;
        L43:
            r8 = r19;
            goto L44
        L42:
            r5 = r18;
        L41:
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.i
        long readRawVarint64SlowPath() throws IOException {
            long r0 = 0;
            int r2 = 0;
        L4:
            if (r2 >= 64) goto L10;
            byte r3 = readRawByte();
            r0 = r0 | (((long) (r3 & 127)) << r2);
            if ((r3 & 128) == 0) goto L7;
            r2 = r2 + 7;
            goto L4
        L7:
            return r0;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.i
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.i
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.i
        public int readSInt32() throws IOException {
            return i.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.i
        public long readSInt64() throws IOException {
            return i.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.i
        public String readString() throws IOException {
            int r0 = readRawVarint32();
            if (r0 <= 0) goto L8;
            int r1 = this.bufferSize;
            int r2 = this.pos;
            if (r0 > (r1 - r2)) goto L8;
            String r3 = new String(this.buffer, r2, r0, x.UTF_8);
            this.pos += r0;
            return r3;
        L8:
            if (r0 != 0) goto L12;
            return "";
        L12:
            if (r0 > this.bufferSize) goto L16;
            refillBuffer(r0);
            String r4 = new String(this.buffer, this.pos, r0, x.UTF_8);
            this.pos += r0;
            return r4;
        L16:
            return new String(readRawBytesSlowPath(r0, false), x.UTF_8);
        }

        @Override // com.google.protobuf.i
        public String readStringRequireUtf8() throws IOException {
            int r0 = readRawVarint32();
            int r1 = this.pos;
            int r2 = this.bufferSize;
            if (r0 > (r2 - r1)) goto L6;
            if (r0 <= 0) goto L6;
            byte[] r3 = this.buffer;
            this.pos = r1 + r0;
        L14:
            return Utf8.decodeUtf8(r3, r1, r0);
        L6:
            if (r0 != 0) goto L9;
            return "";
        L9:
            if (r0 > r2) goto L11;
            refillBuffer(r0);
            r3 = this.buffer;
            this.pos = r0 + 0;
        L12:
            r1 = 0;
            goto L14
        L11:
            r3 = readRawBytesSlowPath(r0, false);
            goto L12
        }

        @Override // com.google.protobuf.i
        public int readTag() throws IOException {
            if (isAtEnd() == false) goto L6;
            this.lastTag = 0;
            return 0;
        L6:
            int r0 = readRawVarint32();
            this.lastTag = r0;
            if (WireFormat.getTagFieldNumber(r0) == 0) goto L11;
            return this.lastTag;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.i
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.i
        @Deprecated
        public void readUnknownGroup(int r2, m0.a r3) throws IOException {
            readGroup(r2, r3, o.getEmptyRegistry());
        }

        @Override // com.google.protobuf.i
        public void resetSizeCounter() {
            this.totalBytesRetired = -this.pos;
        }

        @Override // com.google.protobuf.i
        public boolean skipField(int r5) throws IOException {
            int r0 = WireFormat.getTagWireType(r5);
            if (r0 == 0) goto L24;
            if (r0 != 1) goto L6;
            skipRawBytes(8);
            return true;
        L6:
            if (r0 != 2) goto L8;
            skipRawBytes(readRawVarint32());
            return true;
        L8:
            if (r0 == 3) goto L18;
            if (r0 != 4) goto L11;
            return false;
        L11:
            if (r0 != 5) goto L15;
            skipRawBytes(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4));
            return true;
        L24:
            skipRawVarint();
            return true;
        }

        @Override // com.google.protobuf.i
        public boolean skipField(int r5, CodedOutputStream r6) throws IOException {
            int r0 = WireFormat.getTagWireType(r5);
            if (r0 == 0) goto L24;
            if (r0 != 1) goto L6;
            long r2 = readRawLittleEndian64();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed64NoTag(r2);
            return true;
        L6:
            if (r0 != 2) goto L8;
            ByteString r1 = readBytes();
            r6.writeUInt32NoTag(r5);
            r6.writeBytesNoTag(r1);
            return true;
        L8:
            if (r0 == 3) goto L18;
            if (r0 != 4) goto L11;
            return false;
        L11:
            if (r0 != 5) goto L15;
            int r3 = readRawLittleEndian32();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed32NoTag(r3);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            r6.writeUInt32NoTag(r5);
            skipMessage(r6);
            int r7 = WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4);
            checkLastTagWas(r7);
            r6.writeUInt32NoTag(r7);
            return true;
        L24:
            long r4 = readInt64();
            r6.writeUInt32NoTag(r5);
            r6.writeUInt64NoTag(r4);
            return true;
        }

        @Override // com.google.protobuf.i
        public void skipMessage() throws IOException {
        L2:
            int r0 = readTag();
            if (r0 == 0) goto L6;
            if (skipField(r0) == true) goto L2;
            return;
        }

        @Override // com.google.protobuf.i
        public void skipMessage(CodedOutputStream r2) throws IOException {
        L2:
            int r0 = readTag();
            if (r0 == 0) goto L6;
            if (skipField(r0, r2) == true) goto L2;
            return;
        }

        @Override // com.google.protobuf.i
        public void skipRawBytes(int r3) throws IOException {
            int r0 = this.bufferSize;
            int r1 = this.pos;
            if (r3 > (r0 - r1)) goto L6;
            if (r3 < 0) goto L6;
            this.pos = r1 + r3;
            return;
        L6:
            skipRawBytesSlowPath(r3);
        }
    }

    private static final class e extends i {
        private final long address;
        private final ByteBuffer buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private long limit;
        private long pos;
        private long startPos;

        private e(ByteBuffer r5, boolean r6) {
            super(null);
            this.currentLimit = Integer.MAX_VALUE;
            this.buffer = r5;
            long r0 = m1.addressOffset(r5);
            this.address = r0;
            this.limit = ((long) r5.limit()) + r0;
            long r1 = r0 + ((long) r5.position());
            this.pos = r1;
            this.startPos = r1;
            this.immutable = r6;
        }

        /* synthetic */ e(ByteBuffer r1, boolean r2, a r3) {
            this(r1, r2);
        }

        private int bufferPos(long r3) {
            return (int) (r3 - this.address);
        }

        static boolean isSupported() {
            return m1.hasUnsafeByteBufferOperations();
        }

        private void recomputeBufferSizeAfterLimit() {
            long r0 = this.limit + ((long) this.bufferSizeAfterLimit);
            this.limit = r0;
            int r3 = (int) (r0 - this.startPos);
            int r2 = this.currentLimit;
            if (r3 <= r2) goto L5;
            int r4 = r3 - r2;
            this.bufferSizeAfterLimit = r4;
            this.limit = r0 - ((long) r4);
            return;
        L5:
            this.bufferSizeAfterLimit = 0;
        }

        private int remaining() {
            return (int) (this.limit - this.pos);
        }

        private void skipRawVarint() throws IOException {
            if (remaining() < 10) goto L5;
            skipRawVarintFastPath();
            return;
        L5:
            skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath() throws IOException {
            int r0 = 0;
        L4:
            if (r0 >= 10) goto L10;
            long r1 = this.pos;
            this.pos = 1 + r1;
            if (m1.getByte(r1) >= 0) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws IOException {
            int r0 = 0;
        L4:
            if (r0 >= 10) goto L10;
            if (readRawByte() >= 0) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer slice(long r4, long r6) throws IOException {
            int r0 = this.buffer.position();
            int r1 = this.buffer.limit();
            ByteBuffer r2 = this.buffer;
            r2.position(bufferPos(r4));     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r2.limit(bufferPos(r6));     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            ByteBuffer r5 = this.buffer.slice();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r2.position(r0);
            r2.limit(r1);
            return r5;
        L8:
            e = move-exception;
            InvalidProtocolBufferException r7 = InvalidProtocolBufferException.truncatedMessage();     // Catch: Throwable -> L6
            r7.initCause(e);     // Catch: Throwable -> L6
            throw r7;     // Catch: Throwable -> L6
        L6:
            th = move-exception;
            r2.position(r0);
            r2.limit(r1);
            throw th;
        }

        @Override // com.google.protobuf.i
        public void checkLastTagWas(int r2) throws InvalidProtocolBufferException {
            if (this.lastTag != r2) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // com.google.protobuf.i
        public void enableAliasing(boolean r1) {
            this.enableAliasing = r1;
        }

        @Override // com.google.protobuf.i
        public int getBytesUntilLimit() {
            int r0 = this.currentLimit;
            if (r0 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r0 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.i
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.protobuf.i
        public int getTotalBytesRead() {
            return (int) (this.pos - this.startPos);
        }

        @Override // com.google.protobuf.i
        public boolean isAtEnd() throws IOException {
            if (this.pos != this.limit) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.i
        public void popLimit(int r1) {
            this.currentLimit = r1;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.protobuf.i
        public int pushLimit(int r2) throws InvalidProtocolBufferException {
            if (r2 < 0) goto L10;
            int r3 = r2 + getTotalBytesRead();
            int r0 = this.currentLimit;
            if (r3 > r0) goto L8;
            this.currentLimit = r3;
            recomputeBufferSizeAfterLimit();
            return r0;
        L8:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.i
        public boolean readBool() throws IOException {
            if (readRawVarint64() == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.i
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.i
        public ByteBuffer readByteBuffer() throws IOException {
            int r0 = readRawVarint32();
            if (r0 > 0) goto L5;
        L14:
            if (r0 == 0) goto L16;
            if (r0 >= 0) goto L21;
            throw InvalidProtocolBufferException.negativeSize();
        L21:
            throw InvalidProtocolBufferException.truncatedMessage();
        L16:
            return x.EMPTY_BYTE_BUFFER;
        L5:
            if (r0 > remaining()) goto L14;
            if (this.immutable == false) goto L9;
        L12:
            byte[] r1 = new byte[r0];
            long r10 = r0;
            m1.copyMemory(this.pos, r1, 0, r10);
            this.pos += r10;
            return ByteBuffer.wrap(r1);
        L9:
            if (this.enableAliasing == false) goto L12;
            long r2 = this.pos;
            long r3 = r0;
            ByteBuffer r4 = slice(r2, r2 + r3);
            this.pos += r3;
            return r4;
        }

        @Override // com.google.protobuf.i
        public ByteString readBytes() throws IOException {
            int r0 = readRawVarint32();
            if (r0 > 0) goto L5;
        L14:
            if (r0 == 0) goto L16;
            if (r0 >= 0) goto L21;
            throw InvalidProtocolBufferException.negativeSize();
        L21:
            throw InvalidProtocolBufferException.truncatedMessage();
        L16:
            return ByteString.EMPTY;
        L5:
            if (r0 > remaining()) goto L14;
            if (this.immutable == true) goto L9;
        L12:
            byte[] r8 = new byte[r0];
            long r9 = r0;
            m1.copyMemory(this.pos, r8, 0, r9);
            this.pos += r9;
            return ByteString.wrap(r8);
        L9:
            if (this.enableAliasing == false) goto L12;
            long r1 = this.pos;
            long r3 = r0;
            ByteBuffer r2 = slice(r1, r1 + r3);
            this.pos += r3;
            return ByteString.wrap(r2);
        }

        @Override // com.google.protobuf.i
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.i
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.i
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.i
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.i
        public <T extends m0> T readGroup(int r2, v0<T> r3, o r4) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T r5 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(WireFormat.makeTag(r2, 4));
            this.recursionDepth--;
            return r5;
        }

        @Override // com.google.protobuf.i
        public void readGroup(int r2, m0.a r3, o r4) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(WireFormat.makeTag(r2, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.i
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.i
        public <T extends m0> T readMessage(v0<T> r3, o r4) throws IOException {
            int r0 = readRawVarint32();
            checkRecursionLimit();
            int r1 = pushLimit(r0);
            this.recursionDepth++;
            T r5 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r1);
            return r5;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public void readMessage(m0.a r3, o r4) throws IOException {
            int r0 = readRawVarint32();
            checkRecursionLimit();
            int r1 = pushLimit(r0);
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r1);
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public byte readRawByte() throws IOException {
            long r0 = this.pos;
            if (r0 == this.limit) goto L7;
            this.pos = 1 + r0;
            return m1.getByte(r0);
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public byte[] readRawBytes(int r8) throws IOException {
            if (r8 >= 0) goto L4;
        L7:
            if (r8 > 0) goto L14;
            if (r8 != 0) goto L12;
            return x.EMPTY_BYTE_ARRAY;
        L12:
            throw InvalidProtocolBufferException.negativeSize();
        L14:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r8 > remaining()) goto L7;
            byte[] r0 = new byte[r8];
            long r1 = this.pos;
            long r3 = r8;
            slice(r1, r1 + r3).get(r0);
            this.pos += r3;
            return r0;
        }

        @Override // com.google.protobuf.i
        public int readRawLittleEndian32() throws IOException {
            long r0 = this.pos;
            if ((this.limit - r0) < 4) goto L7;
            this.pos = 4 + r0;
            int r2 = ((m1.getByte(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((m1.getByte(1 + r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((m1.getByte(2 + r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((m1.getByte(r0 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r2;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public long readRawLittleEndian64() throws IOException {
            long r0 = this.pos;
            if ((this.limit - r0) < 8) goto L7;
            this.pos = 8 + r0;
            long r2 = ((((((((long) m1.getByte(r0)) & 255) | ((((long) m1.getByte(1 + r0)) & 255) << 8)) | ((((long) m1.getByte(2 + r0)) & 255) << 16)) | ((((long) m1.getByte(3 + r0)) & 255) << 24)) | ((((long) m1.getByte(4 + r0)) & 255) << 32)) | ((((long) m1.getByte(5 + r0)) & 255) << 40)) | ((((long) m1.getByte(6 + r0)) & 255) << 48);
            return ((((long) m1.getByte(r0 + 7)) & 255) << 56) | r2;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public int readRawVarint32() throws IOException {
            long r0 = this.pos;
            if (this.limit == r0) goto L35;
            long r4 = r0 + 1;
            byte r1 = m1.getByte(r0);
            if (r1 < 0) goto L10;
            this.pos = r4;
            return r1;
        L10:
            if ((this.limit - r4) < 9) goto L35;
            long r6 = r4 + 1;
            int r2 = r1 ^ (m1.getByte(r4) << 7);
            if (r2 >= 0) goto L15;
            int r3 = r2 ^ (-128);
        L36:
            this.pos = r6;
            return r3;
        L15:
            long r5 = r6 + 1;
            int r7 = r2 ^ (m1.getByte(r6) << 14);
            if (r7 < 0) goto L19;
            r3 = r7 ^ 16256;
        L18:
            r6 = r5;
            goto L36
        L19:
            r6 = r5 + 1;
            int r8 = r7 ^ (m1.getByte(r5) << 21);
            if (r8 >= 0) goto L22;
            r3 = r8 ^ (-2080896);
            goto L36
        L22:
            r5 = r6 + 1;
            byte r9 = m1.getByte(r6);
            r3 = (r8 ^ (r9 << 28)) ^ 266354560;
            if (r9 >= 0) goto L18;
            r6 = r5 + 1;
            if (m1.getByte(r5) >= 0) goto L36;
            r5 = r6 + 1;
            if (m1.getByte(r6) >= 0) goto L18;
            r6 = r5 + 1;
            if (m1.getByte(r5) >= 0) goto L36;
            r5 = r6 + 1;
            if (m1.getByte(r6) >= 0) goto L18;
            r6 = r5 + 1;
            if (m1.getByte(r5) >= 0) goto L36;
        L35:
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.i
        public long readRawVarint64() throws IOException {
            long r0 = this.pos;
            if (this.limit == r0) goto L42;
            long r4 = r0 + 1;
            byte r1 = m1.getByte(r0);
            if (r1 < 0) goto L10;
            this.pos = r4;
            return r1;
        L10:
            if ((this.limit - r4) < 9) goto L42;
            long r6 = r4 + 1;
            int r2 = r1 ^ (m1.getByte(r4) << 7);
            if (r2 >= 0) goto L16;
            int r3 = r2 ^ (-128);
        L15:
            long r5 = r3;
        L44:
            this.pos = r6;
            return r5;
        L16:
            long r7 = r6 + 1;
            int r8 = r2 ^ (m1.getByte(r6) << 14);
            if (r8 < 0) goto L20;
            r5 = r8 ^ 16256;
        L19:
            r6 = r7;
            goto L44
        L20:
            r6 = r7 + 1;
            int r9 = r8 ^ (m1.getByte(r7) << 21);
            if (r9 >= 0) goto L23;
            r3 = r9 ^ (-2080896);
            goto L15
        L23:
            r7 = r6 + 1;
            long r10 = ((long) r9) ^ (((long) m1.getByte(r6)) << 28);
            if (r10 < 0) goto L27;
            long r11 = 266354560;
        L26:
            r5 = r10 ^ r11;
            goto L19
        L27:
            long r12 = r7 + 1;
            long r13 = r10 ^ (((long) m1.getByte(r7)) << 35);
            if (r13 >= 0) goto L31;
            long r14 = -34093383808L;
        L30:
            r5 = r13 ^ r14;
            r6 = r12;
            goto L44
        L31:
            r7 = r12 + 1;
            r10 = r13 ^ (((long) m1.getByte(r12)) << 42);
            if (r10 < 0) goto L34;
            r11 = 4363953127296L;
            goto L26
        L34:
            r12 = r7 + 1;
            r13 = r10 ^ (((long) m1.getByte(r7)) << 49);
            if (r13 >= 0) goto L37;
            r14 = -558586000294016L;
            goto L30
        L37:
            r7 = r12 + 1;
            r5 = (r13 ^ (((long) m1.getByte(r12)) << 56)) ^ 71499008037633920L;
            if (r5 >= 0) goto L19;
            long r15 = 1 + r7;
            if (m1.getByte(r7) < 0) goto L42;
            r6 = r15;
        L42:
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.i
        long readRawVarint64SlowPath() throws IOException {
            long r0 = 0;
            int r2 = 0;
        L4:
            if (r2 >= 64) goto L10;
            byte r3 = readRawByte();
            r0 = r0 | (((long) (r3 & 127)) << r2);
            if ((r3 & 128) == 0) goto L7;
            r2 = r2 + 7;
            goto L4
        L7:
            return r0;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.i
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.i
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.i
        public int readSInt32() throws IOException {
            return i.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.i
        public long readSInt64() throws IOException {
            return i.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.i
        public String readString() throws IOException {
            int r0 = readRawVarint32();
            if (r0 > 0) goto L5;
        L8:
            if (r0 != 0) goto L11;
            return "";
        L11:
            if (r0 >= 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        L5:
            if (r0 > remaining()) goto L8;
            byte[] r1 = new byte[r0];
            long r9 = r0;
            m1.copyMemory(this.pos, r1, 0, r9);
            String r2 = new String(r1, x.UTF_8);
            this.pos += r9;
            return r2;
        }

        @Override // com.google.protobuf.i
        public String readStringRequireUtf8() throws IOException {
            int r0 = readRawVarint32();
            if (r0 > 0) goto L5;
        L8:
            if (r0 != 0) goto L11;
            return "";
        L11:
            if (r0 > 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        L5:
            if (r0 > remaining()) goto L8;
            String r1 = Utf8.decodeUtf8(this.buffer, bufferPos(this.pos), r0);
            this.pos += (long) r0;
            return r1;
        }

        @Override // com.google.protobuf.i
        public int readTag() throws IOException {
            if (isAtEnd() == false) goto L6;
            this.lastTag = 0;
            return 0;
        L6:
            int r0 = readRawVarint32();
            this.lastTag = r0;
            if (WireFormat.getTagFieldNumber(r0) == 0) goto L11;
            return this.lastTag;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.i
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.i
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.i
        @Deprecated
        public void readUnknownGroup(int r2, m0.a r3) throws IOException {
            readGroup(r2, r3, o.getEmptyRegistry());
        }

        @Override // com.google.protobuf.i
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override // com.google.protobuf.i
        public boolean skipField(int r5) throws IOException {
            int r0 = WireFormat.getTagWireType(r5);
            if (r0 == 0) goto L24;
            if (r0 != 1) goto L6;
            skipRawBytes(8);
            return true;
        L6:
            if (r0 != 2) goto L8;
            skipRawBytes(readRawVarint32());
            return true;
        L8:
            if (r0 == 3) goto L18;
            if (r0 != 4) goto L11;
            return false;
        L11:
            if (r0 != 5) goto L15;
            skipRawBytes(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4));
            return true;
        L24:
            skipRawVarint();
            return true;
        }

        @Override // com.google.protobuf.i
        public boolean skipField(int r5, CodedOutputStream r6) throws IOException {
            int r0 = WireFormat.getTagWireType(r5);
            if (r0 == 0) goto L24;
            if (r0 != 1) goto L6;
            long r2 = readRawLittleEndian64();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed64NoTag(r2);
            return true;
        L6:
            if (r0 != 2) goto L8;
            ByteString r1 = readBytes();
            r6.writeUInt32NoTag(r5);
            r6.writeBytesNoTag(r1);
            return true;
        L8:
            if (r0 == 3) goto L18;
            if (r0 != 4) goto L11;
            return false;
        L11:
            if (r0 != 5) goto L15;
            int r3 = readRawLittleEndian32();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed32NoTag(r3);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            r6.writeUInt32NoTag(r5);
            skipMessage(r6);
            int r7 = WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4);
            checkLastTagWas(r7);
            r6.writeUInt32NoTag(r7);
            return true;
        L24:
            long r4 = readInt64();
            r6.writeUInt32NoTag(r5);
            r6.writeUInt64NoTag(r4);
            return true;
        }

        @Override // com.google.protobuf.i
        public void skipMessage() throws IOException {
        L2:
            int r0 = readTag();
            if (r0 == 0) goto L6;
            if (skipField(r0) == true) goto L2;
            return;
        }

        @Override // com.google.protobuf.i
        public void skipMessage(CodedOutputStream r2) throws IOException {
        L2:
            int r0 = readTag();
            if (r0 == 0) goto L6;
            if (skipField(r0, r2) == true) goto L2;
            return;
        }

        @Override // com.google.protobuf.i
        public void skipRawBytes(int r5) throws IOException {
            if (r5 >= 0) goto L4;
        L7:
            if (r5 >= 0) goto L11;
            throw InvalidProtocolBufferException.negativeSize();
        L11:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r5 > remaining()) goto L7;
            this.pos += (long) r5;
        }
    }

    static {
    }

    private i() {
        this.recursionLimit = defaultRecursionLimit;
        this.sizeLimit = Integer.MAX_VALUE;
    }

    /* synthetic */ i(a r1) {
        this();
    }

    public static int decodeZigZag32(int r1) {
        int r0 = r1 >>> 1;
        return (-(r1 & 1)) ^ r0;
    }

    public static long decodeZigZag64(long r4) {
        long r0 = r4 >>> 1;
        return (-(r4 & 1)) ^ r0;
    }

    public static i newInstance(InputStream r1) {
        return newInstance(r1, 4096);
    }

    public static i newInstance(InputStream r2, int r3) {
        if (r3 <= 0) goto L9;
        if (r2 != null) goto L7;
        return newInstance(x.EMPTY_BYTE_ARRAY);
    L7:
        return new d(r2, r3, null);
    L9:
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static i newInstance(Iterable<ByteBuffer> r1) {
        if (e.isSupported() == true) goto L7;
        return newInstance(new y(r1));
    L7:
        return newInstance(r1, false);
    }

    static i newInstance(Iterable<ByteBuffer> r5, boolean r6) {
        Iterator<ByteBuffer> r0 = r5.iterator();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L13;
        ByteBuffer r3 = r0.next();
        r2 = r2 + r3.remaining();
        if (r3.hasArray() == true) goto L7;
        if (r3.isDirect() == true) goto L10;
        r1 = r1 | 4;
        goto L4
    L10:
        r1 = r1 | 2;
        goto L4
    L7:
        r1 = r1 | 1;
        goto L4
    L13:
        if (r1 != 2) goto L17;
        return new c(r5, r2, r6, null);
    L17:
        return newInstance(new y(r5));
    }

    public static i newInstance(ByteBuffer r1) {
        return newInstance(r1, false);
    }

    static i newInstance(ByteBuffer r3, boolean r4) {
        if (r3.hasArray() == false) goto L7;
        return newInstance(r3.array(), r3.arrayOffset() + r3.position(), r3.remaining(), r4);
    L7:
        if (r3.isDirect() == true) goto L9;
    L12:
        int r5 = r3.remaining();
        byte[] r0 = new byte[r5];
        r3.duplicate().get(r0);
        return newInstance(r0, 0, r5, true);
    L9:
        if (e.isSupported() == false) goto L12;
        return new e(r3, r4, null);
    }

    public static i newInstance(byte[] r2) {
        return newInstance(r2, 0, r2.length);
    }

    public static i newInstance(byte[] r1, int r2, int r3) {
        return newInstance(r1, r2, r3, false);
    }

    static i newInstance(byte[] r7, int r8, int r9, boolean r10) {
        b r6 = new b(r7, r8, r9, r10, null);
        r6.pushLimit(r9);     // Catch: InvalidProtocolBufferException -> L5
        return r6;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static int readRawVarint32(int r3, InputStream r4) throws IOException {
        if ((r3 & TJ.FLAG_FORCESSE3) != 0) goto L5;
        return r3;
    L5:
        int r5 = r3 & 127;
        int r0 = 7;
    L7:
        if (r0 >= 32) goto L17;
        int r1 = r4.read();
        if (r1 == (-1)) goto L15;
        r5 = r5 | ((r1 & 127) << r0);
        if ((r1 & TJ.FLAG_FORCESSE3) == 0) goto L12;
        r0 = r0 + 7;
        goto L7
    L12:
        return r5;
    L15:
        throw InvalidProtocolBufferException.truncatedMessage();
    L17:
        if (r0 >= 64) goto L27;
        int r2 = r4.read();
        if (r2 == (-1)) goto L25;
        if ((r2 & TJ.FLAG_FORCESSE3) == 0) goto L22;
        r0 = r0 + 7;
        goto L17
    L22:
        return r5;
    L25:
        throw InvalidProtocolBufferException.truncatedMessage();
    L27:
        throw InvalidProtocolBufferException.malformedVarint();
    }

    static int readRawVarint32(InputStream r2) throws IOException {
        int r0 = r2.read();
        if (r0 == (-1)) goto L7;
        return readRawVarint32(r0, r2);
    L7:
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public abstract void checkLastTagWas(int r1) throws InvalidProtocolBufferException;

    public void checkRecursionLimit() throws InvalidProtocolBufferException {
        if (this.recursionDepth >= this.recursionLimit) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    final void discardUnknownFields() {
        this.shouldDiscardUnknownFields = true;
    }

    public abstract void enableAliasing(boolean r1);

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public abstract boolean isAtEnd() throws IOException;

    public abstract void popLimit(int r1);

    public abstract int pushLimit(int r1) throws InvalidProtocolBufferException;

    public abstract boolean readBool() throws IOException;

    public abstract byte[] readByteArray() throws IOException;

    public abstract ByteBuffer readByteBuffer() throws IOException;

    public abstract ByteString readBytes() throws IOException;

    public abstract double readDouble() throws IOException;

    public abstract int readEnum() throws IOException;

    public abstract int readFixed32() throws IOException;

    public abstract long readFixed64() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract <T extends m0> T readGroup(int r1, v0<T> r2, o r3) throws IOException;

    public abstract void readGroup(int r1, m0.a r2, o r3) throws IOException;

    public abstract int readInt32() throws IOException;

    public abstract long readInt64() throws IOException;

    public abstract <T extends m0> T readMessage(v0<T> r1, o r2) throws IOException;

    public abstract void readMessage(m0.a r1, o r2) throws IOException;

    public abstract byte readRawByte() throws IOException;

    public abstract byte[] readRawBytes(int r1) throws IOException;

    public abstract int readRawLittleEndian32() throws IOException;

    public abstract long readRawLittleEndian64() throws IOException;

    public abstract int readRawVarint32() throws IOException;

    public abstract long readRawVarint64() throws IOException;

    abstract long readRawVarint64SlowPath() throws IOException;

    public abstract int readSFixed32() throws IOException;

    public abstract long readSFixed64() throws IOException;

    public abstract int readSInt32() throws IOException;

    public abstract long readSInt64() throws IOException;

    public abstract String readString() throws IOException;

    public abstract String readStringRequireUtf8() throws IOException;

    public abstract int readTag() throws IOException;

    public abstract int readUInt32() throws IOException;

    public abstract long readUInt64() throws IOException;

    @Deprecated
    public abstract void readUnknownGroup(int r1, m0.a r2) throws IOException;

    public abstract void resetSizeCounter();

    public final int setRecursionLimit(int r4) {
        if (r4 < 0) goto L6;
        int r0 = this.recursionLimit;
        this.recursionLimit = r4;
        return r0;
    L6:
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + r4);
    }

    public final int setSizeLimit(int r4) {
        if (r4 < 0) goto L6;
        int r0 = this.sizeLimit;
        this.sizeLimit = r4;
        return r0;
    L6:
        throw new IllegalArgumentException("Size limit cannot be negative: " + r4);
    }

    final boolean shouldDiscardUnknownFields() {
        return this.shouldDiscardUnknownFields;
    }

    public abstract boolean skipField(int r1) throws IOException;

    @Deprecated
    public abstract boolean skipField(int r1, CodedOutputStream r2) throws IOException;

    public abstract void skipMessage() throws IOException;

    public abstract void skipMessage(CodedOutputStream r1) throws IOException;

    public abstract void skipRawBytes(int r1) throws IOException;

    final void unsetDiscardUnknownFields() {
        this.shouldDiscardUnknownFields = false;
    }
}
