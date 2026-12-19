package com.tradplus.ads.base.common;

import android.content.Context;
import android.widget.ImageView;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.network.util.ImageLoader;
import com.tradplus.ads.base.network.util.ResourceEntry;
import com.tradplus.ads.common.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
public class TPImageLoader {
    private static TPImageLoader mInstance;
    private Context mContext;
    private ImageLoader mImageLoader;

    private TPImageLoader() {
        init();
    }

    static /* synthetic */ ImageLoader access$000(TPImageLoader r0) {
        return r0.mImageLoader;
    }

    public static synchronized TPImageLoader getInstance() {
        monitor-enter(TPImageLoader.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L15;
        monitor-enter(TPImageLoader.class);     // Catch: Throwable -> L18
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L8:
        if (mInstance != null) goto L10;
        mInstance = new TPImageLoader();     // Catch: Throwable -> L12
    L10:
        monitor-exit(TPImageLoader.class);     // Catch: Throwable -> L12
    L15:
        TPImageLoader r1 = mInstance;     // Catch: Throwable -> L18
        monitor-exit(TPImageLoader.class);
        return r1;
    }

    private void init() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        this.mContext = r0;
        this.mImageLoader = ImageLoader.getInstance(r0);
    }

    public void loadAllImage(ImageView r4, String r5, ImageLoader.ImageLoaderListener r6) {
        if (r4 != null) goto L5;
        new ImageView(this.mContext);
    L5:
        if (r5 != null) goto L7;
    L14:
        r6.onFail(r5, "");
        return;
    L7:
        if (r5.length() <= 0) goto L14;
        LogUtil.ownShow("url = " + r5);
        LogUtil.ownShow("listener = " + r6);
        this.mImageLoader.load(new ResourceEntry(1, r5), 0, 0, r6);     // Catch: Exception -> L12
        return;
    L12:
        r6.onFail(r5, "");
    }

    public void loadImage(final ImageView r3, final String r4) {
        TPTaskManager.getInstance().runOnMainThread(new AnonymousClass1(this, r4, r3));
    }

    public void loadImage(final String r3, final ImageLoader.ImageLoaderListener r4) {
        TPTaskManager.getInstance().runOnMainThread(new AnonymousClass2(this, r3, r4));
    }
}
