package com.hiido.snappy;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class SnappyNative {
    public SnappyNative() {
    }

    public static native long rawCompress(long r0, long r2, long r4) throws IOException;

    public native void arrayCopy(Object r1, int r2, int r3, Object r4, int r5) throws IOException;

    public native boolean isValidCompressedBuffer(long r1, long r3, long r5) throws IOException;

    public native boolean isValidCompressedBuffer(Object r1, int r2, int r3) throws IOException;

    public native boolean isValidCompressedBuffer(ByteBuffer r1, int r2, int r3) throws IOException;

    public native int maxCompressedLength(int r1);

    public native String nativeLibraryVersion();

    public native int rawCompress(Object r1, int r2, int r3, Object r4, int r5) throws IOException;

    public native int rawCompress(ByteBuffer r1, int r2, int r3, ByteBuffer r4, int r5) throws IOException;

    public native int rawUncompress(Object r1, int r2, int r3, Object r4, int r5) throws IOException;

    public native int rawUncompress(ByteBuffer r1, int r2, int r3, ByteBuffer r4, int r5) throws IOException;

    public native long rawUncompress(long r1, long r3, long r5) throws IOException;

    public void throw_error(int r6) throws IOException {
        throw new IOException(String.format(Locale.getDefault(), "%s(%d)", new Object[]{SnappyErrorCode.getErrorMessage(r6), Integer.valueOf(r6)}));
    }

    public native int uncompressedLength(Object r1, int r2, int r3) throws IOException;

    public native int uncompressedLength(ByteBuffer r1, int r2, int r3) throws IOException;

    public native long uncompressedLength(long r1, long r3) throws IOException;
}
