package com.applovin.mediation.nativeAds;

import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;

/* JADX INFO: loaded from: classes.dex */
public class MaxNativeAdViewBinder {

    @IdRes
    protected final int advertiserTextViewId;

    @IdRes
    protected final int bodyTextViewId;

    @IdRes
    protected final int callToActionButtonId;

    @IdRes
    protected final int iconContentViewId;

    @IdRes
    protected final int iconImageViewId;

    @LayoutRes
    protected final int layoutResourceId;
    protected final View mainView;

    @IdRes
    protected final int mediaContentFrameLayoutId;

    @IdRes
    protected final int mediaContentViewGroupId;

    @IdRes
    protected final int optionsContentFrameLayoutId;

    @IdRes
    protected final int optionsContentViewGroupId;

    @IdRes
    protected final int starRatingContentViewGroupId;
    protected final String templateType;

    @IdRes
    protected final int titleTextViewId;

    public static class Builder {
        private final View a;
        private final int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private String n;

        public Builder(@LayoutRes int r2) {
            this(r2, null);
        }

        private Builder(int r2, View r3) {
            this.c = -1;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.b = r2;
            this.a = r3;
        }

        public Builder(View r2) {
            this(-1, r2);
        }

        public MaxNativeAdViewBinder build() {
            return new MaxNativeAdViewBinder(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.j, this.h, this.i, this.k, this.l, this.m, this.n, null);
        }

        public Builder setAdvertiserTextViewId(@IdRes int r1) {
            this.d = r1;
            return this;
        }

        public Builder setBodyTextViewId(@IdRes int r1) {
            this.e = r1;
            return this;
        }

        public Builder setCallToActionButtonId(@IdRes int r1) {
            this.m = r1;
            return this;
        }

        @Deprecated
        protected Builder setIconContentViewId(@IdRes int r1) {
            this.g = r1;
            return this;
        }

        public Builder setIconImageViewId(@IdRes int r1) {
            this.f = r1;
            return this;
        }

        @Deprecated
        protected Builder setMediaContentFrameLayoutId(@IdRes int r1) {
            this.l = r1;
            return this;
        }

        public Builder setMediaContentViewGroupId(@IdRes int r1) {
            this.k = r1;
            return this;
        }

        @Deprecated
        protected Builder setOptionsContentFrameLayoutId(@IdRes int r1) {
            this.i = r1;
            return this;
        }

        public Builder setOptionsContentViewGroupId(@IdRes int r1) {
            this.h = r1;
            return this;
        }

        public Builder setStarRatingContentViewGroupId(@IdRes int r1) {
            this.j = r1;
            return this;
        }

        protected Builder setTemplateType(String r1) {
            this.n = r1;
            return this;
        }

        public Builder setTitleTextViewId(@IdRes int r1) {
            this.c = r1;
            return this;
        }
    }

    static /* synthetic */ class a {
    }

    private MaxNativeAdViewBinder(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, String r14) {
        this.mainView = r1;
        this.layoutResourceId = r2;
        this.titleTextViewId = r3;
        this.advertiserTextViewId = r4;
        this.bodyTextViewId = r5;
        this.iconImageViewId = r6;
        this.iconContentViewId = r7;
        this.starRatingContentViewGroupId = r8;
        this.optionsContentViewGroupId = r9;
        this.optionsContentFrameLayoutId = r10;
        this.mediaContentViewGroupId = r11;
        this.mediaContentFrameLayoutId = r12;
        this.callToActionButtonId = r13;
        this.templateType = r14;
    }

    /* synthetic */ MaxNativeAdViewBinder(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, String r14, a r15) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }
}
