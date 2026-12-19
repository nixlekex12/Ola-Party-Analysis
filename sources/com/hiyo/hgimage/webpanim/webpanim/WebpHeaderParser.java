package com.hiyo.hgimage.webpanim.webpanim;

import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import com.bumptech.glide.util.l;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class WebpHeaderParser {
    public static final boolean a = false;

    public static final enum WebpImageType extends Enum<WebpImageType> {
        private static final /* synthetic */ WebpImageType[] $VALUES = null;
        public static final WebpImageType NONE_WEBP = null;
        public static final WebpImageType WEBP_EXTENDED = null;
        public static final WebpImageType WEBP_EXTENDED_ANIMATED = null;
        public static final WebpImageType WEBP_EXTENDED_WITH_ALPHA = null;
        public static final WebpImageType WEBP_LOSSLESS = null;
        public static final WebpImageType WEBP_LOSSLESS_WITH_ALPHA = null;
        public static final WebpImageType WEBP_SIMPLE = null;
        private final boolean hasAlpha;
        private final boolean hasAnimation;

        static {
            WebpImageType r0 = new WebpImageType("WEBP_SIMPLE", 0, false, false);
            WEBP_SIMPLE = r0;
            WebpImageType r1 = new WebpImageType("WEBP_LOSSLESS", 1, false, false);
            WEBP_LOSSLESS = r1;
            WebpImageType r3 = new WebpImageType("WEBP_LOSSLESS_WITH_ALPHA", 2, true, false);
            WEBP_LOSSLESS_WITH_ALPHA = r3;
            WebpImageType r5 = new WebpImageType("WEBP_EXTENDED", 3, false, false);
            WEBP_EXTENDED = r5;
            WebpImageType r7 = new WebpImageType("WEBP_EXTENDED_WITH_ALPHA", 4, true, false);
            WEBP_EXTENDED_WITH_ALPHA = r7;
            WebpImageType r9 = new WebpImageType("WEBP_EXTENDED_ANIMATED", 5, false, true);
            WEBP_EXTENDED_ANIMATED = r9;
            WebpImageType r11 = new WebpImageType("NONE_WEBP", 6, false, false);
            NONE_WEBP = r11;
            $VALUES = new WebpImageType[]{r0, r1, r3, r5, r7, r9, r11};
        }

        private WebpImageType(String r1, int r2, boolean r3, boolean r4) {
            super(r1, r2);
            this.hasAlpha = r3;
            this.hasAnimation = r4;
        }

        public static WebpImageType valueOf(String r1) {
            return (WebpImageType) Enum.valueOf(WebpImageType.class, r1);
        }

        public static WebpImageType[] values() {
            return (WebpImageType[]) $VALUES.clone();
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean hasAnimation() {
            return this.hasAnimation;
        }
    }

    private static final class a implements c {
        private final byte[] a;
        private final int b;
        private final int c;
        private int d;

        a(byte[] r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r2;
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
        public int a() throws IOException {
            return ((b() << 8) & 65280) | (b() & 255);
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
        public int b() throws IOException {
            int r0 = this.d;
            if (r0 < (this.b + this.c)) goto L6;
            return -1;
        L6:
            byte[] r1 = this.a;
            this.d = r0 + 1;
            return r1[r0];
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
        public long skip(long r3) throws IOException {
            int r4 = (int) Math.min((this.b + this.c) - this.d, r3);
            this.d += r4;
            return r4;
        }
    }

    private static final class b implements c {
        private final ByteBuffer a;

        b(ByteBuffer r2) {
            this.a = r2;
            r2.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
        public int a() throws IOException {
            return ((b() << 8) & 65280) | (b() & 255);
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
        public int b() throws IOException {
            if (this.a.remaining() >= 1) goto L7;
            return -1;
        L7:
            return this.a.get();
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
        public long skip(long r3) throws IOException {
            int r4 = (int) Math.min(this.a.remaining(), r3);
            ByteBuffer r5 = this.a;
            r5.position(r5.position() + r4);
            return r4;
        }
    }

    private interface c {
        int a() throws IOException;

        int b() throws IOException;

        long skip(long r1) throws IOException;
    }

    private static final class d implements c {
        private final InputStream a;

        d(InputStream r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
        public int a() throws IOException {
            return ((this.a.read() << 8) & 65280) | (this.a.read() & 255);
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
        public int b() throws IOException {
            return this.a.read();
        }

        @Override // com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser.c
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
        a = f();
    }

    private static WebpImageType a(c r6) throws IOException {
        if ((((r6.a() << 16) & (-65536)) | (r6.a() & 65535)) != 1380533830) goto L5;
        r6.skip(4);
        if ((((r6.a() << 16) & (-65536)) | (r6.a() & 65535)) != 1464156752) goto L9;
        int r0 = ((r6.a() << 16) & (-65536)) | (r6.a() & 65535);
        if (r0 != 1448097824) goto L15;
        return WebpImageType.WEBP_SIMPLE;
    L15:
        if (r0 != 1448097868) goto L22;
        r6.skip(4);
        if ((r6.b() & 8) == 0) goto L20;
        return WebpImageType.WEBP_LOSSLESS_WITH_ALPHA;
    L20:
        return WebpImageType.WEBP_LOSSLESS;
    L22:
        if (r0 != 1448097880) goto L34;
        r6.skip(4);
        int r7 = r6.b();
        if ((r7 & 2) == 0) goto L28;
        return WebpImageType.WEBP_EXTENDED_ANIMATED;
    L28:
        if ((r7 & 16) == 0) goto L32;
        return WebpImageType.WEBP_EXTENDED_WITH_ALPHA;
    L32:
        return WebpImageType.WEBP_EXTENDED;
    L34:
        return WebpImageType.NONE_WEBP;
    L9:
        return WebpImageType.NONE_WEBP;
    L5:
        return WebpImageType.NONE_WEBP;
    }

    public static WebpImageType b(InputStream r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2) throws IOException {
        if (r1 != null) goto L6;
        return WebpImageType.NONE_WEBP;
    L6:
        if (r1.markSupported() == true) goto L8;
        r1 = new RecyclableBufferedInputStream(r1, r2);
    L8:
        r1.mark(21);
        WebpImageType r3 = a(new d((InputStream) l.d(r1)));     // Catch: Throwable -> L12
        r1.reset();
        return r3;
    L12:
        th = move-exception;
        r1.reset();
        throw th;
    }

    public static WebpImageType c(ByteBuffer r1) throws IOException {
        if (r1 != null) goto L6;
        return WebpImageType.NONE_WEBP;
    L6:
        return a(new b((ByteBuffer) l.d(r1)));
    }

    public static WebpImageType d(byte[] r1, int r2, int r3) throws IOException {
        return a(new a(r1, r2, r3));
    }

    public static boolean e(WebpImageType r1) {
        if (r1 != WebpImageType.WEBP_EXTENDED_ANIMATED) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean f() {
        return true;
    }

    public static boolean g(WebpImageType r1) {
        if (r1 != WebpImageType.WEBP_SIMPLE) goto L5;
    L14:
        return true;
    L5:
        if (r1 == WebpImageType.WEBP_LOSSLESS) goto L14;
        if (r1 == WebpImageType.WEBP_LOSSLESS_WITH_ALPHA) goto L14;
        if (r1 == WebpImageType.WEBP_EXTENDED) goto L14;
        if (r1 == WebpImageType.WEBP_EXTENDED_WITH_ALPHA) goto L14;
        return false;
    }
}
