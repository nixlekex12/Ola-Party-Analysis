package com.tradplus.ads.base.common;

import com.tradplus.ads.common.util.LogUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TPAllImageLoader {
    private int failedCount;
    private OnImageLoadedListener onImageLoadedListener;
    private int size;
    private int successCount;
    private ArrayList<String> urls;

    public interface OnImageLoadedListener {
        void onError();

        void onImageLoaded();
    }

    public TPAllImageLoader(ArrayList<String> r2, OnImageLoadedListener r3) {
        this.urls = new ArrayList();
        this.size = r2.size();
        this.onImageLoadedListener = r3;
        this.urls.addAll(r2);
    }

    static /* synthetic */ int access$008(TPAllImageLoader r2) {
        int r0 = r2.successCount;
        r2.successCount = r0 + 1;
        return r0;
    }

    static /* synthetic */ int access$108(TPAllImageLoader r2) {
        int r0 = r2.failedCount;
        r2.failedCount = r0 + 1;
        return r0;
    }

    public void checkSuccess() {
        LogUtil.ownShow("onErrorResponse = " + this.failedCount);
        LogUtil.ownShow("onResponse = " + this.successCount);
        if (this.failedCount <= 0) goto L8;
        OnImageLoadedListener r0 = this.onImageLoadedListener;
        if (r0 == null) goto L13;
        r0.onError();
        return;
    L13:
        return;
    L8:
        if (this.successCount != this.size) goto L15;
        OnImageLoadedListener r1 = this.onImageLoadedListener;
        if (r1 == null) goto L16;
        r1.onImageLoaded();
        return;
    L16:
        return;
    }

    public void loadAllImage() {
        ArrayList<String> r0 = this.urls;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L13;
        int r1 = 0;
    L9:
        if (r1 >= this.urls.size()) goto L14;
        TPImageLoader.getInstance().loadAllImage(null, this.urls.get(r1), new AnonymousClass1(this));
        r1 = r1 + 1;
        goto L9
    L14:
        return;
    }
}
