package com.facebook.ads;

import android.content.Context;
import androidx.annotation.Keep;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class AudienceNetworkAds {
    public static final String TAG = "FBAudienceNetwork";

    @Keep
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdFormat {
        public static final int BANNER = 1;
        public static final int INTERSTITIAL = 2;
        public static final int NATIVE = 4;
        public static final int NATIVE_BANNER = 5;
        public static final int REWARDED_VIDEO = 6;
        public static final int UNKNOWN = 0;
    }

    @Keep
    public interface InitListener {
        void onInitialized(InitResult r1);
    }

    @Keep
    public interface InitResult {
        String getMessage();

        boolean isSuccess();
    }

    @Keep
    public interface InitSettingsBuilder {
        void initialize();

        InitSettingsBuilder withInitListener(InitListener r1);

        InitSettingsBuilder withMediationService(String r1);

        InitSettingsBuilder withPlacementIds(List<String> r1);
    }

    private AudienceNetworkAds() {
    }

    public static InitSettingsBuilder buildInitSettings(Context r1) {
        Preconditions.checkNotNull(r1, "Context can not be null.");
        return new com.facebook.ads.internal.api.InitSettingsBuilder(r1);
    }

    public static int getAdFormatForPlacement(Context r0, String r1) {
        return DynamicLoaderFactory.makeLoader(r0).createAudienceNetworkAdsApi().getAdFormatForPlacement(r1);
    }

    public static void initialize(Context r2) {
        Preconditions.checkNotNull(r2, "Context can not be null.");
        DynamicLoaderFactory.initialize(r2, null, null, false);
    }

    public static boolean isInitialized(Context r1) {
        if (DynamicLoaderFactory.getDynamicLoader() != null) goto L7;
        return false;
    L7:
        return DynamicLoaderFactory.makeLoader(r1).createAudienceNetworkAdsApi().isInitialized();
    }
}
