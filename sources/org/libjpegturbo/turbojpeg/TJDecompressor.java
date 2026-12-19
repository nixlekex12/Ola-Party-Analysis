package org.libjpegturbo.turbojpeg;

import java.io.Closeable;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public class TJDecompressor implements Closeable {
    private ByteOrder byteOrder;
    protected long handle;
    protected byte[] jpegBuf;
    protected int jpegBufSize;
    protected int jpegColorspace;
    protected int jpegHeight;
    protected int jpegSubsamp;
    protected int jpegWidth;
    protected YUVImage yuvImage;

    static {
        TJLoader.load();
    }

    public TJDecompressor() throws TJException {
        this.jpegSubsamp = -1;
        this.jpegColorspace = -1;
        init();
    }

    public TJDecompressor(YUVImage r2) throws TJException {
        this.jpegSubsamp = -1;
        this.jpegColorspace = -1;
        init();
        setSourceImage(r2);
    }

    public TJDecompressor(byte[] r2) throws TJException {
        this.jpegSubsamp = -1;
        this.jpegColorspace = -1;
        init();
        setSourceImage(r2, r2.length);
    }

    public TJDecompressor(byte[] r2, int r3) throws TJException {
        this.jpegSubsamp = -1;
        this.jpegColorspace = -1;
        init();
        setSourceImage(r2, r3);
    }

    private native void decodeYUV(byte[][] r1, int[] r2, int[] r3, int r4, byte[] r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12) throws TJException;

    private native void decodeYUV(byte[][] r1, int[] r2, int[] r3, int r4, int[] r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12) throws TJException;

    @Deprecated
    private native void decompress(byte[] r1, int r2, byte[] r3, int r4, int r5, int r6, int r7, int r8) throws TJException;

    private native void decompress(byte[] r1, int r2, byte[] r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10) throws TJException;

    @Deprecated
    private native void decompress(byte[] r1, int r2, int[] r3, int r4, int r5, int r6, int r7, int r8) throws TJException;

    private native void decompress(byte[] r1, int r2, int[] r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10) throws TJException;

    private native void decompressHeader(byte[] r1, int r2) throws TJException;

    @Deprecated
    private native void decompressToYUV(byte[] r1, int r2, byte[] r3, int r4) throws TJException;

    private native void decompressToYUV(byte[] r1, int r2, byte[][] r3, int[] r4, int r5, int[] r6, int r7, int r8) throws TJException;

    private native void destroy() throws TJException;

    private native void init() throws TJException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws TJException {
        if (this.handle == 0) goto L6;
        destroy();
        return;
    }

    @Deprecated
    public void decompress(byte[] r10, int r11, int r12, int r13, int r14, int r15) throws TJException {
        decompress(r10, 0, 0, r11, r12, r13, r14, r15);
    }

    public void decompress(byte[] r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22) throws TJException {
        byte[] r1 = this.jpegBuf;
        if (r1 == null) goto L5;
    L9:
        if (r15 == null) goto L30;
        if (r16 < 0) goto L30;
        if (r17 < 0) goto L30;
        if (r19 < 0) goto L30;
        YUVImage r0 = this.yuvImage;
        if (r0 == null) goto L17;
        if (r18 < 0) goto L30;
        if (r20 < 0) goto L30;
    L17:
        if (r21 < 0) goto L30;
        if (r21 >= 12) goto L30;
        if (r22 < 0) goto L30;
        if (r0 == null) goto L23;
        decodeYUV(r0.getPlanes(), this.yuvImage.getOffsets(), this.yuvImage.getStrides(), this.yuvImage.getSubsamp(), r15, r16, r17, this.yuvImage.getWidth(), r19, this.yuvImage.getHeight(), r21, r22);
        return;
    L23:
        if (r16 > 0) goto L27;
        if (r17 > 0) goto L27;
        decompress(r1, this.jpegBufSize, r15, r18, r19, r20, r21, r22);
        return;
    L27:
        decompress(r1, this.jpegBufSize, r15, r16, r17, r18, r19, r20, r21, r22);
        return;
    L30:
        throw new IllegalArgumentException("Invalid argument in decompress()");
    L5:
        if (this.yuvImage != null) goto L9;
        throw new IllegalStateException("No JPEG image is associated with this instance");
    }

    public void decompress(int[] r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22) throws TJException {
        byte[] r1 = this.jpegBuf;
        if (r1 == null) goto L5;
    L9:
        if (r15 == null) goto L26;
        if (r16 < 0) goto L26;
        if (r17 < 0) goto L26;
        if (r19 < 0) goto L26;
        YUVImage r0 = this.yuvImage;
        if (r0 == null) goto L17;
        if (r18 < 0) goto L26;
        if (r20 < 0) goto L26;
    L17:
        if (r21 < 0) goto L26;
        if (r21 >= 12) goto L26;
        if (r22 < 0) goto L26;
        if (r0 == null) goto L23;
        decodeYUV(r0.getPlanes(), this.yuvImage.getOffsets(), this.yuvImage.getStrides(), this.yuvImage.getSubsamp(), r15, r16, r17, this.yuvImage.getWidth(), r19, this.yuvImage.getHeight(), r21, r22);
        return;
    L23:
        decompress(r1, this.jpegBufSize, r15, r16, r17, r18, r19, r20, r21, r22);
        return;
    L26:
        throw new IllegalArgumentException("Invalid argument in decompress()");
    L5:
        if (this.yuvImage != null) goto L9;
        throw new IllegalStateException("No JPEG image is associated with this instance");
    }

    public byte[] decompress(int r11, int r12, int r13, int r14, int r15) throws TJException {
        if (r12 < 0) goto L17;
        if (this.yuvImage != null) goto L7;
        if (r11 < 0) goto L17;
        if (r13 < 0) goto L17;
    L7:
        if (r14 < 0) goto L17;
        if (r14 >= 12) goto L17;
        if (r15 < 0) goto L17;
        int r0 = TJ.getPixelSize(r14);
        int r1 = getScaledWidth(r11, r13);
        int r2 = getScaledHeight(r11, r13);
        if (r12 != 0) goto L14;
        r12 = r1 * r0;
    L14:
        int r6 = r12;
        byte[] r16 = new byte[r2 * r6];
        decompress(r16, r11, r6, r13, r14, r15);
        return r16;
    L17:
        throw new IllegalArgumentException("Invalid argument in decompress()");
    }

    public YUVImage decompressToYUV(int r3, int r4, int r5, int r6) throws TJException {
        if (r6 < 0) goto L22;
        if (this.jpegWidth < 1) goto L20;
        if (this.jpegHeight < 1) goto L20;
        int r0 = this.jpegSubsamp;
        if (r0 < 0) goto L20;
        if (r0 >= 6) goto L18;
        if (this.yuvImage != null) goto L16;
        YUVImage r7 = new YUVImage(getScaledWidth(r3, r5), r4, getScaledHeight(r3, r5), this.jpegSubsamp);
        decompressToYUV(r7, r6);
        return r7;
    L16:
        throw new IllegalStateException("Source image is the wrong type");
    L18:
        throw new IllegalStateException("JPEG header information is invalid");
    L20:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    L22:
        throw new IllegalArgumentException("Invalid argument in decompressToYUV()");
    }

    public YUVImage decompressToYUV(int r3, int[] r4, int r5, int r6) throws TJException {
        if (r6 < 0) goto L22;
        if (this.jpegWidth < 1) goto L20;
        if (this.jpegHeight < 1) goto L20;
        int r7 = this.jpegSubsamp;
        if (r7 < 0) goto L20;
        if (r7 >= 6) goto L18;
        if (this.yuvImage != null) goto L16;
        YUVImage r8 = new YUVImage(getScaledWidth(r3, r5), null, getScaledHeight(r3, r5), this.jpegSubsamp);
        decompressToYUV(r8, r6);
        return r8;
    L16:
        throw new IllegalStateException("Source image is the wrong type");
    L18:
        throw new IllegalStateException("JPEG header information is invalid");
    L20:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    L22:
        throw new IllegalArgumentException("Invalid argument in decompressToYUV()");
    }

    public void decompressToYUV(YUVImage r12, int r13) throws TJException {
        if (this.jpegBuf == null) goto L21;
        if (r12 == null) goto L19;
        if (r13 < 0) goto L19;
        int r0 = getScaledWidth(r12.getWidth(), r12.getHeight());
        int r1 = getScaledHeight(r12.getWidth(), r12.getHeight());
        if (r0 != r12.getWidth()) goto L17;
        if (r1 != r12.getHeight()) goto L17;
        if (this.jpegSubsamp != r12.getSubsamp()) goto L15;
        decompressToYUV(this.jpegBuf, this.jpegBufSize, r12.getPlanes(), r12.getOffsets(), r12.getWidth(), r12.getStrides(), r12.getHeight(), r13);
        return;
    L15:
        throw new IllegalArgumentException("YUVImage subsampling level does not match that of the JPEG image");
    L17:
        throw new IllegalArgumentException("YUVImage dimensions do not match one of the scaled image sizes that TurboJPEG is capable of generating.");
    L19:
        throw new IllegalArgumentException("Invalid argument in decompressToYUV()");
    L21:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    }

    @Deprecated
    public void decompressToYUV(byte[] r8, int r9) throws TJException {
        decompressToYUV(new YUVImage(r8, this.jpegWidth, 4, this.jpegHeight, this.jpegSubsamp), r9);
    }

    @Deprecated
    public byte[] decompressToYUV(int r6) throws TJException {
        YUVImage r0 = new YUVImage(this.jpegWidth, 4, this.jpegHeight, this.jpegSubsamp);
        decompressToYUV(r0, r6);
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

    public int getColorspace() {
        if (this.yuvImage == null) goto L6;
        return 1;
    L6:
        int r0 = this.jpegColorspace;
        if (r0 < 0) goto L14;
        if (r0 >= 5) goto L12;
        return r0;
    L12:
        throw new IllegalStateException("JPEG header information is invalid");
    L14:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    }

    public int getHeight() {
        YUVImage r0 = this.yuvImage;
        if (r0 != null) goto L5;
        int r1 = this.jpegHeight;
        if (r1 < 1) goto L10;
        return r1;
    L10:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    L5:
        return r0.getHeight();
    }

    public byte[] getJPEGBuf() {
        byte[] r0 = this.jpegBuf;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    }

    public int getJPEGSize() {
        int r0 = this.jpegBufSize;
        if (r0 < 1) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    }

    public int getScaledHeight(int r6, int r7) {
        if (this.jpegWidth < 1) goto L29;
        if (this.jpegHeight < 1) goto L29;
        if (r6 < 0) goto L27;
        if (r7 < 0) goto L27;
        TJScalingFactor[] r0 = TJ.getScalingFactors();
        if (r6 != 0) goto L11;
        r6 = this.jpegWidth;
    L11:
        if (r7 != 0) goto L13;
        r7 = this.jpegHeight;
    L13:
        int r1 = this.jpegWidth;
        int r2 = this.jpegHeight;
        int r3 = 0;
    L15:
        if (r3 >= r0.length) goto L21;
        r1 = r0[r3].getScaled(this.jpegWidth);
        r2 = r0[r3].getScaled(this.jpegHeight);
        if (r1 > r6) goto L20;
        if (r2 <= r7) goto L21;
    L20:
        r3 = r3 + 1;
    L21:
        if (r1 > r6) goto L25;
        if (r2 > r7) goto L25;
        return r2;
    L25:
        throw new IllegalArgumentException("Could not scale down to desired image dimensions");
    L27:
        throw new IllegalArgumentException("Invalid argument in getScaledHeight()");
    L29:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    }

    public int getScaledWidth(int r6, int r7) {
        if (this.jpegWidth < 1) goto L29;
        if (this.jpegHeight < 1) goto L29;
        if (r6 < 0) goto L27;
        if (r7 < 0) goto L27;
        TJScalingFactor[] r0 = TJ.getScalingFactors();
        if (r6 != 0) goto L11;
        r6 = this.jpegWidth;
    L11:
        if (r7 != 0) goto L13;
        r7 = this.jpegHeight;
    L13:
        int r1 = this.jpegWidth;
        int r2 = this.jpegHeight;
        int r3 = 0;
    L15:
        if (r3 >= r0.length) goto L21;
        r1 = r0[r3].getScaled(this.jpegWidth);
        r2 = r0[r3].getScaled(this.jpegHeight);
        if (r1 > r6) goto L20;
        if (r2 <= r7) goto L21;
    L20:
        r3 = r3 + 1;
    L21:
        if (r1 > r6) goto L25;
        if (r2 > r7) goto L25;
        return r1;
    L25:
        throw new IllegalArgumentException("Could not scale down to desired image dimensions");
    L27:
        throw new IllegalArgumentException("Invalid argument in getScaledWidth()");
    L29:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    }

    public int getSubsamp() {
        YUVImage r0 = this.yuvImage;
        if (r0 != null) goto L5;
        int r1 = this.jpegSubsamp;
        if (r1 < 0) goto L14;
        if (r1 >= 6) goto L12;
        return r1;
    L12:
        throw new IllegalStateException("JPEG header information is invalid");
    L14:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    L5:
        return r0.getSubsamp();
    }

    public int getWidth() {
        YUVImage r0 = this.yuvImage;
        if (r0 != null) goto L5;
        int r1 = this.jpegWidth;
        if (r1 < 1) goto L10;
        return r1;
    L10:
        throw new IllegalStateException("No JPEG image is associated with this instance");
    L5:
        return r0.getWidth();
    }

    @Deprecated
    public void setJPEGImage(byte[] r1, int r2) throws TJException {
        setSourceImage(r1, r2);
    }

    public void setSourceImage(YUVImage r2) {
        if (r2 == null) goto L6;
        this.yuvImage = r2;
        this.jpegBuf = null;
        this.jpegBufSize = 0;
        return;
    L6:
        throw new IllegalArgumentException("Invalid argument in setSourceImage()");
    }

    public void setSourceImage(byte[] r2, int r3) throws TJException {
        if (r2 == null) goto L8;
        if (r3 < 1) goto L8;
        this.jpegBuf = r2;
        this.jpegBufSize = r3;
        decompressHeader(r2, r3);
        this.yuvImage = null;
        return;
    L8:
        throw new IllegalArgumentException("Invalid argument in setSourceImage()");
    }
}
