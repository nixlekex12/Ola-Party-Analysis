package org.libjpegturbo.turbojpeg;

import java.io.Closeable;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public class TJCompressor implements Closeable {
    private ByteOrder byteOrder;
    private int compressedSize;
    private long handle;
    private int jpegQuality;
    private byte[] srcBuf;
    private int[] srcBufInt;
    private int srcHeight;
    private int srcPitch;
    private int srcPixelFormat;
    private int srcStride;
    private int srcWidth;
    private int srcX;
    private int srcY;
    private YUVImage srcYUVImage;
    private int subsamp;
    private int yuvPad;

    static {
        TJLoader.load();
    }

    public TJCompressor() throws TJException {
        this.srcX = -1;
        this.srcY = -1;
        this.srcPixelFormat = -1;
        this.subsamp = -1;
        this.jpegQuality = -1;
        this.yuvPad = 4;
        init();
    }

    @Deprecated
    public TJCompressor(byte[] r2, int r3, int r4, int r5, int r6) throws TJException {
        this.srcX = -1;
        this.srcY = -1;
        this.srcPixelFormat = -1;
        this.subsamp = -1;
        this.jpegQuality = -1;
        this.yuvPad = 4;
        setSourceImage(r2, r3, r4, r5, r6);
    }

    public TJCompressor(byte[] r2, int r3, int r4, int r5, int r6, int r7, int r8) throws TJException {
        this.srcX = -1;
        this.srcY = -1;
        this.srcPixelFormat = -1;
        this.subsamp = -1;
        this.jpegQuality = -1;
        this.yuvPad = 4;
        setSourceImage(r2, r3, r4, r5, r6, r7, r8);
    }

    private void checkSourceImage() {
        if (this.srcWidth < 1) goto L8;
        if (this.srcHeight < 1) goto L8;
        return;
    L8:
        throw new IllegalStateException("No source image is associated with this instance");
    }

    private void checkSubsampling() {
        if (this.subsamp < 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Subsampling level not set");
    }

    private native int compress(byte[] r1, int r2, int r3, int r4, int r5, int r6, int r7, byte[] r8, int r9, int r10, int r11) throws TJException;

    @Deprecated
    private native int compress(byte[] r1, int r2, int r3, int r4, int r5, byte[] r6, int r7, int r8, int r9) throws TJException;

    private native int compress(int[] r1, int r2, int r3, int r4, int r5, int r6, int r7, byte[] r8, int r9, int r10, int r11) throws TJException;

    @Deprecated
    private native int compress(int[] r1, int r2, int r3, int r4, int r5, byte[] r6, int r7, int r8, int r9) throws TJException;

    private native int compressFromYUV(byte[][] r1, int[] r2, int r3, int[] r4, int r5, int r6, byte[] r7, int r8, int r9) throws TJException;

    private native void destroy() throws TJException;

    private native void encodeYUV(byte[] r1, int r2, int r3, int r4, int r5, int r6, int r7, byte[][] r8, int[] r9, int[] r10, int r11, int r12) throws TJException;

    @Deprecated
    private native void encodeYUV(byte[] r1, int r2, int r3, int r4, int r5, byte[] r6, int r7, int r8) throws TJException;

    private native void encodeYUV(int[] r1, int r2, int r3, int r4, int r5, int r6, int r7, byte[][] r8, int[] r9, int[] r10, int r11, int r12) throws TJException;

    @Deprecated
    private native void encodeYUV(int[] r1, int r2, int r3, int r4, int r5, byte[] r6, int r7, int r8) throws TJException;

    private native void init() throws TJException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws TJException {
        if (this.handle == 0) goto L6;
        destroy();
        return;
    }

    public void compress(byte[] r13, int r14) throws TJException {
        if (r13 == null) goto L45;
        if (r14 < 0) goto L45;
        byte[] r1 = this.srcBuf;
        if (r1 == null) goto L7;
    L13:
        int r10 = this.jpegQuality;
        if (r10 < 0) goto L43;
        int r9 = this.subsamp;
        if (r9 < 0) goto L18;
    L22:
        YUVImage r0 = this.srcYUVImage;
        if (r0 == null) goto L26;
        int r2 = compressFromYUV(r0.getPlanes(), this.srcYUVImage.getOffsets(), this.srcYUVImage.getWidth(), this.srcYUVImage.getStrides(), this.srcYUVImage.getHeight(), this.srcYUVImage.getSubsamp(), r13, this.jpegQuality, r14);
    L25:
        this.compressedSize = r2;
        return;
    L26:
        if (r1 == null) goto L33;
        int r3 = this.srcX;
        if (r3 < 0) goto L32;
        int r4 = this.srcY;
        if (r4 < 0) goto L32;
        r2 = compress(r1, r3, r4, this.srcWidth, this.srcPitch, this.srcHeight, this.srcPixelFormat, r13, r9, r10, r14);
    L32:
        r2 = compress(r1, this.srcWidth, this.srcPitch, this.srcHeight, this.srcPixelFormat, r13, r9, r10, r14);
        goto L25
    L33:
        int[] r5 = this.srcBufInt;
        if (r5 == null) goto L46;
        int r6 = this.srcX;
        if (r6 < 0) goto L40;
        int r7 = this.srcY;
        if (r7 < 0) goto L40;
        r2 = compress(r5, r6, r7, this.srcWidth, this.srcStride, this.srcHeight, this.srcPixelFormat, r13, r9, r10, r14);
    L40:
        r2 = compress(r5, this.srcWidth, this.srcStride, this.srcHeight, this.srcPixelFormat, r13, r9, r10, r14);
        goto L25
    L46:
        return;
    L18:
        if (this.srcYUVImage != null) goto L22;
        throw new IllegalStateException("Subsampling level not set");
    L43:
        throw new IllegalStateException("JPEG Quality not set");
    L7:
        if (this.srcBufInt != null) goto L13;
        if (this.srcYUVImage != null) goto L13;
        throw new IllegalStateException("No source image is associated with this instance");
    L45:
        throw new IllegalArgumentException("Invalid argument in compress()");
    }

    public byte[] compress(int r4) throws TJException {
        checkSourceImage();
        byte[] r0 = new byte[TJ.bufSize(this.srcWidth, this.srcHeight, this.subsamp)];
        compress(r0, r4);
        return r0;
    }

    public YUVImage encodeYUV(int r5, int r6) throws TJException {
        checkSourceImage();
        checkSubsampling();
        if (r5 < 1) goto L9;
        if (((r5 - 1) & r5) != 0) goto L9;
        YUVImage r0 = new YUVImage(this.srcWidth, r5, this.srcHeight, this.subsamp);
        encodeYUV(r0, r6);
        return r0;
    L9:
        throw new IllegalStateException("Invalid argument in encodeYUV()");
    }

    public YUVImage encodeYUV(int[] r5, int r6) throws TJException {
        checkSourceImage();
        checkSubsampling();
        YUVImage r0 = new YUVImage(this.srcWidth, r5, this.srcHeight, this.subsamp);
        encodeYUV(r0, r6);
        return r0;
    }

    public void encodeYUV(YUVImage r15, int r16) throws TJException {
        if (r15 == null) goto L29;
        if (r16 < 0) goto L29;
        if (this.srcBuf != null) goto L13;
        if (this.srcBufInt != null) goto L13;
        throw new IllegalStateException("No source image is associated with this instance");
    L13:
        if (this.srcYUVImage != null) goto L27;
        checkSubsampling();
        if (this.srcWidth != r15.getWidth()) goto L25;
        if (this.srcHeight != r15.getHeight()) goto L25;
        int[] r1 = this.srcBufInt;
        if (r1 == null) goto L21;
        encodeYUV(r1, this.srcX, this.srcY, this.srcWidth, this.srcStride, this.srcHeight, this.srcPixelFormat, r15.getPlanes(), r15.getOffsets(), r15.getStrides(), r15.getSubsamp(), r16);
    L22:
        this.compressedSize = 0;
        return;
    L21:
        encodeYUV(this.srcBuf, this.srcX, this.srcY, this.srcWidth, this.srcPitch, this.srcHeight, this.srcPixelFormat, r15.getPlanes(), r15.getOffsets(), r15.getStrides(), r15.getSubsamp(), r16);
    L25:
        throw new IllegalStateException("Destination image is the wrong size");
    L27:
        throw new IllegalStateException("Source image is not correct type");
    L29:
        throw new IllegalArgumentException("Invalid argument in encodeYUV()");
    }

    @Deprecated
    public void encodeYUV(byte[] r8, int r9) throws TJException {
        if (r8 == null) goto L6;
        checkSourceImage();
        checkSubsampling();
        encodeYUV(new YUVImage(r8, this.srcWidth, 4, this.srcHeight, this.subsamp), r9);
        return;
    L6:
        throw new IllegalArgumentException("Invalid argument in encodeYUV()");
    }

    @Deprecated
    public byte[] encodeYUV(int r6) throws TJException {
        checkSourceImage();
        checkSubsampling();
        YUVImage r0 = new YUVImage(this.srcWidth, 4, this.srcHeight, this.subsamp);
        encodeYUV(r0, r6);
        return r0.getBuf();
    }

    protected void finalize() throws Throwable {
        close();     // Catch: Throwable -> L4 TJException -> L6
    L3:
        super.finalize();
        return;
    L6:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L4
    L4:
        th = move-exception;
        super.finalize();
        throw th;
    }

    public int getCompressedSize() {
        return this.compressedSize;
    }

    public void setJPEGQuality(int r2) {
        if (r2 < 1) goto L9;
        if (r2 > 100) goto L9;
        this.jpegQuality = r2;
        return;
    L9:
        throw new IllegalArgumentException("Invalid argument in setJPEGQuality()");
    }

    public void setSourceImage(YUVImage r6) throws TJException {
        if (this.handle != 0) goto L5;
        init();
    L5:
        if (r6 == null) goto L9;
        this.srcYUVImage = r6;
        this.srcBuf = null;
        this.srcBufInt = null;
        return;
    L9:
        throw new IllegalArgumentException("Invalid argument in setSourceImage()");
    }

    @Deprecated
    public void setSourceImage(byte[] r9, int r10, int r11, int r12, int r13) throws TJException {
        setSourceImage(r9, 0, 0, r10, r11, r12, r13);
        this.srcY = -1;
        this.srcX = -1;
    }

    public void setSourceImage(byte[] r6, int r7, int r8, int r9, int r10, int r11, int r12) throws TJException {
        if (this.handle != 0) goto L5;
        init();
    L5:
        if (r6 == null) goto L22;
        if (r7 < 0) goto L22;
        if (r8 < 0) goto L22;
        if (r9 < 1) goto L22;
        if (r11 < 1) goto L22;
        if (r10 < 0) goto L22;
        if (r12 < 0) goto L22;
        if (r12 >= 12) goto L22;
        this.srcBuf = r6;
        this.srcWidth = r9;
        if (r10 != 0) goto L18;
        this.srcPitch = r9 * TJ.getPixelSize(r12);
    L19:
        this.srcHeight = r11;
        this.srcPixelFormat = r12;
        this.srcX = r7;
        this.srcY = r8;
        this.srcBufInt = null;
        this.srcYUVImage = null;
        return;
    L18:
        this.srcPitch = r10;
    L22:
        throw new IllegalArgumentException("Invalid argument in setSourceImage()");
    }

    public void setSubsamp(int r2) {
        if (r2 < 0) goto L8;
        if (r2 >= 6) goto L8;
        this.subsamp = r2;
        return;
    L8:
        throw new IllegalArgumentException("Invalid argument in setSubsamp()");
    }
}
