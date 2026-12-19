package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface PAGNativeAdData {

    public static final enum PAGNativeMediaType extends Enum<PAGNativeMediaType> {
        public static final PAGNativeMediaType PAGNativeMediaTypeImage = null;
        public static final PAGNativeMediaType PAGNativeMediaTypeVideo = null;
        private static final /* synthetic */ PAGNativeMediaType[] pvs = null;

        static {
            PAGNativeMediaType r0 = new PAGNativeMediaType("PAGNativeMediaTypeImage", 0);
            PAGNativeMediaTypeImage = r0;
            PAGNativeMediaType r1 = new PAGNativeMediaType("PAGNativeMediaTypeVideo", 1);
            PAGNativeMediaTypeVideo = r1;
            pvs = new PAGNativeMediaType[]{r0, r1};
        }

        private PAGNativeMediaType(String r1, int r2) {
            super(r1, r2);
        }

        public static PAGNativeMediaType valueOf(String r1) {
            return (PAGNativeMediaType) Enum.valueOf(PAGNativeMediaType.class, r1);
        }

        public static PAGNativeMediaType[] values() {
            return (PAGNativeMediaType[]) pvs.clone();
        }
    }

    @Nullable
    View getAdChoicesView();

    View getAdLogoView();

    String getButtonText();

    String getDescription();

    PAGImageItem getIcon();

    PAGNativeMediaType getMediaType();

    PAGMediaView getMediaView();

    String getTitle();
}
