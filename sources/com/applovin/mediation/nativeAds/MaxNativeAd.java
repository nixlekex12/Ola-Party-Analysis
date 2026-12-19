package com.applovin.mediation.nativeAds;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.applovin.impl.mediation.nativeAds.MaxNativeAdImpl;
import com.applovin.mediation.MaxAdFormat;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxNativeAd extends MaxNativeAdImpl {
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final MaxAdFormat format;
    private final MaxNativeAdImage icon;
    private final View iconView;
    private boolean isExpired;
    private final MaxNativeAdImage mainImage;
    private final float mediaContentAspectRatio;
    private final View mediaView;
    private MaxNativeAdView nativeAdView;
    private final View optionsView;
    private final Double starRating;
    private final String title;

    public static class Builder {
        private MaxAdFormat a;
        private String b;
        private String c;
        private String d;
        private String e;
        private MaxNativeAdImage f;
        private View g;
        private View h;
        private View i;
        private MaxNativeAdImage j;
        private float k;
        private Double l;

        public Builder() {
        }

        static /* synthetic */ MaxAdFormat a(Builder r0) {
            return r0.a;
        }

        static /* synthetic */ String b(Builder r0) {
            return r0.b;
        }

        static /* synthetic */ float c(Builder r0) {
            return r0.k;
        }

        static /* synthetic */ Double d(Builder r0) {
            return r0.l;
        }

        static /* synthetic */ String e(Builder r0) {
            return r0.c;
        }

        static /* synthetic */ String f(Builder r0) {
            return r0.d;
        }

        static /* synthetic */ String g(Builder r0) {
            return r0.e;
        }

        static /* synthetic */ MaxNativeAdImage h(Builder r0) {
            return r0.f;
        }

        static /* synthetic */ View i(Builder r0) {
            return r0.g;
        }

        static /* synthetic */ View j(Builder r0) {
            return r0.h;
        }

        static /* synthetic */ View k(Builder r0) {
            return r0.i;
        }

        static /* synthetic */ MaxNativeAdImage l(Builder r0) {
            return r0.j;
        }

        public MaxNativeAd build() {
            return new MaxNativeAd(this);
        }

        public Builder setAdFormat(MaxAdFormat r1) {
            this.a = r1;
            return this;
        }

        public Builder setAdvertiser(String r1) {
            this.c = r1;
            return this;
        }

        public Builder setBody(String r1) {
            this.d = r1;
            return this;
        }

        public Builder setCallToAction(String r1) {
            this.e = r1;
            return this;
        }

        public Builder setIcon(MaxNativeAdImage r1) {
            this.f = r1;
            return this;
        }

        public Builder setIconView(View r1) {
            this.g = r1;
            return this;
        }

        public Builder setMainImage(MaxNativeAdImage r1) {
            this.j = r1;
            return this;
        }

        public Builder setMediaContentAspectRatio(float r1) {
            this.k = r1;
            return this;
        }

        public Builder setMediaView(View r1) {
            this.i = r1;
            return this;
        }

        public Builder setOptionsView(View r1) {
            this.h = r1;
            return this;
        }

        public Builder setStarRating(Double r1) {
            this.l = r1;
            return this;
        }

        public Builder setTitle(String r1) {
            this.b = r1;
            return this;
        }
    }

    public static class MaxNativeAdImage {
        private Drawable a;
        private Uri b;

        public MaxNativeAdImage(Drawable r1) {
            this.a = r1;
        }

        public MaxNativeAdImage(Uri r1) {
            this.b = r1;
        }

        @Nullable
        public Drawable getDrawable() {
            return this.a;
        }

        @Nullable
        public Uri getUri() {
            return this.b;
        }
    }

    public MaxNativeAd(Builder r6) {
        this.format = Builder.a(r6);
        this.title = Builder.b(r6);
        this.advertiser = Builder.e(r6);
        this.body = Builder.f(r6);
        this.callToAction = Builder.g(r6);
        this.icon = Builder.h(r6);
        this.iconView = Builder.i(r6);
        this.optionsView = Builder.j(r6);
        this.mediaView = Builder.k(r6);
        this.mainImage = Builder.l(r6);
        this.mediaContentAspectRatio = Builder.c(r6);
        Double r7 = Builder.d(r6);
        if (r7 != null) goto L5;
    L7:
        r7 = null;
    L8:
        this.starRating = r7;
        return;
    L5:
        if (r7.doubleValue() < 3.0d) goto L7;
        goto L7
    }

    @Nullable
    public final String getAdvertiser() {
        return this.advertiser;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final String getCallToAction() {
        return this.callToAction;
    }

    @NonNull
    public final MaxAdFormat getFormat() {
        return this.format;
    }

    @Nullable
    public final MaxNativeAdImage getIcon() {
        return this.icon;
    }

    @Nullable
    public final View getIconView() {
        return this.iconView;
    }

    @Nullable
    public final MaxNativeAdImage getMainImage() {
        return this.mainImage;
    }

    public final float getMediaContentAspectRatio() {
        return this.mediaContentAspectRatio;
    }

    @Nullable
    public final View getMediaView() {
        return this.mediaView;
    }

    @Nullable
    public final View getOptionsView() {
        return this.optionsView;
    }

    @Nullable
    public final Double getStarRating() {
        return this.starRating;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public boolean isContainerClickable() {
        return false;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    @UiThread
    public void performClick() {
        MaxNativeAdView r0 = this.nativeAdView;
        if (r0 == null) goto L8;
        Button r1 = r0.getCallToActionButton();
        if (r1 == null) goto L9;
        r1.performClick();
        return;
    L9:
        return;
    }

    public boolean prepareForInteraction(List<View> r1, ViewGroup r2) {
        return false;
    }

    @Deprecated
    public void prepareViewForInteraction(MaxNativeAdView r1) {
    }

    public void setExpired() {
        this.isExpired = true;
    }

    public void setNativeAdView(MaxNativeAdView r1) {
        this.nativeAdView = r1;
    }

    public boolean shouldPrepareViewForInteractionOnMainThread() {
        return true;
    }
}
