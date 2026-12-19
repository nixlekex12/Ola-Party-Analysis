package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.k;
import com.bumptech.glide.load.model.s;
import com.bumptech.glide.load.model.t;
import com.bumptech.glide.load.model.v;
import com.bumptech.glide.load.model.w;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.x;
import com.bumptech.glide.load.resource.bitmap.z;
import com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    class a implements com.bumptech.glide.util.f.b<Registry> {
        private boolean a;
        final /* synthetic */ c b;
        final /* synthetic */ List c;
        final /* synthetic */ com.bumptech.glide.module.a d;

        a(c r1, List r2, com.bumptech.glide.module.a r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
        }

        public Registry a() {
            if (this.a == true) goto L12;
            this.a = true;
            Trace.beginSection("Glide registry");
            Registry r0 = g.a(this.b, this.c, this.d);     // Catch: Throwable -> L8
            Trace.endSection();
            return r0;
        L8:
            th = move-exception;
            Trace.endSection();
            throw th;
        L12:
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }

        @Override // com.bumptech.glide.util.f.b
        public /* bridge */ /* synthetic */ Registry get() {
            return a();
        }
    }

    static Registry a(c r5, List<com.bumptech.glide.module.b> r6, @Nullable com.bumptech.glide.module.a r7) {
        com.bumptech.glide.load.engine.bitmap_recycle.d r0 = r5.g();
        com.bumptech.glide.load.engine.bitmap_recycle.b r1 = r5.f();
        Context r2 = r5.j().getApplicationContext();
        f r3 = r5.j().g();
        Registry r4 = new Registry();
        b(r2, r4, r0, r1, r3);
        c(r2, r5, r4, r6, r7);
        return r4;
    }

    private static void b(Context r27, Registry r28, com.bumptech.glide.load.engine.bitmap_recycle.d r29, com.bumptech.glide.load.engine.bitmap_recycle.b r30, f r31) {
        r28.r(new DefaultImageHeaderParser());
        int r8 = Build.VERSION.SDK_INT;
        if (r8 < 27) goto L5;
        r28.r(new o());
    L5:
        Resources r9 = r27.getResources();
        List<ImageHeaderParser> r10 = r28.g();
        com.bumptech.glide.load.resource.gif.a r11 = new com.bumptech.glide.load.resource.gif.a(r27, r10, r29, r30);
        com.bumptech.glide.load.g<ParcelFileDescriptor, Bitmap> r12 = VideoDecoder.h(r29);
        l r13 = new l(r28.g(), r9.getDisplayMetrics(), r29, r30);
        com.bumptech.glide.load.resource.bitmap.g r14 = new com.bumptech.glide.load.resource.bitmap.g(r13);
        x r15 = new x(r13, r30);
        com.bumptech.glide.load.resource.drawable.e r7 = new com.bumptech.glide.load.resource.drawable.e(r27);
        s.c r16 = new s.c(r9);
        s.d r0 = new s.d(r9);
        s.b r5 = new s.b(r9);
        s.a r1 = new s.a(r9);
        com.bumptech.glide.load.resource.bitmap.c r2 = new com.bumptech.glide.load.resource.bitmap.c(r30);
        com.bumptech.glide.load.resource.transcode.a r6 = new com.bumptech.glide.load.resource.transcode.a();
        com.bumptech.glide.load.resource.transcode.d r17 = new com.bumptech.glide.load.resource.transcode.d();
        ContentResolver r18 = r27.getContentResolver();
        r28.a(ByteBuffer.class, new com.bumptech.glide.load.model.c()).a(InputStream.class, new t(r30)).e("Bitmap", ByteBuffer.class, Bitmap.class, r14).e("Bitmap", InputStream.class, Bitmap.class, r15);
        if (ParcelFileDescriptorRewinder.c() == false) goto L8;
        r28.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.t(r13));
    L8:
        r28.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, r12).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.c(r29)).d(Bitmap.class, Bitmap.class, v.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new z()).b(Bitmap.class, r2).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(r9, r14)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(r9, r15)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(r9, r12)).b(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(r29, r2)).e("Animation", InputStream.class, com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.j(r10, r11, r30)).e("Animation", ByteBuffer.class, com.bumptech.glide.load.resource.gif.c.class, r11).b(com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.d()).d(GifDecoder.class, GifDecoder.class, v.a.a()).e("Bitmap", GifDecoder.class, Bitmap.class, new com.bumptech.glide.load.resource.gif.h(r29)).c(Uri.class, Drawable.class, r7).c(Uri.class, Bitmap.class, new u(r7, r29)).s(new com.bumptech.glide.load.resource.bytes.a.C0170a()).d(File.class, ByteBuffer.class, new com.bumptech.glide.load.model.d.b()).d(File.class, InputStream.class, new com.bumptech.glide.load.model.f.e()).c(File.class, File.class, new com.bumptech.glide.load.resource.file.a()).d(File.class, ParcelFileDescriptor.class, new com.bumptech.glide.load.model.f.b()).d(File.class, File.class, v.a.a()).s(new k.a(r30));
        if (ParcelFileDescriptorRewinder.c() == false) goto L11;
        r28.s(new ParcelFileDescriptorRewinder.a());
    L11:
        Class r3 = Integer.TYPE;
        r28.d(r3, InputStream.class, r16).d(r3, ParcelFileDescriptor.class, r5).d(Integer.class, InputStream.class, r16).d(Integer.class, ParcelFileDescriptor.class, r5).d(Integer.class, Uri.class, r0).d(r3, AssetFileDescriptor.class, r1).d(Integer.class, AssetFileDescriptor.class, r1).d(r3, Uri.class, r0).d(String.class, InputStream.class, new com.bumptech.glide.load.model.e.c()).d(Uri.class, InputStream.class, new com.bumptech.glide.load.model.e.c()).d(String.class, InputStream.class, new com.bumptech.glide.load.model.u.c()).d(String.class, ParcelFileDescriptor.class, new com.bumptech.glide.load.model.u.b()).d(String.class, AssetFileDescriptor.class, new com.bumptech.glide.load.model.u.a()).d(Uri.class, InputStream.class, new com.bumptech.glide.load.model.a.c(r27.getAssets())).d(Uri.class, AssetFileDescriptor.class, new com.bumptech.glide.load.model.a.b(r27.getAssets())).d(Uri.class, InputStream.class, new com.bumptech.glide.load.model.stream.b.a(r27)).d(Uri.class, InputStream.class, new com.bumptech.glide.load.model.stream.c.a(r27));
        if (r8 < 29) goto L14;
        r28.d(Uri.class, InputStream.class, new com.bumptech.glide.load.model.stream.d.c(r27));
        r28.d(Uri.class, ParcelFileDescriptor.class, new com.bumptech.glide.load.model.stream.d.b(r27));
    L14:
        r28.d(Uri.class, InputStream.class, new w.d(r18)).d(Uri.class, ParcelFileDescriptor.class, new w.b(r18)).d(Uri.class, AssetFileDescriptor.class, new w.a(r18)).d(Uri.class, InputStream.class, new com.bumptech.glide.load.model.x.a()).d(URL.class, InputStream.class, new com.bumptech.glide.load.model.stream.g.a()).d(Uri.class, File.class, new com.bumptech.glide.load.model.k.a(r27)).d(com.bumptech.glide.load.model.g.class, InputStream.class, new com.bumptech.glide.load.model.stream.a.C0168a()).d(byte[].class, ByteBuffer.class, new com.bumptech.glide.load.model.b.a()).d(byte[].class, InputStream.class, new com.bumptech.glide.load.model.b.d()).d(Uri.class, Uri.class, v.a.a()).d(Drawable.class, Drawable.class, v.a.a()).c(Drawable.class, Drawable.class, new com.bumptech.glide.load.resource.drawable.f()).t(Bitmap.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.transcode.b(r9)).t(Bitmap.class, byte[].class, r6).t(Drawable.class, byte[].class, new com.bumptech.glide.load.resource.transcode.c(r29, r6, r17)).t(com.bumptech.glide.load.resource.gif.c.class, byte[].class, r17);
        if (r8 < 23) goto L18;
        com.bumptech.glide.load.g<ByteBuffer, Bitmap> r4 = VideoDecoder.d(r29);
        r28.c(ByteBuffer.class, Bitmap.class, r4);
        r28.c(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(r9, r4));
        return;
    }

    private static void c(Context r1, c r2, Registry r3, List<com.bumptech.glide.module.b> r4, @Nullable com.bumptech.glide.module.a r5) {
        Iterator<com.bumptech.glide.module.b> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        com.bumptech.glide.module.b r0 = r6.next();
        r0.b(r1, r2, r3);     // Catch: AbstractMethodError -> L8
    L8:
        e = move-exception;
        throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + r0.getClass().getName(), e);
    L11:
        if (r5 == null) goto L18;
        r5.registerComponents(r1, r2, r3);
        return;
    }

    static com.bumptech.glide.util.f.b<Registry> d(c r1, List<com.bumptech.glide.module.b> r2, @Nullable com.bumptech.glide.module.a r3) {
        return new a(r1, r2, r3);
    }
}
