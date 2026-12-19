package com.facebook.ads;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdComponentFrameLayout;
import com.facebook.ads.internal.api.NativeAdLayoutApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class NativeAdLayout extends AdComponentFrameLayout {
    private NativeAdLayoutApi mNativeAdLayoutApi;

    public NativeAdLayout(Context r1) {
        super(r1);
        initializeSelf(r1);
    }

    public NativeAdLayout(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        initializeSelf(r1);
    }

    public NativeAdLayout(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        initializeSelf(r1);
    }

    public NativeAdLayout(Context r1, NativeAdLayoutApi r2) {
        super(r1);
        this.mNativeAdLayoutApi = r2;
        attachAdComponentViewApi(r2);
        this.mNativeAdLayoutApi.initialize(this);
    }

    private void initializeSelf(Context r1) {
        NativeAdLayoutApi r2 = DynamicLoaderFactory.makeLoader(r1).createNativeAdLayoutApi();
        this.mNativeAdLayoutApi = r2;
        attachAdComponentViewApi(r2);
        this.mNativeAdLayoutApi.initialize(this);
    }

    public NativeAdLayoutApi getNativeAdLayoutApi() {
        return this.mNativeAdLayoutApi;
    }

    public void setMaxWidth(int r2) {
        this.mNativeAdLayoutApi.setMaxWidth(r2);
    }

    public void setMinWidth(int r2) {
        this.mNativeAdLayoutApi.setMinWidth(r2);
    }
}
