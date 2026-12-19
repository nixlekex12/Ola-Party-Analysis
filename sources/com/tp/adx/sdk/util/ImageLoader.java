package com.tp.adx.sdk.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ImageLoader {
    public static ImageLoader f;
    public ImageLruCache<String, WeakReference<Bitmap>> a;
    public final Object b;
    public Context c;
    public LinkedHashMap<String, List<ImageLoaderListener>> d;
    public Handler e;

    public interface ImageLoaderListener {
        void onFail(String r1, String r2);

        void onSuccess(String r1, Bitmap r2);
    }

    public class a extends Handler {
        public final /* synthetic */ ImageLoader a;

        public a(ImageLoader r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r6) {
            int r0 = r6.what;
            if (r0 != 1) goto L16;
            String r7 = r6.getData().getString("image_key");
            Bitmap r1 = this.a.getBitmapFromMemCache(r7);
            LinkedList r2 = (LinkedList) this.a.d.get(r7);
            if (r2 == null) goto L14;
            Iterator r3 = r2.iterator();
        L8:
            if (r3.hasNext() == false) goto L14;
            ImageLoaderListener r4 = (ImageLoaderListener) r3.next();
            if (r4 == null) goto L8;
            if (r1 != null) goto L12;
            r4.onFail(r7, "Bitmap load fail");
            goto L8
        L12:
            r4.onSuccess(r7, r1);
        L14:
            ImageLoader r5 = this.a;
        L26:
            r5.d.remove(r7);
            return;
        L16:
            if (r0 != 2) goto L41;
            String r8 = r6.getData().getString("image_key");
            String r9 = r6.getData().getString("image_message");
            LinkedList r10 = (LinkedList) this.a.d.get(r8);
            if (r10 == null) goto L25;
            Iterator r11 = r10.iterator();
        L21:
            if (r11.hasNext() == false) goto L25;
            ImageLoaderListener r12 = (ImageLoaderListener) r11.next();
            if (r12 == null) goto L21;
            r12.onFail(r8, r9);
        L25:
            r5 = this.a;
            r7 = r8;
            goto L26
        }
    }

    public class b extends ImageLruCache<String, WeakReference<Bitmap>> {
        public b(ImageLoader r1, int r2) {
            super(r2);
        }

        @Override // com.tp.adx.sdk.util.ImageLruCache
        public void entryRemoved(boolean r1, String r2, WeakReference<Bitmap> r3, WeakReference<Bitmap> r4) {
            WeakReference<Bitmap> r5 = r3;
            WeakReference<Bitmap> r6 = r4;
            super.entryRemoved(r1, r2, r5, r6);
            if (r5 != null) goto L18;
            Bitmap r7 = null;
        L8:
            if (r5 != null) goto L10;
            return;
        L10:
            if (r5.equals(r6) == true) goto L21;
            if (r7 != null) goto L13;
            return;
        L13:
            if (r7.isRecycled() == true) goto L23;
            r7.recycle();     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
            return;
        L23:
            return;
        L21:
            return;
        L18:
            r7 = r5.get();     // Catch: Exception -> L5
            goto L8
        }

        @Override // com.tp.adx.sdk.util.ImageLruCache
        public int sizeOf(String r1, WeakReference<Bitmap> r2) {
            WeakReference<Bitmap> r3 = r2;
            if (r3 == null) goto L5;
            Bitmap r4 = r3.get();
        L6:
            if (r4 == null) goto L8;
            int r5 = r4.getRowBytes();
            return r4.getHeight() * r5;
        L8:
            return 0;
        L5:
            r4 = null;
            goto L6
        }
    }

    public ImageLoader(Context r3) {
        this.b = new Object();
        this.d = new LinkedHashMap();
        this.e = new a(this, Looper.getMainLooper());
        this.c = r3.getApplicationContext();
        this.a = new b(this, ((int) Runtime.getRuntime().maxMemory()) / 5);
    }

    public static ImageLoader getInstance(Context r1) {
        if (f != null) goto L6;
        f = new ImageLoader(r1);
    L6:
        return f;
    }

    public void addBitmapToMemoryCache(String r3, Bitmap r4) {
        if (getBitmapFromMemCache(r3) != null) goto L7;
        if (r4 == null) goto L8;
        this.a.put(r3, new WeakReference(r4));
        return;
    L8:
        return;
    }

    public Bitmap getBitmapFromDiskCache(ResourceEntry r5, int r6, int r7) {
        Bitmap r0 = null;
        if (r5 != null) goto L5;
    L27:
        return null;
    L5:
        if (TextUtils.isEmpty(r5.resourceUrl) == true) goto L27;
        String r1 = FileUtil.hashKeyForDisk(r5.resourceUrl);
        Object r2 = this.b;
        monitor-enter(r2);
        FileInputStream r8 = ResourceDiskCacheManager.getInstance(this.c).getFileInputStream(r5.resourceType, r1);     // Catch: Throwable -> L24
        if (r8 != null) goto L30;
        monitor-exit(r2);     // Catch: Throwable -> L24
        return null;
    L30:
        r0 = BitmapUtil.getBitmap(r8.getFD(), r6, r7);     // Catch: Throwable -> L16
    L36:
        r8.close();     // Catch: Exception -> L28 Throwable -> L24
    L19:
        monitor-exit(r2);     // Catch: Throwable -> L24
        return r0;
    L16:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        r8.close();     // Catch: Exception -> L29 Throwable -> L24
    L23:
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    public Bitmap getBitmapFromMemCache(String r2) {
        WeakReference<Bitmap> r3 = this.a.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.get();
    }

    public void load(ResourceEntry r3, int r4, int r5, ImageLoaderListener r6) {
        if (r3 != null) goto L4;
    L22:
        if (r6 == null) goto L29;
        r6.onFail("", "No url info.");
        return;
    L29:
        return;
    L4:
        if (TextUtils.isEmpty(r3.resourceUrl) == true) goto L22;
        Bitmap r0 = getBitmapFromMemCache(r3.resourceUrl);
        if (r0 == null) goto L10;
        r6.onSuccess(r3.resourceUrl, r0);
        return;
    L10:
        Bitmap r1 = getBitmapFromDiskCache(r3, r4, r5);
        if (r1 == null) goto L14;
        r6.onSuccess(r3.resourceUrl, r1);
        return;
    L14:
        if (this.d.containsKey(r3.resourceUrl) == true) goto L16;
        LinkedList r2 = new LinkedList();
        r2.add(r6);
        this.d.put(r3.resourceUrl, r2);
        ImageUrlLoader r7 = new ImageUrlLoader(r3);
        r7.setListener(new com.tp.adx.sdk.util.a(this, r4, r5));
        r7.start();
        return;
    L16:
        LinkedList r8 = (LinkedList) this.d.get(r3.resourceUrl);
        if (r8 != null) goto L19;
        return;
    L19:
        if (r8.contains(r6) == true) goto L28;
        r8.add(r6);
        return;
    }

    public void load(ResourceEntry r2, ImageLoaderListener r3) {
        load(r2, -1, -1, r3);
    }

    public void recycle() {
        ImageLruCache<String, WeakReference<Bitmap>> r0 = this.a;     // Catch: Exception -> L9
        if (r0 == null) goto L5;
        r0.evictAll();     // Catch: Exception -> L9
    L5:
        LinkedHashMap<String, List<ImageLoaderListener>> r1 = this.d;     // Catch: Exception -> L9
        if (r1 == null) goto L14;
        r1.clear();     // Catch: Exception -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
    }
}
