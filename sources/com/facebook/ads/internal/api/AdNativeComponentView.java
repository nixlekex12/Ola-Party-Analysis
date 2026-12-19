package com.facebook.ads.internal.api;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public abstract class AdNativeComponentView extends RelativeLayout implements AdComponentView {

    @Nullable
    protected AdComponentViewApi mAdComponentViewApi;
    private final AdComponentViewParentApi mAdComponentViewParentApi;

    class a implements AdComponentViewParentApi {
        final /* synthetic */ AdNativeComponentView a;

        a(AdNativeComponentView r1) {
            this.a = r1;
        }

        @Override // com.facebook.ads.internal.api.AdComponentView
        public void addView(View r2) {
            AdNativeComponentView.access$901(this.a, r2);
        }

        @Override // com.facebook.ads.internal.api.AdComponentView
        public void addView(View r2, int r3) {
            AdNativeComponentView.access$1001(this.a, r2, r3);
        }

        @Override // com.facebook.ads.internal.api.AdComponentView
        public void addView(View r2, int r3, int r4) {
            AdNativeComponentView.access$1201(this.a, r2, r3, r4);
        }

        @Override // com.facebook.ads.internal.api.AdComponentView
        public void addView(View r2, int r3, ViewGroup.LayoutParams r4) {
            AdNativeComponentView.access$801(this.a, r2, r3, r4);
        }

        @Override // com.facebook.ads.internal.api.AdComponentView, android.view.ViewManager
        public void addView(View r2, ViewGroup.LayoutParams r3) {
            AdNativeComponentView.access$1101(this.a, r2, r3);
        }

        @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
        public void bringChildToFront(View r2) {
            AdNativeComponentView.access$501(this.a, r2);
        }

        @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
        public void onAttachedToWindow() {
            AdNativeComponentView.access$301(this.a);
        }

        @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
        public void onDetachedFromWindow() {
            AdNativeComponentView.access$401(this.a);
        }

        @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
        public void onMeasure(int r2, int r3) {
            AdNativeComponentView.access$101(this.a, r2, r3);
        }

        @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
        public void onVisibilityChanged(View r2, int r3) {
            AdNativeComponentView.access$701(this.a, r2, r3);
        }

        @Override // com.facebook.ads.internal.api.AdComponentView
        public void onWindowFocusChanged(boolean r2) {
            AdNativeComponentView.access$601(this.a, r2);
        }

        @Override // com.facebook.ads.internal.api.AdComponentView
        public void setLayoutParams(ViewGroup.LayoutParams r2) {
            AdNativeComponentView.access$001(this.a, r2);
        }

        @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
        public void setMeasuredDimension(int r2, int r3) {
            AdNativeComponentView.access$201(this.a, r2, r3);
        }
    }

    public AdNativeComponentView(Context r1) {
        super(r1);
        this.mAdComponentViewParentApi = new a(this);
    }

    public AdNativeComponentView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mAdComponentViewParentApi = new a(this);
    }

    public AdNativeComponentView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mAdComponentViewParentApi = new a(this);
    }

    @RequiresApi
    public AdNativeComponentView(Context r1, AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
        this.mAdComponentViewParentApi = new a(this);
    }

    static /* synthetic */ void access$001(AdNativeComponentView r0, ViewGroup.LayoutParams r1) {
        super.setLayoutParams(r1);
    }

    static /* synthetic */ void access$1001(AdNativeComponentView r0, View r1, int r2) {
        super.addView(r1, r2);
    }

    static /* synthetic */ void access$101(AdNativeComponentView r0, int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    static /* synthetic */ void access$1101(AdNativeComponentView r0, View r1, ViewGroup.LayoutParams r2) {
        super.addView(r1, r2);
    }

    static /* synthetic */ void access$1201(AdNativeComponentView r0, View r1, int r2, int r3) {
        super.addView(r1, r2, r3);
    }

    static /* synthetic */ void access$201(AdNativeComponentView r0, int r1, int r2) {
        super.setMeasuredDimension(r1, r2);
    }

    static /* synthetic */ void access$301(AdNativeComponentView r0) {
        super.onAttachedToWindow();
    }

    static /* synthetic */ void access$401(AdNativeComponentView r0) {
        super.onDetachedFromWindow();
    }

    static /* synthetic */ void access$501(AdNativeComponentView r0, View r1) {
        super.bringChildToFront(r1);
    }

    static /* synthetic */ void access$601(AdNativeComponentView r0, boolean r1) {
        super.onWindowFocusChanged(r1);
    }

    static /* synthetic */ void access$701(AdNativeComponentView r0, View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
    }

    static /* synthetic */ void access$801(AdNativeComponentView r0, View r1, int r2, ViewGroup.LayoutParams r3) {
        super.addView(r1, r2, r3);
    }

    static /* synthetic */ void access$901(AdNativeComponentView r0, View r1) {
        super.addView(r1);
    }

    @Override // android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r2) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.addView(r2);
        return;
    L5:
        super.addView(r2);
    }

    @Override // android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r2, int r3) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.addView(r2, r3);
        return;
    L5:
        super.addView(r2, r3);
    }

    @Override // android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r2, int r3, int r4) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.addView(r2, r3, r4);
        return;
    L5:
        super.addView(r2, r3, r4);
    }

    @Override // android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r2, int r3, ViewGroup.LayoutParams r4) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.addView(r2, r3, r4);
        return;
    L5:
        super.addView(r2, r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r2, ViewGroup.LayoutParams r3) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.addView(r2, r3);
        return;
    L5:
        super.addView(r2, r3);
    }

    protected void attachAdComponentViewApi(AdComponentViewApiProvider r3) {
        if (DynamicLoaderFactory.isFallbackMode() == false) goto L6;
        return;
    L6:
        if (this.mAdComponentViewApi != null) goto L10;
        r3.getAdComponentViewApi().onAttachedToView(this, this.mAdComponentViewParentApi);
        this.mAdComponentViewApi = r3.getAdComponentViewApi();
        return;
    L10:
        throw new IllegalStateException("AdComponentViewApi can't be attached more then once.");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View r2) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.bringChildToFront(r2);
        return;
    L5:
        super.bringChildToFront(r2);
    }

    public abstract View getAdContentsView();

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void onAttachedToWindow() {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.onAttachedToWindow();
        return;
    L5:
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void onDetachedFromWindow() {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.onDetachedFromWindow();
        return;
    L5:
        super.onDetachedFromWindow();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.onMeasure(r2, r3);
        return;
    L5:
        super.onMeasure(r2, r3);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r2, int r3) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.onVisibilityChanged(r2, r3);
        return;
    L5:
        super.onVisibilityChanged(r2, r3);
    }

    @Override // android.view.View, com.facebook.ads.internal.api.AdComponentView
    public void onWindowFocusChanged(boolean r2) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.onWindowFocusChanged(r2);
        return;
    L5:
        super.onWindowFocusChanged(r2);
    }

    @Override // android.view.View, com.facebook.ads.internal.api.AdComponentView
    public void setLayoutParams(ViewGroup.LayoutParams r2) {
        AdComponentViewApi r0 = this.mAdComponentViewApi;
        if (r0 == null) goto L5;
        r0.setLayoutParams(r2);
        return;
    L5:
        super.setLayoutParams(r2);
    }
}
