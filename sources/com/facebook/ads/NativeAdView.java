package com.facebook.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.NativeAdViewTypeApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class NativeAdView {

    @Keep
    @Deprecated
    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;

        @Deprecated
        public static final Type HEIGHT_300 = null;

        @Deprecated
        public static final Type HEIGHT_400 = null;
        private final int mEnumCode;
        private NativeAdViewTypeApi mNativeAdViewTypeApi;

        static {
            Type r0 = new Type("HEIGHT_300", 0, 2);
            HEIGHT_300 = r0;
            Type r1 = new Type("HEIGHT_400", 1, 3);
            HEIGHT_400 = r1;
            $VALUES = new Type[]{r0, r1};
        }

        @Deprecated
        private Type(String r1, int r2, int r3) {
            super(r1, r2);
            this.mEnumCode = r3;
        }

        private NativeAdViewTypeApi getNativeAdViewTypeApi(int r2) {
            if (this.mNativeAdViewTypeApi != null) goto L6;
            this.mNativeAdViewTypeApi = DynamicLoaderFactory.makeLoaderUnsafe().createNativeAdViewTypeApi(r2);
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

        @Deprecated
        public int getHeight() {
            return getNativeAdViewTypeApi(this.mEnumCode).getHeight();
        }

        @Deprecated
        public int getValue() {
            return getNativeAdViewTypeApi(this.mEnumCode).getValue();
        }

        @Deprecated
        public int getWidth() {
            return getNativeAdViewTypeApi(this.mEnumCode).getWidth();
        }
    }

    public NativeAdView() {
    }

    public static View render(Context r1, NativeAd r2) {
        Preconditions.checkNotNull(r1, "context must be not null");
        Preconditions.checkNotNull(r2, "nativeAd must be not null");
        return DynamicLoaderFactory.makeLoader(r1).createNativeAdViewApi().render(r1, r2);
    }

    @Deprecated
    public static View render(Context r1, NativeAd r2, Type r3) {
        Preconditions.checkNotNull(r1, "context must be not null");
        Preconditions.checkNotNull(r2, "nativeAd must be not null");
        return DynamicLoaderFactory.makeLoader(r1).createNativeAdViewApi().render(r1, r2, r3);
    }

    @Deprecated
    public static View render(Context r1, NativeAd r2, Type r3, @Nullable NativeAdViewAttributes r4) {
        Preconditions.checkNotNull(r1, "context must be not null");
        Preconditions.checkNotNull(r2, "nativeAd must be not null");
        Preconditions.checkNotNull(r3, "type must be not null");
        return DynamicLoaderFactory.makeLoader(r1).createNativeAdViewApi().render(r1, r2, r3, r4);
    }

    public static View render(Context r1, NativeAd r2, @Nullable NativeAdViewAttributes r3) {
        Preconditions.checkNotNull(r1, "context must be not null");
        Preconditions.checkNotNull(r2, "nativeAd must be not null");
        return DynamicLoaderFactory.makeLoader(r1).createNativeAdViewApi().render(r1, r2, r3);
    }
}
