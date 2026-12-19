package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    class a implements h {
        final /* synthetic */ InputStream a;

        a(InputStream r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.b.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser r2) throws IOException {
            ImageHeaderParser.ImageType r3 = r2.b(this.a);     // Catch: Throwable -> L5
            this.a.reset();
            return r3;
        L5:
            th = move-exception;
            this.a.reset();
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.b$b, reason: collision with other inner class name */
    class C0155b implements h {
        final /* synthetic */ ByteBuffer a;

        C0155b(ByteBuffer r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.b.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser r2) throws IOException {
            ImageHeaderParser.ImageType r3 = r2.d(this.a);     // Catch: Throwable -> L5
            com.bumptech.glide.util.a.c(this.a);
            return r3;
        L5:
            th = move-exception;
            com.bumptech.glide.util.a.c(this.a);
            throw th;
        }
    }

    class c implements h {
        final /* synthetic */ ParcelFileDescriptorRewinder a;
        final /* synthetic */ com.bumptech.glide.load.engine.bitmap_recycle.b b;

        c(ParcelFileDescriptorRewinder r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.b.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser r5) throws IOException {
            RecyclableBufferedInputStream r0 = null;
            RecyclableBufferedInputStream r1 = new RecyclableBufferedInputStream(new FileInputStream(this.a.d().getFileDescriptor()), this.b);     // Catch: Throwable -> L9
            ImageHeaderParser.ImageType r6 = r5.b(r1);     // Catch: Throwable -> L7
            r1.release();
            this.a.d();
            return r6;
        L7:
            th = th;
            r0 = r1;
        L10:
            if (r0 == null) goto L12;
            r0.release();
        L12:
            this.a.d();
            throw th;
        L9:
            th = th;
            goto L10
        }
    }

    class d implements g {
        final /* synthetic */ ByteBuffer a;
        final /* synthetic */ com.bumptech.glide.load.engine.bitmap_recycle.b b;

        d(ByteBuffer r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.b.g
        public int a(ImageHeaderParser r3) throws IOException {
            int r4 = r3.a(this.a, this.b);     // Catch: Throwable -> L5
            com.bumptech.glide.util.a.c(this.a);
            return r4;
        L5:
            th = move-exception;
            com.bumptech.glide.util.a.c(this.a);
            throw th;
        }
    }

    class e implements g {
        final /* synthetic */ InputStream a;
        final /* synthetic */ com.bumptech.glide.load.engine.bitmap_recycle.b b;

        e(InputStream r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.b.g
        public int a(ImageHeaderParser r3) throws IOException {
            int r4 = r3.c(this.a, this.b);     // Catch: Throwable -> L5
            this.a.reset();
            return r4;
        L5:
            th = move-exception;
            this.a.reset();
            throw th;
        }
    }

    class f implements g {
        final /* synthetic */ ParcelFileDescriptorRewinder a;
        final /* synthetic */ com.bumptech.glide.load.engine.bitmap_recycle.b b;

        f(ParcelFileDescriptorRewinder r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.b.g
        public int a(ImageHeaderParser r5) throws IOException {
            RecyclableBufferedInputStream r0 = null;
            RecyclableBufferedInputStream r1 = new RecyclableBufferedInputStream(new FileInputStream(this.a.d().getFileDescriptor()), this.b);     // Catch: Throwable -> L9
            int r6 = r5.c(r1, this.b);     // Catch: Throwable -> L7
            r1.release();
            this.a.d();
            return r6;
        L7:
            th = th;
            r0 = r1;
        L10:
            if (r0 == null) goto L12;
            r0.release();
        L12:
            this.a.d();
            throw th;
        L9:
            th = th;
            goto L10
        }
    }

    private interface g {
        int a(ImageHeaderParser r1) throws IOException;
    }

    private interface h {
        ImageHeaderParser.ImageType a(ImageHeaderParser r1) throws IOException;
    }

    @RequiresApi
    public static int a(@NonNull List<ImageHeaderParser> r1, @NonNull ParcelFileDescriptorRewinder r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) throws IOException {
        return d(r1, new f(r2, r3));
    }

    public static int b(@NonNull List<ImageHeaderParser> r1, @Nullable InputStream r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) throws IOException {
        if (r2 != null) goto L6;
        return -1;
    L6:
        if (r2.markSupported() == true) goto L8;
        r2 = new RecyclableBufferedInputStream(r2, r3);
    L8:
        r2.mark(5242880);
        return d(r1, new e(r2, r3));
    }

    public static int c(@NonNull List<ImageHeaderParser> r1, @Nullable ByteBuffer r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) throws IOException {
        if (r2 != null) goto L6;
        return -1;
    L6:
        return d(r1, new d(r2, r3));
    }

    private static int d(@NonNull List<ImageHeaderParser> r4, g r5) throws IOException {
        int r0 = r4.size();
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L9;
        int r3 = r5.a(r4.get(r1));
        if (r3 != (-1)) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return r3;
    L9:
        return -1;
    }

    @NonNull
    @RequiresApi
    public static ImageHeaderParser.ImageType e(@NonNull List<ImageHeaderParser> r1, @NonNull ParcelFileDescriptorRewinder r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) throws IOException {
        return h(r1, new c(r2, r3));
    }

    @NonNull
    public static ImageHeaderParser.ImageType f(@NonNull List<ImageHeaderParser> r1, @Nullable InputStream r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) throws IOException {
        if (r2 != null) goto L6;
        return ImageHeaderParser.ImageType.UNKNOWN;
    L6:
        if (r2.markSupported() == true) goto L8;
        r2 = new RecyclableBufferedInputStream(r2, r3);
    L8:
        r2.mark(5242880);
        return h(r1, new a(r2));
    }

    @NonNull
    public static ImageHeaderParser.ImageType g(@NonNull List<ImageHeaderParser> r1, @Nullable ByteBuffer r2) throws IOException {
        if (r2 != null) goto L6;
        return ImageHeaderParser.ImageType.UNKNOWN;
    L6:
        return h(r1, new C0155b(r2));
    }

    @NonNull
    private static ImageHeaderParser.ImageType h(@NonNull List<ImageHeaderParser> r4, h r5) throws IOException {
        int r0 = r4.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        ImageHeaderParser.ImageType r2 = r5.a(r4.get(r1));
        if (r2 != ImageHeaderParser.ImageType.UNKNOWN) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L9:
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
