package com.facebook.ads;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.NativeAdViewAttributesApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class NativeAdViewAttributes {
    private final NativeAdViewAttributesApi mNativeAdViewAttributesApi;

    @Deprecated
    public NativeAdViewAttributes() {
        this.mNativeAdViewAttributesApi = DynamicLoaderFactory.makeLoaderUnsafe().createNativeAdViewAttributesApi();
    }

    public NativeAdViewAttributes(Context r1) {
        this.mNativeAdViewAttributesApi = DynamicLoaderFactory.makeLoader(r1).createNativeAdViewAttributesApi();
    }

    @Deprecated
    public boolean getAutoplay() {
        return AdSettings.isVideoAutoplay();
    }

    @Deprecated
    public boolean getAutoplayOnMobile() {
        return AdSettings.isVideoAutoplayOnMobile();
    }

    @Deprecated
    public int getBackgroundColor() {
        return 0;
    }

    @Deprecated
    public int getButtonBorderColor() {
        return 0;
    }

    @Deprecated
    public int getButtonColor() {
        return 0;
    }

    @Deprecated
    public int getButtonTextColor() {
        return 0;
    }

    @Deprecated
    public int getDescriptionTextColor() {
        return 0;
    }

    @Deprecated
    public int getDescriptionTextSize() {
        return 0;
    }

    public NativeAdViewAttributesApi getInternalAttributes() {
        return this.mNativeAdViewAttributesApi;
    }

    @Deprecated
    public int getTitleTextColor() {
        return 0;
    }

    @Deprecated
    public int getTitleTextSize() {
        return 0;
    }

    @Nullable
    @Deprecated
    public Typeface getTypeface() {
        return null;
    }

    @Deprecated
    public NativeAdViewAttributes setAutoplay(boolean r1) {
        return this;
    }

    @Deprecated
    public NativeAdViewAttributes setAutoplayOnMobile(boolean r1) {
        return this;
    }

    public NativeAdViewAttributes setBackgroundColor(int r2) {
        this.mNativeAdViewAttributesApi.setBackgroundColor(r2);
        return this;
    }

    public NativeAdViewAttributes setButtonBorderColor(int r2) {
        this.mNativeAdViewAttributesApi.setCTABorderColor(r2);
        return this;
    }

    public NativeAdViewAttributes setButtonColor(int r2) {
        this.mNativeAdViewAttributesApi.setCTABackgroundColor(r2);
        return this;
    }

    public NativeAdViewAttributes setButtonTextColor(int r2) {
        this.mNativeAdViewAttributesApi.setCTATextColor(r2);
        return this;
    }

    public NativeAdViewAttributes setDescriptionTextColor(int r2) {
        this.mNativeAdViewAttributesApi.setSecondaryTextColor(r2);
        return this;
    }

    public NativeAdViewAttributes setTitleTextColor(int r2) {
        this.mNativeAdViewAttributesApi.setPrimaryTextColor(r2);
        return this;
    }

    public NativeAdViewAttributes setTypeface(Typeface r2) {
        this.mNativeAdViewAttributesApi.setTypeface(r2);
        return this;
    }
}
