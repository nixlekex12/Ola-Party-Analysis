package com.tradplus.crosspro.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tradplus.ads.base.network.util.ImageLoader;
import com.tradplus.ads.base.network.util.ResourceEntry;

/* JADX INFO: loaded from: classes4.dex */
public class NativeImageView extends ImageView {
    public static final String TAG = null;
    String mImageUrl;

    class a implements ImageLoader.ImageLoaderListener {
        final /* synthetic */ NativeImageView a;

        a(NativeImageView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onFail(String r3, String r4) {
            Log.e(NativeImageView.TAG, "load: image load fail:" + r4);
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onSuccess(String r2, Bitmap r3) {
            if (TextUtils.equals(this.a.mImageUrl, r2) == false) goto L6;
            this.a.setImageBitmap(r3);
            return;
        }
    }

    static {
        TAG = NativeImageView.class.getSimpleName();
    }

    public NativeImageView(Context r1) {
        super(r1);
    }

    public NativeImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public NativeImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas r1) {
        super.dispatchDraw(r1);     // Catch: Throwable -> L4
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r1) {
        super.onDraw(r1);     // Catch: Throwable -> L4
        return;
    }

    public void setImage(String r3) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L5;
        setImage(r3, r0.width, r0.height);
        return;
    L5:
        setImage(r3, -1, -1);
    }

    public void setImage(String r4, int r5, int r6) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        Log.e(TAG, "load: url is empty!");
        return;
    L6:
        this.mImageUrl = r4;
        ImageLoader.getInstance(getContext()).load(new ResourceEntry(2, r4), r5, r6, new a(this));
    }
}
