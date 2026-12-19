package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface ImageHeaderParser {

    public static final enum ImageType extends Enum<ImageType> {
        private static final /* synthetic */ ImageType[] $VALUES = null;
        public static final ImageType ANIMATED_WEBP = null;
        public static final ImageType AVIF = null;
        public static final ImageType GIF = null;
        public static final ImageType HEIF = null;
        public static final ImageType JPEG = null;
        public static final ImageType PNG = null;
        public static final ImageType PNG_A = null;
        public static final ImageType RAW = null;
        public static final ImageType UNKNOWN = null;
        public static final ImageType VIDEO = null;
        public static final ImageType WEBP = null;
        public static final ImageType WEBP_A = null;
        private final boolean hasAlpha;

        static {
            ImageType r0 = new ImageType("GIF", 0, true);
            GIF = r0;
            ImageType r1 = new ImageType("JPEG", 1, false);
            JPEG = r1;
            ImageType r4 = new ImageType("RAW", 2, false);
            RAW = r4;
            ImageType r5 = new ImageType("PNG_A", 3, true);
            PNG_A = r5;
            ImageType r7 = new ImageType("PNG", 4, false);
            PNG = r7;
            ImageType r9 = new ImageType("WEBP_A", 5, true);
            WEBP_A = r9;
            ImageType r11 = new ImageType("WEBP", 6, false);
            WEBP = r11;
            ImageType r13 = new ImageType("ANIMATED_WEBP", 7, true);
            ANIMATED_WEBP = r13;
            ImageType r15 = new ImageType("AVIF", 8, true);
            AVIF = r15;
            ImageType r14 = new ImageType("HEIF", 9, true);
            HEIF = r14;
            ImageType r12 = new ImageType("VIDEO", 10, false);
            VIDEO = r12;
            ImageType r10 = new ImageType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 11, false);
            UNKNOWN = r10;
            $VALUES = new ImageType[]{r0, r1, r4, r5, r7, r9, r11, r13, r15, r14, r12, r10};
        }

        private ImageType(String r1, int r2, boolean r3) {
            super(r1, r2);
            this.hasAlpha = r3;
        }

        public static ImageType valueOf(String r1) {
            return (ImageType) Enum.valueOf(ImageType.class, r1);
        }

        public static ImageType[] values() {
            return (ImageType[]) $VALUES.clone();
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean isWebp() {
            int r0 = a.a[ordinal()];
            if (r0 != 1) goto L5;
        L10:
            return true;
        L5:
            if (r0 == 2) goto L10;
            if (r0 == 3) goto L10;
            return false;
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImageType.values().length];
            a = r0;
            r0[ImageType.WEBP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[ImageType.WEBP_A.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[ImageType.ANIMATED_WEBP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    int a(@NonNull ByteBuffer r1, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r2) throws IOException;

    @NonNull
    ImageType b(@NonNull InputStream r1) throws IOException;

    int c(@NonNull InputStream r1, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r2) throws IOException;

    @NonNull
    ImageType d(@NonNull ByteBuffer r1) throws IOException;
}
