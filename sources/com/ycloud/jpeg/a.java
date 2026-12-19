package com.ycloud.jpeg;

import com.ycloud.toolbox.log.c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.libjpegturbo.turbojpeg.TJDecompressor;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    static final String[] f = null;
    static final String[] g = null;
    private AtomicBoolean a;
    private boolean b;
    private byte[] c;
    private int d;
    private int e;

    static {
        f = new String[]{"4:4:4", "4:2:2", "4:2:0", "Grayscale", "4:4:0", "4:1:1"};
        g = new String[]{"RGB", "YCbCr", "GRAY", "CMYK", "YCCK"};
    }

    public a() {
        this.a = new AtomicBoolean(false);
        this.b = true;
        System.setProperty("turbojpeg.optimize", "1");
    }

    static a b(InputStream r5, boolean r6) {
        int r2 = r5.available();     // Catch: Exception -> L13
        if (r2 >= 1) goto L6;
        return null;
    L6:
        byte[] r3 = new byte[r2];     // Catch: Exception -> L13
        if (r5.read(r3) == r2) goto L9;
        c.e("YYJpeg", " Read size form stream not the same as available size.");     // Catch: Exception -> L13
    L9:
        r5.close();     // Catch: Exception -> L13
        a r7 = new a();     // Catch: Exception -> L13
        if (r7.f(r3, r6) == true) goto L12;
        return null;
    L12:
        return r7;
    L13:
        e = move-exception;
        c.e("YYJpeg", "Exception: " + e.getMessage());
        return null;
    }

    private boolean f(byte[] r11, boolean r12) {
        TJDecompressor r1 = null;
        boolean r2 = false;
        this.c = null;     // Catch: Exception -> L14
        TJDecompressor r9 = new TJDecompressor(r11);     // Catch: Exception -> L14
        this.d = r9.getWidth();     // Catch: Exception -> L12
        this.e = r9.getHeight();     // Catch: Exception -> L12
        c.l("YYJpeg", "Input Image (jpg):  " + this.d + " x " + this.e + " pixels, " + f[r9.getSubsamp()] + " subsampling, " + g[r9.getColorspace()]);     // Catch: Exception -> L12
        if (r12 == true) goto L8;
        this.c = r9.decompress(this.d, 0, this.e, 7, 0);     // Catch: Exception -> L12
    L8:
        if (this.c == null) goto L10;
        r2 = true;
    L16:
        if (r9 != null) goto L22;
    L21:
        return r2;
    L22:
        r9.close();     // Catch: Exception -> L19
    L19:
        e = move-exception;
        c.e("YYJpeg", "Exception : " + e.getMessage());
        goto L21
    L10:
        c.e("YYJpeg", "tjd.decompress failed ~!");     // Catch: Exception -> L12
    L12:
        e = e;
        r1 = r9;
    L15:
        c.e("YYJpeg", "Exception: " + e.getMessage());
        r9 = r1;
    L14:
        e = e;
        goto L15
    }

    public void a(ByteBuffer r4) {
        if (this.a.get() == true) goto L15;
        if (this.c == null) goto L13;
        int r0 = r4.capacity();
        byte[] r1 = this.c;
        if (r0 < r1.length) goto L11;
        System.arraycopy(r1, 0, r4.array(), 0, this.c.length);
        return;
    L11:
        throw new IllegalArgumentException("Buffer not large enough for pixels");
    L13:
        throw new IllegalArgumentException("this method can only be use by a YYJpeg object get from YYJpegFactory.decodeFile()");
    L15:
        throw new IllegalStateException("Use YYJpeg object after it recycled !");
    }

    public int c() {
        if (this.a.get() == false) goto L6;
        c.e("YYJpeg", "Called getHeight() on a recycle()'d YYJpeg! This is undefined behavior!");
    L6:
        return this.e;
    }

    public int d() {
        if (this.a.get() == false) goto L6;
        c.e("YYJpeg", "Called getWidth() on a recycle()'d YYJpeg! This is undefined behavior!");
    L6:
        return this.d;
    }

    public void e() {
        if (this.c == null) goto L5;
        this.c = null;
    L5:
        this.a.set(true);
    }
}
