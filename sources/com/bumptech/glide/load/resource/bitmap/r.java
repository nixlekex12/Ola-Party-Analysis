package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface r {

    public static final class a implements r {
        private final ByteBuffer a;
        private final List<ImageHeaderParser> b;
        private final com.bumptech.glide.load.engine.bitmap_recycle.b c;

        public a(ByteBuffer r1, List<ImageHeaderParser> r2, com.bumptech.glide.load.engine.bitmap_recycle.b r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        private InputStream e() {
            return com.bumptech.glide.util.a.f(com.bumptech.glide.util.a.c(this.a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        @Nullable
        public Bitmap a(BitmapFactory.Options r3) throws IOException {
            return BitmapFactory.decodeStream(e(), null, r3);
        L4:
            th = move-exception;
            throw new IOException(th);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public int c() throws IOException {
            return com.bumptech.glide.load.b.c(this.b, com.bumptech.glide.util.a.c(this.a), this.c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.b.g(this.b, com.bumptech.glide.util.a.c(this.a));
        }
    }

    public static final class b implements r {
        private final com.bumptech.glide.load.data.k a;
        private final com.bumptech.glide.load.engine.bitmap_recycle.b b;
        private final List<ImageHeaderParser> c;

        public b(InputStream r2, List<ImageHeaderParser> r3, com.bumptech.glide.load.engine.bitmap_recycle.b r4) {
            this.b = (com.bumptech.glide.load.engine.bitmap_recycle.b) com.bumptech.glide.util.l.d(r4);
            this.c = (List) com.bumptech.glide.util.l.d(r3);
            this.a = new com.bumptech.glide.load.data.k(r2, r4);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        @Nullable
        public Bitmap a(BitmapFactory.Options r3) throws IOException {
            return BitmapFactory.decodeStream(this.a.d(), null, r3);
        L4:
            th = move-exception;
            throw new IOException(th);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public void b() {
            this.a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public int c() throws IOException {
            return com.bumptech.glide.load.b.b(this.c, this.a.d(), this.b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.b.f(this.c, this.a.d(), this.b);
        }
    }

    @RequiresApi
    public static final class c implements r {
        private final com.bumptech.glide.load.engine.bitmap_recycle.b a;
        private final List<ImageHeaderParser> b;
        private final ParcelFileDescriptorRewinder c;

        public c(ParcelFileDescriptor r1, List<ImageHeaderParser> r2, com.bumptech.glide.load.engine.bitmap_recycle.b r3) {
            this.a = (com.bumptech.glide.load.engine.bitmap_recycle.b) com.bumptech.glide.util.l.d(r3);
            this.b = (List) com.bumptech.glide.util.l.d(r2);
            this.c = new ParcelFileDescriptorRewinder(r1);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        @Nullable
        public Bitmap a(BitmapFactory.Options r3) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.c.d().getFileDescriptor(), null, r3);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public int c() throws IOException {
            return com.bumptech.glide.load.b.a(this.b, this.c, this.a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.b.e(this.b, this.c, this.a);
        }
    }

    @Nullable
    Bitmap a(BitmapFactory.Options r1) throws IOException;

    void b();

    int c() throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;
}
