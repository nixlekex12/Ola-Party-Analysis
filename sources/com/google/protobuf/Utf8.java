package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
final class Utf8 {
    private static final long ASCII_MASK_LONG = -9187201950435737472L;
    static final int COMPLETE = 0;
    static final int MALFORMED = -1;
    static final int MAX_BYTES_PER_CHAR = 3;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
    private static final b processor = null;

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int r3, int r4) {
            super("Unpaired surrogate at index " + r3 + " of " + r4);
        }
    }

    private static class a {
        private a() {
        }

        static /* synthetic */ void access$1000(byte r0, byte r1, byte r2, byte r3, char[] r4, int r5) throws InvalidProtocolBufferException {
            handleFourBytes(r0, r1, r2, r3, r4, r5);
        }

        static /* synthetic */ boolean access$400(byte r0) {
            return isOneByte(r0);
        }

        static /* synthetic */ void access$500(byte r0, char[] r1, int r2) {
            handleOneByte(r0, r1, r2);
        }

        static /* synthetic */ boolean access$600(byte r0) {
            return isTwoBytes(r0);
        }

        static /* synthetic */ void access$700(byte r0, byte r1, char[] r2, int r3) throws InvalidProtocolBufferException {
            handleTwoBytes(r0, r1, r2, r3);
        }

        static /* synthetic */ boolean access$800(byte r0) {
            return isThreeBytes(r0);
        }

        static /* synthetic */ void access$900(byte r0, byte r1, byte r2, char[] r3, int r4) throws InvalidProtocolBufferException {
            handleThreeBytes(r0, r1, r2, r3, r4);
        }

        private static void handleFourBytes(byte r2, byte r3, byte r4, byte r5, char[] r6, int r7) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(r3) == true) goto L13;
            if ((((r2 << 28) + (r3 + 112)) >> 30) != 0) goto L13;
            if (isNotTrailingByte(r4) == true) goto L13;
            if (isNotTrailingByte(r5) == true) goto L13;
            int r8 = ((((r2 & 7) << 18) | (trailingByteValue(r3) << 12)) | (trailingByteValue(r4) << 6)) | trailingByteValue(r5);
            r6[r7] = highSurrogate(r8);
            r6[r7 + 1] = lowSurrogate(r8);
            return;
        L13:
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        private static void handleOneByte(byte r0, char[] r1, int r2) {
            r1[r2] = (char) r0;
        }

        private static void handleThreeBytes(byte r2, byte r3, byte r4, char[] r5, int r6) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(r3) == true) goto L15;
            if (r2 != (-32)) goto L8;
            if (r3 < (-96)) goto L15;
        L8:
            if (r2 != (-19)) goto L11;
            if (r3 >= (-96)) goto L15;
        L11:
            if (isNotTrailingByte(r4) == true) goto L15;
            r5[r6] = (char) ((((r2 & 15) << 12) | (trailingByteValue(r3) << 6)) | trailingByteValue(r4));
            return;
        L15:
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        private static void handleTwoBytes(byte r1, byte r2, char[] r3, int r4) throws InvalidProtocolBufferException {
            if (r1 < (-62)) goto L9;
            if (isNotTrailingByte(r2) == true) goto L9;
            r3[r4] = (char) (((r1 & 31) << 6) | trailingByteValue(r2));
            return;
        L9:
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        private static char highSurrogate(int r1) {
            return (char) ((r1 >>> 10) + okio.Utf8.HIGH_SURROGATE_HEADER);
        }

        private static boolean isNotTrailingByte(byte r1) {
            if (r1 <= (-65)) goto L5;
            return true;
        L5:
            return false;
        }

        private static boolean isOneByte(byte r0) {
            if (r0 < 0) goto L4;
            return true;
        L4:
            return false;
        }

        private static boolean isThreeBytes(byte r1) {
            if (r1 >= (-16)) goto L5;
            return true;
        L5:
            return false;
        }

        private static boolean isTwoBytes(byte r1) {
            if (r1 >= (-32)) goto L5;
            return true;
        L5:
            return false;
        }

        private static char lowSurrogate(int r1) {
            return (char) ((r1 & 1023) + okio.Utf8.LOG_SURROGATE_HEADER);
        }

        private static int trailingByteValue(byte r0) {
            return r0 & okio.Utf8.REPLACEMENT_BYTE;
        }
    }

    static abstract class b {
        b() {
        }

        private static int partialIsValidUtf8(ByteBuffer r6, int r7, int r8) {
            int r9 = r7 + Utf8.access$200(r6, r7, r8);
        L3:
            if (r9 >= r8) goto L4;
            int r0 = r9 + 1;
            byte r10 = r6.get(r9);
            if (r10 >= 0) goto L50;
            if (r10 < (-32)) goto L10;
            if (r10 < (-16)) goto L22;
            if (r0 >= (r8 - 2)) goto L24;
            int r1 = r0 + 1;
            byte r2 = r6.get(r0);
            if (r2 > (-65)) goto L49;
            if ((((r10 << 28) + (r2 + 112)) >> 30) != 0) goto L49;
            int r11 = r1 + 1;
            if (r6.get(r1) > (-65)) goto L49;
            r0 = r11 + 1;
            if (r6.get(r11) <= (-65)) goto L50;
        L49:
            return -1;
        L24:
            return Utf8.access$300(r6, r10, r0, r8 - r0);
        L22:
            if (r0 >= (r8 - 1)) goto L24;
            int r4 = r0 + 1;
            byte r3 = r6.get(r0);
            if (r3 > (-65)) goto L37;
            if (r10 != (-32)) goto L31;
            if (r3 < (-96)) goto L37;
        L31:
            if (r10 != (-19)) goto L34;
            if (r3 >= (-96)) goto L37;
        L34:
            if (r6.get(r4) > (-65)) goto L37;
            r9 = r4 + 1;
        L37:
            return -1;
        L10:
            if (r0 >= r8) goto L11;
            if (r10 < (-62)) goto L18;
            if (r6.get(r0) > (-65)) goto L18;
            r0 = r0 + 1;
        L18:
            return -1;
        L11:
            return r10;
        L50:
            r9 = r0;
            goto L3
        L4:
            return 0;
        }

        final String decodeUtf8(ByteBuffer r2, int r3, int r4) throws InvalidProtocolBufferException {
            if (r2.hasArray() == false) goto L7;
            int r0 = r2.arrayOffset();
            return decodeUtf8(r2.array(), r0 + r3, r4);
        L7:
            if (r2.isDirect() == false) goto L11;
            return decodeUtf8Direct(r2, r3, r4);
        L11:
            return decodeUtf8Default(r2, r3, r4);
        }

        abstract String decodeUtf8(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException;

        final String decodeUtf8Default(ByteBuffer r12, int r13, int r14) throws InvalidProtocolBufferException {
            if (((r13 | r14) | ((r12.limit() - r13) - r14)) < 0) goto L42;
            int r0 = r13 + r14;
            char[] r15 = new char[r14];
            int r3 = 0;
        L5:
            if (r13 >= r0) goto L10;
            byte r4 = r12.get(r13);
            if (a.access$400(r4) == false) goto L10;
            r13 = r13 + 1;
            a.access$500(r4, r15, r3);
            r3 = r3 + 1;
        L10:
            int r8 = r3;
        L11:
            if (r13 >= r0) goto L40;
            int r5 = r13 + 1;
            byte r16 = r12.get(r13);
            if (a.access$400(r16) == true) goto L14;
            if (a.access$600(r16) == true) goto L23;
            if (a.access$800(r16) == true) goto L30;
            if (r5 >= (r0 - 2)) goto L38;
            int r6 = r5 + 1;
            byte r7 = r12.get(r5);
            int r9 = r6 + 1;
            a.access$1000(r16, r7, r12.get(r6), r12.get(r9), r15, r8);
            r13 = r9 + 1;
            r8 = (r8 + 1) + 1;
            goto L11
        L38:
            throw InvalidProtocolBufferException.invalidUtf8();
        L30:
            if (r5 >= (r0 - 1)) goto L33;
            int r10 = r5 + 1;
            a.access$900(r16, r12.get(r5), r12.get(r10), r15, r8);
            r13 = r10 + 1;
            r8 = r8 + 1;
            goto L11
        L33:
            throw InvalidProtocolBufferException.invalidUtf8();
        L23:
            if (r5 >= r0) goto L26;
            a.access$700(r16, r12.get(r5), r15, r8);
            r13 = r5 + 1;
            r8 = r8 + 1;
            goto L11
        L26:
            throw InvalidProtocolBufferException.invalidUtf8();
        L14:
            int r11 = r8 + 1;
            a.access$500(r16, r15, r8);
        L15:
            if (r5 >= r0) goto L20;
            byte r17 = r12.get(r5);
            if (a.access$400(r17) == false) goto L20;
            r5 = r5 + 1;
            a.access$500(r17, r15, r11);
            r11 = r11 + 1;
        L20:
            r13 = r5;
            r8 = r11;
            goto L11
        L40:
            return new String(r15, 0, r8);
        L42:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r12.limit()), Integer.valueOf(r13), Integer.valueOf(r14)}));
        }

        abstract String decodeUtf8Direct(ByteBuffer r1, int r2, int r3) throws InvalidProtocolBufferException;

        abstract int encodeUtf8(CharSequence r1, byte[] r2, int r3, int r4);

        final void encodeUtf8(CharSequence r5, ByteBuffer r6) {
            if (r6.hasArray() == false) goto L6;
            int r0 = r6.arrayOffset();
            ByteBuffer r7 = (ByteBuffer) r6.position(Utf8.encode(r5, r6.array(), r6.position() + r0, r6.remaining()) - r0);
            return;
        L6:
            if (r6.isDirect() == false) goto L8;
            encodeUtf8Direct(r5, r6);
            return;
        L8:
            encodeUtf8Default(r5, r6);
        }

        final void encodeUtf8Default(CharSequence r8, ByteBuffer r9) {
            int r0 = r8.length();
            int r1 = r9.position();
            int r2 = 0;
        L4:
            if (r2 >= r0) goto L8;
            char r4 = r8.charAt(r2);     // Catch: IndexOutOfBoundsException -> L55
            if (r4 >= 128) goto L8;
            r9.put(r1 + r2, (byte) r4);     // Catch: IndexOutOfBoundsException -> L55
            r2 = r2 + 1;     // Catch: IndexOutOfBoundsException -> L55
        L53:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r8.charAt(r2) + " at index " + (r9.position() + Math.max(r2, (r1 - r9.position()) + 1)));
        L8:
            if (r2 != r0) goto L11;
            ByteBuffer r3 = (ByteBuffer) r9.position(r1 + r2);     // Catch: IndexOutOfBoundsException -> L55
            return;
        L11:
            r1 = r1 + r2;     // Catch: IndexOutOfBoundsException -> L55
        L12:
            if (r2 >= r0) goto L50;
            char r5 = r8.charAt(r2);     // Catch: IndexOutOfBoundsException -> L55
            if (r5 >= 128) goto L18;
            r9.put(r1, (byte) r5);     // Catch: IndexOutOfBoundsException -> L55
        L49:
            r2 = r2 + 1;     // Catch: IndexOutOfBoundsException -> L55
            r1 = r1 + 1;     // Catch: IndexOutOfBoundsException -> L55
            goto L12
        L18:
            if (r5 >= 2048) goto L24;
            int r6 = r1 + 1;
            r9.put(r1, (byte) ((r5 >>> 6) | 192));     // Catch: IndexOutOfBoundsException -> L22
            r9.put(r6, (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3));     // Catch: IndexOutOfBoundsException -> L22
            r1 = r6;
        L22:
            r1 = r6;
            goto L53
        L24:
            if (r5 >= 55296) goto L26;
        L45:
            int r7 = r1 + 1;
            r9.put(r1, (byte) ((r5 >>> '\f') | 224));     // Catch: IndexOutOfBoundsException -> L22
            r1 = r7 + 1;
            r9.put(r7, (byte) (((r5 >>> 6) & 63) | TJ.FLAG_FORCESSE3));     // Catch: IndexOutOfBoundsException -> L55
            r9.put(r1, (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3));     // Catch: IndexOutOfBoundsException -> L55
            goto L49
        L26:
            if (57343 < r5) goto L45;
            int r10 = r2 + 1;
            if (r10 == r0) goto L44;
            char r11 = r8.charAt(r10);     // Catch: IndexOutOfBoundsException -> L54
            if (Character.isSurrogatePair(r5, r11) == false) goto L41;
            int r12 = Character.toCodePoint(r5, r11);     // Catch: IndexOutOfBoundsException -> L54
            int r13 = r1 + 1;
            r9.put(r1, (byte) ((r12 >>> 18) | 240));     // Catch: IndexOutOfBoundsException -> L40
            r1 = r13 + 1;
            r9.put(r13, (byte) (((r12 >>> 12) & 63) | TJ.FLAG_FORCESSE3));     // Catch: IndexOutOfBoundsException -> L54
            r13 = r1 + 1;
            r9.put(r1, (byte) (((r12 >>> 6) & 63) | TJ.FLAG_FORCESSE3));     // Catch: IndexOutOfBoundsException -> L40
            r9.put(r13, (byte) ((r12 & 63) | TJ.FLAG_FORCESSE3));     // Catch: IndexOutOfBoundsException -> L40
            r1 = r13;
            r2 = r10;
        L40:
            r1 = r13;
            goto L42
        L41:
            r2 = r10;
        L42:
            r2 = r10;
        L44:
            throw new UnpairedSurrogateException(r2, r0);     // Catch: IndexOutOfBoundsException -> L55
        L50:
            ByteBuffer r14 = (ByteBuffer) r9.position(r1);     // Catch: IndexOutOfBoundsException -> L55
        }

        abstract void encodeUtf8Direct(CharSequence r1, ByteBuffer r2);

        final boolean isValidUtf8(ByteBuffer r2, int r3, int r4) {
            if (partialIsValidUtf8(0, r2, r3, r4) != 0) goto L6;
            return true;
        L6:
            return false;
        }

        final boolean isValidUtf8(byte[] r2, int r3, int r4) {
            if (partialIsValidUtf8(0, r2, r3, r4) != 0) goto L6;
            return true;
        L6:
            return false;
        }

        final int partialIsValidUtf8(int r2, ByteBuffer r3, int r4, int r5) {
            if (r3.hasArray() == false) goto L7;
            int r0 = r3.arrayOffset();
            return partialIsValidUtf8(r2, r3.array(), r4 + r0, r0 + r5);
        L7:
            if (r3.isDirect() == false) goto L11;
            return partialIsValidUtf8Direct(r2, r3, r4, r5);
        L11:
            return partialIsValidUtf8Default(r2, r3, r4, r5);
        }

        abstract int partialIsValidUtf8(int r1, byte[] r2, int r3, int r4);

        final int partialIsValidUtf8Default(int r7, ByteBuffer r8, int r9, int r10) {
            if (r7 == 0) goto L55;
            if (r9 < r10) goto L5;
            return r7;
        L5:
            byte r0 = (byte) r7;
            if (r0 >= (-32)) goto L15;
            if (r0 < (-62)) goto L13;
            int r11 = r9 + 1;
            if (r8.get(r9) > (-65)) goto L13;
        L12:
            r9 = r11;
        L13:
            return -1;
        L15:
            if (r0 >= (-16)) goto L33;
            byte r12 = (byte) (~(r7 >> 8));
            if (r12 != 0) goto L23;
            int r13 = r9 + 1;
            byte r14 = r8.get(r9);
            if (r13 >= r10) goto L21;
            r9 = r13;
            r12 = r14;
            goto L23
        L21:
            return Utf8.access$000(r0, r14);
        L23:
            if (r12 <= (-65)) goto L25;
        L32:
            return -1;
        L25:
            if (r0 != (-32)) goto L28;
            if (r12 < (-96)) goto L32;
        L28:
            if (r0 != (-19)) goto L30;
            if (r12 >= (-96)) goto L32;
        L30:
            r11 = r9 + 1;
            if (r8.get(r9) <= (-65)) goto L12;
        L33:
            byte r1 = (byte) (~(r7 >> 8));
            byte r4 = 0;
            if (r1 != 0) goto L40;
            int r15 = r9 + 1;
            r1 = r8.get(r9);
            if (r15 >= r10) goto L38;
            r9 = r15;
        L41:
            if (r4 != 0) goto L47;
            int r16 = r9 + 1;
            r4 = r8.get(r9);
            if (r16 >= r10) goto L45;
            r9 = r16;
            goto L47
        L45:
            return Utf8.access$100(r0, r1, r4);
        L47:
            if (r1 <= (-65)) goto L49;
        L53:
            return -1;
        L49:
            if ((((r0 << 28) + (r1 + 112)) >> 30) != 0) goto L53;
            if (r4 > (-65)) goto L53;
            r11 = r9 + 1;
            if (r8.get(r9) <= (-65)) goto L12;
        L38:
            return Utf8.access$000(r0, r1);
        L40:
            r4 = (byte) (r7 >> 16);
        L55:
            return partialIsValidUtf8(r8, r9, r10);
        }

        abstract int partialIsValidUtf8Direct(int r1, ByteBuffer r2, int r3, int r4);
    }

    static final class c extends b {
        c() {
        }

        private static int partialIsValidUtf8(byte[] r1, int r2, int r3) {
        L2:
            if (r2 >= r3) goto L6;
            if (r1[r2] < 0) goto L6;
            r2 = r2 + 1;
        L6:
            if (r2 < r3) goto L9;
            return 0;
        L9:
            return partialIsValidUtf8NonAscii(r1, r2, r3);
        }

        private static int partialIsValidUtf8NonAscii(byte[] r6, int r7, int r8) {
        L2:
            if (r7 >= r8) goto L3;
            int r0 = r7 + 1;
            byte r9 = r6[r7];
            if (r9 >= 0) goto L46;
            if (r9 < (-32)) goto L9;
            if (r9 < (-16)) goto L19;
            if (r0 >= (r8 - 2)) goto L36;
            int r1 = r0 + 1;
            byte r2 = r6[r0];
            if (r2 > (-65)) goto L45;
            if ((((r9 << 28) + (r2 + 112)) >> 30) != 0) goto L45;
            int r10 = r1 + 1;
            if (r6[r1] > (-65)) goto L45;
            r0 = r10 + 1;
            if (r6[r10] <= (-65)) goto L46;
        L45:
            return -1;
        L36:
            return Utf8.access$1100(r6, r0, r8);
        L19:
            if (r0 >= (r8 - 1)) goto L21;
            int r4 = r0 + 1;
            byte r3 = r6[r0];
            if (r3 > (-65)) goto L32;
            if (r9 != (-32)) goto L28;
            if (r3 < (-96)) goto L32;
        L28:
            if (r9 != (-19)) goto L30;
            if (r3 >= (-96)) goto L32;
        L30:
            r7 = r4 + 1;
            if (r6[r4] <= (-65)) goto L2;
        L32:
            return -1;
        L21:
            return Utf8.access$1100(r6, r0, r8);
        L9:
            if (r0 >= r8) goto L10;
            if (r9 < (-62)) goto L15;
            r7 = r0 + 1;
            if (r6[r0] <= (-65)) goto L2;
        L15:
            return -1;
        L10:
            return r9;
        L46:
            r7 = r0;
            goto L2
        L3:
            return 0;
        }

        @Override // com.google.protobuf.Utf8.b
        String decodeUtf8(byte[] r12, int r13, int r14) throws InvalidProtocolBufferException {
            if (((r13 | r14) | ((r12.length - r13) - r14)) < 0) goto L42;
            int r0 = r13 + r14;
            char[] r15 = new char[r14];
            int r3 = 0;
        L5:
            if (r13 >= r0) goto L10;
            byte r4 = r12[r13];
            if (a.access$400(r4) == false) goto L10;
            r13 = r13 + 1;
            a.access$500(r4, r15, r3);
            r3 = r3 + 1;
        L10:
            int r8 = r3;
        L11:
            if (r13 >= r0) goto L40;
            int r5 = r13 + 1;
            byte r16 = r12[r13];
            if (a.access$400(r16) == true) goto L14;
            if (a.access$600(r16) == true) goto L23;
            if (a.access$800(r16) == true) goto L30;
            if (r5 >= (r0 - 2)) goto L38;
            int r6 = r5 + 1;
            byte r7 = r12[r5];
            int r9 = r6 + 1;
            a.access$1000(r16, r7, r12[r6], r12[r9], r15, r8);
            r13 = r9 + 1;
            r8 = (r8 + 1) + 1;
            goto L11
        L38:
            throw InvalidProtocolBufferException.invalidUtf8();
        L30:
            if (r5 >= (r0 - 1)) goto L33;
            int r10 = r5 + 1;
            a.access$900(r16, r12[r5], r12[r10], r15, r8);
            r13 = r10 + 1;
            r8 = r8 + 1;
            goto L11
        L33:
            throw InvalidProtocolBufferException.invalidUtf8();
        L23:
            if (r5 >= r0) goto L26;
            a.access$700(r16, r12[r5], r15, r8);
            r13 = r5 + 1;
            r8 = r8 + 1;
            goto L11
        L26:
            throw InvalidProtocolBufferException.invalidUtf8();
        L14:
            int r11 = r8 + 1;
            a.access$500(r16, r15, r8);
        L15:
            if (r5 >= r0) goto L20;
            byte r17 = r12[r5];
            if (a.access$400(r17) == false) goto L20;
            r5 = r5 + 1;
            a.access$500(r17, r15, r11);
            r11 = r11 + 1;
        L20:
            r13 = r5;
            r8 = r11;
            goto L11
        L40:
            return new String(r15, 0, r8);
        L42:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r12.length), Integer.valueOf(r13), Integer.valueOf(r14)}));
        }

        @Override // com.google.protobuf.Utf8.b
        String decodeUtf8Direct(ByteBuffer r1, int r2, int r3) throws InvalidProtocolBufferException {
            return decodeUtf8Default(r1, r2, r3);
        }

        @Override // com.google.protobuf.Utf8.b
        int encodeUtf8(CharSequence r8, byte[] r9, int r10, int r11) {
            int r0 = r8.length();
            int r12 = r11 + r10;
            int r1 = 0;
        L4:
            if (r1 >= r0) goto L10;
            int r3 = r1 + r10;
            if (r3 >= r12) goto L10;
            char r4 = r8.charAt(r1);
            if (r4 >= 128) goto L10;
            r9[r3] = (byte) r4;
            r1 = r1 + 1;
        L10:
            if (r1 == r0) goto L12;
            int r13 = r10 + r1;
        L14:
            if (r1 >= r0) goto L52;
            char r5 = r8.charAt(r1);
            if (r5 >= 128) goto L21;
            if (r13 >= r12) goto L21;
            int r6 = r13 + 1;
            r9[r13] = (byte) r5;
        L19:
            r13 = r6;
        L38:
            r1 = r1 + 1;
        L21:
            if (r5 >= 2048) goto L26;
            if (r13 > (r12 - 2)) goto L26;
            int r7 = r13 + 1;
            r9[r13] = (byte) ((r5 >>> 6) | 960);
            r13 = r7 + 1;
            r9[r7] = (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3);
        L26:
            if (r5 < 55296) goto L29;
            if (57343 < r5) goto L29;
        L32:
            if (r13 > (r12 - 4)) goto L42;
            int r14 = r1 + 1;
            if (r14 == r8.length()) goto L41;
            char r2 = r8.charAt(r14);
            if (Character.isSurrogatePair(r5, r2) == false) goto L39;
            int r15 = Character.toCodePoint(r5, r2);
            int r16 = r13 + 1;
            r9[r13] = (byte) ((r15 >>> 18) | 240);
            int r17 = r16 + 1;
            r9[r16] = (byte) (((r15 >>> 12) & 63) | TJ.FLAG_FORCESSE3);
            int r18 = r17 + 1;
            r9[r17] = (byte) (((r15 >>> 6) & 63) | TJ.FLAG_FORCESSE3);
            r13 = r18 + 1;
            r9[r18] = (byte) ((r15 & 63) | TJ.FLAG_FORCESSE3);
            r1 = r14;
            goto L38
        L39:
            r1 = r14;
        L41:
            throw new UnpairedSurrogateException(r1 - 1, r0);
        L42:
            if (55296 > r5) goto L51;
            if (r5 > 57343) goto L51;
            int r19 = r1 + 1;
            if (r19 == r8.length()) goto L49;
            if (Character.isSurrogatePair(r5, r8.charAt(r19)) == true) goto L51;
        L49:
            throw new UnpairedSurrogateException(r1, r0);
        L51:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r5 + " at index " + r13);
        L29:
            if (r13 > (r12 - 3)) goto L32;
            int r20 = r13 + 1;
            r9[r13] = (byte) ((r5 >>> '\f') | 480);
            int r110 = r20 + 1;
            r9[r20] = (byte) (((r5 >>> 6) & 63) | TJ.FLAG_FORCESSE3);
            r6 = r110 + 1;
            r9[r110] = (byte) ((r5 & '?') | TJ.FLAG_FORCESSE3);
            goto L19
        L52:
            return r13;
        L12:
            return r10 + r0;
        }

        @Override // com.google.protobuf.Utf8.b
        void encodeUtf8Direct(CharSequence r1, ByteBuffer r2) {
            encodeUtf8Default(r1, r2);
        }

        @Override // com.google.protobuf.Utf8.b
        int partialIsValidUtf8(int r7, byte[] r8, int r9, int r10) {
            if (r7 == 0) goto L55;
            if (r9 < r10) goto L5;
            return r7;
        L5:
            byte r0 = (byte) r7;
            if (r0 >= (-32)) goto L15;
            if (r0 < (-62)) goto L13;
            int r11 = r9 + 1;
            if (r8[r9] > (-65)) goto L13;
        L12:
            r9 = r11;
        L13:
            return -1;
        L15:
            if (r0 >= (-16)) goto L33;
            byte r12 = (byte) (~(r7 >> 8));
            if (r12 != 0) goto L23;
            int r13 = r9 + 1;
            byte r14 = r8[r9];
            if (r13 >= r10) goto L21;
            r9 = r13;
            r12 = r14;
            goto L23
        L21:
            return Utf8.access$000(r0, r14);
        L23:
            if (r12 <= (-65)) goto L25;
        L32:
            return -1;
        L25:
            if (r0 != (-32)) goto L28;
            if (r12 < (-96)) goto L32;
        L28:
            if (r0 != (-19)) goto L30;
            if (r12 >= (-96)) goto L32;
        L30:
            r11 = r9 + 1;
            if (r8[r9] <= (-65)) goto L12;
        L33:
            byte r1 = (byte) (~(r7 >> 8));
            byte r4 = 0;
            if (r1 != 0) goto L40;
            int r15 = r9 + 1;
            r1 = r8[r9];
            if (r15 >= r10) goto L38;
            r9 = r15;
        L41:
            if (r4 != 0) goto L47;
            int r16 = r9 + 1;
            r4 = r8[r9];
            if (r16 >= r10) goto L45;
            r9 = r16;
            goto L47
        L45:
            return Utf8.access$100(r0, r1, r4);
        L47:
            if (r1 <= (-65)) goto L49;
        L53:
            return -1;
        L49:
            if ((((r0 << 28) + (r1 + 112)) >> 30) != 0) goto L53;
            if (r4 > (-65)) goto L53;
            r11 = r9 + 1;
            if (r8[r9] <= (-65)) goto L12;
        L38:
            return Utf8.access$000(r0, r1);
        L40:
            r4 = (byte) (r7 >> 16);
        L55:
            return partialIsValidUtf8(r8, r9, r10);
        }

        @Override // com.google.protobuf.Utf8.b
        int partialIsValidUtf8Direct(int r1, ByteBuffer r2, int r3, int r4) {
            return partialIsValidUtf8Default(r1, r2, r3, r4);
        }
    }

    static final class d extends b {
        d() {
        }

        static boolean isAvailable() {
            if (m1.hasUnsafeArrayOperations() == true) goto L5;
        L7:
            return false;
        L5:
            if (m1.hasUnsafeByteBufferOperations() == false) goto L7;
            return true;
        }

        private static int partialIsValidUtf8(long r8, int r10) {
            int r0 = unsafeEstimateConsecutiveAscii(r8, r10);
            long r9 = r8 + ((long) r0);
            int r11 = r10 - r0;
        L3:
            byte r1 = 0;
        L5:
            if (r11 <= 0) goto L10;
            long r4 = r9 + 1;
            r1 = m1.getByte(r9);
            if (r1 < 0) goto L9;
            r11 = r11 - 1;
            r9 = r4;
            goto L5
        L9:
            r9 = r4;
        L10:
            if (r11 == 0) goto L11;
            int r12 = r11 - 1;
            if (r1 >= (-32)) goto L24;
            if (r12 == 0) goto L15;
            r11 = r12 - 1;
            if (r1 < (-62)) goto L22;
            long r2 = 1 + r9;
            if (m1.getByte(r9) > (-65)) goto L22;
        L21:
            r9 = r2;
        L22:
            return -1;
        L15:
            return r1;
        L24:
            if (r1 >= (-16)) goto L41;
            if (r12 < 2) goto L28;
            r11 = r12 - 2;
            long r6 = r9 + 1;
            byte r13 = m1.getByte(r9);
            if (r13 > (-65)) goto L39;
            if (r1 != (-32)) goto L35;
            if (r13 < (-96)) goto L39;
        L35:
            if (r1 != (-19)) goto L37;
            if (r13 >= (-96)) goto L39;
        L37:
            r2 = 1 + r6;
            if (m1.getByte(r6) <= (-65)) goto L21;
        L39:
            return -1;
        L28:
            return unsafeIncompleteStateFor(r9, r1, r12);
        L41:
            if (r12 < 3) goto L43;
            r11 = r12 - 3;
            long r7 = r9 + 1;
            byte r14 = m1.getByte(r9);
            if (r14 > (-65)) goto L52;
            if ((((r1 << 28) + (r14 + 112)) >> 30) != 0) goto L52;
            long r15 = r7 + 1;
            if (m1.getByte(r7) > (-65)) goto L52;
            r2 = 1 + r15;
            if (m1.getByte(r15) <= (-65)) goto L21;
        L52:
            return -1;
        L43:
            return unsafeIncompleteStateFor(r9, r1, r12);
        L11:
            return 0;
        }

        private static int partialIsValidUtf8(byte[] r8, long r9, int r11) {
            int r0 = unsafeEstimateConsecutiveAscii(r8, r9, r11);
            int r12 = r11 - r0;
            long r10 = r9 + ((long) r0);
        L3:
            byte r1 = 0;
        L5:
            if (r12 <= 0) goto L10;
            long r4 = r10 + 1;
            r1 = m1.getByte(r8, r10);
            if (r1 < 0) goto L9;
            r12 = r12 - 1;
            r10 = r4;
            goto L5
        L9:
            r10 = r4;
        L10:
            if (r12 == 0) goto L11;
            int r13 = r12 - 1;
            if (r1 >= (-32)) goto L24;
            if (r13 == 0) goto L15;
            r12 = r13 - 1;
            if (r1 < (-62)) goto L22;
            long r2 = 1 + r10;
            if (m1.getByte(r8, r10) > (-65)) goto L22;
        L21:
            r10 = r2;
        L22:
            return -1;
        L15:
            return r1;
        L24:
            if (r1 >= (-16)) goto L41;
            if (r13 < 2) goto L28;
            r12 = r13 - 2;
            long r6 = r10 + 1;
            byte r14 = m1.getByte(r8, r10);
            if (r14 > (-65)) goto L39;
            if (r1 != (-32)) goto L35;
            if (r14 < (-96)) goto L39;
        L35:
            if (r1 != (-19)) goto L37;
            if (r14 >= (-96)) goto L39;
        L37:
            r2 = 1 + r6;
            if (m1.getByte(r8, r6) <= (-65)) goto L21;
        L39:
            return -1;
        L28:
            return unsafeIncompleteStateFor(r8, r1, r10, r13);
        L41:
            if (r13 < 3) goto L43;
            r12 = r13 - 3;
            long r7 = r10 + 1;
            byte r15 = m1.getByte(r8, r10);
            if (r15 > (-65)) goto L52;
            if ((((r1 << 28) + (r15 + 112)) >> 30) != 0) goto L52;
            long r16 = r7 + 1;
            if (m1.getByte(r8, r7) > (-65)) goto L52;
            r2 = 1 + r16;
            if (m1.getByte(r8, r16) <= (-65)) goto L21;
        L52:
            return -1;
        L43:
            return unsafeIncompleteStateFor(r8, r1, r10, r13);
        L11:
            return 0;
        }

        private static int unsafeEstimateConsecutiveAscii(long r6, int r8) {
            if (r8 >= 16) goto L6;
            return 0;
        L6:
            int r1 = (int) ((-r6) & 7);
            int r0 = r1;
        L7:
            if (r0 <= 0) goto L13;
            long r2 = 1 + r6;
            if (m1.getByte(r6) < 0) goto L11;
            r0 = r0 - 1;
            r6 = r2;
            goto L7
        L11:
            return r1 - r0;
        L13:
            int r3 = r8 - r1;
        L15:
            if (r3 < 8) goto L20;
            if ((m1.getLong(r6) & Utf8.ASCII_MASK_LONG) != 0) goto L20;
            r6 = r6 + 8;
            r3 = r3 - 8;
        L20:
            return r8 - r3;
        }

        private static int unsafeEstimateConsecutiveAscii(byte[] r9, long r10, int r12) {
            int r0 = 0;
            if (r12 >= 16) goto L5;
            return 0;
        L5:
            int r1 = 8 - (((int) r10) & 7);
        L7:
            if (r0 >= r1) goto L12;
            long r2 = 1 + r10;
            if (m1.getByte(r9, r10) < 0) goto L10;
            r0 = r0 + 1;
            r10 = r2;
            goto L7
        L10:
            return r0;
        L12:
            int r3 = r0 + 8;
            if (r3 > r12) goto L18;
            if ((m1.getLong(r9, m1.BYTE_ARRAY_BASE_OFFSET + r10) & Utf8.ASCII_MASK_LONG) != 0) goto L18;
            r10 = r10 + 8;
            r0 = r3;
        L18:
            if (r0 >= r12) goto L23;
            long r4 = r10 + 1;
            if (m1.getByte(r9, r10) < 0) goto L21;
            r0 = r0 + 1;
            r10 = r4;
            goto L18
        L21:
            return r0;
        L23:
            return r12;
        }

        private static int unsafeIncompleteStateFor(long r2, int r4, int r5) {
            if (r5 == 0) goto L14;
            if (r5 == 1) goto L12;
            if (r5 != 2) goto L10;
            return Utf8.access$100(r4, m1.getByte(r2), m1.getByte(r2 + 1));
        L10:
            throw new AssertionError();
        L12:
            return Utf8.access$000(r4, m1.getByte(r2));
        L14:
            return Utf8.access$1200(r4);
        }

        private static int unsafeIncompleteStateFor(byte[] r2, int r3, long r4, int r6) {
            if (r6 == 0) goto L14;
            if (r6 == 1) goto L12;
            if (r6 != 2) goto L10;
            return Utf8.access$100(r3, m1.getByte(r2, r4), m1.getByte(r2, r4 + 1));
        L10:
            throw new AssertionError();
        L12:
            return Utf8.access$000(r3, m1.getByte(r2, r4));
        L14:
            return Utf8.access$1200(r3);
        }

        @Override // com.google.protobuf.Utf8.b
        String decodeUtf8(byte[] r4, int r5, int r6) throws InvalidProtocolBufferException {
            Charset r1 = x.UTF_8;
            String r0 = new String(r4, r5, r6, r1);
            if (r0.contains("�") == true) goto L6;
            return r0;
        L6:
            if (Arrays.equals(r0.getBytes(r1), Arrays.copyOfRange(r4, r5, r6 + r5)) == false) goto L9;
            return r0;
        L9:
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        @Override // com.google.protobuf.Utf8.b
        String decodeUtf8Direct(ByteBuffer r18, int r19, int r20) throws InvalidProtocolBufferException {
            if (((r19 | r20) | ((r18.limit() - r19) - r20)) < 0) goto L46;
            long r5 = m1.addressOffset(r18) + ((long) r19);
            long r7 = ((long) r20) + r5;
            char[] r0 = new char[r20];
            int r1 = 0;
        L6:
            if (r5 >= r7) goto L11;
            byte r2 = m1.getByte(r5);
            if (a.access$400(r2) == false) goto L11;
            r5 = r5 + 1;
            a.access$500(r2, r0, r1);
            r1 = r1 + 1;
        L11:
            int r14 = r1;
        L13:
            if (r5 >= r7) goto L44;
            long r3 = r5 + 1;
            byte r9 = m1.getByte(r5);
            if (a.access$400(r9) == true) goto L16;
            if (a.access$600(r9) == true) goto L27;
            if (a.access$800(r9) == false) goto L39;
            if (r3 >= (r7 - 1)) goto L37;
            long r6 = r3 + 1;
            a.access$900(r9, m1.getByte(r3), m1.getByte(r6), r0, r14);
            r14 = r14 + 1;
            r5 = r6 + 1;
            goto L13
        L37:
            throw InvalidProtocolBufferException.invalidUtf8();
        L39:
            if (r3 >= (r7 - 2)) goto L42;
            long r8 = r3 + 1;
            byte r10 = m1.getByte(r3);
            long r4 = r8 + 1;
            byte r11 = m1.getByte(r8);
            r5 = r4 + 1;
            a.access$1000(r9, r10, r11, m1.getByte(r4), r0, r14);
            r1 = (r14 + 1) + 1;
            goto L11
        L42:
            throw InvalidProtocolBufferException.invalidUtf8();
        L27:
            if (r3 >= r7) goto L30;
            r5 = r3 + 1;
            a.access$700(r9, m1.getByte(r3), r0, r14);
            r14 = r14 + 1;
            goto L13
        L30:
            throw InvalidProtocolBufferException.invalidUtf8();
        L16:
            int r12 = r14 + 1;
            a.access$500(r9, r0, r14);
        L18:
            if (r3 >= r7) goto L23;
            byte r13 = m1.getByte(r3);
            if (a.access$400(r13) == false) goto L23;
            r3 = r3 + 1;
            a.access$500(r13, r0, r12);
            r12 = r12 + 1;
        L23:
            r14 = r12;
            r5 = r3;
            goto L13
        L44:
            return new String(r0, 0, r14);
        L46:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r18.limit()), Integer.valueOf(r19), Integer.valueOf(r20)}));
        }

        @Override // com.google.protobuf.Utf8.b
        int encodeUtf8(CharSequence r23, byte[] r24, int r25, int r26) {
            long r4 = r25;
            long r6 = ((long) r26) + r4;
            int r8 = r23.length();
            if (r8 > r26) goto L57;
            if ((r24.length - r26) < r25) goto L57;
            int r2 = 0;
        L7:
            char r3 = 128;
            long r11 = 1;
            if (r2 >= r8) goto L12;
            char r13 = r23.charAt(r2);
            if (r13 >= 128) goto L12;
            m1.putByte(r24, r4, (byte) r13);
            r2 = r2 + 1;
            r4 = 1 + r4;
        L12:
            if (r2 == r8) goto L14;
        L15:
            if (r2 >= r8) goto L55;
            char r14 = r23.charAt(r2);
            if (r14 >= r3) goto L23;
            if (r4 >= r6) goto L23;
            long r15 = r4 + r11;
            m1.putByte(r24, r4, (byte) r14);
            long r5 = r11;
            long r12 = r15;
        L40:
            r2 = r2 + 1;
            r3 = 128;
            long r20 = r5;
            r4 = r12;
            r11 = r20;
        L23:
            if (r14 >= 2048) goto L28;
            if (r4 > (r6 - 2)) goto L28;
            long r16 = r4 + r11;
            m1.putByte(r24, r4, (byte) ((r14 >>> 6) | 960));
            m1.putByte(r24, r16, (byte) ((r14 & '?') | TJ.FLAG_FORCESSE3));
            r12 = r16 + r11;
            r5 = r11;
        L28:
            if (r14 < 55296) goto L31;
            if (57343 < r14) goto L31;
        L34:
            if (r4 > (r6 - 4)) goto L44;
            int r7 = r2 + 1;
            if (r7 == r8) goto L43;
            char r9 = r23.charAt(r7);
            if (Character.isSurrogatePair(r14, r9) == false) goto L41;
            int r10 = Character.toCodePoint(r14, r9);
            long r17 = r4 + 1;
            m1.putByte(r24, r4, (byte) ((r10 >>> 18) | 240));
            long r18 = r17 + 1;
            m1.putByte(r24, r17, (byte) (((r10 >>> 12) & 63) | TJ.FLAG_FORCESSE3));
            long r19 = r18 + 1;
            m1.putByte(r24, r18, (byte) (((r10 >>> 6) & 63) | TJ.FLAG_FORCESSE3));
            r5 = 1;
            r12 = r19 + 1;
            m1.putByte(r24, r19, (byte) ((r10 & 63) | TJ.FLAG_FORCESSE3));
            r2 = r7;
            goto L40
        L41:
            r2 = r7;
        L43:
            throw new UnpairedSurrogateException(r2 - 1, r8);
        L44:
            if (55296 > r14) goto L53;
            if (r14 > 57343) goto L53;
            int r1 = r2 + 1;
            if (r1 == r8) goto L51;
            if (Character.isSurrogatePair(r14, r23.charAt(r1)) == true) goto L53;
        L51:
            throw new UnpairedSurrogateException(r2, r8);
        L53:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r14 + " at index " + r4);
        L31:
            if (r4 > (r6 - 3)) goto L34;
            long r110 = r4 + r11;
            m1.putByte(r24, r4, (byte) ((r14 >>> '\f') | 480));
            long r21 = r110 + r11;
            m1.putByte(r24, r110, (byte) (((r14 >>> 6) & 63) | TJ.FLAG_FORCESSE3));
            m1.putByte(r24, r21, (byte) ((r14 & '?') | TJ.FLAG_FORCESSE3));
            r12 = r21 + 1;
            r5 = 1;
            goto L40
        L55:
            return (int) r4;
        L14:
            return (int) r4;
        L57:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r23.charAt(r8 - 1) + " at index " + (r25 + r26));
        }

        @Override // com.google.protobuf.Utf8.b
        void encodeUtf8Direct(CharSequence r22, ByteBuffer r23) {
            long r2 = m1.addressOffset(r23);
            long r4 = ((long) r23.position()) + r2;
            long r6 = ((long) r23.limit()) + r2;
            int r8 = r22.length();
            if (r8 > (r6 - r4)) goto L55;
            int r9 = 0;
        L5:
            char r10 = 128;
            if (r9 >= r8) goto L10;
            char r15 = r22.charAt(r9);
            if (r15 >= 128) goto L10;
            m1.putByte(r4, (byte) r15);
            r9 = r9 + 1;
            r4 = r4 + 1;
        L10:
            if (r9 != r8) goto L14;
            int r0 = (int) (r4 - r2);
        L12:
            ByteBuffer r1 = (ByteBuffer) r23.position(r0);
            return;
        L14:
            if (r9 >= r8) goto L53;
            char r16 = r22.charAt(r9);
            if (r16 >= r10) goto L21;
            if (r4 >= r6) goto L21;
            m1.putByte(r4, (byte) r16);
            r4 = r4 + 1;
            long r17 = r2;
        L39:
            r9 = r9 + 1;
            r2 = r17;
            r10 = 128;
        L21:
            if (r16 < 2048) goto L23;
        L26:
            r17 = r2;
            if (r16 < 55296) goto L30;
            if (57343 < r16) goto L30;
        L33:
            if (r4 > (r6 - 4)) goto L43;
            int r3 = r9 + 1;
            if (r3 == r8) goto L42;
            char r5 = r22.charAt(r3);
            if (Character.isSurrogatePair(r16, r5) == false) goto L40;
            int r7 = Character.toCodePoint(r16, r5);
            long r11 = r4 + 1;
            m1.putByte(r4, (byte) ((r7 >>> 18) | 240));
            long r12 = r11 + 1;
            m1.putByte(r11, (byte) (((r7 >>> 12) & 63) | TJ.FLAG_FORCESSE3));
            long r13 = r12 + 1;
            m1.putByte(r12, (byte) (((r7 >>> 6) & 63) | TJ.FLAG_FORCESSE3));
            long r14 = r13 + 1;
            m1.putByte(r13, (byte) ((r7 & 63) | TJ.FLAG_FORCESSE3));
            r9 = r3;
            r4 = r14;
            goto L39
        L40:
            r9 = r3;
        L42:
            throw new UnpairedSurrogateException(r9 - 1, r8);
        L43:
            if (55296 > r16) goto L52;
            if (r16 > 57343) goto L52;
            int r18 = r9 + 1;
            if (r18 == r8) goto L50;
            if (Character.isSurrogatePair(r16, r22.charAt(r18)) == true) goto L52;
        L50:
            throw new UnpairedSurrogateException(r9, r8);
        L52:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r16 + " at index " + r4);
        L30:
            if (r4 > (r6 - 3)) goto L33;
            long r19 = r4 + 1;
            m1.putByte(r4, (byte) ((r16 >>> '\f') | 480));
            long r20 = r19 + 1;
            m1.putByte(r19, (byte) (((r16 >>> 6) & 63) | TJ.FLAG_FORCESSE3));
            m1.putByte(r20, (byte) ((r16 & '?') | TJ.FLAG_FORCESSE3));
            r4 = r20 + 1;
            goto L39
        L23:
            if (r4 > (r6 - 2)) goto L26;
            r17 = r2;
            long r21 = r4 + 1;
            m1.putByte(r4, (byte) ((r16 >>> 6) | 960));
            m1.putByte(r21, (byte) ((r16 & '?') | TJ.FLAG_FORCESSE3));
            r4 = r21 + 1;
            goto L39
        L53:
            r0 = (int) (r4 - r2);
            goto L12
        L55:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r22.charAt(r8 - 1) + " at index " + r23.limit());
        }

        @Override // com.google.protobuf.Utf8.b
        int partialIsValidUtf8(int r12, byte[] r13, int r14, int r15) {
            byte r1 = 0;
            if (((r14 | r15) | (r13.length - r15)) < 0) goto L63;
            long r2 = r14;
            long r16 = r15;
            if (r12 == 0) goto L61;
            if (r2 < r16) goto L9;
            return r12;
        L9:
            byte r0 = (byte) r12;
            if (r0 >= (-32)) goto L19;
            if (r0 < (-62)) goto L17;
            long r7 = 1 + r2;
            if (m1.getByte(r13, r2) > (-65)) goto L17;
            r2 = r7;
        L17:
            return -1;
        L19:
            if (r0 >= (-16)) goto L39;
            byte r17 = (byte) (~(r12 >> 8));
            if (r17 != 0) goto L27;
            long r9 = r2 + 1;
            r17 = m1.getByte(r13, r2);
            if (r9 >= r16) goto L25;
            r2 = r9;
            goto L27
        L25:
            return Utf8.access$000(r0, r17);
        L27:
            if (r17 <= (-65)) goto L29;
        L38:
            return -1;
        L29:
            if (r0 != (-32)) goto L32;
            if (r17 < (-96)) goto L38;
        L32:
            if (r0 != (-19)) goto L34;
            if (r17 >= (-96)) goto L38;
        L34:
            long r3 = r2 + 1;
            if (m1.getByte(r13, r2) > (-65)) goto L38;
        L37:
            r2 = r3;
            goto L61
        L39:
            byte r4 = (byte) (~(r12 >> 8));
            if (r4 != 0) goto L46;
            long r10 = r2 + 1;
            r4 = m1.getByte(r13, r2);
            if (r10 >= r16) goto L44;
            r2 = r10;
        L47:
            if (r1 != 0) goto L53;
            long r11 = r2 + 1;
            r1 = m1.getByte(r13, r2);
            if (r11 >= r16) goto L51;
            r2 = r11;
            goto L53
        L51:
            return Utf8.access$100(r0, r4, r1);
        L53:
            if (r4 <= (-65)) goto L55;
        L59:
            return -1;
        L55:
            if ((((r0 << 28) + (r4 + 112)) >> 30) != 0) goto L59;
            if (r1 > (-65)) goto L59;
            r3 = r2 + 1;
            if (m1.getByte(r13, r2) <= (-65)) goto L37;
        L44:
            return Utf8.access$000(r0, r4);
        L46:
            r1 = (byte) (r12 >> 16);
        L61:
            return partialIsValidUtf8(r13, r2, (int) (r16 - r2));
        L63:
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r13.length), Integer.valueOf(r14), Integer.valueOf(r15)}));
        }

        @Override // com.google.protobuf.Utf8.b
        int partialIsValidUtf8Direct(int r11, ByteBuffer r12, int r13, int r14) {
            byte r1 = 0;
            if (((r13 | r14) | (r12.limit() - r14)) < 0) goto L63;
            long r2 = m1.addressOffset(r12) + ((long) r13);
            long r15 = ((long) (r14 - r13)) + r2;
            if (r11 == 0) goto L61;
            if (r2 < r15) goto L9;
            return r11;
        L9:
            byte r16 = (byte) r11;
            if (r16 >= (-32)) goto L19;
            if (r16 < (-62)) goto L17;
            long r6 = 1 + r2;
            if (m1.getByte(r2) > (-65)) goto L17;
            r2 = r6;
        L17:
            return -1;
        L19:
            if (r16 >= (-16)) goto L39;
            byte r17 = (byte) (~(r11 >> 8));
            if (r17 != 0) goto L27;
            long r8 = r2 + 1;
            r17 = m1.getByte(r2);
            if (r8 >= r15) goto L25;
            r2 = r8;
            goto L27
        L25:
            return Utf8.access$000(r16, r17);
        L27:
            if (r17 <= (-65)) goto L29;
        L38:
            return -1;
        L29:
            if (r16 != (-32)) goto L32;
            if (r17 < (-96)) goto L38;
        L32:
            if (r16 != (-19)) goto L34;
            if (r17 >= (-96)) goto L38;
        L34:
            long r0 = r2 + 1;
            if (m1.getByte(r2) > (-65)) goto L38;
        L37:
            r2 = r0;
            goto L61
        L39:
            byte r3 = (byte) (~(r11 >> 8));
            if (r3 != 0) goto L46;
            long r9 = r2 + 1;
            r3 = m1.getByte(r2);
            if (r9 >= r15) goto L44;
            r2 = r9;
        L47:
            if (r1 != 0) goto L53;
            long r10 = r2 + 1;
            r1 = m1.getByte(r2);
            if (r10 >= r15) goto L51;
            r2 = r10;
            goto L53
        L51:
            return Utf8.access$100(r16, r3, r1);
        L53:
            if (r3 <= (-65)) goto L55;
        L59:
            return -1;
        L55:
            if ((((r16 << 28) + (r3 + 112)) >> 30) != 0) goto L59;
            if (r1 > (-65)) goto L59;
            r0 = r2 + 1;
            if (m1.getByte(r2) <= (-65)) goto L37;
        L44:
            return Utf8.access$000(r16, r3);
        L46:
            r1 = (byte) (r11 >> 16);
        L61:
            return partialIsValidUtf8(r2, (int) (r15 - r2));
        L63:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r12.limit()), Integer.valueOf(r13), Integer.valueOf(r14)}));
        }
    }

    static {
        if (d.isAvailable() == true) goto L5;
    L7:
        b r0 = new c();
    L8:
        processor = r0;
        return;
    L5:
        if (com.google.protobuf.d.isOnAndroidDevice() == true) goto L7;
        r0 = new d();
        goto L8
    }

    private Utf8() {
    }

    static /* synthetic */ int access$000(int r0, int r1) {
        return incompleteStateFor(r0, r1);
    }

    static /* synthetic */ int access$100(int r0, int r1, int r2) {
        return incompleteStateFor(r0, r1, r2);
    }

    static /* synthetic */ int access$1100(byte[] r0, int r1, int r2) {
        return incompleteStateFor(r0, r1, r2);
    }

    static /* synthetic */ int access$1200(int r0) {
        return incompleteStateFor(r0);
    }

    static /* synthetic */ int access$200(ByteBuffer r0, int r1, int r2) {
        return estimateConsecutiveAscii(r0, r1, r2);
    }

    static /* synthetic */ int access$300(ByteBuffer r0, int r1, int r2, int r3) {
        return incompleteStateFor(r0, r1, r2, r3);
    }

    static String decodeUtf8(ByteBuffer r1, int r2, int r3) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(r1, r2, r3);
    }

    static String decodeUtf8(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(r1, r2, r3);
    }

    static int encode(CharSequence r1, byte[] r2, int r3, int r4) {
        return processor.encodeUtf8(r1, r2, r3, r4);
    }

    static void encodeUtf8(CharSequence r1, ByteBuffer r2) {
        processor.encodeUtf8(r1, r2);
    }

    static int encodedLength(CharSequence r5) {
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
        throw new UnpairedSurrogateException(r5, r0);
    L17:
        return r1;
    }

    private static int estimateConsecutiveAscii(ByteBuffer r6, int r7, int r8) {
        int r9 = r8 - 7;
        int r0 = r7;
    L3:
        if (r0 >= r9) goto L8;
        if ((r6.getLong(r0) & ASCII_MASK_LONG) != 0) goto L8;
        r0 = r0 + 8;
    L8:
        return r0 - r7;
    }

    private static int incompleteStateFor(int r1) {
        if (r1 <= (-12)) goto L6;
        return -1;
    L6:
        return r1;
    }

    private static int incompleteStateFor(int r1, int r2) {
        if (r1 <= (-12)) goto L5;
    L8:
        return -1;
    L5:
        if (r2 > (-65)) goto L8;
        return r1 ^ (r2 << 8);
    }

    private static int incompleteStateFor(int r1, int r2, int r3) {
        if (r1 <= (-12)) goto L5;
    L9:
        return -1;
    L5:
        if (r2 > (-65)) goto L9;
        if (r3 > (-65)) goto L9;
        return (r1 ^ (r2 << 8)) ^ (r3 << 16);
    }

    private static int incompleteStateFor(ByteBuffer r2, int r3, int r4, int r5) {
        if (r5 == 0) goto L14;
        if (r5 == 1) goto L12;
        if (r5 != 2) goto L10;
        return incompleteStateFor(r3, r2.get(r4), r2.get(r4 + 1));
    L10:
        throw new AssertionError();
    L12:
        return incompleteStateFor(r3, r2.get(r4));
    L14:
        return incompleteStateFor(r3);
    }

    private static int incompleteStateFor(byte[] r3, int r4, int r5) {
        byte r0 = r3[r4 - 1];
        int r6 = r5 - r4;
        if (r6 == 0) goto L15;
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L11;
        return incompleteStateFor(r0, r3[r4], r3[r4 + 1]);
    L11:
        throw new AssertionError();
    L13:
        return incompleteStateFor(r0, r3[r4]);
    L15:
        return incompleteStateFor(r0);
    }

    static boolean isValidUtf8(ByteBuffer r3) {
        return processor.isValidUtf8(r3, r3.position(), r3.remaining());
    }

    static boolean isValidUtf8(byte[] r3) {
        return processor.isValidUtf8(r3, 0, r3.length);
    }

    static boolean isValidUtf8(byte[] r1, int r2, int r3) {
        return processor.isValidUtf8(r1, r2, r3);
    }

    static int partialIsValidUtf8(int r1, ByteBuffer r2, int r3, int r4) {
        return processor.partialIsValidUtf8(r1, r2, r3, r4);
    }

    static int partialIsValidUtf8(int r1, byte[] r2, int r3, int r4) {
        return processor.partialIsValidUtf8(r1, r2, r3, r4);
    }
}
