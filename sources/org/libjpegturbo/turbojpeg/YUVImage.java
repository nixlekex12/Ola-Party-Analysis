package org.libjpegturbo.turbojpeg;

/* JADX INFO: loaded from: classes12.dex */
public class YUVImage {
    protected long handle;
    protected int yuvHeight;
    protected int[] yuvOffsets;
    protected int yuvPad;
    protected byte[][] yuvPlanes;
    protected int[] yuvStrides;
    protected int yuvSubsamp;
    protected int yuvWidth;

    public YUVImage(int r8, int r9, int r10, int r11) {
        this.yuvPlanes = null;
        this.yuvSubsamp = -1;
        setBuf(new byte[TJ.bufSizeYUV(r8, r9, r10, r11)], r8, r9, r10, r11);
    }

    public YUVImage(int r10, int[] r11, int r12, int r13) {
        this.yuvPlanes = null;
        this.yuvSubsamp = -1;
        setBuf(null, null, r10, r11, r12, r13, true);
    }

    public YUVImage(byte[] r2, int r3, int r4, int r5, int r6) {
        this.yuvPlanes = null;
        this.yuvSubsamp = -1;
        setBuf(r2, r3, r4, r5, r6);
    }

    public YUVImage(byte[][] r10, int[] r11, int r12, int[] r13, int r14, int r15) {
        this.yuvPlanes = null;
        this.yuvSubsamp = -1;
        setBuf(r10, r11, r12, r13, r14, r15, false);
    }

    private static int pad(int r0, int r1) {
        return ((r0 + r1) - 1) & (~(r1 - 1));
    }

    private void setBuf(byte[][] r9, int[] r10, int r11, int[] r12, int r13, int r14, boolean r15) {
        if (r9 != null) goto L5;
        if (r15 == true) goto L5;
    L65:
        throw new IllegalArgumentException("Invalid argument in YUVImage::setBuf()");
    L5:
        int r1 = 1;
        if (r11 < 1) goto L65;
        if (r13 < 1) goto L65;
        if (r14 < 0) goto L65;
        if (r14 >= 6) goto L65;
        if (r14 == 3) goto L15;
        r1 = 3;
    L15:
        if (r9 != null) goto L17;
    L18:
        if (r10 != null) goto L20;
    L21:
        if (r12 != null) goto L23;
    L27:
        if (r9 != null) goto L29;
        r9 = new byte[r1][];
    L29:
        if (r10 != null) goto L31;
        r10 = new int[r1];
    L31:
        if (r12 != null) goto L33;
        r12 = new int[r1];
    L33:
        int r2 = 0;
    L34:
        if (r2 >= r1) goto L62;
        int r3 = TJ.planeWidth(r2, r11, r14);
        int r4 = TJ.planeHeight(r2, r13, r14);
        int r5 = TJ.planeSizeYUV(r2, r11, r12[r2], r13, r14);
        if (r12[r2] != 0) goto L38;
        r12[r2] = r3;
    L38:
        if (r15 == false) goto L44;
        int r6 = r12[r2];
        if (r6 < r3) goto L43;
        r9[r2] = new byte[r6 * r4];
        goto L44
    L43:
        throw new IllegalArgumentException("Stride must be >= plane width when allocating a new YUV image");
    L44:
        byte[] r7 = r9[r2];
        if (r7 == null) goto L61;
        int r8 = r10[r2];
        if (r8 < 0) goto L61;
        if (r12[r2] >= 0) goto L56;
        if (((r8 - r5) + r3) >= 0) goto L56;
        throw new IllegalArgumentException("Stride for plane " + r2 + " would cause memory to be accessed below plane boundary");
    L56:
        if (r7.length < (r8 + r5)) goto L59;
        r2 = r2 + 1;
        goto L34
    L59:
        throw new IllegalArgumentException("Image plane " + r2 + " is not large enough");
    L61:
        throw new IllegalArgumentException("Invalid argument in YUVImage::setBuf()");
    L62:
        this.yuvPlanes = r9;
        this.yuvOffsets = r10;
        this.yuvWidth = r11;
        this.yuvStrides = r12;
        this.yuvHeight = r13;
        this.yuvSubsamp = r14;
        return;
    L23:
        if (r12.length == r1) goto L27;
    L26:
        throw new IllegalArgumentException("YUVImage::setBuf(): planes, offsets, or strides array is the wrong size");
    L20:
        if (r10.length != r1) goto L26;
    L17:
        if (r9.length != r1) goto L26;
        goto L18
    }

