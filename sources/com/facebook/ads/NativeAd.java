package com.facebook.ads;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.facebook.ads.internal.api.NativeAdApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public class NativeAd extends NativeAdBase {
    private NativeAdApi mNativeAdApi;

    @Keep
    public static final enum AdCreativeType extends Enum<AdCreativeType> {
        private static final /* synthetic */ AdCreativeType[] $VALUES = null;
        public static final AdCreativeType CAROUSEL = null;
        public static final AdCreativeType IMAGE = null;
        public static final AdCreativeType UNKNOWN = null;
        public static final AdCreativeType VIDEO = null;

        static {
            AdCreativeType r0 = new AdCreativeType("IMAGE", 0);
            IMAGE = r0;
            AdCreativeType r1 = new AdCreativeType("VIDEO", 1);
            VIDEO = r1;
            AdCreativeType r3 = new AdCreativeType("CAROUSEL", 2);
            CAROUSEL = r3;
            AdCreativeType r5 = new AdCreativeType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 3);
            UNKNOWN = r5;
            $VALUES = new AdCreativeType[]{r0, r1, r3, r5};
        }

        private AdCreativeType(String r1, int r2) {
            super(r1, r2);
        }

        public static AdCreativeType valueOf(String r1) {
            return (AdCreativeType) Enum.valueOf(AdCreativeType.class, r1);
        }

        public static AdCreativeType[] values() {
            return (AdCreativeType[]) $VALUES.clone();
        }
    }

    public NativeAd(Context r2, NativeAdBase r3) {
        super(r2, r3);
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r2).createNativeAdApi(r3, this, this.mNativeAdBaseApi);
    }

    public NativeAd(Context r1, NativeAdBaseApi r2) {
        super(r2);
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r1).createNativeAdApi(this, this.mNativeAdBaseApi);
    }

    public NativeAd(Context r1, String r2) {
        super(r1, r2);
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r1).createNativeAdApi(this, this.mNativeAdBaseApi);
    }

    public AdCreativeType getAdCreativeType() {
        return this.mNativeAdApi.getAdCreativeType();
    }

    public NativeAdApi getNativeAdApi() {
        return this.mNativeAdApi;
    }

    @Deprecated
    VideoAutoplayBehavior getVideoAutoplayBehavior() {
        return this.mNativeAdApi.getVideoAutoplayBehavior();
    }

    public void registerViewForInteraction(View r2, MediaView r3) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r2, r3);
    }

    public void registerViewForInteraction(View r2, MediaView r3, @Nullable ImageView r4) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r2, r3, r4);
    }

    public void registerViewForInteraction(View r2, MediaView r3, @Nullable ImageView r4, @Nullable List<View> r5) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r2, r3, r4, r5);
    }

    public void registerViewForInteraction(View r2, MediaView r3, @Nullable MediaView r4) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r2, r3, r4);
    }

    public void registerViewForInteraction(View r2, MediaView r3, @Nullable MediaView r4, @Nullable List<View> r5) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r2, r3, r4, r5);
    }

    public void registerViewForInteraction(View r2, MediaView r3, @Nullable List<View> r4) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r2, r3, r4);
    }
}
