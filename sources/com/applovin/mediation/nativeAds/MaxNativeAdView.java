package com.applovin.mediation.nativeAds;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.applovin.impl.ee;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.nativeAd.AppLovinStarRatingView;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.live.party.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class MaxNativeAdView extends FrameLayout {
    private final View a;
    private final TextView b;
    private final TextView c;
    private final TextView d;
    private final Button f;
    private final ImageView g;
    private final FrameLayout h;
    private final ViewGroup i;
    private final FrameLayout j;
    private final ViewGroup k;
    private final ViewGroup l;
    private final FrameLayout m;
    private com.applovin.impl.mediation.ads.b n;

    class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ WeakReference a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ MaxNativeAdView c;

        a(MaxNativeAdView r1, WeakReference r2, ViewGroup r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver r0 = (ViewTreeObserver) this.a.get();
            if (r0 != null) goto L5;
        L7:
            k.A0.L();
            if (t.a() == false) goto L10;
            k.A0.L().k("MaxNativeAdView", "Failed to remove onPreDrawListener since the view tree observer is not alive.");
        L10:
            this.a.clear();
            LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            r1.height = ((View) this.b.getParent()).getWidth();
            this.b.setLayoutParams(r1);
            return true;
        L5:
            if (r0.isAlive() == false) goto L7;
            r0.removeOnPreDrawListener(this);
            goto L10
        }
    }

    public MaxNativeAdView(MaxNativeAd r2, Activity r3) {
        this(r2, null, r3);
    }

    public MaxNativeAdView(@Nullable MaxNativeAd r5, MaxNativeAdViewBinder r6, Context r7) {
        super(r7);
        if (r6.templateType == null) goto L5;
        boolean r0 = true;
    L6:
        if (r5 == null) goto L8;
        MaxAdFormat r2 = r5.getFormat();
    L9:
        View r3 = r6.mainView;
        if (r3 == null) goto L12;
        this.a = r3;
    L16:
        addView(this.a);
        this.b = (TextView) findViewById(r6.titleTextViewId);
        this.c = (TextView) findViewById(r6.advertiserTextViewId);
        this.d = (TextView) findViewById(r6.bodyTextViewId);
        this.f = (Button) findViewById(r6.callToActionButtonId);
        this.g = (ImageView) findViewById(r6.iconImageViewId);
        this.h = (FrameLayout) findViewById(r6.iconContentViewId);
        this.i = (ViewGroup) findViewById(r6.optionsContentViewGroupId);
        this.j = (FrameLayout) findViewById(r6.optionsContentFrameLayoutId);
        this.k = (ViewGroup) findViewById(r6.starRatingContentViewGroupId);
        this.l = (ViewGroup) findViewById(r6.mediaContentViewGroupId);
        this.m = (FrameLayout) findViewById(r6.mediaContentFrameLayoutId);
        if (r5 == null) goto L20;
        a(r5);
        return;
    L20:
        return;
    L12:
        if (r0 == false) goto L14;
        int r1 = a(r6.templateType, r2);
    L15:
        this.a = LayoutInflater.from(r7).inflate(r1, this, false);
        goto L16
    L14:
        r1 = r6.layoutResourceId;
        goto L15
    L8:
        r2 = MaxAdFormat.NATIVE;
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    @Deprecated
    public MaxNativeAdView(@Nullable MaxNativeAd r1, @Nullable String r2, Activity r3) {
        this(r1, r2, r3.getApplicationContext());
    }

    public MaxNativeAdView(@Nullable MaxNativeAd r3, @Nullable String r4, Context r5) {
        this(r3, new MaxNativeAdViewBinder.Builder(-1).setTemplateType(r4).setTitleTextViewId(R.id.applovin_native_title_text_view).setAdvertiserTextViewId(R.id.applovin_native_advertiser_text_view).setBodyTextViewId(R.id.applovin_native_body_text_view).setCallToActionButtonId(R.id.applovin_native_cta_button).setIconImageViewId(R.id.applovin_native_icon_image_view).setIconContentViewId(R.id.applovin_native_icon_view).setOptionsContentViewGroupId(R.id.applovin_native_options_view).setOptionsContentFrameLayoutId(R.id.applovin_native_options_view).setStarRatingContentViewGroupId(R.id.applovin_native_star_rating_view).setMediaContentViewGroupId(R.id.applovin_native_media_content_view).setMediaContentFrameLayoutId(R.id.applovin_native_media_content_view).build(), r5);
    }

    public MaxNativeAdView(MaxNativeAdViewBinder r2, Context r3) {
        this(null, r2, r3);
    }

    public MaxNativeAdView(String r2, Context r3) {
        this(null, r2, r3);
    }

    private int a(String r3, MaxAdFormat r4) {
        if (r4 != MaxAdFormat.NATIVE) goto L15;
        if ("small_template_1".equalsIgnoreCase(r3) == false) goto L9;
        return R.layout.max_native_ad_small_template_1;
    L9:
        if ("medium_template_1".equalsIgnoreCase(r3) == false) goto L13;
        return R.layout.max_native_ad_medium_template_1;
    L13:
        throw new IllegalArgumentException("Attempting to render MAX native ad with invalid format: " + r3);
    L15:
        if (r4 != MaxAdFormat.BANNER) goto L34;
        if ("vertical_banner_template".equals(r3) == false) goto L21;
        return R.layout.max_native_ad_vertical_banner_view;
    L21:
        if ("media_banner_template".equals(r3) == false) goto L23;
        return R.layout.max_native_ad_media_banner_view;
    L23:
        if ("no_body_banner_template".equals(r3) == false) goto L26;
        return R.layout.max_native_ad_media_banner_view;
    L26:
        if ("vertical_media_banner_template".equals(r3) == false) goto L29;
        return R.layout.max_native_ad_vertical_media_banner_view;
    L29:
        return R.layout.max_native_ad_banner_view;
    L34:
        if (r4 != MaxAdFormat.LEADER) goto L42;
        if ("vertical_leader_template".equals(r3) == false) goto L39;
        return R.layout.max_native_ad_vertical_leader_view;
    L39:
        return R.layout.max_native_ad_leader_view;
    L42:
        if (r4 != MaxAdFormat.MREC) goto L46;
        return R.layout.max_native_ad_mrec_view;
    L46:
        throw new IllegalArgumentException("Unsupported ad format: " + r4);
    }

    private /* synthetic */ void a() {
        setSelected(true);
    }

    private void a(MaxNativeAd r7) {
        if (this.b != null) goto L6;
        t.j("MaxNativeAdView", "Rendering template ad view without title text view");
    L10:
        if (this.c == null) goto L16;
        if (StringUtils.isValidString(r7.getAdvertiser()) == false) goto L14;
        this.c.setText(r7.getAdvertiser());
        goto L16
    L14:
        this.c.setVisibility(8);
    L16:
        if (this.d == null) goto L28;
        if (StringUtils.isValidString(r7.getBody()) == false) goto L21;
        this.d.setText(r7.getBody());
        goto L28
    L21:
        if (r7.getFormat() != MaxAdFormat.NATIVE) goto L23;
    L26:
        this.d.setVisibility(8);
        goto L28
    L23:
        if (r7.getFormat() == MaxAdFormat.MREC) goto L26;
        this.d.setVisibility(4);
    L28:
        if (this.f != null) goto L30;
    L39:
        MaxNativeAd.MaxNativeAdImage r0 = r7.getIcon();
        View r2 = r7.getIconView();
        FrameLayout r3 = this.h;
        if (r3 == null) goto L56;
        if (r0 != null) goto L43;
    L53:
        if (r2 == null) goto L55;
        r2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.h.removeAllViews();
        this.h.addView(r2);
        goto L56
    L55:
        r3.setVisibility(8);
        goto L56
    L43:
        if (this.g == null) goto L53;
        if (r0.getDrawable() == null) goto L48;
        this.g.setImageDrawable(r0.getDrawable());
        goto L56
    L48:
        if (r0.getUri() != null) goto L50;
    L52:
        this.h.setVisibility(8);
        goto L56
    L50:
        if (StringUtils.isValidString(r0.getUri().toString()) == false) goto L52;
        ImageViewUtils.setAndDownscaleImageUri(this.g, r0.getUri());
    L56:
        View r1 = r7.getOptionsView();
        FrameLayout r4 = this.j;
        if (r4 == null) goto L60;
        if (r1 == null) goto L60;
        r1.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.j.addView(r1);
        this.j.bringToFront();
    L62:
        View r5 = r7.getMediaView();
        if (this.m == null) goto L70;
        if (r5 == null) goto L67;
        r5.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.m.addView(r5);
        goto L70
    L67:
        if (r7.getFormat() != MaxAdFormat.LEADER) goto L70;
        this.m.setVisibility(8);
    L70:
        if (this.k == null) goto L75;
        Double r8 = r7.getStarRating();
        if (r8 == null) goto L74;
        this.k.removeAllViews();
        AppLovinStarRatingView r6 = new AppLovinStarRatingView(r8, getContext());
        r6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.k.addView(r6);
        goto L75
    L74:
        this.k.setVisibility(8);
    L75:
        b();
        postDelayed(new b(this), 2000);
        return;
    L60:
        if (r4 == null) goto L62;
        r4.setVisibility(8);
        goto L62
    L30:
        if (StringUtils.isValidString(r7.getCallToAction()) == false) goto L33;
        this.f.setText(r7.getCallToAction());
        goto L39
    L33:
        if (r7.getFormat() != MaxAdFormat.NATIVE) goto L35;
    L38:
        this.f.setVisibility(8);
        goto L39
    L35:
        if (r7.getFormat() == MaxAdFormat.MREC) goto L38;
        this.f.setVisibility(4);
        goto L39
    L6:
        if (StringUtils.isValidString(r7.getTitle()) == false) goto L8;
        this.b.setText(r7.getTitle());
        goto L10
    L8:
        this.b.setVisibility(8);
        goto L10
    }

    private static /* synthetic */ void a(MaxNativeAd r0, View r1) {
        r0.performClick();
    }

    private void b() {
        ViewGroup r0 = (ViewGroup) findViewById(R.id.applovin_native_inner_parent_layout);
        if (r0 != null) goto L5;
        return;
    L5:
        ViewTreeObserver r1 = getViewTreeObserver();
        if (r1.isAlive() == true) goto L8;
        return;
    L8:
        r1.addOnPreDrawListener(new a(this, new WeakReference(r1), r0));
    }

    public static /* synthetic */ void b(MaxNativeAd r0, View r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void c(MaxNativeAdView r0) {
        r0.a();
    }

    @Nullable
    public com.applovin.impl.mediation.ads.b getAdViewTracker() {
        return this.n;
    }

    public TextView getAdvertiserTextView() {
        return this.c;
    }

    public TextView getBodyTextView() {
        return this.d;
    }

    public Button getCallToActionButton() {
        return this.f;
    }

    public List<View> getClickableViews() {
        ArrayList r0 = new ArrayList(5);
        TextView r1 = this.b;
        if (r1 == null) goto L5;
        r0.add(r1);
    L5:
        TextView r2 = this.c;
        if (r2 == null) goto L8;
        r0.add(r2);
    L8:
        TextView r3 = this.d;
        if (r3 == null) goto L11;
        r0.add(r3);
    L11:
        Button r4 = this.f;
        if (r4 == null) goto L14;
        r0.add(r4);
    L14:
        ImageView r5 = this.g;
        if (r5 == null) goto L17;
        r0.add(r5);
    L17:
        return r0;
    }

    @Deprecated
    public FrameLayout getIconContentView() {
        return this.h;
    }

    public ImageView getIconImageView() {
        return this.g;
    }

    public View getMainView() {
        return this.a;
    }

    @Deprecated
    public FrameLayout getMediaContentView() {
        return this.m;
    }

    public ViewGroup getMediaContentViewGroup() {
        ViewGroup r0 = this.l;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.m;
    }

    @Deprecated
    public FrameLayout getOptionsContentView() {
        return this.j;
    }

    public ViewGroup getOptionsContentViewGroup() {
        ViewGroup r0 = this.i;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.j;
    }

    public ViewGroup getStarRatingContentViewGroup() {
        return this.k;
    }

    public TextView getTitleTextView() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.applovin.impl.mediation.ads.b r0 = this.n;
        if (r0 == null) goto L6;
        r0.c();
    L6:
        if (isHardwareAccelerated() == true) goto L9;
        t.j("MaxNativeAdView", "Attached to non-hardware accelerated window: some native ad views require hardware accelerated Activities to render properly.");
        return;
    }

    public void recycle() {
        setOnClickListener(null);
        com.applovin.impl.mediation.ads.b r1 = this.n;
        if (r1 == null) goto L5;
        r1.a();
        this.n = null;
    L5:
        View r0 = this.a;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.getParent() == this) goto L15;
        ViewGroup r2 = (ViewGroup) this.a.getParent();
        if (r2 == null) goto L12;
        r2.removeAllViews();
        removeView(r2);
    L12:
        addView(this.a);
        return;
    }

    public void render(ee r4, com.applovin.impl.mediation.ads.a.InterfaceC0128a r5, k r6) {
        recycle();
        if (r4.p0().get() == true) goto L5;
    L6:
        this.n = new com.applovin.impl.mediation.ads.b(r4, this, r5, r6);
    L7:
        final MaxNativeAd r7 = r4.getNativeAd();
        if (r4.q0() == true) goto L10;
    L15:
        boolean r8 = StringUtils.isValidString(r4.o0());
        r6.L();
        if (r8 == false) goto L22;
        if (t.a() == false) goto L20;
        r6.L().a("MaxNativeAdView", "Rendering template ad view");
    L20:
        a(r7);
        return;
    L22:
        if (t.a() == false) goto L24;
        r6.L().a("MaxNativeAdView", "Rendering custom ad view");
    L24:
        renderCustomNativeAdView(r7);
        return;
    L10:
        if (r7.isContainerClickable() == false) goto L15;
        r6.L();
        if (t.a() == false) goto L14;
        r6.L().a("MaxNativeAdView", "Enabling container click");
    L14:
        setOnClickListener(new com.applovin.mediation.nativeAds.a(r7));
        goto L15
    L5:
        if (r4.n0().get() == true) goto L7;
        goto L6
    }

    public void renderCustomNativeAdView(MaxNativeAd r4) {
        TextView r0 = this.b;
        if (r0 == null) goto L5;
        r0.setText(r4.getTitle());
    L5:
        TextView r1 = this.d;
        if (r1 == null) goto L8;
        r1.setText(r4.getBody());
    L8:
        TextView r2 = this.c;
        if (r2 == null) goto L11;
        r2.setText(r4.getAdvertiser());
    L11:
        Button r3 = this.f;
        if (r3 == null) goto L14;
        r3.setText(r4.getCallToAction());
    L14:
        MaxNativeAd.MaxNativeAdImage r5 = r4.getIcon();
        ImageView r6 = this.g;
        if (r6 != null) goto L17;
    L26:
        View r7 = r4.getMediaView();
        ViewGroup r8 = this.l;
        if (r8 == null) goto L34;
        r8.removeAllViews();
        if (r7 == null) goto L34;
        ViewParent r9 = r7.getParent();
        if (r9 == null) goto L33;
        ((ViewGroup) r9).removeAllViews();
    L33:
        r7.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.l.addView(r7);
    L34:
        View r10 = r4.getOptionsView();
        ViewGroup r11 = this.i;
        if (r11 == null) goto L42;
        r11.removeAllViews();
        if (r10 == null) goto L42;
        ViewParent r12 = r10.getParent();
        if (r12 == null) goto L41;
        ((ViewGroup) r12).removeAllViews();
    L41:
        r10.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.i.addView(r10);
        this.i.bringToFront();
    L42:
        ViewGroup r13 = this.k;
        if (r13 == null) goto L48;
        r13.removeAllViews();
        Double r14 = r4.getStarRating();
        if (r14 == null) goto L49;
        AppLovinStarRatingView r15 = new AppLovinStarRatingView(r14, getContext());
        r15.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.k.addView(r15);
        return;
    L49:
        return;
    L48:
        return;
    L17:
        if (r5 != null) goto L19;
        r6.setImageDrawable(null);
        goto L26
    L19:
        if (r5.getDrawable() == null) goto L22;
        this.g.setImageDrawable(r5.getDrawable());
        goto L26
    L22:
        if (r5.getUri() == null) goto L24;
        ImageViewUtils.setAndDownscaleImageUri(this.g, r5.getUri());
        goto L26
    L24:
        this.g.setImageDrawable(null);
        goto L26
    }
}