    public byte[] getBuf() {
        if (this.yuvPlanes == null) goto L21;
        int r0 = this.yuvSubsamp;
        if (r0 < 0) goto L21;
        if (r0 >= 6) goto L21;
        int r1 = 3;
        int r2 = 1;
        if (r0 != 3) goto L12;
        r1 = 1;
    L12:
        if (r2 >= r1) goto L19;
        byte[][] r3 = this.yuvPlanes;
        if (r3[r2] != r3[0]) goto L17;
        r2 = r2 + 1;
        goto L12
    L17:
        throw new IllegalStateException("Image is not stored in a unified buffer");
    L19:
        return this.yuvPlanes[0];
    L21:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public int getHeight() {
        int r0 = this.yuvHeight;
        if (r0 < 1) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public int[] getOffsets() {
        int[] r0 = this.yuvOffsets;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public int getPad() {
        if (this.yuvPlanes == null) goto L12;
        int r0 = this.yuvPad;
        if (r0 < 1) goto L10;
        if (((r0 - 1) & r0) != 0) goto L10;
        return r0;
    L10:
        throw new IllegalStateException("Image is not stored in a unified buffer");
    L12:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public byte[][] getPlanes() {
        byte[][] r0 = this.yuvPlanes;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public int getSize() {
        if (this.yuvPlanes == null) goto L24;
        int r0 = this.yuvSubsamp;
        if (r0 < 0) goto L24;
        if (r0 >= 6) goto L24;
        int r1 = 3;
        int r2 = 1;
        if (r0 != 3) goto L12;
        r1 = 1;
    L12:
        if (this.yuvPad < 1) goto L22;
    L13:
        if (r2 >= r1) goto L20;
        byte[][] r3 = this.yuvPlanes;
        if (r3[r2] != r3[0]) goto L18;
        r2 = r2 + 1;
        goto L13
    L18:
        throw new IllegalStateException("Image is not stored in a unified buffer");
    L20:
        return TJ.bufSizeYUV(this.yuvWidth, this.yuvPad, this.yuvHeight, this.yuvSubsamp);
    L22:
        throw new IllegalStateException("Image is not stored in a unified buffer");
    L24:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public int[] getStrides() {
        int[] r0 = this.yuvStrides;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public int getSubsamp() {
        int r0 = this.yuvSubsamp;
        if (r0 < 0) goto L8;
        if (r0 >= 6) goto L8;
        return r0;
    L8:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public int getWidth() {
        int r0 = this.yuvWidth;
        if (r0 < 1) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No image data is associated with this instance");
    }

    public void setBuf(byte[] r11, int r12, int r13, int r14, int r15) {
        if (r11 == null) goto L26;
        if (r12 < 1) goto L26;
        if (r13 < 1) goto L26;
        if (((r13 - 1) & r13) != 0) goto L26;
        if (r14 < 1) goto L26;
        if (r15 < 0) goto L26;
        if (r15 >= 6) goto L26;
        if (r11.length < TJ.bufSizeYUV(r12, r13, r14, r15)) goto L24;
        if (r15 != 3) goto L17;
        int r2 = 1;
    L18:
        byte[][] r4 = new byte[r2][];
        int[] r7 = new int[r2];
        int[] r5 = new int[r2];
        r4[0] = r11;
        r7[0] = pad(TJ.planeWidth(0, r12, r15), r13);
        if (r15 == 3) goto L21;
        int r1 = pad(TJ.planeWidth(1, r12, r15), r13);
        r7[2] = r1;
        r7[1] = r1;
        r4[2] = r11;
        r4[1] = r11;
        int r16 = r5[0] + (r7[0] * TJ.planeHeight(0, r14, r15));
        r5[1] = r16;
        r5[2] = r16 + (r7[1] * TJ.planeHeight(1, r14, r15));
    L21:
        this.yuvPad = r13;
        setBuf(r4, r5, r12, r7, r14, r15);
        return;
    L17:
        r2 = 3;
        goto L18
    L24:
        throw new IllegalArgumentException("YUV image buffer is not large enough");
    L26:
        throw new IllegalArgumentException("Invalid argument in YUVImage::setBuf()");
    }

    public void setBuf(byte[][] r9, int[] r10, int r11, int[] r12, int r13, int r14) {
        setBuf(r9, r10, r11, r12, r13, r14, false);
    }
}
