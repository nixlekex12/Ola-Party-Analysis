package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.ImageHeaderParser;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class VideoDecoder<T> implements com.bumptech.glide.load.g<T, Bitmap> {
    public static final com.bumptech.glide.load.e<Long> d = null;
    public static final com.bumptech.glide.load.e<Integer> e = null;
    private static final e f = null;
    private final f<T> a;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d b;
    private final e c;

    private static final class VideoDecoderException extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        VideoDecoderException() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    class a implements com.bumptech.glide.load.e.b<Long> {
        private final ByteBuffer a;

        a() {
            this.a = ByteBuffer.allocate(8);
        }

        @Override // com.bumptech.glide.load.e.b
        public /* bridge */ /* synthetic */ void a(@NonNull byte[] r1, @NonNull Long r2, @NonNull MessageDigest r3) {
            b(r1, r2, r3);
        }

        public void b(@NonNull byte[] r4, @NonNull Long r5, @NonNull MessageDigest r6) {
            r6.update(r4);
            ByteBuffer r7 = this.a;
            monitor-enter(r7);
            this.a.position(0);     // Catch: Throwable -> L7
            r6.update(this.a.putLong(r5.longValue()).array());     // Catch: Throwable -> L7
            monitor-exit(r7);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    class b implements com.bumptech.glide.load.e.b<Integer> {
        private final ByteBuffer a;

        b() {
            this.a = ByteBuffer.allocate(4);
        }

        @Override // com.bumptech.glide.load.e.b
        public /* bridge */ /* synthetic */ void a(@NonNull byte[] r1, @NonNull Integer r2, @NonNull MessageDigest r3) {
            b(r1, r2, r3);
        }

        public void b(@NonNull byte[] r3, @NonNull Integer r4, @NonNull MessageDigest r5) {
            if (r4 != null) goto L4;
            return;
        L4:
            r5.update(r3);
            ByteBuffer r6 = this.a;
            monitor-enter(r6);
            this.a.position(0);     // Catch: Throwable -> L9
            r5.update(this.a.putInt(r4.intValue()).array());     // Catch: Throwable -> L9
            monitor-exit(r6);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }
    }

    private static final class c implements f<AssetFileDescriptor> {
        private c() {
        }

        /* synthetic */ c(a r1) {
            this();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        public /* bridge */ /* synthetic */ void a(MediaMetadataRetriever r1, AssetFileDescriptor r2) {
            b(r1, r2);
        }

        public void b(MediaMetadataRetriever r7, AssetFileDescriptor r8) {
            r7.setDataSource(r8.getFileDescriptor(), r8.getStartOffset(), r8.getLength());
        }
    }

    @RequiresApi
    static final class d implements f<ByteBuffer> {

        class a extends MediaDataSource {
            final /* synthetic */ ByteBuffer a;
            final /* synthetic */ d b;

            a(d r1, ByteBuffer r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            public long getSize() {
                return this.a.limit();
            }

            public int readAt(long r4, byte[] r6, int r7, int r8) {
                if (r4 < this.a.limit()) goto L6;
                return -1;
            L6:
                this.a.position((int) r4);
                int r5 = Math.min(r8, this.a.remaining());
                this.a.get(r6, r7, r5);
                return r5;
            }
        }

        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        public /* bridge */ /* synthetic */ void a(MediaMetadataRetriever r1, ByteBuffer r2) {
            b(r1, r2);
        }

        public void b(MediaMetadataRetriever r2, ByteBuffer r3) {
            androidx.exifinterface.media.b.a(r2, new a(this, r3));
        }
    }

    @VisibleForTesting
    static class e {
        e() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    @VisibleForTesting
    interface f<T> {
        void a(MediaMetadataRetriever r1, T r2);
    }

    static final class g implements f<ParcelFileDescriptor> {
        g() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        public /* bridge */ /* synthetic */ void a(MediaMetadataRetriever r1, ParcelFileDescriptor r2) {
            b(r1, r2);
        }

        public void b(MediaMetadataRetriever r1, ParcelFileDescriptor r2) {
            r1.setDataSource(r2.getFileDescriptor());
        }
    }

    static {
        d = com.bumptech.glide.load.e.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());
        e = com.bumptech.glide.load.e.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());
        f = new e();
    }

    VideoDecoder(com.bumptech.glide.load.engine.bitmap_recycle.d r2, f<T> r3) {
        this(r2, r3, f);
    }

    @VisibleForTesting
    VideoDecoder(com.bumptech.glide.load.engine.bitmap_recycle.d r1, f<T> r2, e r3) {
        this.b = r1;
        this.a = r2;
        this.c = r3;
    }

    public static com.bumptech.glide.load.g<AssetFileDescriptor, Bitmap> c(com.bumptech.glide.load.engine.bitmap_recycle.d r3) {
        return new VideoDecoder(r3, new c(null));
    }

    @RequiresApi
    public static com.bumptech.glide.load.g<ByteBuffer, Bitmap> d(com.bumptech.glide.load.engine.bitmap_recycle.d r2) {
        return new VideoDecoder(r2, new d());
    }

    @Nullable
    private static Bitmap e(MediaMetadataRetriever r2, long r3, int r5, int r6, int r7, DownsampleStrategy r8) {
        if (Build.VERSION.SDK_INT >= 27) goto L5;
    L10:
        Bitmap r9 = null;
    L11:
        if (r9 != null) goto L13;
        r9 = f(r2, r3, r5);
    L13:
        if (r9 == null) goto L16;
        return r9;
    L16:
        throw new VideoDecoderException();
    L5:
        if (r6 == Integer.MIN_VALUE) goto L10;
        if (r7 == Integer.MIN_VALUE) goto L10;
        if (r8 == DownsampleStrategy.f) goto L10;
        r9 = g(r2, r3, r5, r6, r7, r8);
        goto L11
    }

    private static Bitmap f(MediaMetadataRetriever r0, long r1, int r3) {
        return r0.getFrameAtTime(r1, r3);
    }

    @Nullable
    @TargetApi(AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    private static Bitmap g(MediaMetadataRetriever r9, long r10, int r12, int r13, int r14, DownsampleStrategy r15) {
        int r0 = Integer.parseInt(r9.extractMetadata(18));     // Catch: Throwable -> L10
        int r1 = Integer.parseInt(r9.extractMetadata(19));     // Catch: Throwable -> L10
        int r2 = Integer.parseInt(r9.extractMetadata(24));     // Catch: Throwable -> L10
        if (r2 != 90) goto L6;
    L7:
        r1 = r0;
        r0 = r1;
    L8:
        float r16 = r15.b(r0, r1, r13, r14);     // Catch: Throwable -> L10
        return b0.a(r9, r10, r12, Math.round(r0 * r16), Math.round(r16 * r1));
    L6:
        if (r2 != 270) goto L8;
    L10:
        com.bumptech.glide.util.m.u("VideoDecoder", 3);
        return null;
    }

    public static com.bumptech.glide.load.g<ParcelFileDescriptor, Bitmap> h(com.bumptech.glide.load.engine.bitmap_recycle.d r2) {
        return new VideoDecoder(r2, new g());
    }

    @Override // com.bumptech.glide.load.g
    public boolean a(@NonNull T r1, @NonNull com.bumptech.glide.load.f r2) {
        return true;
    }

    @Override // com.bumptech.glide.load.g
    public com.bumptech.glide.load.engine.t<Bitmap> b(@NonNull T r10, int r11, int r12, @NonNull com.bumptech.glide.load.f r13, @Nullable com.bumptech.glide.load.engine.g.b r14) throws IOException {
        long r2 = ((Long) r13.c(d)).longValue();
        if (r2 < 0) goto L5;
    L9:
        Integer r0 = (Integer) r13.c(e);
        if (r0 != null) goto L12;
        r0 = 2;
    L12:
        DownsampleStrategy r15 = (DownsampleStrategy) r13.c(DownsampleStrategy.h);
        if (r15 != null) goto L15;
        r15 = DownsampleStrategy.g;
    L15:
        DownsampleStrategy r7 = r15;
        MediaMetadataRetriever r16 = this.c.a();
        this.a.a(r16, r10);     // Catch: Throwable -> L25
        Bitmap r17 = e(r16, r2, r0.intValue(), r11, r12, r7);     // Catch: Throwable -> L25
        if (r14 == null) goto L20;
        r14.a(ImageHeaderParser.ImageType.VIDEO);     // Catch: Throwable -> L25
    L20:
        if (Build.VERSION.SDK_INT < 29) goto L22;
        a0.a(r16);
    L24:
        return com.bumptech.glide.load.resource.bitmap.d.d(r17, this.b);
    L22:
        r16.release();
    L25:
        th = move-exception;
        if (Build.VERSION.SDK_INT < 29) goto L29;
        a0.a(r16);
    L30:
        throw th;
    L29:
        r16.release();
        goto L30
    L5:
        if (r2 == (-1)) goto L9;
        throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + r2);
    }
}
