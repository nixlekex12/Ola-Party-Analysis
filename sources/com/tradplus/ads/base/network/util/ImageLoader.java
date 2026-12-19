package com.tradplus.ads.base.network.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.common.util.BitmapUtil;
import com.tradplus.ads.common.util.FileUtil;
import com.tradplus.ads.common.util.LogUtil;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ImageLoader {
    private static ImageLoader mInstance;
    private Handler handler;
    Context mContext;
    private final Object mDiskCacheLock;
    private LinkedHashMap<String, List<ImageLoaderListener>> mListenerMap;
    private ImageLruCache<String, WeakReference<Bitmap>> mMemoryCache;

    public interface ImageLoaderListener {
        void onFail(String r1, String r2);

        void onSuccess(String r1, Bitmap r2);
    }

    private ImageLoader(Context r3) {
        this.mDiskCacheLock = new Object();
        this.mListenerMap = new LinkedHashMap();
        final Looper r1 = Looper.getMainLooper();
        this.handler = new AnonymousClass1(this, r1);
        this.mContext = r3.getApplicationContext();
        final int r4 = ((int) Runtime.getRuntime().maxMemory()) / 5;
        LogUtil.ownShow("ImageLoad init cache size: " + r4 + "B");
        this.mMemoryCache = new AnonymousClass2(this, r4);
    }

    static /* synthetic */ LinkedHashMap access$000(ImageLoader r0) {
        return r0.mListenerMap;
    }

    static /* synthetic */ Handler access$100(ImageLoader r0) {
        return r0.handler;
    }

    public static ImageLoader getInstance(Context r1) {
        if (mInstance != null) goto L6;
        mInstance = new ImageLoader(r1);
    L6:
        return mInstance;
    }

    private void loadFormUrl(ResourceEntry r3, final int r4, final int r5, ImageLoaderListener r6) {
        if (this.mListenerMap.containsKey(r3.resourceUrl) == true) goto L5;
        LinkedList r0 = new LinkedList();
        r0.add(r6);
        this.mListenerMap.put(r3.resourceUrl, r0);
        ImageUrlLoader r7 = new ImageUrlLoader(r3);
        r7.setListener(new AnonymousClass3(this, r4, r5));
        r7.start();
        return;
    L5:
        LinkedList r8 = (LinkedList) this.mListenerMap.get(r3.resourceUrl);
        if (r8 != null) goto L8;
        return;
    L8:
        if (r8.contains(r6) == true) goto L13;
        r8.add(r6);
        return;
    }

    public void addBitmapToMemoryCache(String r3, Bitmap r4) {
        if (getBitmapFromMemCache(r3) != null) goto L7;
        if (r4 == null) goto L8;
        this.mMemoryCache.put(r3, new WeakReference(r4));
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
        Object r2 = this.mDiskCacheLock;
        monitor-enter(r2);
        FileInputStream r8 = ResourceDiskCacheManager.getInstance(this.mContext).getFileInputStream(r5.resourceType, r1);     // Catch: Throwable -> L24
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
        WeakReference<Bitmap> r3 = this.mMemoryCache.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.get();
    }

    public void load(ResourceEntry r2, int r3, int r4, ImageLoaderListener r5) {
        if (r2 != null) goto L4;
    L15:
        if (r5 == null) goto L19;
        r5.onFail("", "No url info.");
        return;
    L19:
        return;
    L4:
        if (TextUtils.isEmpty(r2.resourceUrl) == true) goto L15;
        Bitmap r0 = getBitmapFromMemCache(r2.resourceUrl);
        if (r0 == null) goto L10;
        r5.onSuccess(r2.resourceUrl, r0);
        return;
    L10:
        Bitmap r1 = getBitmapFromDiskCache(r2, r3, r4);
        if (r1 == null) goto L13;
        r5.onSuccess(r2.resourceUrl, r1);
        return;
    L13:
        loadFormUrl(r2, r3, r4, r5);
    }

    public void load(ResourceEntry r2, ImageLoaderListener r3) {
        load(r2, -1, -1, r3);
    }

    public void recycle() {
        ImageLruCache<String, WeakReference<Bitmap>> r0 = this.mMemoryCache;     // Catch: Exception -> L9
        if (r0 == null) goto L5;
        r0.evictAll();     // Catch: Exception -> L9
    L5:
        LinkedHashMap<String, List<ImageLoaderListener>> r1 = this.mListenerMap;     // Catch: Exception -> L9
        if (r1 == null) goto L16;
        r1.clear();     // Catch: Exception -> L9
        return;
    L16:
        return;
    L9:
        e = move-exception;
        if (TPDataManager.getInstance().isDebugMode() == false) goto L17;
        e.printStackTrace();
        return;
    }
}
