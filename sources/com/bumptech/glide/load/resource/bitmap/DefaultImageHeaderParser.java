package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class DefaultImageHeaderParser implements ImageHeaderParser {
    static final byte[] a = null;
    private static final int[] b = null;

    protected interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a() throws IOException;

        int b(byte[] r1, int r2) throws IOException;

        short c() throws IOException;

        long skip(long r1) throws IOException;
    }

    private static final class a implements Reader {
        private final ByteBuffer a;

        a(ByteBuffer r2) {
            this.a = r2;
            r2.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() throws Reader.EndOfFileException {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int b(byte[] r3, int r4) {
            int r5 = Math.min(r4, this.a.remaining());
            if (r5 != 0) goto L6;
            return -1;
        L6:
            this.a.get(r3, 0, r5);
            return r5;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short c() throws Reader.EndOfFileException {
            if (this.a.remaining() < 1) goto L7;
            return (short) (this.a.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        L7:
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long r3) {
            int r4 = (int) Math.min(this.a.remaining(), r3);
            ByteBuffer r5 = this.a;
            r5.position(r5.position() + r4);
            return r4;
        }
    }

    private static final class b {
        private final ByteBuffer a;

        b(byte[] r2, int r3) {
            this.a = (ByteBuffer) ByteBuffer.wrap(r2).order(ByteOrder.BIG_ENDIAN).limit(r3);
        }

        private boolean c(int r2, int r3) {
            if ((this.a.remaining() - r2) < r3) goto L5;
            return true;
        L5:
            return false;
        }

        short a(int r2) {
            if (c(r2, 2) == true) goto L7;
            return -1;
        L7:
            return this.a.getShort(r2);
        }

        int b(int r2) {
            if (c(r2, 4) == true) goto L7;
            return -1;
        L7:
            return this.a.getInt(r2);
        }

        int d() {
            return this.a.remaining();
        }

        void e(ByteOrder r2) {
            this.a.order(r2);
        }
    }

    private static final class c implements Reader {
        private final InputStream a;

        c(InputStream r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() throws IOException {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int b(byte[] r5, int r6) throws IOException {
            int r0 = 0;
            int r1 = 0;
        L4:
            if (r0 >= r6) goto L8;
            r1 = this.a.read(r5, r0, r6 - r0);
            if (r1 == (-1)) goto L8;
            r0 = r0 + r1;
        L8:
            if (r0 != 0) goto L13;
            if (r1 != (-1)) goto L13;
            throw new Reader.EndOfFileException();
        L13:
            return r0;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short c() throws IOException {
            int r0 = this.a.read();
            if (r0 == (-1)) goto L7;
            return (short) r0;
        L7:
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long r8) throws IOException {
            if (r8 >= 0) goto L5;
            return 0;
        L5:
            long r2 = r8;
        L7:
            if (r2 <= 0) goto L16;
            long r4 = this.a.skip(r2);
            if (r4 > 0) goto L10;
            if (this.a.read() == (-1)) goto L16;
            r4 = 1;
        L10:
            r2 = r2 - r4;
        L16:
            return r8 - r2;
        }
    }

    static {
        a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
        b = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    }

    public DefaultImageHeaderParser() {
    }

    private static int e(int r0, int r1) {
        return (r0 + 2) + (r1 * 12);
    }

    private int f(Reader r5, com.bumptech.glide.load.engine.bitmap_recycle.b r6) throws IOException {
    L19:
        return -1;
    L5:
        if (h(r5.a()) == true) goto L8;
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);     // Catch: Reader.EndOfFileException -> L19
        return -1;
    L8:
        int r1 = j(r5);     // Catch: Reader.EndOfFileException -> L19
        if (r1 != (-1)) goto L12;
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);     // Catch: Reader.EndOfFileException -> L19
        return -1;
    L12:
        byte[] r2 = (byte[]) r6.d(r1, byte[].class);     // Catch: Reader.EndOfFileException -> L19
        int r7 = l(r5, r2, r1);     // Catch: Throwable -> L16
        r6.put(r2);     // Catch: Reader.EndOfFileException -> L19
        return r7;
    L16:
        th = move-exception;
        r6.put(r2);     // Catch: Reader.EndOfFileException -> L19
        throw th;     // Catch: Reader.EndOfFileException -> L19
    }

    private static boolean h(int r2) {
        if ((r2 & 65496) != 65496) goto L5;
    L10:
        return true;
    L5:
        if (r2 == 19789) goto L10;
        if (r2 == 18761) goto L10;
        return false;
    }

    private boolean i(byte[] r5, int r6) {
        if (r5 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == false) goto L17;
        int r1 = 0;
    L10:
        byte[] r2 = a;
        if (r1 >= r2.length) goto L17;
        if (r5[r1] != r2[r1]) goto L20;
        r1 = r1 + 1;
        goto L10
    L20:
        return false;
    L17:
        return r7;
    L5:
        if (r6 <= a.length) goto L7;
        r7 = true;
        goto L8
    }

    private int j(Reader r9) throws IOException {
    L3:
        if (r9.c() != 255) goto L4;
        short r0 = r9.c();
        if (r0 == 218) goto L8;
        if (r0 == 217) goto L11;
        int r1 = r9.a() - 2;
        if (r0 == 225) goto L19;
        long r2 = r1;
        if (r9.skip(r2) == r2) goto L3;
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);
        return -1;
    L19:
        return r1;
    L11:
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);
        return -1;
    L8:
        return -1;
    L4:
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);
        return -1;
    }

    private static int k(b r9) {
        short r1 = r9.a(6);
        if (r1 != 18761) goto L5;
        ByteOrder r2 = ByteOrder.LITTLE_ENDIAN;
    L9:
        r9.e(r2);
        int r3 = r9.b(10) + 6;
        short r0 = r9.a(r3);
        int r4 = 0;
    L10:
        if (r4 >= r0) goto L37;
        int r5 = e(r3, r4);
        if (r9.a(r5) != 274) goto L36;
        short r6 = r9.a(r5 + 2);
        if (r6 >= 1) goto L17;
    L21:
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);
        goto L36
    L17:
        if (r6 > 12) goto L21;
        int r7 = r9.b(r5 + 4);
        if (r7 < 0) goto L21;
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);
        int r8 = r7 + b[r6];
        if (r8 > 4) goto L21;
        int r10 = r5 + 8;
        if (r10 < 0) goto L21;
        if (r10 > r9.d()) goto L21;
        if (r8 < 0) goto L21;
        if ((r8 + r10) > r9.d()) goto L21;
        return r9.a(r10);
    L36:
        r4 = r4 + 1;
        goto L10
    L37:
        return -1;
    L5:
        if (r1 == 19789) goto L7;
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);
    L7:
        r2 = ByteOrder.BIG_ENDIAN;
        goto L9
    }

    private int l(Reader r4, byte[] r5, int r6) throws IOException {
        if (r4.b(r5, r6) == r6) goto L7;
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);
        return -1;
    L7:
        if (i(r5, r6) == true) goto L9;
        com.bumptech.glide.util.m.u("DfltImageHeaderParser", 3);
        return -1;
    L9:
        return k(new b(r5, r6));
    }

    private boolean m(Reader r8, int r9) throws IOException {
        if (((r8.a() << 16) | r8.a()) == 1718909296) goto L5;
        return false;
    L5:
        int r0 = (r8.a() << 16) | r8.a();
        if (r0 != 1635150182) goto L8;
    L24:
        return true;
    L8:
        if (r0 == 1635150195) goto L24;
        r8.skip(4);
        int r10 = r9 - 16;
        if ((r10 % 4) == 0) goto L13;
        return false;
    L13:
        int r1 = 0;
    L15:
        if (r1 >= 5) goto L23;
        if (r10 <= 0) goto L23;
        int r5 = (r8.a() << 16) | r8.a();
        if (r5 == 1635150182) goto L22;
        if (r5 == 1635150195) goto L22;
        r1 = r1 + 1;
        r10 = r10 - 4;
    L22:
        return true;
    L23:
        return false;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(@NonNull ByteBuffer r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) throws IOException {
        return f(new a((ByteBuffer) com.bumptech.glide.util.l.d(r2)), (com.bumptech.glide.load.engine.bitmap_recycle.b) com.bumptech.glide.util.l.d(r3));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public ImageHeaderParser.ImageType b(@NonNull InputStream r2) throws IOException {
        return g(new c((InputStream) com.bumptech.glide.util.l.d(r2)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int c(@NonNull InputStream r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) throws IOException {
        return f(new c((InputStream) com.bumptech.glide.util.l.d(r2)), (com.bumptech.glide.load.engine.bitmap_recycle.b) com.bumptech.glide.util.l.d(r3));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public ImageHeaderParser.ImageType d(@NonNull ByteBuffer r2) throws IOException {
        return g(new a((ByteBuffer) com.bumptech.glide.util.l.d(r2)));
    }

    @NonNull
    protected ImageHeaderParser.ImageType g(Reader r6) throws IOException {
        int r0 = r6.a();     // Catch: Reader.EndOfFileException -> L56
        if (r0 == 65496) goto L5;
        int r1 = (r0 << 8) | r6.c();     // Catch: Reader.EndOfFileException -> L56
        if (r1 == 4671814) goto L9;
        int r2 = (r1 << 8) | r6.c();     // Catch: Reader.EndOfFileException -> L56
        if (r2 != (-1991225785)) goto L21;
        r6.skip(21);     // Catch: Reader.EndOfFileException -> L56
        if (r6.c() < 3) goto L17;
        return ImageHeaderParser.ImageType.PNG_A;
    L17:
        return ImageHeaderParser.ImageType.PNG;
    L19:
        return ImageHeaderParser.ImageType.PNG;
    L21:
        if (r2 != 1380533830) goto L23;
        r6.skip(4);     // Catch: Reader.EndOfFileException -> L56
        if (((r6.a() << 16) | r6.a()) != 1464156752) goto L30;
        int r3 = (r6.a() << 16) | r6.a();     // Catch: Reader.EndOfFileException -> L56
        if ((r3 & (-256)) != 1448097792) goto L34;
        int r4 = r3 & 255;     // Catch: Reader.EndOfFileException -> L56
        if (r4 != 88) goto L48;
        r6.skip(4);     // Catch: Reader.EndOfFileException -> L56
        short r7 = r6.c();     // Catch: Reader.EndOfFileException -> L56
        if ((r7 & 2) == 0) goto L42;
        return ImageHeaderParser.ImageType.ANIMATED_WEBP;
    L42:
        if ((r7 & 16) == 0) goto L46;
        return ImageHeaderParser.ImageType.WEBP_A;
    L46:
        return ImageHeaderParser.ImageType.WEBP;
    L48:
        if (r4 != 76) goto L55;
        r6.skip(4);     // Catch: Reader.EndOfFileException -> L56
        if ((r6.c() & 8) == 0) goto L53;
        return ImageHeaderParser.ImageType.WEBP_A;
    L53:
        return ImageHeaderParser.ImageType.WEBP;
    L55:
        return ImageHeaderParser.ImageType.WEBP;
    L34:
        return ImageHeaderParser.ImageType.UNKNOWN;
    L30:
        return ImageHeaderParser.ImageType.UNKNOWN;
    L23:
        if (m(r6, r2) == false) goto L26;
        return ImageHeaderParser.ImageType.AVIF;
    L26:
        return ImageHeaderParser.ImageType.UNKNOWN;
    L9:
        return ImageHeaderParser.ImageType.GIF;
    L5:
        return ImageHeaderParser.ImageType.JPEG;
    L57:
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
