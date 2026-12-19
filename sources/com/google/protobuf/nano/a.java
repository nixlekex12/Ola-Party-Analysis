package com.google.protobuf.nano;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static final int DEFAULT_RECURSION_LIMIT = 64;
    private static final int DEFAULT_SIZE_LIMIT = 67108864;
    private final byte[] buffer;
    private int bufferPos;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int bufferStart;
    private int currentLimit;
    private int lastTag;
    private int recursionDepth;
    private int recursionLimit;
    private int sizeLimit;

    private a(byte[] r2, int r3, int r4) {
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = DEFAULT_RECURSION_LIMIT;
        this.sizeLimit = DEFAULT_SIZE_LIMIT;
        this.buffer = r2;
        this.bufferStart = r3;
        this.bufferSize = r4 + r3;
        this.bufferPos = r3;
    }

    public static int decodeZigZag32(int r1) {
        int r0 = r1 >>> 1;
        return (-(r1 & 1)) ^ r0;
    }

    public static long decodeZigZag64(long r4) {
        long r0 = r4 >>> 1;
        return (-(r4 & 1)) ^ r0;
    }

    public static a newInstance(byte[] r2) {
        return newInstance(r2, 0, r2.length);
    }

    public static a newInstance(byte[] r1, int r2, int r3) {
        return new a(r1, r2, r3);
    }

    private void recomputeBufferSizeAfterLimit() {
        int r0 = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = r0;
        int r1 = this.currentLimit;
        if (r0 <= r1) goto L5;
        int r2 = r0 - r1;
        this.bufferSizeAfterLimit = r2;
        this.bufferSize = r0 - r2;
        return;
    L5:
        this.bufferSizeAfterLimit = 0;
    }

    public void checkLastTagWas(int r2) throws InvalidProtocolBufferNanoException {
        if (this.lastTag != r2) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferNanoException.invalidEndTag();
    }

    public int getBytesUntilLimit() {
        int r0 = this.currentLimit;
        if (r0 != Integer.MAX_VALUE) goto L7;
        return -1;
    L7:
        return r0 - this.bufferPos;
    }

    public byte[] getData(int r4, int r5) {
        if (r5 == 0) goto L4;
        byte[] r0 = new byte[r5];
        int r1 = this.bufferStart + r4;
        System.arraycopy(this.buffer, r1, r0, 0, r5);
        return r0;
    L4:
        return k.EMPTY_BYTES;
    }

    public int getPosition() {
        return this.bufferPos - this.bufferStart;
    }

    public boolean isAtEnd() {
        if (this.bufferPos != this.bufferSize) goto L5;
        return true;
    L5:
        return false;
    }

    public void popLimit(int r1) {
        this.currentLimit = r1;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int r2) throws InvalidProtocolBufferNanoException {
        if (r2 < 0) goto L10;
        int r3 = r2 + this.bufferPos;
        int r0 = this.currentLimit;
        if (r3 > r0) goto L8;
        this.currentLimit = r3;
        recomputeBufferSizeAfterLimit();
        return r0;
    L8:
        throw InvalidProtocolBufferNanoException.truncatedMessage();
    L10:
        throw InvalidProtocolBufferNanoException.negativeSize();
    }

    public boolean readBool() throws IOException {
        if (readRawVarint32() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public byte[] readBytes() throws IOException {
        int r0 = readRawVarint32();
        int r1 = this.bufferSize;
        int r2 = this.bufferPos;
        if (r0 > (r1 - r2)) goto L7;
        if (r0 <= 0) goto L7;
        byte[] r3 = new byte[r0];
        System.arraycopy(this.buffer, r2, r3, 0, r0);
        this.bufferPos += r0;
        return r3;
    L7:
        if (r0 != 0) goto L11;
        return k.EMPTY_BYTES;
    L11:
        return readRawBytes(r0);
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public int readEnum() throws IOException {
        return readRawVarint32();
    }

    public int readFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public void readGroup(h r3, int r4) throws IOException {
        int r0 = this.recursionDepth;
        if (r0 >= this.recursionLimit) goto L7;
        this.recursionDepth = r0 + 1;
        r3.mergeFrom(this);
        checkLastTagWas(k.makeTag(r4, 4));
        this.recursionDepth--;
        return;
    L7:
        throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
    }

    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    public void readMessage(h r4) throws IOException {
        int r0 = readRawVarint32();
        if (this.recursionDepth >= this.recursionLimit) goto L7;
        int r1 = pushLimit(r0);
        this.recursionDepth++;
        r4.mergeFrom(this);
        checkLastTagWas(0);
        this.recursionDepth--;
        popLimit(r1);
        return;
    L7:
        throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
    }

    Object readPrimitiveField(int r4) throws IOException {
        switch(r4) {
            case 1: goto L36;
            case 2: goto L34;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L26;
            case 7: goto L24;
            case 8: goto L22;
            case 9: goto L20;
            case 10: goto L4;
            case 11: goto L4;
            case 12: goto L18;
            case 13: goto L16;
            case 14: goto L14;
            case 15: goto L12;
            case 16: goto L10;
            case 17: goto L8;
            case 18: goto L6;
            default: goto L4;
        };
    L4:
        throw new IllegalArgumentException("Unknown type " + r4);
    L6:
        return Long.valueOf(readSInt64());
    L8:
        return Integer.valueOf(readSInt32());
    L10:
        return Long.valueOf(readSFixed64());
    L12:
        return Integer.valueOf(readSFixed32());
    L14:
        return Integer.valueOf(readEnum());
    L16:
        return Integer.valueOf(readUInt32());
    L18:
        return readBytes();
    L20:
        return readString();
    L22:
        return Boolean.valueOf(readBool());
    L24:
        return Integer.valueOf(readFixed32());
    L26:
        return Long.valueOf(readFixed64());
    L28:
        return Integer.valueOf(readInt32());
    L30:
        return Long.valueOf(readUInt64());
    L32:
        return Long.valueOf(readInt64());
    L34:
        return Float.valueOf(readFloat());
    L36:
        return Double.valueOf(readDouble());
    }

    public byte readRawByte() throws IOException {
        int r0 = this.bufferPos;
        if (r0 == this.bufferSize) goto L7;
        byte[] r1 = this.buffer;
        this.bufferPos = r0 + 1;
        return r1[r0];
    L7:
        throw InvalidProtocolBufferNanoException.truncatedMessage();
    }

    public byte[] readRawBytes(int r5) throws IOException {
        if (r5 < 0) goto L14;
        int r0 = this.bufferPos;
        int r1 = r0 + r5;
        int r2 = this.currentLimit;
        if (r1 <= r2) goto L6;
        skipRawBytes(r2 - r0);
        throw InvalidProtocolBufferNanoException.truncatedMessage();
    L6:
        if (r5 > (this.bufferSize - r0)) goto L10;
        byte[] r3 = new byte[r5];
        System.arraycopy(this.buffer, r0, r3, 0, r5);
        this.bufferPos += r5;
        return r3;
    L10:
        throw InvalidProtocolBufferNanoException.truncatedMessage();
    L14:
        throw InvalidProtocolBufferNanoException.negativeSize();
    }

    public int readRawLittleEndian32() throws IOException {
        byte r0 = readRawByte();
        byte r1 = readRawByte();
        byte r2 = readRawByte();
        byte r3 = readRawByte();
        return (((r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r1 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
    }

    public long readRawLittleEndian64() throws IOException {
        byte r0 = readRawByte();
        byte r1 = readRawByte();
        byte r2 = readRawByte();
        byte r3 = readRawByte();
        byte r4 = readRawByte();
        byte r5 = readRawByte();
        byte r6 = readRawByte();
        long r8 = ((long) r0) & 255;
        return ((((((((((long) r1) & 255) << 8) | r8) | ((((long) r2) & 255) << 16)) | ((((long) r3) & 255) << 24)) | ((((long) r4) & 255) << 32)) | ((((long) r5) & 255) << 40)) | ((((long) r6) & 255) << 48)) | ((((long) readRawByte()) & 255) << 56);
    }

    public int readRawVarint32() throws IOException {
        byte r0 = readRawByte();
        if (r0 < 0) goto L5;
        return r0;
    L5:
        int r1 = r0 & 127;
        byte r2 = readRawByte();
        if (r2 < 0) goto L9;
        int r3 = r2 << 7;
    L26:
        return r1 | r3;
    L9:
        r1 = r1 | ((r2 & 127) << 7);
        byte r4 = readRawByte();
        if (r4 < 0) goto L12;
        r3 = r4 << 14;
        goto L26
    L12:
        r1 = r1 | ((r4 & 127) << 14);
        byte r5 = readRawByte();
        if (r5 < 0) goto L15;
        r3 = r5 << 21;
        goto L26
    L15:
        int r6 = r1 | ((r5 & 127) << 21);
        byte r7 = readRawByte();
        int r8 = r6 | (r7 << 28);
        if (r7 >= 0) goto L29;
        int r9 = 0;
    L19:
        if (r9 >= 5) goto L25;
        if (readRawByte() >= 0) goto L22;
        r9 = r9 + 1;
        goto L19
    L22:
        return r8;
    L25:
        throw InvalidProtocolBufferNanoException.malformedVarint();
    L29:
        return r8;
    }

    public long readRawVarint64() throws IOException {
        int r0 = 0;
        long r1 = 0;
    L4:
        if (r0 >= DEFAULT_RECURSION_LIMIT) goto L10;
        byte r3 = readRawByte();
        r1 = r1 | (((long) (r3 & 127)) << r0);
        if ((r3 & 128) == 0) goto L7;
        r0 = r0 + 7;
        goto L4
    L7:
        return r1;
    L10:
        throw InvalidProtocolBufferNanoException.malformedVarint();
    }

    public int readSFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readSFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public int readSInt32() throws IOException {
        return decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() throws IOException {
        return decodeZigZag64(readRawVarint64());
    }

    public String readString() throws IOException {
        int r0 = readRawVarint32();
        int r1 = this.bufferSize;
        int r2 = this.bufferPos;
        if (r0 > (r1 - r2)) goto L8;
        if (r0 <= 0) goto L8;
        String r3 = new String(this.buffer, r2, r0, f.UTF_8);
        this.bufferPos += r0;
        return r3;
    L8:
        return new String(readRawBytes(r0), f.UTF_8);
    }

    public int readTag() throws IOException {
        if (isAtEnd() == false) goto L6;
        this.lastTag = 0;
        return 0;
    L6:
        int r0 = readRawVarint32();
        this.lastTag = r0;
        if (r0 == 0) goto L10;
        return r0;
    L10:
        throw InvalidProtocolBufferNanoException.invalidTag();
    }

    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    public void resetSizeCounter() {
    }

    public void rewindToPosition(int r4) {
        int r0 = this.bufferPos;
        int r1 = this.bufferStart;
        if (r4 > (r0 - r1)) goto L10;
        if (r4 < 0) goto L8;
        this.bufferPos = r1 + r4;
        return;
    L8:
        throw new IllegalArgumentException("Bad position " + r4);
    L10:
        throw new IllegalArgumentException("Position " + r4 + " is beyond current " + (this.bufferPos - this.bufferStart));
    }

    public int setRecursionLimit(int r4) {
        if (r4 < 0) goto L6;
        int r0 = this.recursionLimit;
        this.recursionLimit = r4;
        return r0;
    L6:
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + r4);
    }

    public int setSizeLimit(int r4) {
        if (r4 < 0) goto L6;
        int r0 = this.sizeLimit;
        this.sizeLimit = r4;
        return r0;
    L6:
        throw new IllegalArgumentException("Size limit cannot be negative: " + r4);
    }

    public boolean skipField(int r5) throws IOException {
        int r0 = k.getTagWireType(r5);
        if (r0 == 0) goto L24;
        if (r0 != 1) goto L6;
        readRawLittleEndian64();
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
        readRawLittleEndian32();
        return true;
    L15:
        throw InvalidProtocolBufferNanoException.invalidWireType();
    L18:
        skipMessage();
        checkLastTagWas(k.makeTag(k.getTagFieldNumber(r5), 4));
        return true;
    L24:
        readInt32();
        return true;
    }

    public void skipMessage() throws IOException {
    L2:
        int r0 = readTag();
        if (r0 == 0) goto L6;
        if (skipField(r0) == true) goto L2;
        return;
    }

    public void skipRawBytes(int r4) throws IOException {
        if (r4 < 0) goto L14;
        int r0 = this.bufferPos;
        int r1 = r0 + r4;
        int r2 = this.currentLimit;
        if (r1 <= r2) goto L6;
        skipRawBytes(r2 - r0);
        throw InvalidProtocolBufferNanoException.truncatedMessage();
    L6:
        if (r4 > (this.bufferSize - r0)) goto L10;
        this.bufferPos = r0 + r4;
        return;
    L10:
        throw InvalidProtocolBufferNanoException.truncatedMessage();
    L14:
        throw InvalidProtocolBufferNanoException.negativeSize();
    }
}
