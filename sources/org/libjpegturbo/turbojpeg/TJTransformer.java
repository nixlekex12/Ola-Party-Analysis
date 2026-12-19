package org.libjpegturbo.turbojpeg;

/* JADX INFO: loaded from: classes12.dex */
public class TJTransformer extends TJDecompressor {
    private int[] transformedSizes;

    static {
        TJLoader.load();
    }

    public TJTransformer() throws TJException {
        init();
    }

    public TJTransformer(byte[] r2) throws TJException {
        init();
        setSourceImage(r2, r2.length);
    }

    public TJTransformer(byte[] r1, int r2) throws TJException {
        init();
        setSourceImage(r1, r2);
    }

    private native void init() throws TJException;

    private native int[] transform(byte[] r1, int r2, byte[][] r3, TJTransform[] r4, int r5) throws TJException;

    public int[] getTransformedSizes() {
        int[] r0 = this.transformedSizes;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No image has been transformed yet");
    }

    public void transform(byte[][] r7, TJTransform[] r8, int r9) throws TJException {
        byte[] r1 = this.jpegBuf;
        if (r1 == null) goto L7;
        this.transformedSizes = transform(r1, this.jpegBufSize, r7, r8, r9);
        return;
    L7:
        throw new IllegalStateException("JPEG buffer not initialized");
    }

    public TJDecompressor[] transform(TJTransform[] r8, int r9) throws TJException {
        byte[][] r0 = new byte[r8.length][];
        if (this.jpegWidth < 1) goto L24;
        if (this.jpegHeight < 1) goto L24;
        int r1 = 0;
        int r2 = 0;
    L8:
        if (r2 >= r8.length) goto L18;
        int r3 = this.jpegWidth;
        int r4 = this.jpegHeight;
        TJTransform r5 = r8[r2];
        if ((r5.options & 4) == 0) goto L17;
        int r6 = r5.width;
        if (r6 == 0) goto L14;
        r3 = r6;
    L14:
        int r7 = r5.height;
        if (r7 == 0) goto L17;
        r4 = r7;
    L17:
        r0[r2] = new byte[TJ.bufSize(r3, r4, this.jpegSubsamp)];
        r2 = r2 + 1;
        goto L8
    L18:
        TJDecompressor[] r10 = new TJDecompressor[r8.length];
        transform(r0, r8, r9);
    L20:
        if (r1 >= r8.length) goto L22;
        r10[r1] = new TJDecompressor(r0[r1], this.transformedSizes[r1]);
        r1 = r1 + 1;
        goto L20
    L22:
        return r10;
    L24:
        throw new IllegalStateException("JPEG buffer not initialized");
    }
}
