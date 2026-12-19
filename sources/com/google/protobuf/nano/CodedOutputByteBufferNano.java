package com.google.protobuf.nano;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public final class CodedOutputByteBufferNano {
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    public static final int LITTLE_ENDIAN_64_SIZE = 8;
    private static final int MAX_UTF8_EXPANSION = 3;
    private final ByteBuffer buffer;

    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException(int r3, int r4) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space (pos " + r3 + " limit " + r4 + ").");
        }
    }

    private CodedOutputByteBufferNano(ByteBuffer r2) {
        this.buffer = r2;
        r2.order(ByteOrder.LITTLE_ENDIAN);
    }

    private CodedOutputByteBufferNano(byte[] r1, int r2, int r3) {
        this(ByteBuffer.wrap(r1, r2, r3));
    }

    public static int computeBoolSize(int r0, boolean r1) {
        return computeTagSize(r0) + computeBoolSizeNoTag(r1);
    }

    public static int computeBoolSizeNoTag(boolean r0) {
        return 1;
    }

    public static int computeBytesSize(int r0, byte[] r1) {
        return computeTagSize(r0) + computeBytesSizeNoTag(r1);
    }

    public static int computeBytesSizeNoTag(byte[] r1) {
        return computeRawVarint32Size(r1.length) + r1.length;
    }

    public static int computeDoubleSize(int r0, double r1) {
        return computeTagSize(r0) + computeDoubleSizeNoTag(r1);
    }

    public static int computeDoubleSizeNoTag(double r0) {
        return 8;
    }

    public static int computeEnumSize(int r0, int r1) {
        return computeTagSize(r0) + computeEnumSizeNoTag(r1);
    }

    public static int computeEnumSizeNoTag(int r0) {
        return computeRawVarint32Size(r0);
    }

    static int computeFieldSize(int r1, int r2, Object r3) {
        switch(r2) {
            case 1: goto L40;
            case 2: goto L38;
            case 3: goto L36;
            case 4: goto L34;
            case 5: goto L32;
            case 6: goto L30;
            case 7: goto L28;
            case 8: goto L26;
            case 9: goto L24;
            case 10: goto L22;
            case 11: goto L20;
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
        throw new IllegalArgumentException("Unknown type: " + r2);
    L6:
        return computeSInt64Size(r1, ((Long) r3).longValue());
    L8:
        return computeSInt32Size(r1, ((Integer) r3).intValue());
    L10:
        return computeSFixed64Size(r1, ((Long) r3).longValue());
    L12:
        return computeSFixed32Size(r1, ((Integer) r3).intValue());
    L14:
        return computeEnumSize(r1, ((Integer) r3).intValue());
    L16:
        return computeUInt32Size(r1, ((Integer) r3).intValue());
    L18:
        return computeBytesSize(r1, (byte[]) r3);
    L20:
        return computeMessageSize(r1, (h) r3);
    L22:
        return computeGroupSize(r1, (h) r3);
    L24:
        return computeStringSize(r1, (String) r3);
    L26:
        return computeBoolSize(r1, ((Boolean) r3).booleanValue());
    L28:
        return computeFixed32Size(r1, ((Integer) r3).intValue());
    L30:
        return computeFixed64Size(r1, ((Long) r3).longValue());
    L32:
        return computeInt32Size(r1, ((Integer) r3).intValue());
    L34:
        return computeUInt64Size(r1, ((Long) r3).longValue());
    L36:
        return computeInt64Size(r1, ((Long) r3).longValue());
    L38:
        return computeFloatSize(r1, ((Float) r3).floatValue());
    L40:
        return computeDoubleSize(r1, ((Double) r3).doubleValue());
    }

    public static int computeFixed32Size(int r0, int r1) {
        return computeTagSize(r0) + computeFixed32SizeNoTag(r1);
    }

    public static int computeFixed32SizeNoTag(int r0) {
        return 4;
    }

    public static int computeFixed64Size(int r0, long r1) {
        return computeTagSize(r0) + computeFixed64SizeNoTag(r1);
    }

    public static int computeFixed64SizeNoTag(long r0) {
        return 8;
    }

    public static int computeFloatSize(int r0, float r1) {
        return computeTagSize(r0) + computeFloatSizeNoTag(r1);
    }

    public static int computeFloatSizeNoTag(float r0) {
        return 4;
    }

    public static int computeGroupSize(int r0, h r1) {
        return (computeTagSize(r0) * 2) + computeGroupSizeNoTag(r1);
    }

    public static int computeGroupSizeNoTag(h r0) {
        return r0.getSerializedSize();
    }

    public static int computeInt32Size(int r0, int r1) {
        return computeTagSize(r0) + computeInt32SizeNoTag(r1);
    }

    public static int computeInt32SizeNoTag(int r0) {
        if (r0 >= 0) goto L4;
        return 10;
    L4:
        return computeRawVarint32Size(r0);
    }

    public static int computeInt64Size(int r0, long r1) {
        return computeTagSize(r0) + computeInt64SizeNoTag(r1);
    }

    public static int computeInt64SizeNoTag(long r0) {
        return computeRawVarint64Size(r0);
    }

    public static int computeMessageSize(int r0, h r1) {
        return computeTagSize(r0) + computeMessageSizeNoTag(r1);
    }

    public static int computeMessageSizeNoTag(h r1) {
        int r2 = r1.getSerializedSize();
        return computeRawVarint32Size(r2) + r2;
    }

    public static int computeRawVarint32Size(int r1) {
        if ((r1 & (-128)) != 0) goto L7;
        return 1;
    L7:
        if ((r1 & (-16384)) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r1) != 0) goto L15;
        return 3;
    L15:
        if ((r1 & (-268435456)) != 0) goto L18;
        return 4;
    L18:
        return 5;
    }

    public static int computeRawVarint64Size(long r5) {
        if (((-128) & r5) != 0) goto L7;
        return 1;
    L7:
        if (((-16384) & r5) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r5) != 0) goto L15;
        return 3;
    L15:
        if (((-268435456) & r5) != 0) goto L19;
        return 4;
    L19:
        if (((-34359738368L) & r5) != 0) goto L23;
        return 5;
    L23:
        if (((-4398046511104L) & r5) != 0) goto L27;
        return 6;
    L27:
        if (((-562949953421312L) & r5) != 0) goto L31;
        return 7;
    L31:
        if (((-72057594037927936L) & r5) != 0) goto L35;
        return 8;
    L35:
        if ((r5 & Long.MIN_VALUE) != 0) goto L38;
        return 9;
    L38:
        return 10;
    }

    public static int computeSFixed32Size(int r0, int r1) {
        return computeTagSize(r0) + computeSFixed32SizeNoTag(r1);
    }

    public static int computeSFixed32SizeNoTag(int r0) {
        return 4;
    }

    public static int computeSFixed64Size(int r0, long r1) {
        return computeTagSize(r0) + computeSFixed64SizeNoTag(r1);
    }

    public static int computeSFixed64SizeNoTag(long r0) {
        return 8;
    }

    public static int computeSInt32Size(int r0, int r1) {
        return computeTagSize(r0) + computeSInt32SizeNoTag(r1);
    }

    public static int computeSInt32SizeNoTag(int r0) {
        return computeRawVarint32Size(encodeZigZag32(r0));
    }

    public static int computeSInt64Size(int r0, long r1) {
        return computeTagSize(r0) + computeSInt64SizeNoTag(r1);
    }

    public static int computeSInt64SizeNoTag(long r0) {
        return computeRawVarint64Size(encodeZigZag64(r0));
    }

    public static int computeStringSize(int r0, String r1) {
        return computeTagSize(r0) + computeStringSizeNoTag(r1);
    }

    public static int computeStringSizeNoTag(String r1) {
        int r2 = encodedLength(r1);
        return computeRawVarint32Size(r2) + r2;
    }

    public static int computeTagSize(int r1) {
        return computeRawVarint32Size(k.makeTag(r1, 0));
    }

    public static int computeUInt32Size(int r0, int r1) {
        return computeTagSize(r0) + computeUInt32SizeNoTag(r1);
    }

    public static int computeUInt32SizeNoTag(int r0) {
        return computeRawVarint32Size(r0);
    }

    public static int computeUInt64Size(int r0, long r1) {
        return computeTagSize(r0) + computeUInt64SizeNoTag(r1);
    }

    public static int computeUInt64SizeNoTag(long r0) {
        return computeRawVarint64Size(r0);
    }

    private static int encode(CharSequence r6, byte[] r7, int r8, int r9) {
        int r0 = r6.length();
        int r10 = r9 + r8;
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L10;
        int r3 = r1 + r8;
        if (r3 >= r10) goto L10;
        char r4 = r6.charAt(r1);
        if (r4 >= 128) goto L10;
        r7[r3] = (byte) r4;
        r1 = r1 + 1;
    L10:
        if (r1 == r0) goto L12;
        int r11 = r8 + r1;
    L14:
        if (r1 >= r0) goto L45;
        char r5 = r6.charAt(r1);
        if (r5 >= 128) goto L21;
        if (r11 >= r10) goto L21;
        int r12 = r11 + 1;
        r7[r11] = (byte) r5;
    L19:
        r11 = r12;
    L39:
        r1 = r1 + 1;
    L21:
        if (r5 >= 2048) goto L26;
        if (r11 > (r10 - 2)) goto L26;
        int r13 = r11 + 1;
        r7[r11] = (byte) ((r5 >>> 6) | 960);
        r11 = r13 + 1;
        r7[r13] = (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3);
    L26:
        if (r5 < 55296) goto L30;
        if (57343 < r5) goto L30;
    L33:
        if (r11 > (r10 - 4)) goto L44;
        int r14 = r1 + 1;
        if (r14 == r6.length()) goto L41;
        char r2 = r6.charAt(r14);
        if (Character.isSurrogatePair(r5, r2) == false) goto L40;
        int r15 = Character.toCodePoint(r5, r2);
        int r16 = r11 + 1;
        r7[r11] = (byte) ((r15 >>> 18) | 240);
        int r17 = r16 + 1;
        r7[r16] = (byte) (((r15 >>> 12) & 63) | TJ.FLAG_FORCESSE3);
        int r18 = r17 + 1;
        r7[r17] = (byte) (((r15 >>> 6) & 63) | TJ.FLAG_FORCESSE3);
        r11 = r18 + 1;
        r7[r18] = (byte) ((r15 & 63) | TJ.FLAG_FORCESSE3);
        r1 = r14;
        goto L39
    L40:
        r1 = r14;
    L41:
        StringBuilder r19 = new StringBuilder();
        r19.append("Unpaired surrogate at index ");
        r19.append(r1 - 1);
        throw new IllegalArgumentException(r19.toString());
    L44:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r5 + " at index " + r11);
    L30:
        if (r11 > (r10 - 3)) goto L33;
        int r20 = r11 + 1;
        r7[r11] = (byte) ((r5 >>> '\f') | 480);
        int r21 = r20 + 1;
        r7[r20] = (byte) (((r5 >>> 6) & 63) | TJ.FLAG_FORCESSE3);
        r12 = r21 + 1;
        r7[r21] = (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3);
        goto L19
    L45:
        return r11;
    L12:
        return r8 + r0;
    }

    private static void encode(CharSequence r3, ByteBuffer r4) {
        if (r4.isReadOnly() == true) goto L14;
        if (r4.hasArray() == true) goto L15;
        encodeDirect(r3, r4);
        return;
    L15:
        r4.position(encode(r3, r4.array(), r4.arrayOffset() + r4.position(), r4.remaining()) - r4.arrayOffset());     // Catch: ArrayIndexOutOfBoundsException -> L8
        return;
    L8:
        e = move-exception;
        BufferOverflowException r5 = new BufferOverflowException();
        r5.initCause(e);
        throw r5;
    L14:
        throw new ReadOnlyBufferException();
    }

    private static void encodeDirect(CharSequence r6, ByteBuffer r7) {
        int r0 = r6.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L26;
        char r2 = r6.charAt(r1);
        int r3 = r2;
        if (r2 >= 128) goto L8;
    L6:
        r7.put((byte) r3);
    L25:
        r1 = r1 + 1;
        goto L3
    L8:
        if (r2 >= 2048) goto L12;
        int r4 = (r2 >>> 6) | 960;
    L10:
        r7.put((byte) r4);
        r3 = (r2 & '?') | TJ.FLAG_FORCESSE3;
        goto L6
    L12:
        if (r2 >= 55296) goto L14;
    L24:
        r7.put((byte) ((r2 >>> '\f') | 480));
        r4 = ((r2 >>> 6) & 63) | TJ.FLAG_FORCESSE3;
        goto L10
    L14:
        if (57343 < r2) goto L24;
        int r5 = r1 + 1;
        if (r5 == r6.length()) goto L22;
        char r8 = r6.charAt(r5);
        if (Character.isSurrogatePair(r2, r8) == false) goto L21;
        int r9 = Character.toCodePoint(r2, r8);
        r7.put((byte) ((r9 >>> 18) | 240));
        r7.put((byte) (((r9 >>> 12) & 63) | TJ.FLAG_FORCESSE3));
        r7.put((byte) (((r9 >>> 6) & 63) | TJ.FLAG_FORCESSE3));
        r7.put((byte) ((r9 & 63) | TJ.FLAG_FORCESSE3));
        r1 = r5;
        goto L25
    L21:
        r1 = r5;
    L22:
        StringBuilder r10 = new StringBuilder();
        r10.append("Unpaired surrogate at index ");
        r10.append(r1 - 1);
        throw new IllegalArgumentException(r10.toString());
    }

    public static int encodeZigZag32(int r1) {
        int r0 = r1 << 1;
        return (r1 >> 31) ^ r0;
    }

    public static long encodeZigZag64(long r3) {
        long r0 = r3 << 1;
        return (r3 >> 63) ^ r0;
    }

    private static int encodedLength(CharSequence r5) {
        int r0 = r5.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r5.charAt(r1) >= 128) goto L7;
        r1 = r1 + 1;
    L7:
        int r2 = r0;
    L8:
        if (r1 >= r0) goto L13;
        char r3 = r5.charAt(r1);
        if (r3 >= 2048) goto L12;
        r2 = r2 + ((127 - r3) >>> 31);
        r1 = r1 + 1;
        goto L8
    L12:
        r2 = r2 + encodedLengthGeneral(r5, r1);
    L13:
        if (r2 < r0) goto L16;
        return r2;
    L16:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r2) + 4294967296L));
    }

    private static int encodedLengthGeneral(CharSequence r4, int r5) {
        int r0 = r4.length();
        int r1 = 0;
    L3:
        if (r5 >= r0) goto L17;
        char r2 = r4.charAt(r5);
        if (r2 >= 2048) goto L7;
        r1 = r1 + ((127 - r2) >>> 31);
    L16:
        r5 = r5 + 1;
        goto L3
    L7:
        r1 = r1 + 2;
        if (55296 > r2) goto L16;
        if (r2 > 57343) goto L16;
        if (Character.codePointAt(r4, r5) < 65536) goto L15;
        r5 = r5 + 1;
        goto L16
    L15:
        throw new IllegalArgumentException("Unpaired surrogate at index " + r5);
    L17:
        return r1;
    }

    public static CodedOutputByteBufferNano newInstance(byte[] r2) {
        return newInstance(r2, 0, r2.length);
    }

    public static CodedOutputByteBufferNano newInstance(byte[] r1, int r2, int r3) {
        return new CodedOutputByteBufferNano(r1, r2, r3);
    }

    public void checkNoSpaceLeft() {
        if (spaceLeft() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public int position() {
        return this.buffer.position();
    }

    public void reset() {
        this.buffer.clear();
    }

    public int spaceLeft() {
        return this.buffer.remaining();
    }

    public void writeBool(int r2, boolean r3) throws IOException {
        writeTag(r2, 0);
        writeBoolNoTag(r3);
    }

    public void writeBoolNoTag(boolean r1) throws IOException {
        writeRawByte(r1 ? 1 : 0);
    }

    public void writeBytes(int r2, byte[] r3) throws IOException {
        writeTag(r2, 2);
        writeBytesNoTag(r3);
    }

    public void writeBytesNoTag(byte[] r2) throws IOException {
        writeRawVarint32(r2.length);
        writeRawBytes(r2);
    }

    public void writeDouble(int r2, double r3) throws IOException {
        writeTag(r2, 1);
        writeDoubleNoTag(r3);
    }

    public void writeDoubleNoTag(double r1) throws IOException {
        writeRawLittleEndian64(Double.doubleToLongBits(r1));
    }

    public void writeEnum(int r2, int r3) throws IOException {
        writeTag(r2, 0);
        writeEnumNoTag(r3);
    }

    public void writeEnumNoTag(int r1) throws IOException {
        writeRawVarint32(r1);
    }

    void writeField(int r2, int r3, Object r4) throws IOException {
        switch(r3) {
            case 1: goto L22;
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L19;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L14;
            case 10: goto L13;
            case 11: goto L12;
            case 12: goto L11;
            case 13: goto L10;
            case 14: goto L9;
            case 15: goto L8;
            case 16: goto L7;
            case 17: goto L6;
            case 18: goto L5;
            default: goto L4;
        };
    L5:
        writeSInt64(r2, ((Long) r4).longValue());
        return;
    L6:
        writeSInt32(r2, ((Integer) r4).intValue());
        return;
    L7:
        writeSFixed64(r2, ((Long) r4).longValue());
        return;
    L8:
        writeSFixed32(r2, ((Integer) r4).intValue());
        return;
    L9:
        writeEnum(r2, ((Integer) r4).intValue());
        return;
    L10:
        writeUInt32(r2, ((Integer) r4).intValue());
        return;
    L11:
        writeBytes(r2, (byte[]) r4);
        return;
    L12:
        writeMessage(r2, (h) r4);
        return;
    L13:
        writeGroup(r2, (h) r4);
        return;
    L14:
        writeString(r2, (String) r4);
        return;
    L15:
        writeBool(r2, ((Boolean) r4).booleanValue());
        return;
    L16:
        writeFixed32(r2, ((Integer) r4).intValue());
        return;
    L17:
        writeFixed64(r2, ((Long) r4).longValue());
        return;
    L18:
        writeInt32(r2, ((Integer) r4).intValue());
        return;
    L19:
        writeUInt64(r2, ((Long) r4).longValue());
        return;
    L20:
        writeInt64(r2, ((Long) r4).longValue());
        return;
    L21:
        writeFloat(r2, ((Float) r4).floatValue());
        return;
    L22:
        writeDouble(r2, ((Double) r4).doubleValue());
        return;
    L4:
        throw new IOException("Unknown type: " + r3);
    }

    public void writeFixed32(int r2, int r3) throws IOException {
        writeTag(r2, 5);
        writeFixed32NoTag(r3);
    }

    public void writeFixed32NoTag(int r1) throws IOException {
        writeRawLittleEndian32(r1);
    }

    public void writeFixed64(int r2, long r3) throws IOException {
        writeTag(r2, 1);
        writeFixed64NoTag(r3);
    }

    public void writeFixed64NoTag(long r1) throws IOException {
        writeRawLittleEndian64(r1);
    }

    public void writeFloat(int r2, float r3) throws IOException {
        writeTag(r2, 5);
        writeFloatNoTag(r3);
    }

    public void writeFloatNoTag(float r1) throws IOException {
        writeRawLittleEndian32(Float.floatToIntBits(r1));
    }

    public void writeGroup(int r2, h r3) throws IOException {
        writeTag(r2, 3);
        writeGroupNoTag(r3);
        writeTag(r2, 4);
    }

    public void writeGroupNoTag(h r1) throws IOException {
        r1.writeTo(this);
    }

    public void writeInt32(int r2, int r3) throws IOException {
        writeTag(r2, 0);
        writeInt32NoTag(r3);
    }

    public void writeInt32NoTag(int r3) throws IOException {
        if (r3 < 0) goto L4;
        writeRawVarint32(r3);
        return;
    L4:
        writeRawVarint64(r3);
    }

    public void writeInt64(int r2, long r3) throws IOException {
        writeTag(r2, 0);
        writeInt64NoTag(r3);
    }

    public void writeInt64NoTag(long r1) throws IOException {
        writeRawVarint64(r1);
    }

    public void writeMessage(int r2, h r3) throws IOException {
        writeTag(r2, 2);
        writeMessageNoTag(r3);
    }

    public void writeMessageNoTag(h r2) throws IOException {
        writeRawVarint32(r2.getCachedSize());
        r2.writeTo(this);
    }

    public void writeRawByte(byte r3) throws IOException {
        if (this.buffer.hasRemaining() == false) goto L7;
        this.buffer.put(r3);
        return;
    L7:
        throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
    }

    public void writeRawByte(int r1) throws IOException {
        writeRawByte((byte) r1);
    }

    public void writeRawBytes(byte[] r3) throws IOException {
        writeRawBytes(r3, 0, r3.length);
    }

    public void writeRawBytes(byte[] r2, int r3, int r4) throws IOException {
        if (this.buffer.remaining() < r4) goto L7;
        this.buffer.put(r2, r3, r4);
        return;
    L7:
        throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
    }

    public void writeRawLittleEndian32(int r3) throws IOException {
        if (this.buffer.remaining() < 4) goto L7;
        this.buffer.putInt(r3);
        return;
    L7:
        throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
    }

    public void writeRawLittleEndian64(long r3) throws IOException {
        if (this.buffer.remaining() < 8) goto L7;
        this.buffer.putLong(r3);
        return;
    L7:
        throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
    }

    public void writeRawVarint32(int r2) throws IOException {
    L3:
        if ((r2 & (-128)) == 0) goto L4;
        writeRawByte((r2 & 127) | TJ.FLAG_FORCESSE3);
        r2 = r2 >>> 7;
        goto L3
    L4:
        writeRawByte(r2);
    }

    public void writeRawVarint64(long r6) throws IOException {
    L3:
        if (((-128) & r6) == 0) goto L4;
        writeRawByte((((int) r6) & 127) | TJ.FLAG_FORCESSE3);
        r6 = r6 >>> 7;
        goto L3
    L4:
        writeRawByte((int) r6);
    }

    public void writeSFixed32(int r2, int r3) throws IOException {
        writeTag(r2, 5);
        writeSFixed32NoTag(r3);
    }

    public void writeSFixed32NoTag(int r1) throws IOException {
        writeRawLittleEndian32(r1);
    }

    public void writeSFixed64(int r2, long r3) throws IOException {
        writeTag(r2, 1);
        writeSFixed64NoTag(r3);
    }

    public void writeSFixed64NoTag(long r1) throws IOException {
        writeRawLittleEndian64(r1);
    }

    public void writeSInt32(int r2, int r3) throws IOException {
        writeTag(r2, 0);
        writeSInt32NoTag(r3);
    }

    public void writeSInt32NoTag(int r1) throws IOException {
        writeRawVarint32(encodeZigZag32(r1));
    }

    public void writeSInt64(int r2, long r3) throws IOException {
        writeTag(r2, 0);
        writeSInt64NoTag(r3);
    }

    public void writeSInt64NoTag(long r1) throws IOException {
        writeRawVarint64(encodeZigZag64(r1));
    }

    public void writeString(int r2, String r3) throws IOException {
        writeTag(r2, 2);
        writeStringNoTag(r3);
    }

    public void writeStringNoTag(String r5) throws IOException {
        int r0 = computeRawVarint32Size(r5.length());     // Catch: BufferOverflowException -> L11
        if (r0 != computeRawVarint32Size(r5.length() * 3)) goto L9;
        int r1 = this.buffer.position();     // Catch: BufferOverflowException -> L11
        if (this.buffer.remaining() < r0) goto L8;
        this.buffer.position(r1 + r0);     // Catch: BufferOverflowException -> L11
        encode(r5, this.buffer);     // Catch: BufferOverflowException -> L11
        int r6 = this.buffer.position();     // Catch: BufferOverflowException -> L11
        this.buffer.position(r1);     // Catch: BufferOverflowException -> L11
        writeRawVarint32((r6 - r1) - r0);     // Catch: BufferOverflowException -> L11
        this.buffer.position(r6);     // Catch: BufferOverflowException -> L11
        return;
    L8:
        throw new OutOfSpaceException(r1 + r0, this.buffer.limit());     // Catch: BufferOverflowException -> L11
    L9:
        writeRawVarint32(encodedLength(r5));     // Catch: BufferOverflowException -> L11
        encode(r5, this.buffer);     // Catch: BufferOverflowException -> L11
        return;
    L11:
        e = move-exception;
        OutOfSpaceException r2 = new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
        r2.initCause(e);
        throw r2;
    }

    public void writeTag(int r1, int r2) throws IOException {
        writeRawVarint32(k.makeTag(r1, r2));
    }

    public void writeUInt32(int r2, int r3) throws IOException {
        writeTag(r2, 0);
        writeUInt32NoTag(r3);
    }

    public void writeUInt32NoTag(int r1) throws IOException {
        writeRawVarint32(r1);
    }

    public void writeUInt64(int r2, long r3) throws IOException {
        writeTag(r2, 0);
        writeUInt64NoTag(r3);
    }

    public void writeUInt64NoTag(long r1) throws IOException {
        writeRawVarint64(r1);
    }
}
