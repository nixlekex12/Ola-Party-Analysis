package com.yy.appbase.ui.widget.status;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;

/* JADX INFO: loaded from: classes5.dex */
public class LoadingStatusLayout extends YYFrameLayout {
    private ProgressBar a;
    private YYImageView b;
    private YYTextView c;
    private YYSvgaImageView d;
    private boolean f;
    private YYRelativeLayout g;
    private YYRelativeLayout h;
    private String i;
    private d j;
    private int k;
    private int l;
    private boolean m;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ LoadingStatusLayout a;

        a(LoadingStatusLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (LoadingStatusLayout.gc(this.a) == null) goto L10;
            if (LoadingStatusLayout.hc(this.a) == false) goto L10;
            if (this.a.getVisibility() != 0) goto L10;
            LoadingStatusLayout.gc(this.a).A();
            return;
        L10:
            if (LoadingStatusLayout.gc(this.a) != null) goto L12;
            return;
        L12:
            if (LoadingStatusLayout.gc(this.a).m() == true) goto L17;
            LoadingStatusLayout.mc(this.a, true);
            return;
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ LoadingStatusLayout a;

        b(LoadingStatusLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (LoadingStatusLayout.gc(this.a) == null) goto L10;
            if (LoadingStatusLayout.hc(this.a) == false) goto L10;
            if (this.a.getVisibility() != 0) goto L10;
            LoadingStatusLayout.gc(this.a).A();
            return;
        L10:
            if (LoadingStatusLayout.gc(this.a) != null) goto L12;
            return;
        L12:
            if (LoadingStatusLayout.gc(this.a).m() == true) goto L17;
            LoadingStatusLayout.mc(this.a, true);
            return;
        }
    }

    class c implements View.OnAttachStateChangeListener {
        final /* synthetic */ LoadingStatusLayout a;

        c(LoadingStatusLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r2) {
            LoadingStatusLayout.jc(this.a, true);
            if (LoadingStatusLayout.gc(this.a) != null) goto L5;
            return;
        L5:
            if (LoadingStatusLayout.gc(this.a).m() == false) goto L7;
            return;
        L7:
            if (LoadingStatusLayout.lc(this.a) == true) goto L9;
            return;
        L9:
            if (this.a.getVisibility() != 0) goto L15;
            LoadingStatusLayout.mc(this.a, false);
            LoadingStatusLayout.gc(this.a).A();
            return;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r2) {
            LoadingStatusLayout.jc(this.a, false);
            if (LoadingStatusLayout.gc(this.a) == null) goto L6;
            LoadingStatusLayout.gc(this.a).I();
            LoadingStatusLayout.mc(this.a, false);
            return;
        }
    }

    public LoadingStatusLayout(Context r2) {
        super(r2);
        this.i = "loading.svga";
        pc(r2, null);
    }

    public LoadingStatusLayout(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.i = "loading.svga";
        pc(r2, r3);
    }

    public LoadingStatusLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.i = "loading.svga";
        pc(r1, r2);
    }

    public LoadingStatusLayout(Context r2, d r3, int r4, int r5) {
        super(r2);
        this.i = "loading.svga";
        this.j = r3;
        this.k = r4;
        this.l = r5;
        pc(r2, null);
    }

    public LoadingStatusLayout(Context r1, String r2, int r3, int r4) {
        super(r1);
        this.i = r2;
        this.k = r3;
        this.l = r4;
        pc(r1, null);
    }

    static /* synthetic */ YYSvgaImageView gc(LoadingStatusLayout r0) {
        return r0.d;
    }

    static /* synthetic */ boolean hc(LoadingStatusLayout r0) {
        return r0.f;
    }

    static /* synthetic */ boolean jc(LoadingStatusLayout r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ boolean lc(LoadingStatusLayout r0) {
        return r0.m;
    }

    static /* synthetic */ boolean mc(LoadingStatusLayout r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    private void pc(Context r4, AttributeSet r5) {
        if (r5 == null) goto L6;
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.loading_res});
        if (r6.hasValue(0) == false) goto L6;
        this.i = r6.getString(0);
    L6:
        LayoutInflater.from(r4).inflate(R.layout.layout_loading_status, this);
        this.a = (ProgressBar) findViewById(R.id.loading_progress);
        this.b = (YYImageView) findViewById(R.id.loading_icon);
        this.c = (YYTextView) findViewById(R.id.loading_text);
        YYSvgaImageView r7 = (YYSvgaImageView) findViewById(R.id.svga_loading);
        this.d = r7;
        r7.setName("LoadingStatusLayout");
        this.g = (YYRelativeLayout) findViewById(R.id.loadingFragment);
        this.h = (YYRelativeLayout) findViewById(R.id.loading_container);
        if (this.k > 0) goto L9;
    L11:
        d r8 = this.j;
        if (r8 == null) goto L14;
        DyResLoader.a.k(this.d, r8, new a(this));
    L15:
        this.d.addOnAttachStateChangeListener(new c(this));
        return;
    L14:
        i.l(this.d, this.i, new b(this));
        goto L15
    L9:
        if (this.l <= 0) goto L11;
        RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
        r9.width = this.k;
        r9.height = this.l;
        this.d.setLayoutParams(r9);
        goto L11
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r1) {
        return true;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r1 != this) goto L5;
    L6:
        YYSvgaImageView r3 = this.d;
        if (r2 != 0) goto L13;
        if (r3 != null) goto L10;
        return;
    L10:
        if (this.f == false) goto L12;
        r3.A();
        return;
    L12:
        this.m = true;
        return;
    L13:
        if (r3 == null) goto L20;
        r3.I();
        return;
    L20:
        return;
    L5:
        if (com.yy.appbase.unifyconfig.config.opt.crash.a.j() == false) goto L6;
    }

    public void qc(String r2, boolean r3) {
        YYTextView r0 = this.c;
        if (r0 == null) goto L10;
        if (r2 == null) goto L11;
        if (r3 == false) goto L7;
        int r4 = 0;
    L8:
        r0.setVisibility(r4);
        this.c.setText(r2);
        return;
    L7:
        r4 = 8;
        goto L8
    L11:
        return;
    }

    public void setLoadingCenter() {
        this.g.setGravity(17);
        ((RelativeLayout.LayoutParams) this.h.getLayoutParams()).topMargin = 0;
    }

    public void setLoadingIconShow(boolean r2) {
        YYImageView r0 = this.b;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public void setLoadingProShow(boolean r2) {
        ProgressBar r0 = this.a;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public void setLoadingTopMargin(int r3) {
        this.g.setGravity(48);
        ((RelativeLayout.LayoutParams) this.h.getLayoutParams()).topMargin = r3;
    }

    public void uc(int r2, int r3) {
        ViewGroup.LayoutParams r0 = this.d.getLayoutParams();
        r0.width = w0.d(r2);
        r0.height = w0.d(r3);
    }
}
