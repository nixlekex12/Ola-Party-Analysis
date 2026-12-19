package okio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.internal._ByteStringKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class _UtilKt {
    private static final int DEFAULT__ByteString_size = 0;

    @NotNull
    private static final Buffer.UnsafeCursor DEFAULT__new_UnsafeCursor = null;

    static {
        DEFAULT__new_UnsafeCursor = new Buffer.UnsafeCursor();
        DEFAULT__ByteString_size = -1234567890;
    }

    public static final int and(byte r0, int r1) {
        return r0 & r1;
    }

    public static final long and(byte r2, long r3) {
        return ((long) r2) & r3;
    }

    public static final long and(int r2, long r3) {
        return ((long) r2) & r3;
    }

    public static final boolean arrayRangeEquals(@NotNull byte[] r4, int r5, @NotNull byte[] r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r4, "a");
        Intrinsics.checkNotNullParameter(r6, "b");
        int r1 = 0;
    L3:
        if (r1 >= r8) goto L8;
        if (r4[r1 + r5] != r6[r1 + r7]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public static final void checkOffsetAndCount(long r5, long r7, long r9) {
        if ((r7 | r9) < 0) goto L10;
        if (r7 > r5) goto L10;
        if ((r5 - r7) < r9) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException("size=" + r5 + " offset=" + r7 + " byteCount=" + r9);
    }

    public static final int getDEFAULT__ByteString_size() {
        return DEFAULT__ByteString_size;
    }

    @NotNull
    public static final Buffer.UnsafeCursor getDEFAULT__new_UnsafeCursor() {
        return DEFAULT__new_UnsafeCursor;
    }

    public static /* synthetic */ void getDEFAULT__new_UnsafeCursor$annotations() {
    }

    public static final int leftRotate(int r1, int r2) {
        int r0 = r1 << r2;
        return (r1 >>> (32 - r2)) | r0;
    }

    public static final long minOf(int r2, long r3) {
        return Math.min(r2, r3);
    }

    public static final long minOf(long r2, int r4) {
        return Math.min(r2, r4);
    }

    public static final int resolveDefaultParameter(@NotNull ByteString r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 == DEFAULT__ByteString_size) goto L5;
        return r2;
    L5:
        return r1.size();
    }

    public static final int resolveDefaultParameter(@NotNull byte[] r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 == DEFAULT__ByteString_size) goto L5;
        return r2;
    L5:
        return r1.length;
    }

    @NotNull
    public static final Buffer.UnsafeCursor resolveDefaultParameter(@NotNull Buffer.UnsafeCursor r1) {
        Intrinsics.checkNotNullParameter(r1, "unsafeCursor");
        if (r1 == DEFAULT__new_UnsafeCursor) goto L5;
        return r1;
    L5:
        return new Buffer.UnsafeCursor();
    }

    public static final int reverseBytes(int r2) {
        int r0 = ((((-16777216) & r2) >>> 24) | ((16711680 & r2) >>> 8)) | ((65280 & r2) << 8);
        return ((r2 & 255) << 24) | r0;
    }

    public static final long reverseBytes(long r8) {
        long r0 = ((((((((-72057594037927936L) & r8) >>> 56) | ((71776119061217280L & r8) >>> 40)) | ((280375465082880L & r8) >>> 24)) | ((1095216660480L & r8) >>> 8)) | ((4278190080L & r8) << 8)) | ((16711680 & r8) << 24)) | ((65280 & r8) << 40);
        return ((r8 & 255) << 56) | r0;
    }

    public static final short reverseBytes(short r1) {
        int r2 = r1 & 65535;
        int r0 = (65280 & r2) >>> 8;
        return (short) (((r2 & 255) << 8) | r0);
    }

    public static final long rightRotate(long r2, int r4) {
        long r0 = r2 >>> r4;
        return (r2 << (64 - r4)) | r0;
    }

    public static final int shl(byte r0, int r1) {
        return r0 << r1;
    }

    public static final int shr(byte r0, int r1) {
        return r0 >> r1;
    }

    @NotNull
    public static final String toHexString(byte r3) {
        return kotlin.text.h.r(new char[]{_ByteStringKt.getHEX_DIGIT_CHARS()[(r3 >> 4) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[r3 & 15]});
    }

    @NotNull
    public static final String toHexString(int r6) {
        if (r6 != 0) goto L5;
        return "0";
    L5:
        int r3 = 0;
        char[] r1 = {_ByteStringKt.getHEX_DIGIT_CHARS()[(r6 >> 28) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(r6 >> 24) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(r6 >> 20) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(r6 >> 16) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(r6 >> 12) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(r6 >> 8) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(r6 >> 4) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[r6 & 15]};
    L6:
        if (r3 >= 8) goto L11;
        if (r1[r3] != '0') goto L11;
        r3 = r3 + 1;
    L11:
        return kotlin.text.h.s(r1, r3, 8);
    }

    @NotNull
    public static final String toHexString(long r12) {
        if (r12 != 0) goto L6;
        return "0";
    L6:
        int r3 = 0;
        char[] r1 = {_ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 60) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 56) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 52) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 48) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 44) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 40) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 36) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 32) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 28) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 24) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 20) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 16) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 12) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 8) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((r12 >> 4) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) (r12 & 15)]};
    L7:
        if (r3 >= 16) goto L12;
        if (r1[r3] != '0') goto L12;
        r3 = r3 + 1;
    L12:
        return kotlin.text.h.s(r1, r3, 16);
    }

    public static final byte xor(byte r0, byte r1) {
        return (byte) (r0 ^ r1);
    }
}
