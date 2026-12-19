package com.facebook.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.NativeAdViewTypeApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class NativeBannerAdView {

    @Keep
    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type HEIGHT_100 = null;
        public static final Type HEIGHT_120 = null;
        public static final Type HEIGHT_50 = null;
        private final int mEnumCode;

        @Nullable
        private NativeAdViewTypeApi mNativeAdViewTypeApi;

        static {
            Type r0 = new Type("HEIGHT_50", 0, 4);
            HEIGHT_50 = r0;
            Type r1 = new Type("HEIGHT_100", 1, 0);
            HEIGHT_100 = r1;
            Type r3 = new Type("HEIGHT_120", 2, 1);
            HEIGHT_120 = r3;
            $VALUES = new Type[]{r0, r1, r3};
        }

        private Type(String r1, int r2, int r3) {
            super(r1, r2);
            this.mEnumCode = r3;
        }

        private NativeAdViewTypeApi getNativeAdViewTypeApi() {
            if (this.mNativeAdViewTypeApi != null) goto L6;
            this.mNativeAdViewTypeApi = DynamicLoaderFactory.makeLoaderUnsafe().createNativeAdViewTypeApi(this.mEnumCode);
        L6:
            return this.mNativeAdViewTypeApi;
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public int getEnumCode() {
            return this.mEnumCode;
        }

        public int getHeight() {
            return getNativeAdViewTypeApi().getHeight();
        }

        public int getValue() {
            return getNativeAdViewTypeApi().getValue();
        }

        public int getWidth() {
            return getNativeAdViewTypeApi().getWidth();
        }
    }

    public NativeBannerAdView() {
    }

    public static View render(Context r2, NativeBannerAd r3, Type r4) {
        Preconditions.checkNotNull(r2, "context must be not null");
        Preconditions.checkNotNull(r3, "nativeBannerAd must be not null");
        Preconditions.checkNotNull(r4, "type must be not null");
        return DynamicLoaderFactory.makeLoader(r2).createNativeBannerAdViewApi().render(r2, r3, r4, null);
    }

    public static View render(Context r1, NativeBannerAd r2, Type r3, NativeAdViewAttributes r4) {
        Preconditions.checkNotNull(r1, "context must be not null");
        Preconditions.checkNotNull(r2, "nativeBannerAd must be not null");
        Preconditions.checkNotNull(r3, "type must be not null");
        return DynamicLoaderFactory.makeLoader(r1).createNativeBannerAdViewApi().render(r1, r2, r3, r4);
    }
}
