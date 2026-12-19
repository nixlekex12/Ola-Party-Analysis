package com.facebook.ads;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.api.NativeAdRatingApi;
import com.facebook.ads.internal.bench.Benchmark;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class NativeAdBase implements Ad {
    final NativeAdBaseApi mNativeAdBaseApi;

    @Keep
    public static class Image {
        private final NativeAdImageApi mNativeAdImageApi;

        @Benchmark
        Image(NativeAdImageApi r1) {
            this.mNativeAdImageApi = r1;
        }

        @Nullable
        @Benchmark
        public static Image fromJSONObject(JSONObject r1) {
            NativeAdImageApi r2 = DynamicLoaderFactory.makeLoaderUnsafe().createNativeAdImageApi(r1);
            if (r2 != null) goto L6;
            return null;
        L6:
            return new Image(r2);
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public int getHeight() {
            return this.mNativeAdImageApi.getHeight();
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public String getUrl() {
            return this.mNativeAdImageApi.getUrl();
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public int getWidth() {
            return this.mNativeAdImageApi.getWidth();
        }
    }

    @Keep
    public static final enum MediaCacheFlag extends Enum<MediaCacheFlag> {
        private static final /* synthetic */ MediaCacheFlag[] $VALUES = null;
        public static final MediaCacheFlag ALL = null;
        public static final MediaCacheFlag NONE = null;

        static {
            MediaCacheFlag r0 = new MediaCacheFlag("NONE", 0);
            NONE = r0;
            MediaCacheFlag r1 = new MediaCacheFlag("ALL", 1);
            ALL = r1;
            $VALUES = new MediaCacheFlag[]{r0, r1};
        }

        private MediaCacheFlag(String r1, int r2) {
            super(r1, r2);
        }

        public static MediaCacheFlag valueOf(String r1) {
            return (MediaCacheFlag) Enum.valueOf(MediaCacheFlag.class, r1);
        }

        public static MediaCacheFlag[] values() {
            return (MediaCacheFlag[]) $VALUES.clone();
        }
    }

    @Keep
    public interface NativeAdLoadConfigBuilder extends Ad.LoadConfigBuilder {
        public static final int UNKNOWN_IMAGE_SIZE = -1;

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        /* bridge */ /* synthetic */ Ad.LoadAdConfig build();

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        NativeLoadAdConfig build();

        NativeAdLoadConfigBuilder withAdListener(NativeAdListener r1);

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        /* bridge */ /* synthetic */ Ad.LoadConfigBuilder withBid(String r1);

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        NativeAdLoadConfigBuilder withBid(String r1);

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        NativeAdLoadConfigBuilder withMediaCacheFlag(MediaCacheFlag r1);

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        NativeAdLoadConfigBuilder withPreloadedIconView(int r1, int r2);
    }

    @Keep
    public static final enum NativeComponentTag extends Enum<NativeComponentTag> {
        private static final /* synthetic */ NativeComponentTag[] $VALUES = null;
        public static final NativeComponentTag AD_BODY = null;
        public static final NativeComponentTag AD_CALL_TO_ACTION = null;
        public static final NativeComponentTag AD_CHOICES_ICON = null;
        public static final NativeComponentTag AD_COVER_IMAGE = null;
        public static final NativeComponentTag AD_ICON = null;
        public static final NativeComponentTag AD_MEDIA = null;
        public static final NativeComponentTag AD_OPTIONS_VIEW = null;
        public static final NativeComponentTag AD_SOCIAL_CONTEXT = null;
        public static final NativeComponentTag AD_SUBTITLE = null;
        public static final NativeComponentTag AD_TITLE = null;

        static {
            NativeComponentTag r0 = new NativeComponentTag("AD_ICON", 0);
            AD_ICON = r0;
            NativeComponentTag r1 = new NativeComponentTag("AD_TITLE", 1);
            AD_TITLE = r1;
            NativeComponentTag r3 = new NativeComponentTag("AD_COVER_IMAGE", 2);
            AD_COVER_IMAGE = r3;
            NativeComponentTag r5 = new NativeComponentTag("AD_SUBTITLE", 3);
            AD_SUBTITLE = r5;
            NativeComponentTag r7 = new NativeComponentTag("AD_BODY", 4);
            AD_BODY = r7;
            NativeComponentTag r9 = new NativeComponentTag("AD_CALL_TO_ACTION", 5);
            AD_CALL_TO_ACTION = r9;
            NativeComponentTag r11 = new NativeComponentTag("AD_SOCIAL_CONTEXT", 6);
            AD_SOCIAL_CONTEXT = r11;
            NativeComponentTag r13 = new NativeComponentTag("AD_CHOICES_ICON", 7);
            AD_CHOICES_ICON = r13;
            NativeComponentTag r15 = new NativeComponentTag("AD_OPTIONS_VIEW", 8);
            AD_OPTIONS_VIEW = r15;
            NativeComponentTag r14 = new NativeComponentTag("AD_MEDIA", 9);
            AD_MEDIA = r14;
            $VALUES = new NativeComponentTag[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        }

        private NativeComponentTag(String r1, int r2) {
            super(r1, r2);
        }

        public static void tagView(View r1, NativeComponentTag r2) {
            DynamicLoaderFactory.makeLoader(r1.getContext()).createNativeComponentTagApi().tagView(r1, r2);
        }

        public static NativeComponentTag valueOf(String r1) {
            return (NativeComponentTag) Enum.valueOf(NativeComponentTag.class, r1);
        }

        public static NativeComponentTag[] values() {
            return (NativeComponentTag[]) $VALUES.clone();
        }
    }

    @Keep
    public interface NativeLoadAdConfig extends Ad.LoadAdConfig {
    }

    @Keep
    public static class Rating {
        private final NativeAdRatingApi mNativeAdRatingApi;

        @Benchmark
        Rating(NativeAdRatingApi r1) {
            this.mNativeAdRatingApi = r1;
        }

        @Nullable
        @Benchmark
        public static Rating fromJSONObject(JSONObject r1) {
            NativeAdRatingApi r2 = DynamicLoaderFactory.makeLoaderUnsafe().createNativeAdRatingApi(r1);
            if (r2 != null) goto L6;
            return null;
        L6:
            return new Rating(r2);
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public double getScale() {
            return this.mNativeAdRatingApi.getScale();
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public double getValue() {
            return this.mNativeAdRatingApi.getValue();
        }
    }

    @Benchmark
    NativeAdBase(Context r1, NativeAdBase r2) {
        this.mNativeAdBaseApi = DynamicLoaderFactory.makeLoader(r1).createNativeAdBaseApi(r2.mNativeAdBaseApi);
    }

    @Benchmark
    public NativeAdBase(Context r2, String r3) {
        this.mNativeAdBaseApi = DynamicLoaderFactory.makeLoader(r2).createNativeAdBaseApi(r2, r3);
    }

    @Benchmark
    public NativeAdBase(NativeAdBaseApi r1) {
        this.mNativeAdBaseApi = r1;
    }

    @Benchmark
    public static NativeAdBase fromBidPayload(Context r1, String r2, String r3) throws Exception {
        return DynamicLoaderFactory.makeLoader(r1).createNativeAdBaseFromBidPayload(r1, r2, r3);
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public NativeAdLoadConfigBuilder buildLoadAdConfig() {
        return this.mNativeAdBaseApi.buildLoadAdConfig(this);
    }

    @Override // com.facebook.ads.Ad
    public void destroy() {
        this.mNativeAdBaseApi.destroy();
    }

    @Benchmark
    public void downloadMedia() {
        this.mNativeAdBaseApi.downloadMedia();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdBodyText() {
        return this.mNativeAdBaseApi.getAdBodyText();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdCallToAction() {
        return this.mNativeAdBaseApi.getAdCallToAction();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public Image getAdChoicesIcon() {
        if (this.mNativeAdBaseApi.getAdChoicesIcon() != null) goto L6;
        return null;
    L6:
        return new Image(this.mNativeAdBaseApi.getAdChoicesIcon());
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdChoicesImageUrl() {
        return this.mNativeAdBaseApi.getAdChoicesImageUrl();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdChoicesLinkUrl() {
        return this.mNativeAdBaseApi.getAdChoicesLinkUrl();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdChoicesText() {
        return this.mNativeAdBaseApi.getAdChoicesText();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public Image getAdCoverImage() {
        if (this.mNativeAdBaseApi.getAdCoverImage() != null) goto L6;
        return null;
    L6:
        return new Image(this.mNativeAdBaseApi.getAdCoverImage());
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdHeadline() {
        return this.mNativeAdBaseApi.getAdHeadline();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public Image getAdIcon() {
        if (this.mNativeAdBaseApi.getAdIcon() != null) goto L6;
        return null;
    L6:
        return new Image(this.mNativeAdBaseApi.getAdIcon());
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdLinkDescription() {
        return this.mNativeAdBaseApi.getAdLinkDescription();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdSocialContext() {
        return this.mNativeAdBaseApi.getAdSocialContext();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    @Deprecated
    public Rating getAdStarRating() {
        if (this.mNativeAdBaseApi.getAdStarRating() != null) goto L6;
        return null;
    L6:
        return new Rating(this.mNativeAdBaseApi.getAdStarRating());
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdTranslation() {
        return this.mNativeAdBaseApi.getAdTranslation();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdUntrimmedBodyText() {
        return this.mNativeAdBaseApi.getAdUntrimmedBodyText();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    @Deprecated
    public NativeAdViewAttributes getAdViewAttributes() {
        return new NativeAdViewAttributes();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdvertiserName() {
        return this.mNativeAdBaseApi.getAdvertiserName();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public float getAspectRatio() {
        return this.mNativeAdBaseApi.getAspectRatio();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getId() {
        return this.mNativeAdBaseApi.getId();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public NativeAdBaseApi getInternalNativeAd() {
        return this.mNativeAdBaseApi;
    }

    @Override // com.facebook.ads.Ad
    public String getPlacementId() {
        return this.mNativeAdBaseApi.getPlacementId();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public Drawable getPreloadedIconViewDrawable() {
        return this.mNativeAdBaseApi.getPreloadedIconViewDrawable();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getPromotedTranslation() {
        return this.mNativeAdBaseApi.getPromotedTranslation();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getSponsoredTranslation() {
        return this.mNativeAdBaseApi.getSponsoredTranslation();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public boolean hasCallToAction() {
        return this.mNativeAdBaseApi.hasCallToAction();
    }

    @Override // com.facebook.ads.Ad
    public boolean isAdInvalidated() {
        return this.mNativeAdBaseApi.isAdInvalidated();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public boolean isAdLoaded() {
        return this.mNativeAdBaseApi.isAdLoaded();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    @Deprecated
    public boolean isNativeConfigEnabled() {
        return false;
    }

    @Override // com.facebook.ads.Ad
    public void loadAd() {
        this.mNativeAdBaseApi.loadAd();
    }

    @Benchmark
    public void loadAd(NativeLoadAdConfig r2) {
        this.mNativeAdBaseApi.loadAd(r2);
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public void onCtaBroadcast() {
        this.mNativeAdBaseApi.onCtaBroadcast();
    }

    @Override // com.facebook.ads.Ad
    @Deprecated
    public void setExtraHints(ExtraHints r2) {
        this.mNativeAdBaseApi.setExtraHints(r2);
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public void setOnTouchListener(View.OnTouchListener r2) {
        this.mNativeAdBaseApi.setOnTouchListener(r2);
    }

    @Benchmark
    public void unregisterView() {
        this.mNativeAdBaseApi.unregisterView();
    }
}
