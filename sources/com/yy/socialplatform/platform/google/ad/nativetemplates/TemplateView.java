package com.yy.socialplatform.platform.google.ad.nativetemplates;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes10.dex */
public class TemplateView extends FrameLayout {
    private int a;
    private a b;
    private NativeAd c;
    private NativeAdView d;
    private TextView f;
    private TextView g;

    @Nullable
    private RatingBar h;
    private TextView i;
    private ImageView j;
    private MediaView k;
    private Button l;
    private View m;

    public TemplateView(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        d(r1, r2);
    }

    public TemplateView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        d(r1, r2);
    }

    private boolean a(NativeAd r2) {
        String r0 = r2.getStore();
        String r3 = r2.getAdvertiser();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L7:
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return true;
    }

    private void b() {
        ColorDrawable r0 = this.b.e();
        if (r0 == null) goto L13;
        this.m.setBackground(r0);
        TextView r1 = this.f;
        if (r1 == null) goto L7;
        r1.setBackground(r0);
    L7:
        TextView r2 = this.g;
        if (r2 == null) goto L10;
        r2.setBackground(r0);
    L10:
        TextView r3 = this.i;
        if (r3 == null) goto L13;
        r3.setBackground(r0);
    L13:
        Typeface r4 = this.b.h();
        if (r4 == null) goto L18;
        TextView r5 = this.f;
        if (r5 == null) goto L18;
        r5.setTypeface(r4);
    L18:
        Typeface r6 = this.b.l();
        if (r6 == null) goto L23;
        TextView r7 = this.g;
        if (r7 == null) goto L23;
        r7.setTypeface(r6);
    L23:
        Typeface r8 = this.b.p();
        if (r8 == null) goto L28;
        TextView r9 = this.i;
        if (r9 == null) goto L28;
        r9.setTypeface(r8);
    L28:
        Typeface r10 = this.b.c();
        if (r10 == null) goto L34;
        Button r11 = this.l;
        if (r11 == null) goto L34;
        r11.setTypeface(r10);
    L34:
        if (this.b.i() == null) goto L39;
        TextView r12 = this.f;
        if (r12 == null) goto L39;
        r12.setTextColor(this.b.i().intValue());
    L39:
        if (this.b.m() == null) goto L44;
        TextView r13 = this.g;
        if (r13 == null) goto L44;
        r13.setTextColor(this.b.m().intValue());
    L44:
        if (this.b.q() == null) goto L49;
        TextView r14 = this.i;
        if (r14 == null) goto L49;
        r14.setTextColor(this.b.q().intValue());
    L49:
        if (this.b.d() == null) goto L53;
        Button r15 = this.l;
        if (r15 == null) goto L53;
        r15.setTextColor(this.b.d().intValue());
    L53:
        float r16 = this.b.b();
        if (r16 <= 0.0f) goto L58;
        Button r17 = this.l;
        if (r17 == null) goto L58;
        r17.setTextSize(r16);
    L58:
        float r18 = this.b.g();
        if (r18 <= 0.0f) goto L63;
        TextView r19 = this.f;
        if (r19 == null) goto L63;
        r19.setTextSize(r18);
    L63:
        float r20 = this.b.k();
        if (r20 <= 0.0f) goto L68;
        TextView r21 = this.g;
        if (r21 == null) goto L68;
        r21.setTextSize(r20);
    L68:
        float r22 = this.b.o();
        if (r22 <= 0.0f) goto L73;
        TextView r23 = this.i;
        if (r23 == null) goto L73;
        r23.setTextSize(r22);
    L73:
        ColorDrawable r24 = this.b.a();
        if (r24 == null) goto L78;
        Button r25 = this.l;
        if (r25 == null) goto L78;
        r25.setBackground(r24);
    L78:
        ColorDrawable r26 = this.b.f();
        if (r26 == null) goto L83;
        TextView r27 = this.f;
        if (r27 == null) goto L83;
        r27.setBackground(r26);
    L83:
        ColorDrawable r28 = this.b.j();
        if (r28 == null) goto L88;
        TextView r29 = this.g;
        if (r29 == null) goto L88;
        r29.setBackground(r28);
    L88:
        ColorDrawable r30 = this.b.n();
        if (r30 == null) goto L93;
        TextView r31 = this.i;
        if (r31 == null) goto L93;
        r31.setBackground(r30);
    L93:
        invalidate();
        requestLayout();
    }

    private void d(Context r5, AttributeSet r6) {
        TypedArray r7 = r5.getTheme().obtainStyledAttributes(r6, new int[]{R.attr.gnt_template_type}, 0, 0);
        this.a = r7.getResourceId(0, R.layout.gnt_medium_template_view);     // Catch: Throwable -> L6
        r7.recycle();
        ((LayoutInflater) r5.getSystemService("layout_inflater")).inflate(this.a, this);
        return;
    L6:
        th = move-exception;
        r7.recycle();
        throw th;
    }

    public void c() {
        m.l("TemplateView", "Destroying native ad " + this.c.getHeadline() + " " + this.c, new Object[0]);
        this.c.destroy();
    }

    public NativeAdView getNativeAdView() {
        return this.d;
    }

    public String getTemplateTypeName() {
        int r0 = this.a;
        if (r0 != R.layout.gnt_medium_template_view) goto L7;
        return "medium_template";
    L7:
        if (r0 != R.layout.gnt_small_template_view) goto L10;
        return "small_template";
    L10:
        return "";
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.d = (NativeAdView) findViewById(R.id.native_ad_view);
        this.f = (TextView) findViewById(R.id.primary);
        this.g = (TextView) findViewById(R.id.secondary);
        this.i = (TextView) findViewById(R.id.body);
        RatingBar r0 = (RatingBar) findViewById(R.id.rating_bar);
        this.h = r0;
        if (r0 == null) goto L5;
        r0.setEnabled(false);
    L5:
        this.l = (Button) findViewById(R.id.cta);
        this.j = (ImageView) findViewById(R.id.icon);
        this.k = (MediaView) findViewById(R.id.media_view);
        this.m = findViewById(R.id.background);
    }

    public void setNativeAd(NativeAd r14) {
        m.l("TemplateView", "setNativeAd " + r14.getHeadline() + " " + r14, new Object[0]);
        this.c = r14;
        String r0 = r14.getStore();
        String r2 = r14.getAdvertiser();
        String r4 = r14.getHeadline();
        String r5 = r14.getBody();
        String r6 = r14.getCallToAction();
        Double r7 = r14.getStarRating();
        NativeAd.Image r8 = r14.getIcon();
        if (r8 == null) goto L5;
    L7:
        this.d.setCallToActionView(this.l);
        this.d.setHeadlineView(this.f);
        this.d.setMediaView(this.k);
        this.g.setVisibility(0);
        if (a(r14) == false) goto L11;
        this.d.setStoreView(this.g);
    L14:
        this.f.setText(r4);
        this.l.setText(r6);
        if (r7 != null) goto L17;
    L22:
        this.g.setText(r0);
        this.g.setVisibility(0);
        RatingBar r1 = this.h;
        if (r1 == null) goto L25;
        r1.setVisibility(8);
    L25:
        ImageView r3 = this.j;
        if (r8 == null) goto L34;
        r3.setVisibility(0);
        if (r8.getDrawable() == null) goto L31;
        this.j.setImageDrawable(r8.getDrawable());
    L35:
        TextView r9 = this.i;
        if (r9 == null) goto L38;
        r9.setText(r5);
        this.d.setBodyView(this.i);
    L38:
        this.d.setNativeAd(r14);
        return;
    L31:
        if (r8.getUri() == null) goto L33;
        g.Q(this.j, r8.getUri().toString());
        goto L35
    L33:
        m.d("TemplateView", "No image or URI available for icon", new Object[0]);
        goto L35
    L34:
        r3.setVisibility(8);
        goto L35
    L17:
        if (r7.doubleValue() <= 0.0d) goto L22;
        this.g.setVisibility(8);
        RatingBar r10 = this.h;
        if (r10 == null) goto L21;
        r10.setVisibility(0);
        this.h.setRating(r7.floatValue());
    L21:
        this.d.setStarRatingView(this.h);
        goto L25
    L11:
        if (TextUtils.isEmpty(r2) == true) goto L13;
        this.d.setAdvertiserView(this.g);
        r0 = r2;
        goto L14
    L13:
        r0 = "";
        goto L14
    L5:
        if (r14.getImages().size() <= 0) goto L7;
        r8 = r14.getImages().get(0);
        goto L7
    }

    public void setStyles(a r1) {
        this.b = r1;
        b();
    }
}
